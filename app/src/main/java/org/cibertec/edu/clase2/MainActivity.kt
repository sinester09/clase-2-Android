package org.cibertec.edu.clase2

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.text.isDigitsOnly
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() { // Cambiado a AppCompatActivity

    // Declarar las variables para los componentes
    private lateinit var editTextInput: EditText
    private lateinit var textViewDisplay: TextView
    private lateinit var buttonShow: Button
    private lateinit var buttonClear: Button
    private lateinit var buttonClearHistory: Button
    private lateinit var recyclerViewHistorial: RecyclerView
    private lateinit var historialAdapter: HistorialAdapter
    private val historialList = mutableListOf<HistorialItem>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // enableEdgeToEdge() // Esto es más para Compose con Material 3, si lo mantienes, asegúrate de entender sus implicaciones.

        // Si estás usando Vistas XML, asegúrate de que R.layout.activity_main existe
        // y tiene los IDs correctos (editTextInput, textViewDisplay, buttonShow, buttonClear)
        setContentView(R.layout.activity_main)

        // Inicializar los componentes
        initComponents()

        // Configurar RecyclerView
        setupRecyclerView()

        // Configurar los listeners de los botones
        setupListeners()
    }

    private fun initComponents() {
        editTextInput = findViewById(R.id.editTextInput)
        textViewDisplay = findViewById(R.id.textViewDisplay)
        buttonShow = findViewById(R.id.buttonShow)
        buttonClear = findViewById(R.id.buttonClear)
        buttonClearHistory = findViewById(R.id.buttonClearHistory)
        recyclerViewHistorial = findViewById(R.id.recyclerViewHistorial)
    }

    private fun setupRecyclerView() {
        historialAdapter = HistorialAdapter(historialList)
        recyclerViewHistorial.layoutManager = LinearLayoutManager(this)
        recyclerViewHistorial.adapter = historialAdapter
    }

    private fun setupListeners() {
        buttonShow.setOnClickListener {
            val inputText = editTextInput.text.toString().trim()

            if (inputText.isNotEmpty()) {
                if (inputText.isDigitsOnly()) {
                    try {
                        val numero = inputText.toInt()
                        // Verifica si el número es demasiado grande o negativo antes de calcular
                        if (numero < 0) {
                            textViewDisplay.text = "Error: Factorial no definido para números negativos."
                            Toast.makeText(this, "Factorial no definido para números negativos.", Toast.LENGTH_SHORT).show()
                        } else if (numero > 20) { // Factorial de números mayores a 20 desborda Long
                            textViewDisplay.text = "Error: Número demasiado grande para calcular factorial (máx 20)."
                            Toast.makeText(this, "Número demasiado grande para factorial.", Toast.LENGTH_SHORT).show()
                        } else {
                            val resultadoFactorial = factorial(numero)
                            val textoResultado = "Factorial: $resultadoFactorial"
                            textViewDisplay.text = textoResultado

                            // Agregar al historial
                            val historialItem = HistorialItem(
                                textoIngresado = inputText,
                                tipoOperacion = TipoOperacion.FACTORIAL,
                                resultado = textoResultado
                            )
                            historialAdapter.agregarItem(historialItem)
                        }
                    } catch (e: NumberFormatException) {
                        // Aunque isDigitsOnly ayuda, un número muy largo podría no caber en Int
                        textViewDisplay.text = "Error: El número ingresado no es válido."
                        Toast.makeText(this, "El número ingresado no es válido.", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    // Si no es solo dígitos, verificamos si es palíndromo
                    val esPalindromo = palindromo(inputText)
                    val textoResultado = "Palíndromo: $esPalindromo"
                    textViewDisplay.text = textoResultado

                    // Agregar al historial
                    val historialItem = HistorialItem(
                        textoIngresado = inputText,
                        tipoOperacion = TipoOperacion.PALINDROMO,
                        resultado = textoResultado
                    )
                    historialAdapter.agregarItem(historialItem)
                }
            } else {
                textViewDisplay.text = "Error, Ingresar un valor"
                Toast.makeText(this, "Por favor, Ingresar un valor", Toast.LENGTH_SHORT).show()
            }
        }

        buttonClear.setOnClickListener {
            editTextInput.text.clear()
            textViewDisplay.text = "" // Limpiar también el display
            Toast.makeText(this, "Campos limpiados", Toast.LENGTH_LONG).show()
            editTextInput.requestFocus() // Devolver el foco al EditText
        }

        buttonClearHistory.setOnClickListener {
            historialAdapter.limpiarHistorial()
            Toast.makeText(this, "Historial limpiado", Toast.LENGTH_SHORT).show()
        }
    }

    /**
     * Verifica si un texto es palíndromo.
     * Ignora mayúsculas/minúsculas y caracteres no alfanuméricos.
     */
    private fun palindromo(texto: String): Boolean {
        val textoLimpio = texto.lowercase().replace(Regex("[^a-z0-9]"), "")
        if (textoLimpio.isEmpty() && texto.isNotEmpty()) { // Si el texto original no estaba vacío pero después de limpiar sí
            Toast.makeText(this, "El texto no contiene caracteres alfanuméricos para verificar.", Toast.LENGTH_SHORT).show()
            return false
        }
        return textoLimpio.isNotEmpty() && textoLimpio == textoLimpio.reversed()
    }

    /**
     * Calcula el factorial de un número n.
     * Retorna -1 si n es negativo o si el resultado desbordaría un Long (aproximadamente n > 20).
     */
    private fun factorial(n: Int): Long {
        if (n < 0) return -1 // Manejo de error para negativos
        if (n == 0 || n == 1) return 1L
        if (n > 20) return -1 // Prevenir desbordamiento de Long
        return n * factorial(n - 1)
    }
}
