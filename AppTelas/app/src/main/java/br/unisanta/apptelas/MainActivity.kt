package br.unisanta.apptelas

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val txtnome = findViewById<EditText>(R.id.txtnome)
        val txtautor = findViewById<EditText>(R.id.txtautor)
        val txtano = findViewById<EditText>(R.id.txtano)
        val btn_cadastro = findViewById<Button>(R.id.btn_cadastro)

        var nome = ""
        var autor = ""
        var ano = ""
        btn_cadastro.setOnClickListener{
            nome = txtnome.text.toString()
            autor = txtautor.text.toString()
            ano = txtano.text.toString()
        }
        val favAvanca = findViewById<FloatingActionButton>(R.id.fab_avanca)
        favAvanca.setOnClickListener{
            val intent = Intent (this, SegundaActivity::class.java)
            intent.putExtra("NomeLivro", nome)
            intent.putExtra("AutorLivro", autor)
            intent.putExtra("AnoLivro", ano)
            startActivity(intent)

        }
    }
}