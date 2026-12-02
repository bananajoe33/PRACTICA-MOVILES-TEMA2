
package com.example.fad

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.fad.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: PeliculaAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        configurarRecyclerView()
        configurarBotonAnadir()
    }

    private fun configurarRecyclerView() {

        binding.listaPeliculas.layoutManager =
            LinearLayoutManager(this)

        adapter = PeliculaAdapter(Videoclub.peliculas) { pelicula ->

            val intent = Intent(this, DetalleActivity::class.java)
            intent.putExtra("id_pelicula", pelicula.id)
            startActivity(intent)

        }

        binding.listaPeliculas.adapter = adapter
    }

    private fun configurarBotonAnadir() {

        binding.botonAnadir.setOnClickListener {

            val intent = Intent(this, FormularioActivity::class.java)
            startActivity(intent)

        }
    }

    private fun actualizarLista() {

        adapter.notifyDataSetChanged()

        if (Videoclub.peliculas.isEmpty()) {

            binding.textoListaVacia.visibility = View.VISIBLE
            binding.listaPeliculas.visibility = View.GONE

        } else {

            binding.textoListaVacia.visibility = View.GONE
            binding.listaPeliculas.visibility = View.VISIBLE

        }
    }

    override fun onResume() {
        super.onResume()
        actualizarLista()
    }
}
