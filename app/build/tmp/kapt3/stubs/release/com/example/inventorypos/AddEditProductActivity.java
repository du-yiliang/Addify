package com.example.inventorypos;

import java.lang.System;

/**
 * 添加/编辑商品活动类
 */
@kotlin.Metadata(mv = {1, 7, 1}, k = 1, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\r\u001a\u00020\u000eH\u0002J\u0012\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0014J\b\u0010\u0012\u001a\u00020\u000eH\u0002J\b\u0010\u0013\u001a\u00020\u000eH\u0002J\b\u0010\u0014\u001a\u00020\u000eH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.\u00a2\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e\u00a2\u0006\u0004\n\u0002\u0010\tR\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2 = {"Lcom/example/inventorypos/AddEditProductActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lcom/example/inventorypos/databinding/ActivityAddEditProductBinding;", "database", "Lcom/example/inventorypos/data/AppDatabase;", "productId", "", "Ljava/lang/Integer;", "scanBarcodeLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "loadProductData", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "registerActivityResultLaunchers", "saveProduct", "setupListeners", "Companion", "app_release"})
public final class AddEditProductActivity extends androidx.appcompat.app.AppCompatActivity {
    private com.example.inventorypos.databinding.ActivityAddEditProductBinding binding;
    private com.example.inventorypos.data.AppDatabase database;
    private java.lang.Integer productId;
    private androidx.activity.result.ActivityResultLauncher<android.content.Intent> scanBarcodeLauncher;
    @org.jetbrains.annotations.NotNull
    public static final com.example.inventorypos.AddEditProductActivity.Companion Companion = null;
    @org.jetbrains.annotations.NotNull
    public static final java.lang.String EXTRA_PRODUCT_ID = "extra_product_id";
    @org.jetbrains.annotations.NotNull
    public static final java.lang.String EXTRA_BARCODE = "extra_barcode";
    
    public AddEditProductActivity() {
        super();
    }
    
    @java.lang.Override
    protected void onCreate(@org.jetbrains.annotations.Nullable
    android.os.Bundle savedInstanceState) {
    }
    
    /**
     * 注册活动结果监听器
     */
    private final void registerActivityResultLaunchers() {
    }
    
    /**
     * 设置各种控件的监听器
     */
    private final void setupListeners() {
    }
    
    /**
     * 加载商品数据，用于编辑模式
     */
    private final void loadProductData() {
    }
    
    /**
     * 保存商品数据
     */
    private final void saveProduct() {
    }
    
    @kotlin.Metadata(mv = {1, 7, 1}, k = 1, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2 = {"Lcom/example/inventorypos/AddEditProductActivity$Companion;", "", "()V", "EXTRA_BARCODE", "", "EXTRA_PRODUCT_ID", "app_release"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}