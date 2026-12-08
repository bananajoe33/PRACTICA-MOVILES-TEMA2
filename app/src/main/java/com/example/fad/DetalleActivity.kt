package com.example.fad

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.fad.databinding.ActivityDetalleBinding

class DetalleActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_ID = "id_pelicula"
    }

    private lateinit var binding: ActivityDetalleBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        binding = ActivityDetalleBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.detalleMain) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val id = intent.getIntExtra(EXTRA_ID, -1)
        val pelicula = Videoclub.buscar(id)
        if (pelicula == null) {
            finish()
            return
        }

        mostrar(pelicula)

        binding.detalleBotonVisto.setOnClickListener { marcarComoVisto(pelicula.id) }
        binding.detalleBotonBorrar.setOnClickListener { confirmarBorrado(pelicula) }
    }

    private fun mostrar(pelicula: Pelicula) {
        binding.detalleTitulo.text = pelicula.titulo
        binding.detalleDirector.text = "Director: ${pelicula.director}"
        binding.detalleGenero.text = "Género: ${pelicula.genero}"
        binding.detalleValoracion.text = "Valoración: ${pelicula.valoracion}"
        binding.detalleVisto.text = if (pelicula.visto) getString(R.string.estado_vista) else getString(R.string.estado_pendiente)

        binding.detalleBotonVisto.isEnabled = !pelicula.visto
    }

    private fun marcarComoVisto(id: Int) {
        val posicion = Videoclub.peliculas.indexOfFirst { it.id == id }
        if (posicion == -1) return

        val actualizada = Videoclub.peliculas[posicion].copy(visto = true)
        Videoclub.peliculas[posicion] = actualizada

        mostrar(actualizada)
        Toast.makeText(this, "Marcada como vista", Toast.LENGTH_SHORT).show()
    }

    private fun confirmarBorrado(pelicula: Pelicula) {
        AlertDialog.Builder(this)
            .setTitle("Borrar película")
            .setMessage("¿Seguro que quieres borrar \"${pelicula.titulo}\"?")
            .setPositiveButton("Borrar") { _, _ ->
                Videoclub.borrar(pelicula.id)
                Toast.makeText(this, "Película borrada", Toast.LENGTH_SHORT).show()
                finish()
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }
}