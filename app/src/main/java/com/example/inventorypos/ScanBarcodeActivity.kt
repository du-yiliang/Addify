package com.example.inventorypos

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.journeyapps.barcodescanner.ScanContract
import com.journeyapps.barcodescanner.ScanOptions

/**
 * 条形码扫描活动类，使用ZXing库实现条形码扫描
 */
class ScanBarcodeActivity : AppCompatActivity() {

    // 扫码结果启动器
    private lateinit var barcodeLauncher: ActivityResultLauncher<ScanOptions>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // 注册扫码结果监听器
        registerBarcodeLauncher()
        
        // 立即开始扫码
        startScan()
    }

    /**
     * 注册扫码结果监听器
     */
    private fun registerBarcodeLauncher() {
        barcodeLauncher = registerForActivityResult(ScanContract()) {result ->
            if (result.contents != null) {
                // 创建返回意图，将扫描结果传递给调用者
                val intent = Intent()
                intent.putExtra(EXTRA_BARCODE, result.contents)
                setResult(RESULT_OK, intent)
            }
            // 无论扫描成功还是取消，都结束活动
            finish()
        }
    }

    /**
     * 检查相机权限是否已授予
     * @return 是否已授予相机权限
     */
    private fun checkCameraPermission(): Boolean {
        return ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED
    }

    /**
     * 请求相机权限
     */
    private fun requestCameraPermission() {
        ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.CAMERA), REQUEST_CAMERA_PERMISSION)
    }

    /**
     * 开始扫码
     */
    private fun startScan() {
        if (checkCameraPermission()) {
            // 创建扫码选项
            val scanOptions = ScanOptions()
            scanOptions.setDesiredBarcodeFormats(ScanOptions.ALL_CODE_TYPES)
            scanOptions.setPrompt("扫描条形码")
            scanOptions.setCameraId(0) // 使用后置摄像头
            scanOptions.setBeepEnabled(true) // 扫码成功时发出提示音
            scanOptions.setBarcodeImageEnabled(true) // 保存扫码图片
            scanOptions.setTorchEnabled(false) // 闪光灯默认关闭
            scanOptions.setOrientationLocked(false) // 允许旋转屏幕
            // 启动扫码，使用ZXing库自带的完整界面，包含手电筒控制
            barcodeLauncher.launch(scanOptions)
        } else {
            // 请求相机权限
            requestCameraPermission()
        }
    }

    /**
     * 处理相机权限请求结果
     */
    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>, grantResults: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == REQUEST_CAMERA_PERMISSION) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                // 权限授予成功，启动相机
                startScan()
            } else {
                // 权限授予失败，显示提示并返回
                Toast.makeText(this, getString(R.string.permission_denied), Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }

    /**
     * 处理返回按钮点击事件
     */
    override fun onBackPressed() {
        // 直接返回，不做任何处理
        finish()
    }

    companion object {
        // 相机权限请求码
        private const val REQUEST_CAMERA_PERMISSION = 1
        // 传递条形码结果的键
        const val EXTRA_BARCODE = "extra_barcode"
    }
}