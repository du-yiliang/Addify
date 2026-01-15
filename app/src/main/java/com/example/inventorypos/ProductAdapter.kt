package com.example.inventorypos

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.inventorypos.data.Product
import com.example.inventorypos.databinding.ItemProductBinding

/**
 * 商品列表适配器，用于将商品数据绑定到RecyclerView
 * @param onEditClick 编辑按钮点击事件回调
 * @param onDeleteClick 删除按钮点击事件回调
 */
class ProductAdapter(
    private val onEditClick: (Product) -> Unit,
    private val onDeleteClick: (Product) -> Unit
) : ListAdapter<Product, ProductAdapter.ProductViewHolder>(DiffCallback) {
    
    // 搜索关键词，用于高亮匹配的商品
    var searchQuery: String = ""

    /**
     * 商品列表项ViewHolder
     * @param binding 列表项布局绑定
     */
    class ProductViewHolder(private val binding: ItemProductBinding) :
        RecyclerView.ViewHolder(binding.root) {
        /**
         * 绑定商品数据到UI组件
         * @param product 商品对象
         * @param onEditClick 编辑按钮点击事件回调
         * @param onDeleteClick 删除按钮点击事件回调
         */
        fun bind(product: Product, onEditClick: (Product) -> Unit, onDeleteClick: (Product) -> Unit, searchQuery: String = "") {
            binding.textProductName.text = product.name
            binding.textProductPrice.text = "¥${product.price}"
            binding.textProductCategory.text = product.category
            binding.textProductDescription.text = product.description
            binding.textProductBarcode.text = "条形码: ${product.barcode}"
            binding.textProductStock.text = "库存: ${product.stockQuantity}"

            // 设置状态指示器颜色和文字，上架为绿色，下架为红色
            if (product.isActive) {
                binding.statusIndicator.setBackgroundResource(R.color.success)
                binding.textStatus.text = "上架"
                binding.textStatus.setTextColor(ContextCompat.getColor(itemView.context, R.color.success))
            } else {
                binding.statusIndicator.setBackgroundResource(R.color.error)
                binding.textStatus.text = "下架"
                binding.textStatus.setTextColor(ContextCompat.getColor(itemView.context, R.color.error))
            }

            // 添加搜索结果高亮效果 - 使用背景色变化来实现
            if (searchQuery.isNotEmpty() && 
                (product.name.contains(searchQuery, ignoreCase = true) || 
                 product.barcode.contains(searchQuery, ignoreCase = true) ||
                 product.category.contains(searchQuery, ignoreCase = true))) {
                // 匹配搜索关键词，添加高亮背景
                binding.root.setBackgroundResource(R.drawable.search_result_background)
            } else {
                // 不匹配搜索关键词，使用默认背景
                binding.root.setBackgroundResource(0) // 移除背景
            }

            // 设置编辑按钮点击事件
            binding.btnEdit.setOnClickListener {
                onEditClick(product)
            }

            // 设置删除按钮点击事件
            binding.btnDelete.setOnClickListener {
                onDeleteClick(product)
            }
        }
    }

    companion object {
        // DiffUtil回调，用于高效更新RecyclerView数据
        private val DiffCallback = object : DiffUtil.ItemCallback<Product>() {
            override fun areItemsTheSame(oldItem: Product, newItem: Product): Boolean {
                // 检查商品ID是否相同
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(oldItem: Product, newItem: Product): Boolean {
                // 检查商品内容是否完全相同
                return oldItem == newItem
            }
        }
    }

    /**
     * 创建ViewHolder
     * @param parent 父容器
     * @param viewType 视图类型
     * @return ProductViewHolder实例
     */
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val binding = ItemProductBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ProductViewHolder(binding)
    }

    /**
     * 绑定ViewHolder
     * @param holder ViewHolder实例
     * @param position 位置
     */
    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val product = getItem(position)
        holder.bind(product, onEditClick, onDeleteClick, searchQuery)
    }
}