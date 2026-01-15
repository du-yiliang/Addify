package com.example.inventorypos

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.example.inventorypos.data.AppDatabase
import com.example.inventorypos.data.Product
import com.example.inventorypos.databinding.ActivityAddEditProductBinding
import com.google.android.material.textfield.TextInputLayout
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/**
 * 添加/编辑商品活动类
 */
class AddEditProductActivity : AppCompatActivity() {

    // 视图绑定对象
    private lateinit var binding: ActivityAddEditProductBinding
    // 数据库实例
    private lateinit var database: AppDatabase
    // 商品ID，null表示添加新商品
    private var productId: Int? = null
    // 扫描条形码结果启动器
    private lateinit var scanBarcodeLauncher: ActivityResultLauncher<Intent>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // 初始化视图绑定
        binding = ActivityAddEditProductBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 设置工具栏，显示返回按钮
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        // 获取数据库实例
        database = AppDatabase.getDatabase(this)
        // 注册活动结果监听器
        registerActivityResultLaunchers()
        // 设置监听器
        setupListeners()

        // 获取传递的数据
        productId = intent.getIntExtra(EXTRA_PRODUCT_ID, -1).takeIf { it != -1 }
        val barcode = intent.getStringExtra(EXTRA_BARCODE)

        // 设置标题和初始化数据
        if (productId != null) {
            title = "编辑商品"
            loadProductData() // 加载现有商品数据
        } else {
            title = "添加商品"
            barcode?.let { binding.editTextBarcode.setText(it) } // 设置扫描到的条形码
        }
    }
    
    /**
     * 注册活动结果监听器
     */
    private fun registerActivityResultLaunchers() {
        // 注册扫描条形码结果监听器
        scanBarcodeLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {
            result ->
            if (result.resultCode == RESULT_OK) {
                val data = result.data
                val barcode = data?.getStringExtra(ScanBarcodeActivity.EXTRA_BARCODE)
                barcode?.let {
                    binding.editTextBarcode.setText(it)
                }
            }
        }
    }

    /**
     * 设置各种控件的监听器
     */
    private fun setupListeners() {
        // 工具栏返回按钮点击事件
        binding.toolbar.setNavigationOnClickListener {
            // 使用OnBackPressedDispatcher处理返回键事件
            onBackPressedDispatcher.onBackPressed()
        }

        // 保存按钮点击事件
        binding.buttonSave.setOnClickListener {
            saveProduct()
        }

        // 上架/下架开关状态变化监听器
        binding.switchStatus.setOnCheckedChangeListener {
            _, isChecked ->
            // 根据开关状态更新文本
            binding.switchStatus.text = if (isChecked) getString(R.string.active) else getString(R.string.inactive)
        }
        
        // 条形码输入框的扫码按钮点击事件
        binding.textInputBarcode.setEndIconOnClickListener {
            val intent = Intent(this, ScanBarcodeActivity::class.java)
            scanBarcodeLauncher.launch(intent)
        }
    }

    /**
     * 加载商品数据，用于编辑模式
     */
    private fun loadProductData() {
        productId?.let {id ->
            // 在IO线程中获取商品数据
            CoroutineScope(Dispatchers.IO).launch {
                val product = database.productDao().getProductById(id)
                // 在主线程更新UI
                withContext(Dispatchers.Main) {
                    product?.let {
                        binding.editTextBarcode.setText(it.barcode)
                        binding.editTextName.setText(it.name)
                        binding.editTextCategory.setText(it.category)
                        binding.editTextPrice.setText(it.price.toString())
                        binding.editTextDescription.setText(it.description)
                        binding.editTextStock.setText(it.stockQuantity.toString())
                        binding.switchStatus.isChecked = it.isActive
                        binding.switchStatus.text = if (it.isActive) getString(R.string.active) else getString(R.string.inactive)
                    }
                }
            }
        }
    }

    /**
     * 保存商品数据
     */
    private fun saveProduct() {
        // 获取输入数据
        val barcode = binding.editTextBarcode.text.toString().trim()
        val name = binding.editTextName.text.toString().trim()
        val category = binding.editTextCategory.text.toString().trim()
        val priceText = binding.editTextPrice.text.toString().trim()
        val description = binding.editTextDescription.text.toString().trim()
        val stockText = binding.editTextStock.text.toString().trim()
        val isActive = binding.switchStatus.isChecked

        // 验证输入
        if (barcode.isEmpty()) {
            binding.textInputBarcode.error = "请输入条形码"
            return
        }
        if (name.isEmpty()) {
            binding.textInputName.error = "请输入商品名称"
            return
        }
        if (category.isEmpty()) {
            binding.textInputCategory.error = "请输入商品分类"
            return
        }
        if (priceText.isEmpty()) {
            binding.textInputPrice.error = "请输入商品价格"
            return
        }

        // 验证价格格式
        val price = priceText.toDoubleOrNull()
        if (price == null || price < 0) {
            binding.textInputPrice.error = "请输入有效的价格"
            return
        }

        // 处理库存数量，如果为空则默认为1，否则验证格式
        val stockQuantity = if (stockText.isEmpty()) {
            1 // 默认为1
        } else {
            val stock = stockText.toIntOrNull()
            if (stock == null || stock < 0) {
                binding.textInputStock.error = "请输入有效的库存数量"
                return
            }
            stock
        }

        // 在IO线程中验证条形码唯一性
        CoroutineScope(Dispatchers.IO).launch {
            val existingProduct = database.productDao().getProductByBarcode(barcode)
            if (existingProduct != null && existingProduct.id != productId) {
                // 条形码已存在且不是当前编辑的商品
                withContext(Dispatchers.Main) {
                    binding.textInputBarcode.error = getString(R.string.barcode_already_exists)
                }
                return@launch
            }

            // 当库存为0时，自动下架商品
            val updatedIsActive = if (stockQuantity == 0) false else isActive
            
            // 创建商品对象
            val product = Product(
                id = productId ?: 0,
                barcode = barcode,
                name = name,
                category = category,
                price = price,
                description = description,
                stockQuantity = stockQuantity,
                isActive = updatedIsActive
            )

            // 保存商品
            if (productId != null) {
                // 更新现有商品
                database.productDao().update(product)
            } else {
                // 插入新商品
                database.productDao().insert(product)
            }
            // 在主线程显示提示并返回
            withContext(Dispatchers.Main) {
                Toast.makeText(this@AddEditProductActivity, "保存成功", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }

    companion object {
        // 传递商品ID的键
        const val EXTRA_PRODUCT_ID = "extra_product_id"
        // 传递条形码的键
        const val EXTRA_BARCODE = "extra_barcode"
    }
}