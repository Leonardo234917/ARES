package com.ares.assistant

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.graphics.Color
import android.view.Gravity
import androidx.activity.ComponentActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat

class MainActivity : ComponentActivity() {
    private lateinit var status: TextView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.rgb(8, 10, 22)
        window.navigationBarColor = Color.rgb(8, 10, 22)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 40, 28, 40)
            setBackgroundColor(Color.rgb(8, 10, 22))
        }
        val title = TextView(this).apply {
            text = "A R E S"
            textSize = 34f
            setTextColor(Color.rgb(125, 190, 255))
            gravity = Gravity.CENTER
        }
        val subtitle = TextView(this).apply {
            text = "ASISTENTE PERSONAL"
            textSize = 12f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }
        status = TextView(this).apply {
            text = "Micrófono apagado"
            textSize = 16f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(0, 36, 0, 28)
        }
        val start = Button(this).apply {
            text = "ACTIVAR ARES"
            setOnClickListener { requestAndStart() }
        }
        val stop = Button(this).apply {
            text = "DETENER ESCUCHA"
            setOnClickListener {
                stopService(Intent(this@MainActivity, WakeWordService::class.java))
                status.text = "Micrófono apagado"
            }
        }
        val note = TextView(this).apply {
            text = "Di ‘Ares’ para probar la activación. Esta demo usa reconocimiento de voz de Android y respuestas de prueba; todavía no está conectada a un modelo de IA en Internet."
            textSize = 13f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
            setPadding(8, 32, 8, 0)
        }
        root.addView(title); root.addView(subtitle); root.addView(status)
        root.addView(start); root.addView(stop); root.addView(note)
        setContentView(root)
    }

    private fun requestAndStart() {
        val permissions = mutableListOf(Manifest.permission.RECORD_AUDIO)
        if (Build.VERSION.SDK_INT >= 33) permissions.add(Manifest.permission.POST_NOTIFICATIONS)
        val missing = permissions.filter { ContextCompat.checkSelfPermission(this, it) != PackageManager.PERMISSION_GRANTED }
        if (missing.isNotEmpty()) {
            ActivityCompat.requestPermissions(this, missing.toTypedArray(), 41)
        } else startWakeService()
    }

    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>, grantResults: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == 41 && grantResults.isNotEmpty() && grantResults.all { it == PackageManager.PERMISSION_GRANTED }) startWakeService()
        else status.text = "Permiso de micrófono necesario"
    }

    private fun startWakeService() {
        val intent = Intent(this, WakeWordService::class.java)
        ContextCompat.startForegroundService(this, intent)
        status.text = "Escuchando la palabra ‘Ares’"
    }
}
