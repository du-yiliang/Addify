package com.example.inventorypos

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.os.Environment
import android.provider.Settings
import android.widget.Toast
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.inventorypos.data.AppDatabase
import com.example.inventorypos.data.Product
import com.example.inventorypos.databinding.ActivityMainBinding
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

import java.io.*

/**
 * 主活动类，显示商品列表，提供添加、编辑、删除、搜索和扫描功能
 */
class MainActivity : AppCompatActivity() {

    // 视图绑定对象
    private lateinit var binding: ActivityMainBinding
    // 数据库实例
    private lateinit var database: AppDatabase
    // 商品列表适配器
    private lateinit var adapter: ProductAdapter
    // 所有商品列表，用于搜索时恢复
    private var allProducts = listOf<Product>()
    // 扫描条形码结果启动器
    private lateinit var scanBarcodeLauncher: ActivityResultLauncher<Intent>
    // CSV导入启动器
    private val importExcelLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {
        result ->
        if (result.resultCode == RESULT_OK) {
            result.data?.data?.let {uri ->
                CoroutineScope(Dispatchers.IO).launch {
                    try {
                        importProductsFromCsvUri(uri)
                    } catch (e: Exception) {
                        e.printStackTrace()
                        withContext(Dispatchers.Main) {
                            Toast.makeText(this@MainActivity, "CSV导入失败：${e.message}", Toast.LENGTH_LONG).show()
                        }
                    }
                }
            }
        }
    }
    // CSV导出启动器
    private val exportExcelLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {
        result ->
        if (result.resultCode == RESULT_OK) {
            result.data?.data?.let {uri ->
                CoroutineScope(Dispatchers.IO).launch {
                    try {
                        exportProductsToCsvUri(uri)
                    } catch (e: Exception) {
                        e.printStackTrace()
                        withContext(Dispatchers.Main) {
                            Toast.makeText(this@MainActivity, "CSV导出失败：${e.message}", Toast.LENGTH_LONG).show()
                        }
                    }
                }
            }
        }
    }
    // 分类列表
    private var categories = listOf<String>()
    // 当前选中的分类
    private var selectedCategory = "全部"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        try {
            // 初始化视图绑定
            binding = ActivityMainBinding.inflate(layoutInflater)
            setContentView(binding.root)

            // 设置工具栏
            setSupportActionBar(binding.toolbar)
            // 注册活动结果监听器
            registerActivityResultLaunchers()
            // 设置RecyclerView
            setupRecyclerView()
            // 设置监听器
            setupListeners()
            // 获取数据库实例
            database = AppDatabase.getDatabase(this)
            // 加载商品数据
            loadProducts()
        } catch (e: Exception) {
            // 捕获所有异常，避免应用闪退
            e.printStackTrace()
            // 显示错误信息
            android.widget.Toast.makeText(this, "初始化失败: ${e.message}", android.widget.Toast.LENGTH_LONG).show()
            // 关闭应用
            finish()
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
                    // 检查商品是否已存在
                    CoroutineScope(Dispatchers.IO).launch {
                        val existingProduct = database.productDao().getProductByBarcode(it)
                        // 在主线程处理结果
                        withContext(Dispatchers.Main) {
                            val intent = Intent(this@MainActivity, AddEditProductActivity::class.java)
                            intent.putExtra(AddEditProductActivity.EXTRA_BARCODE, it)
                            // 如果商品已存在，传递商品ID进行编辑
                            if (existingProduct != null) {
                                intent.putExtra(AddEditProductActivity.EXTRA_PRODUCT_ID, existingProduct.id)
                            }
                            startActivity(intent)
                        }
                    }
                }
            }
        }
    }

    /**
     * 初始化RecyclerView，设置适配器和布局管理器
     */
    private fun setupRecyclerView() {
        // 创建商品列表适配器，设置编辑和删除回调
        adapter = ProductAdapter(
            onEditClick = {
                product ->
                // 编辑商品，跳转到编辑页面
                val intent = Intent(this, AddEditProductActivity::class.java)
                intent.putExtra(AddEditProductActivity.EXTRA_PRODUCT_ID, product.id)
                startActivity(intent)
            },
            onDeleteClick = {
                product ->
                // 显示删除确认对话框
                showDeleteConfirmationDialog(product)
            }
        )

        // 设置RecyclerView布局管理器为线性布局
        binding.productRecyclerView.layoutManager = LinearLayoutManager(this)
        // 设置适配器
        binding.productRecyclerView.adapter = adapter
    }

    /**
     * 设置各种按钮和搜索框的监听器
     */
    private fun setupListeners() {
        // 添加商品按钮点击事件
        binding.fabAdd.setOnClickListener {
            val intent = Intent(this, AddEditProductActivity::class.java)
            startActivity(intent)
        }

        // 扫描条形码按钮点击事件
        binding.fabScan.setOnClickListener {
            val intent = Intent(this, ScanBarcodeActivity::class.java)
            scanBarcodeLauncher.launch(intent)
        }

        // 搜索框文本变化监听器
        binding.searchBar.setOnQueryTextListener(object : androidx.appcompat.widget.SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                // 提交搜索
                query?.let { searchProducts(it) }
                return true
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                // 实时搜索
                newText?.let { searchProducts(it) }
                return true
            }
        })
        
        // 分类选择监听器
        binding.categorySpinner.onItemSelectedListener = object : android.widget.AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: android.widget.AdapterView<*>, view: android.view.View?, position: Int, id: Long) {
                selectedCategory = parent.getItemAtPosition(position) as String
                // 刷新商品列表，应用分类筛选
                filterProductsByCategoryAndSearch("")
            }

            override fun onNothingSelected(parent: android.widget.AdapterView<*>) {
                // 什么也不做
            }
        }
    }

    /**
     * 从数据库加载所有商品
     */
    private fun loadProducts() {
        // 在IO线程中执行数据库操作
        CoroutineScope(Dispatchers.IO).launch {
            allProducts = database.productDao().getAllProducts()
            // 加载分类
            loadCategories()
            // 在主线程更新UI
            withContext(Dispatchers.Main) {
                updateRecyclerView(allProducts)
            }
        }
    }

    /**
     * 从数据库加载所有分类
     */
    private fun loadCategories() {
        // 在IO线程中执行数据库操作
        CoroutineScope(Dispatchers.IO).launch {
            val categoriesFromDb = database.productDao().getAllCategories()
            // 添加"全部"选项
            categories = listOf("全部") + categoriesFromDb
            // 在主线程更新UI
            withContext(Dispatchers.Main) {
                setupCategorySpinner()
            }
        }
    }

    /**
     * 设置分类Spinner
     */
    private fun setupCategorySpinner() {
        val adapter = android.widget.ArrayAdapter(this, android.R.layout.simple_spinner_item, categories)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.categorySpinner.adapter = adapter
    }

    /**
     * 根据关键词搜索商品
     * @param query 搜索关键词
     */
    private fun searchProducts(query: String) {
        // 更新适配器的搜索关键词，用于描边效果
        adapter.searchQuery = query
        // 组合分类和搜索条件进行筛选
        filterProductsByCategoryAndSearch(query)
    }

    /**
     * 根据分类和搜索关键词组合筛选商品
     * @param query 搜索关键词
     */
    private fun filterProductsByCategoryAndSearch(query: String) {
        // 在IO线程中执行数据库操作
        CoroutineScope(Dispatchers.IO).launch {
            var filteredProducts = allProducts
            
            // 先根据分类筛选
            if (selectedCategory != "全部") {
                filteredProducts = filteredProducts.filter { it.category == selectedCategory }
            }
            
            // 再根据搜索关键词筛选
            if (query.isNotEmpty()) {
                val searchResult = database.productDao().searchProducts(query)
                filteredProducts = if (selectedCategory != "全部") {
                    // 如果有分类筛选，取交集
                    filteredProducts.intersect(searchResult.toSet()).toList()
                } else {
                    // 否则直接使用搜索结果
                    searchResult
                }
            }
            
            // 在主线程更新UI
            withContext(Dispatchers.Main) {
                updateRecyclerView(filteredProducts)
            }
        }
    }

    /**
     * 更新RecyclerView数据
     * @param products 要显示的商品列表
     */
    private fun updateRecyclerView(products: List<Product>) {
        adapter.submitList(products)
        // 如果商品列表为空，显示空状态提示
        binding.emptyText.visibility = if (products.isEmpty()) android.view.View.VISIBLE else android.view.View.GONE
    }

    /**
     * 显示删除确认对话框
     * @param product 要删除的商品
     */
    private fun showDeleteConfirmationDialog(product: Product) {
        AlertDialog.Builder(this)
            .setTitle(getString(R.string.delete))
            .setMessage(getString(R.string.confirm_delete))
            .setPositiveButton(getString(R.string.delete)) {
                _, _ -> deleteProduct(product)
            }
            .setNegativeButton(getString(R.string.cancel), null)
            .show()
    }

    /**
     * 删除商品
     * @param product 要删除的商品
     */
    private fun deleteProduct(product: Product) {
        // 在IO线程中执行删除操作
        CoroutineScope(Dispatchers.IO).launch {
            database.productDao().delete(product)
            // 在主线程显示提示并刷新列表
            withContext(Dispatchers.Main) {
                Toast.makeText(this@MainActivity, "商品已删除", Toast.LENGTH_SHORT).show()
                loadProducts()
            }
        }
    }

    /**
     * 当活动恢复时，刷新商品列表
     */
    override fun onResume() {
        super.onResume()
        loadProducts() // 刷新商品列表
    }

    /**
     * 创建选项菜单
     */
    override fun onCreateOptionsMenu(menu: android.view.Menu?): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    /**
     * 处理选项菜单点击事件
     */
    override fun onOptionsItemSelected(item: android.view.MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_export_excel -> {
                // 检查存储权限
                if (checkStoragePermission()) {
                    exportProductsToExcel()
                }
                true
            }
            R.id.action_import_excel -> {
                // 检查存储权限
                if (checkStoragePermission()) {
                    importProductsFromExcel()
                }
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    /**
     * 检查存储权限
     */
    private fun checkStoragePermission(): Boolean {
        // 从Android 13开始，应用不需要请求存储权限来访问自己的外部存储目录
        return true
    }

    /**
     * 导出商品到CSV，让用户选择保存位置
     */
    private fun exportProductsToExcel() {
        // 创建文件保存选择器
        val intent = Intent(Intent.ACTION_CREATE_DOCUMENT)
        intent.type = "text/csv"
        intent.putExtra(Intent.EXTRA_TITLE, "商品列表_${System.currentTimeMillis()}.csv")
        exportExcelLauncher.launch(intent)
    }

    /**
     * 将商品数据导出到指定URI
     */
    private suspend fun exportProductsToCsvUri(uri: Uri) {
        val products = database.productDao().getAllProducts()
        contentResolver.openOutputStream(uri)?.use { outputStream ->
            OutputStreamWriter(outputStream, Charsets.UTF_8).use { writer ->
                // 写入标题行
                writer.append("条形码,商品名称,分类,价格,描述,状态,库存数量\n")
                
                // 填充数据
                for (product in products) {
                    writer.append("${product.barcode},${product.name},${product.category},${product.price},${product.description},${if (product.isActive) "上架" else "下架"},${product.stockQuantity}\n")
                }
            }
        }
        
        // 在主线程显示提示
        withContext(Dispatchers.Main) {
            Toast.makeText(this@MainActivity, "CSV导出成功", Toast.LENGTH_SHORT).show()
        }
    }

    /**
     * 从CSV导入商品
     */
    private fun importProductsFromExcel() {
        // 创建文件选择器
        val intent = Intent(Intent.ACTION_OPEN_DOCUMENT)
        // 添加多种文件类型支持，确保在不同Android版本上都能正常工作
        intent.type = "*/*"
        intent.putExtra(Intent.EXTRA_MIME_TYPES, arrayOf("text/csv", "application/csv", "text/comma-separated-values"))
        intent.addCategory(Intent.CATEGORY_OPENABLE)
        importExcelLauncher.launch(intent)
    }

    /**
     * 从CSV Uri导入商品
     */
    private suspend fun importProductsFromCsvUri(uri: Uri) {
        contentResolver.openInputStream(uri)?.use { inputStream ->
            val reader = BufferedReader(InputStreamReader(inputStream))
            var line: String?
            var lineNumber = 0
            var importedCount = 0
            var updatedCount = 0

            // 读取CSV文件
            while (reader.readLine().also { line = it } != null) {
                lineNumber++
                if (lineNumber == 1) continue // 跳过标题行

                val columns = line?.split(",")
                if (columns != null && columns.size >= 6) {
                    val barcode = columns[0]
                    val name = columns[1]
                    val category = columns[2]
                    val price = columns[3].toDoubleOrNull() ?: 0.0
                    val description = columns[4]
                    val status = columns[5]
                    val isActive = status == "上架"

                    // 检查商品是否已存在
                    val existingProduct = database.productDao().getProductByBarcode(barcode)
                    val product = Product(
                        id = existingProduct?.id ?: 0,
                        barcode = barcode,
                        name = name,
                        category = category,
                        price = price,
                        description = description,
                        isActive = isActive
                    )

                    if (existingProduct != null) {
                        // 更新现有商品
                        database.productDao().update(product)
                        updatedCount++
                    } else {
                        // 插入新商品
                        database.productDao().insert(product)
                        importedCount++
                    }
                }
            }

            reader.close()

            // 在主线程显示结果
            withContext(Dispatchers.Main) {
                Toast.makeText(
                    this@MainActivity,
                    "导入完成：新增${importedCount}个商品，更新${updatedCount}个商品",
                    Toast.LENGTH_LONG
                ).show()
                // 刷新商品列表
                loadProducts()
            }
        }
    }
}
