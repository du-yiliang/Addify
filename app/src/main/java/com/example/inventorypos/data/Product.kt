package com.example.inventorypos.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * 商品实体类，对应数据库中的products表
 * @property id 商品ID，自增主键
 * @property barcode 商品条形码
 * @property name 商品名称
 * @property category 商品分类
 * @property price 商品价格
 * @property description 商品简介/备注
 * @property isActive 商品状态，true为上架，false为下架
 */
@Entity(tableName = "products")
data class Product(
    @PrimaryKey(autoGenerate = true) // 主键自动生成
    val id: Int = 0,
    val barcode: String, // 商品条形码
    val name: String, // 商品名称
    val category: String, // 商品分类
    val price: Double, // 商品价格
    val description: String, // 商品简介/备注
    val stockQuantity: Int = 0, // 库存数量，默认0
    val isActive: Boolean = true // 商品状态，默认上架
)