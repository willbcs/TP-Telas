package br.unisanta.apptelas

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.floatingactionbutton.FloatingActionButton

class SegundaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_segunda)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val txvnome = findViewById<TextView>(R.id.txvnome)
        val txvautor = findViewById<TextView>(R.id.txvautor)
        val txvano = findViewById<TextView>(R.id.txvano)

        txvnome.text = intent.getStringExtra("NomeLivro")
        txvautor.text = intent.getStringExtra("AutorLivro")
        txvano.text = intent.getStringExtra("AnoLivro")

        val fabVolta = findViewById<FloatingActionButton>(R.id.fab_volta)
        fabVolta.setOnClickListener{

            finish()
        }

    }
}