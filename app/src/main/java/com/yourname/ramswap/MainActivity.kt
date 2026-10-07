package com.yourname.ramswap

import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import rikka.shizuku.Shizuku

class MainActivity : AppCompatActivity() {

    private lateinit var statusText: TextView
    private val SHIZUKU_CODE = 100

    private val permissionListener =
        Shizuku.OnRequestPermissionResultListener { requestCode, grantResult ->
            if (requestCode == SHIZUKU_CODE) {
                if (grantResult == PackageManager.PERMISSION_GRANTED) {
                    toast("Shizuku permission granted")
                } else {
                    toast("Shizuku permission denied")
                }
                updateStatus()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        statusText = findViewById(R.id.statusText)
        val btnRequest = findViewById<Button>(R.id.btnRequest)
        val btnCreate = findViewById<Button>(R.id.btnCreate)
        val btnRemove = findViewById<Button>(R.id.btnRemove)

        Shizuku.addRequestPermissionResultListener(permissionListener)

        btnRequest.setOnClickListener { requestShizuku() }
        btnCreate.setOnClickListener { createSwap() }
        btnRemove.setOnClickListener { removeSwap() }

        updateStatus()
    }

    override fun onResume() {
        super.onResume()
        updateStatus()
    }

    override fun onDestroy() {
        super.onDestroy()
        Shizuku.removeRequestPermissionResultListener(permissionListener)
    }

    private fun updateStatus() {
        val text = when {
            !Shizuku.pingBinder() -> "Shizuku: not running"
            Shizuku.isPreV11() -> "Shizuku: too old"
            Shizuku.checkSelfPermission() == PackageManager.PERMISSION_GRANTED ->
                "Shizuku: granted ✓"
            else -> "Shizuku: not granted"
        }
        statusText.text = text
    }

    private fun requestShizuku() {
        if (!Shizuku.pingBinder()) {
            toast("Start Shizuku first")
            return
        }
        if (Shizuku.checkSelfPermission() == PackageManager.PERMISSION_GRANTED) {
            toast("Already granted")
            return
        }
        Shizuku.requestPermission(SHIZUKU_CODE)
    }

    private fun createSwap() {
        if (Shizuku.checkSelfPermission() != PackageManager.PERMISSION_GRANTED) {
            toast("Grant Shizuku first")
            return
        }
        toast("Swap creation not wired yet")
    }

    private fun removeSwap() {
        if (Shizuku.checkSelfPermission() != PackageManager.PERMISSION_GRANTED) {
            toast("Grant Shizuku first")
            return
        }
        toast("Swap removal not wired yet")
    }

    private fun toast(msg: String) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
    }
}
