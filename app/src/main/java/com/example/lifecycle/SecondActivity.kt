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

class SecondActivity : AppCompatActivity() {
    private var status = ""
    private val tag = "LifecycleDemo"
    private lateinit var statusTextView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {

        setContentView(R.layout.activity_second)

        statusTextView = findViewById(R.id.statusTextView)
        supportActionBar?.title = "Demonstração Ciclo de Vida"

        Log.d(tag, "📱SecondActivity: onCreate() - Segunda Activity está sendo criada")

        status = "onCreate"
        Log.d(tag, "🔄SecondActivity: Status atualizado para: $status")
        statusTextView.text = "Estado atual: $status"

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        Log.d(tag, "✅SecondActivity: onCreate() finalizado")

        val button: Button = findViewById(R.id.button)

        button.setOnClickListener {
            Log.d(tag, "Usuário clicou para voltar para MainActivity")
            val intent = Intent(this@SecondActivity, MainActivity::class.java)
            startActivity(intent)
        }
    }


    override fun onStart() {
        Log.d(tag, "🟢SecondActivity: onStart() - Segunda Activity está se tornando visível")

        status = "onStart"
        Log.d(tag, "🔄SecondActivity: Status atualizado para: $status")
        statusTextView.text = "Estado atual: $status"

        super.onStart()
    }

    override fun onResume() {
        Log.d(tag, "▶️SecondActivity: onResume() - Segunda Activity está no primeiro plano")

        status = "onResume"
        Log.d(tag, "🔄SecondActivity: Status atualizado para: $status")
        statusTextView.text = "Estado atual: $status"

        super.onResume()
    }

    override fun onPause() {
        Log.d(tag, "⏸️SecondActivity: onPause() - Activity perdeu o foco (ainda visível)")

        status = "onPause"
        Log.d(tag, "🔄SecondActivity: Status atualizado para: $status")
        statusTextView.text = "Estado atual: $status"

        super.onPause()
    }

    override fun onStop() {
        Log.d(tag, "⏹️SecondActivity: onStop() - Activity não está mais visível")

        status = "onStop"
        Log.d(tag, "🔄SecondActivity: Status atualizado para: $status")
        statusTextView.text = "Estado atual: $status"

        super.onStop()
    }

    override fun onRestart() {
        Log.d(tag, "🔄SecondActivity: onRestart() - Activity está sendo reiniciada")

        status = "onRestart"
        Log.d(tag, "🔄SecondActivity: Status atualizado para: $status")
        statusTextView.text = "Estado atual: $status"

        super.onRestart()
    }

    override fun onDestroy() {
        Log.d(tag, "💥SecondActivity: onDestroy() - Activity está sendo destruída")

        status = "onDestroy"
        Log.d(tag, "🔄SecondActivity: Status atualizado para: $status")
        statusTextView.text = "Estado atual: $status"

        super.onDestroy()
    }
}