package com.example.inventorypos.data;

import java.lang.System;

/**
 * 应用数据库类，使用Room框架管理
 * 版本1，包含Product实体类
 */
@androidx.room.Database(entities = {com.example.inventorypos.data.Product.class}, version = 1, exportSchema = false)
@kotlin.Metadata(mv = {1, 7, 1}, k = 1, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\'\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&\u00a8\u0006\u0006"}, d2 = {"Lcom/example/inventorypos/data/AppDatabase;", "Landroidx/room/RoomDatabase;", "()V", "productDao", "Lcom/example/inventorypos/data/ProductDao;", "Companion", "app_release"})
public abstract class AppDatabase extends androidx.room.RoomDatabase {
    @org.jetbrains.annotations.NotNull
    public static final com.example.inventorypos.data.AppDatabase.Companion Companion = null;
    @kotlin.jvm.Volatile
    private static volatile com.example.inventorypos.data.AppDatabase INSTANCE;
    
    public AppDatabase() {
        super();
    }
    
    /**
     * 获取商品数据库操作接口
     * @return ProductDao实例
     */
    @org.jetbrains.annotations.NotNull
    public abstract com.example.inventorypos.data.ProductDao productDao();
    
    @kotlin.Metadata(mv = {1, 7, 1}, k = 1, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2 = {"Lcom/example/inventorypos/data/AppDatabase$Companion;", "", "()V", "INSTANCE", "Lcom/example/inventorypos/data/AppDatabase;", "getDatabase", "context", "Landroid/content/Context;", "app_release"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        /**
         * 获取数据库实例，采用双重检查锁定单例模式
         * @param context 上下文
         * @return AppDatabase实例
         */
        @org.jetbrains.annotations.NotNull
        public final com.example.inventorypos.data.AppDatabase getDatabase(@org.jetbrains.annotations.NotNull
        android.content.Context context) {
            return null;
        }
    }
}