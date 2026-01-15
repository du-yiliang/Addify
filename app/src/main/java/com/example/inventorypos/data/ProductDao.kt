package com.example.inventorypos.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update

/**
 * 商品数据库操作接口，定义了对products表的各种操作
 */
@Dao
interface ProductDao {
    /**
     * 插入商品，如果条形码已存在则替换
     * @param product 要插入的商品对象
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(product: Product)

    /**
     * 更新商品信息
     * @param product 要更新的商品对象
     */
    @Update
    suspend fun update(product: Product)

    /**
     * 删除商品
     * @param product 要删除的商品对象
     */
    @Delete
    suspend fun delete(product: Product)

    /**
     * 获取所有商品，按名称升序排序
     * @return 商品列表
     */
    @Query("SELECT * FROM products ORDER BY name ASC")
    suspend fun getAllProducts(): List<Product>

    /**
     * 根据条形码获取商品
     * @param barcode 商品条形码
     * @return 商品对象，若不存在则为null
     */
    @Query("SELECT * FROM products WHERE barcode = :barcode")
    suspend fun getProductByBarcode(barcode: String): Product?

    /**
     * 根据ID获取商品
     * @param id 商品ID
     * @return 商品对象，若不存在则为null
     */
    @Query("SELECT * FROM products WHERE id = :id")
    suspend fun getProductById(id: Int): Product?

    /**
     * 搜索商品，根据名称、分类或条形码进行模糊匹配
     * @param query 搜索关键词
     * @return 匹配的商品列表
     */
    @Query("SELECT * FROM products WHERE name LIKE '%' || :query || '%' OR category LIKE '%' || :query || '%' OR barcode LIKE '%' || :query || '%' ORDER BY name ASC")
    suspend fun searchProducts(query: String): List<Product>
    
    /**
     * 获取所有不重复的分类
     * @return 分类列表
     */
    @Query("SELECT DISTINCT category FROM products ORDER BY category ASC")
    suspend fun getAllCategories(): List<String>
    
    /**
     * 根据分类筛选商品
     * @param category 分类名称
     * @return 匹配的商品列表
     */
    @Query("SELECT * FROM products WHERE category = :category ORDER BY name ASC")
    suspend fun getProductsByCategory(category: String): List<Product>
}