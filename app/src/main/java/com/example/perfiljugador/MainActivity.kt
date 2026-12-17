package com.example.perfiljugador

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.Switch
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isInvisible
import androidx.core.view.isVisible

class MainActivity : AppCompatActivity() {
    private lateinit var etNombre: EditText
    private lateinit var cbNotificaciones: CheckBox
    private lateinit var swModoOscuro: Switch
    private lateinit var tvResultado: TextView
    private lateinit var btGuardar: Button
    private lateinit var btMostrarOcultar: Button
    private lateinit var btVerFicha: Button
    private lateinit var tvPreferencias: TextView


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Nuestro código
        initReference()
        initListener()

    }

    /**
     * Método de crear las referencias
     */
    private fun initReference() {
        etNombre = findViewById<EditText>(R.id.etNombre)
        cbNotificaciones = findViewById<CheckBox>(R.id.ckNotificaciones)
        swModoOscuro = findViewById<Switch>(R.id.swOscuro)
        tvResultado = findViewById<TextView>(R.id.tvResultado)
        btGuardar = findViewById<Button>(R.id.btGuardarPerfil)
        btMostrarOcultar = findViewById<Button>(R.id.btMostrarOcultar)
        btVerFicha = findViewById<Button>(R.id.btVerFichaCompleta)
        tvPreferencias = findViewById(R.id.tvPreferencias)
    }

    /**
     * Método de crear los listener
     */
    private fun initListener() {
        // Botones
        btGuardar.setOnClickListener {
            mostrarResumen(leerPerfil())
        }

        btMostrarOcultar.setOnClickListener {
            alternarPreferencias()
        }

        btVerFicha.setOnClickListener {
            abrirFicha(leerPerfil())
        }
    }

    /**
     * Función que lee un perfil de usuario
     */
    private fun leerPerfil(): PerfilJugador = PerfilJugador(
            nombre = etNombre.text.toString()
                .trim()
                .ifBlank { getString(R.string.jugador_desconocido) },
            notificacionesActivadas = cbNotificaciones.isChecked,
            modoOscuro = swModoOscuro.isChecked
        )

    fun abrirFicha(perfil: PerfilJugador) {
        val intent = Intent(this, FichaCompletaActivity::class.java).apply {
            putExtra(FichaCompletaActivity.EXTRA_NOMBRE, perfil.nombre)
            putExtra(
                FichaCompletaActivity.EXTRA_NOTIFICACIONES,
                perfil.notificacionesActivadas
            )
            putExtra(FichaCompletaActivity.EXTRA_MODO, perfil.modoOscuro)
        }

        startActivity(intent)
    }

    fun alternarPreferencias() {
        val hacerInvisible = cbNotificaciones.isVisible

        tvPreferencias.isInvisible = hacerInvisible
        cbNotificaciones.isInvisible = hacerInvisible
        swModoOscuro.isInvisible = hacerInvisible

        btMostrarOcultar.text = if (hacerInvisible) getString(R.string.mostrar_preferencias) else getString(
            R.string.ocultar_preferencias
        )
    }

    fun mostrarResumen(perfil: PerfilJugador) {
        val notificaciones = if (perfil.notificacionesActivadas) getString(R.string.activadas) else getString(
            R.string.desactivadas
        )
        val modo = if (perfil.modoOscuro) getString(R.string.oscuro) else getString(R.string.claro)

        tvResultado.text =
            getString(R.string.notificaciones_modo, perfil.nombre, notificaciones, modo)
    }
}