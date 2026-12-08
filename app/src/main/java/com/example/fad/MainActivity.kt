
package com.example.fad

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.Toast
import androidx.core.view.ViewCompat
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.core.view.WindowInsetsCompat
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

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        configurarRecyclerView()
        configurarBotonAnadir()
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_principal, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {

            R.id.accion_borrar_todos -> {
                confirmarBorrarTodos()
                true
            }

            R.id.accion_acerca_de -> {
                mostrarAcercaDe()
                true
            }

            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun configurarRecyclerView() {

        binding.listaPeliculas.layoutManager =
            LinearLayoutManager(this)

        adapter = PeliculaAdapter(Videoclub.peliculas) { pelicula ->

            val intent = Intent(this, DetalleActivity::class.java)
            intent.putExtra(DetalleActivity.EXTRA_ID, pelicula.id)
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

    private fun confirmarBorrarTodos() {

        if (Videoclub.peliculas.isEmpty()) {
            Toast.makeText(
                this,
                getString(R.string.lista_vacia),
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        AlertDialog.Builder(this)
            .setTitle(R.string.borrar_todos)
            .setMessage(R.string.confirmar_borrar_todos)
            .setPositiveButton(R.string.aceptar) { _, _ ->

                Videoclub.borrarTodos()
                actualizarLista()

                Toast.makeText(
                    this,
                    getString(R.string.peliculas_eliminadas),
                    Toast.LENGTH_SHORT
                ).show()
            }
            .setNegativeButton(R.string.cancelar, null)
            .show()
    }

    private fun mostrarAcercaDe() {

        AlertDialog.Builder(this)
            .setTitle(R.string.acerca_de)
            .setMessage(R.string.informacion_app)
            .setPositiveButton(R.string.aceptar, null)
            .show()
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
