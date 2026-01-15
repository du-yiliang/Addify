package com.example.inventorypos.data;

import java.lang.System;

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
@androidx.room.Entity(tableName = "products")
@kotlin.Metadata(mv = {1, 7, 1}, k = 1, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u00a2\u0006\u0002\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\tH\u00c6\u0003J\t\u0010\u001f\u001a\u00020\u0005H\u00c6\u0003J\t\u0010 \u001a\u00020\u0003H\u00c6\u0003J\t\u0010!\u001a\u00020\rH\u00c6\u0003JY\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\rH\u00c6\u0001J\u0013\u0010#\u001a\u00020\r2\b\u0010$\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010%\u001a\u00020\u0003H\u00d6\u0001J\t\u0010&\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\f\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014\u00a8\u0006\'"}, d2 = {"Lcom/example/inventorypos/data/Product;", "", "id", "", "barcode", "", "name", "category", "price", "", "description", "stockQuantity", "isActive", "", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;IZ)V", "getBarcode", "()Ljava/lang/String;", "getCategory", "getDescription", "getId", "()I", "()Z", "getName", "getPrice", "()D", "getStockQuantity", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "app_release"})
public final class Product {
    @androidx.room.PrimaryKey(autoGenerate = true)
    private final int id = 0;
    @org.jetbrains.annotations.NotNull
    private final java.lang.String barcode = null;
    @org.jetbrains.annotations.NotNull
    private final java.lang.String name = null;
    @org.jetbrains.annotations.NotNull
    private final java.lang.String category = null;
    private final double price = 0.0;
    @org.jetbrains.annotations.NotNull
    private final java.lang.String description = null;
    private final int stockQuantity = 0;
    private final boolean isActive = false;
    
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
    @org.jetbrains.annotations.NotNull
    public final com.example.inventorypos.data.Product copy(int id, @org.jetbrains.annotations.NotNull
    java.lang.String barcode, @org.jetbrains.annotations.NotNull
    java.lang.String name, @org.jetbrains.annotations.NotNull
    java.lang.String category, double price, @org.jetbrains.annotations.NotNull
    java.lang.String description, int stockQuantity, boolean isActive) {
        return null;
    }
    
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
    @java.lang.Override
    public boolean equals(@org.jetbrains.annotations.Nullable
    java.lang.Object other) {
        return false;
    }
    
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
    @java.lang.Override
    public int hashCode() {
        return 0;
    }
    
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
    @org.jetbrains.annotations.NotNull
    @java.lang.Override
    public java.lang.String toString() {
        return null;
    }
    
    public Product(int id, @org.jetbrains.annotations.NotNull
    java.lang.String barcode, @org.jetbrains.annotations.NotNull
    java.lang.String name, @org.jetbrains.annotations.NotNull
    java.lang.String category, double price, @org.jetbrains.annotations.NotNull
    java.lang.String description, int stockQuantity, boolean isActive) {
        super();
    }
    
    public final int component1() {
        return 0;
    }
    
    public final int getId() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.lang.String component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.lang.String getBarcode() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.lang.String component3() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.lang.String getName() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.lang.String component4() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.lang.String getCategory() {
        return null;
    }
    
    public final double component5() {
        return 0.0;
    }
    
    public final double getPrice() {
        return 0.0;
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.lang.String component6() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.lang.String getDescription() {
        return null;
    }
    
    public final int component7() {
        return 0;
    }
    
    public final int getStockQuantity() {
        return 0;
    }
    
    public final boolean component8() {
        return false;
    }
    
    public final boolean isActive() {
        return false;
    }
}