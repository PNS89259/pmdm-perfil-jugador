package com.example.perfiljugador

import android.os.Bundle
import android.widget.Switch
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class FichaCompletaActivity : AppCompatActivity() {

    // Mostrar datos
    private lateinit var tvNombre: TextView
    private lateinit var swNotificaciones: Switch
    private lateinit var tvModo: TextView

    companion object {
        const val EXTRA_NOMBRE = "NOMBRE"
        const val EXTRA_NOTIFICACIONES = "NOTIFICACIONES"
        const val EXTRA_MODO = "MODO"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_ficha_completa)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Nuestro código
        initReference()
        val perfil = recogerPerfil()
        mostrarPerfil(perfil)
    }

    /**
     * Método de crear las referencias
     */
    private fun initReference() {
        tvNombre = findViewById(R.id.tvNombre)
        swNotificaciones = findViewById(R.id.swNotificaciones)
        tvModo = findViewById(R.id.tvModo)
    }

    /**
     * Función que recoge el perfil de usuario que llega en el intent
     */
    private fun recogerPerfil(): PerfilJugador {
        return PerfilJugador(
            nombre = intent.getStringExtra(EXTRA_NOMBRE) ?: getString(R.string.jugador_desconocido_ficha_completa),
            notificacionesActivadas = intent.getBooleanExtra(EXTRA_NOTIFICACIONES, false),
            modoOscuro = intent.getBooleanExtra(EXTRA_MODO, false)
        )
    }

    /**
     * Método que recoge los datos del intent
     */
    private fun mostrarPerfil(perfil: PerfilJugador) {
        tvNombre.text = perfil.nombre

        swNotificaciones.isChecked = perfil.notificacionesActivadas
        val estadoNotificaciones = if (perfil.notificacionesActivadas) getString(R.string.activadas_ficha_completa) else getString(
            R.string.desactivadas_ficha_completa
        )
        swNotificaciones.text =
            getString(R.string.notificaciones_ficha_completa, estadoNotificaciones)

        // Traducimos el booleano de modo oscuro a texto legible para el usuario
        val textoModo = if (perfil.modoOscuro) getString(R.string.modo_oscuro) else getString(R.string.modo_claro)
        tvModo.text = textoModo
    }
}