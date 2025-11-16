package com.example.meudecimosegundoapp

import com.example.meudecimosegundoapp.R
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.AdapterView.OnItemClickListener
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private var listView: ListView? = null
    private var destinos: ArrayList<Destino>? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        listView = findViewById<ListView?>(R.id.listaDestinos)
        destinos = ArrayList<Destino>()

        destinos!!.add(
            Destino(
                "Paris",
                "Cidade luz e um dos destinos mais românticos do mundo.",
                R.drawable.paris
            )
        )
        destinos!!.add(
            Destino(
                "Tóquio",
                "Tecnologia, cultura pop e tradição japonesa.",
                R.drawable.tokyo
            )
        )
        destinos!!.add(
            Destino(
                "Rio de Janeiro",
                "Praias, paisagens e o Cristo Redentor.",
                R.drawable.rio_de_janeiro
            )
        )
        destinos!!.add(
            Destino(
                "Londres",
                "Museus, cultura e arquitetura histórica.",
                R.drawable.londres
            )
        )
        destinos!!.add(
            Destino(
                "Roma",
                "Berço do Império Romano e da cultura europeia.",
                R.drawable.roma
            )
        )
        destinos!!.add(
            Destino(
                "Cairo",
                "As incríveis pirâmides e história milenar do Egito.",
                R.drawable.cairo
            )
        )

        // nome CORRETO do adapter
        val adapter = DestinosAdapter(this, destinos)
        listView!!.setAdapter(adapter)

        listView!!.setOnItemClickListener(OnItemClickListener { adapterView: AdapterView<*>?, view: View?, position: Int, id: Long ->
            val d = destinos!!.get(position)
            val intent = Intent(this@MainActivity, DetalheActivity::class.java)

            intent.putExtra("nome", d.getNome())
            intent.putExtra("descricao", d.getDescricao())
            intent.putExtra("imagem", d.getImagem())
            startActivity(intent)
        })
    }
}