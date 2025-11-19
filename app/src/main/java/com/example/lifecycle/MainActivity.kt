package com.example.lifecycle

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private var status = ""
    private val tag = "LifecycleDemo"
    private lateinit var statusTextView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {

        setContentView(R.layout.activity_main)

        statusTextView = findViewById(R.id.statusTextView)
        supportActionBar?.title = "Demonstração Ciclo de Vida"

        Log.d(tag, "📱MainActivity: onCreate() - Activity está sendo criada")

        status = "onCreate"
        Log.d(tag, "🔄Status atualizado para: $status")
        statusTextView.text = "Estado atual: $status"

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        Log.d(tag, "✅MainActivity: onCreate() finalizado - Views inicializadas")

        val button: Button = findViewById(R.id.button)

        button.setOnClickListener {
            Log.d(tag, "🔄Usuário clicou para abrir Segunda Activity")
            val intent = Intent(this@MainActivity, SecondActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onStart() {
        Log.d(tag, "🟢MainActivity: onStart() - Activity está se tornando visível")

        status = "onStart"
        Log.d(tag, "🔄Status atualizado para: $status")
        statusTextView.text = "Estado atual: $status"

        super.onStart()
    }

    override fun onResume() {
        Log.d(tag, "▶️MainActivity: onResume() - Activity está no primeiro plano e pronta para interação")

        status = "onResume"
        Log.d(tag, "🔄Status atualizado para: $status")
        statusTextView.text = "Estado atual: $status"

        super.onResume()
    }

    override fun onPause() {
        Log.d(tag, "⏸️MainActivity: onPause() - Activity perdeu o foco (ainda visível)")

        status = "onPause"
        Log.d(tag, "🔄Status atualizado para: $status")
        statusTextView.text = "Estado atual: $status"

        super.onPause()
    }

    override fun onStop() {
        Log.d(tag, "⏹️MainActivity: onStop() - Activity não está mais visível")

        status = "onStop"
        Log.d(tag, "🔄Status atualizado para: $status")
        statusTextView.text = "Estado atual: $status"

        super.onStop()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        Log.d(tag, "💾MainActivity: onSaveInstanceState() - Salvando estado da Activity")
        super.onSaveInstanceState(outState)
    }

    override fun onRestoreInstanceState(savedInstanceState: Bundle) {
        Log.d(tag, "📂MainActivity: onRestoreInstanceState() - Restaurando estado da Activity")
        super.onRestoreInstanceState(savedInstanceState)
        Log.d(tag, "✅Estado restaurado: Estado atual: $status")
    }

    override fun onRestart() {
        Log.d(tag, "🔄MainActivity: onRestart() - Activity está sendo reiniciada")

        status = "onRestart"
        Log.d(tag, "🔄Status atualizado para: $status")
        statusTextView.text = "Estado atual: $status"

        super.onRestart()
    }

    override fun onDestroy() {
        Log.d(tag, "💥MainActivity: onDestroy() - Activity está sendo destruída")

        status = "onDestroy"
        Log.d(tag, "🔄Status atualizado para: $status")
        statusTextView.text = "Estado atual: $status"

        super.onDestroy()
    }
}

// todo:
// acertar as strings da segunda activity
