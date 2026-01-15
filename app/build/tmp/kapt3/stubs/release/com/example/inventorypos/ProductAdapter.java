package com.example.inventorypos;

import java.lang.System;

/**
 * 商品列表适配器，用于将商品数据绑定到RecyclerView
 * @param onEditClick 编辑按钮点击事件回调
 * @param onDeleteClick 删除按钮点击事件回调
 */
@kotlin.Metadata(mv = {1, 7, 1}, k = 1, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00172\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0017\u0018B-\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0002\u0010\bJ\u0018\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0018\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0012H\u0016R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e\u00a8\u0006\u0019"}, d2 = {"Lcom/example/inventorypos/ProductAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/example/inventorypos/data/Product;", "Lcom/example/inventorypos/ProductAdapter$ProductViewHolder;", "onEditClick", "Lkotlin/Function1;", "", "onDeleteClick", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "searchQuery", "", "getSearchQuery", "()Ljava/lang/String;", "setSearchQuery", "(Ljava/lang/String;)V", "onBindViewHolder", "holder", "position", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "Companion", "ProductViewHolder", "app_release"})
public final class ProductAdapter extends androidx.recyclerview.widget.ListAdapter<com.example.inventorypos.data.Product, com.example.inventorypos.ProductAdapter.ProductViewHolder> {
    private final kotlin.jvm.functions.Function1<com.example.inventorypos.data.Product, kotlin.Unit> onEditClick = null;
    private final kotlin.jvm.functions.Function1<com.example.inventorypos.data.Product, kotlin.Unit> onDeleteClick = null;
    @org.jetbrains.annotations.NotNull
    private java.lang.String searchQuery = "";
    @org.jetbrains.annotations.NotNull
    public static final com.example.inventorypos.ProductAdapter.Companion Companion = null;
    private static final androidx.recyclerview.widget.DiffUtil.ItemCallback<com.example.inventorypos.data.Product> DiffCallback = null;
    
    public ProductAdapter(@org.jetbrains.annotations.NotNull
    kotlin.jvm.functions.Function1<? super com.example.inventorypos.data.Product, kotlin.Unit> onEditClick, @org.jetbrains.annotations.NotNull
    kotlin.jvm.functions.Function1<? super com.example.inventorypos.data.Product, kotlin.Unit> onDeleteClick) {
        super(null);
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.lang.String getSearchQuery() {
        return null;
    }
    
    public final void setSearchQuery(@org.jetbrains.annotations.NotNull
    java.lang.String p0) {
    }
    
    /**
     * 创建ViewHolder
     * @param parent 父容器
     * @param viewType 视图类型
     * @return ProductViewHolder实例
     */
    @org.jetbrains.annotations.NotNull
    @java.lang.Override
    public com.example.inventorypos.ProductAdapter.ProductViewHolder onCreateViewHolder(@org.jetbrains.annotations.NotNull
    android.view.ViewGroup parent, int viewType) {
        return null;
    }
    
    /**
     * 绑定ViewHolder
     * @param holder ViewHolder实例
     * @param position 位置
     */
    @java.lang.Override
    public void onBindViewHolder(@org.jetbrains.annotations.NotNull
    com.example.inventorypos.ProductAdapter.ProductViewHolder holder, int position) {
    }
    
    /**
     * 商品列表项ViewHolder
     * @param binding 列表项布局绑定
     */
    @kotlin.Metadata(mv = {1, 7, 1}, k = 1, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J@\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\n2\b\b\u0002\u0010\f\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2 = {"Lcom/example/inventorypos/ProductAdapter$ProductViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/example/inventorypos/databinding/ItemProductBinding;", "(Lcom/example/inventorypos/databinding/ItemProductBinding;)V", "bind", "", "product", "Lcom/example/inventorypos/data/Product;", "onEditClick", "Lkotlin/Function1;", "onDeleteClick", "searchQuery", "", "app_release"})
    public static final class ProductViewHolder extends androidx.recyclerview.widget.RecyclerView.ViewHolder {
        private final com.example.inventorypos.databinding.ItemProductBinding binding = null;
        
        public ProductViewHolder(@org.jetbrains.annotations.NotNull
        com.example.inventorypos.databinding.ItemProductBinding binding) {
            super(null);
        }
        
        /**
         * 绑定商品数据到UI组件
         * @param product 商品对象
         * @param onEditClick 编辑按钮点击事件回调
         * @param onDeleteClick 删除按钮点击事件回调
         */
        public final void bind(@org.jetbrains.annotations.NotNull
        com.example.inventorypos.data.Product product, @org.jetbrains.annotations.NotNull
        kotlin.jvm.functions.Function1<? super com.example.inventorypos.data.Product, kotlin.Unit> onEditClick, @org.jetbrains.annotations.NotNull
        kotlin.jvm.functions.Function1<? super com.example.inventorypos.data.Product, kotlin.Unit> onDeleteClick, @org.jetbrains.annotations.NotNull
        java.lang.String searchQuery) {
        }
    }
    
    @kotlin.Metadata(mv = {1, 7, 1}, k = 1, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2 = {"Lcom/example/inventorypos/ProductAdapter$Companion;", "", "()V", "DiffCallback", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/example/inventorypos/data/Product;", "app_release"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}