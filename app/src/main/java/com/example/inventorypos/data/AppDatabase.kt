package com.example.inventorypos.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

/**
 * 应用数据库类，使用Room框架管理
 * 版本1，包含Product实体类
 */
@Database(entities = [Product::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    /**
     * 获取商品数据库操作接口
     * @return ProductDao实例
     */
    abstract fun productDao(): ProductDao

    companion object {
        // 单例模式，使用volatile关键字确保多线程安全
        @Volatile
        private var INSTANCE: AppDatabase? = null

        /**
         * 获取数据库实例，采用双重检查锁定单例模式
         * @param context 上下文
         * @return AppDatabase实例
         */
        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "inventory_database" // 数据库名称
                )
                .fallbackToDestructiveMigration() // 数据库版本升级时，直接删除旧表并创建新表
                .allowMainThreadQueries() // 允许在主线程查询（仅用于调试）
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}