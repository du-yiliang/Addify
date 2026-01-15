package com.example.inventorypos.data;

import java.lang.System;

/**
 * 商品数据库操作接口，定义了对products表的各种操作
 */
@androidx.room.Dao
@kotlin.Metadata(mv = {1, 7, 1}, k = 1, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\b\bg\u0018\u00002\u00020\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0006J\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\nJ\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\bH\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\nJ\u001b\u0010\f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\r\u001a\u00020\tH\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u000eJ\u001b\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0010\u001a\u00020\u0011H\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0012J\u001f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u0006\u0010\u0014\u001a\u00020\tH\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u000eJ\u0019\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0006J\u001f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u0006\u0010\u0017\u001a\u00020\tH\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u000eJ\u0019\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0019"}, d2 = {"Lcom/example/inventorypos/data/ProductDao;", "", "delete", "", "product", "Lcom/example/inventorypos/data/Product;", "(Lcom/example/inventorypos/data/Product;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllCategories", "", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllProducts", "getProductByBarcode", "barcode", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getProductById", "id", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getProductsByCategory", "category", "insert", "searchProducts", "query", "update", "app_release"})
public abstract interface ProductDao {
    
    /**
     * 插入商品，如果条形码已存在则替换
     * @param product 要插入的商品对象
     */
    @org.jetbrains.annotations.Nullable
    @androidx.room.Insert(onConflict = 1)
    public abstract java.lang.Object insert(@org.jetbrains.annotations.NotNull
    com.example.inventorypos.data.Product product, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> continuation);
    
    /**
     * 更新商品信息
     * @param product 要更新的商品对象
     */
    @org.jetbrains.annotations.Nullable
    @androidx.room.Update
    public abstract java.lang.Object update(@org.jetbrains.annotations.NotNull
    com.example.inventorypos.data.Product product, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> continuation);
    
    /**
     * 删除商品
     * @param product 要删除的商品对象
     */
    @org.jetbrains.annotations.Nullable
    @androidx.room.Delete
    public abstract java.lang.Object delete(@org.jetbrains.annotations.NotNull
    com.example.inventorypos.data.Product product, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> continuation);
    
    /**
     * 获取所有商品，按名称升序排序
     * @return 商品列表
     */
    @org.jetbrains.annotations.Nullable
    @androidx.room.Query(value = "SELECT * FROM products ORDER BY name ASC")
    public abstract java.lang.Object getAllProducts(@org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super java.util.List<com.example.inventorypos.data.Product>> continuation);
    
    /**
     * 根据条形码获取商品
     * @param barcode 商品条形码
     * @return 商品对象，若不存在则为null
     */
    @org.jetbrains.annotations.Nullable
    @androidx.room.Query(value = "SELECT * FROM products WHERE barcode = :barcode")
    public abstract java.lang.Object getProductByBarcode(@org.jetbrains.annotations.NotNull
    java.lang.String barcode, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super com.example.inventorypos.data.Product> continuation);
    
    /**
     * 根据ID获取商品
     * @param id 商品ID
     * @return 商品对象，若不存在则为null
     */
    @org.jetbrains.annotations.Nullable
    @androidx.room.Query(value = "SELECT * FROM products WHERE id = :id")
    public abstract java.lang.Object getProductById(int id, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super com.example.inventorypos.data.Product> continuation);
    
    /**
     * 搜索商品，根据名称、分类或条形码进行模糊匹配
     * @param query 搜索关键词
     * @return 匹配的商品列表
     */
    @org.jetbrains.annotations.Nullable
    @androidx.room.Query(value = "SELECT * FROM products WHERE name LIKE \'%\' || :query || \'%\' OR category LIKE \'%\' || :query || \'%\' OR barcode LIKE \'%\' || :query || \'%\' ORDER BY name ASC")
    public abstract java.lang.Object searchProducts(@org.jetbrains.annotations.NotNull
    java.lang.String query, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super java.util.List<com.example.inventorypos.data.Product>> continuation);
    
    /**
     * 获取所有不重复的分类
     * @return 分类列表
     */
    @org.jetbrains.annotations.Nullable
    @androidx.room.Query(value = "SELECT DISTINCT category FROM products ORDER BY category ASC")
    public abstract java.lang.Object getAllCategories(@org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super java.util.List<java.lang.String>> continuation);
    
    /**
     * 根据分类筛选商品
     * @param category 分类名称
     * @return 匹配的商品列表
     */
    @org.jetbrains.annotations.Nullable
    @androidx.room.Query(value = "SELECT * FROM products WHERE category = :category ORDER BY name ASC")
    public abstract java.lang.Object getProductsByCategory(@org.jetbrains.annotations.NotNull
    java.lang.String category, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super java.util.List<com.example.inventorypos.data.Product>> continuation);
}