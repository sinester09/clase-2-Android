package org.cibertec.edu.clase2

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import java.util.regex.Pattern

class LoginActivity : AppCompatActivity() {

    private lateinit var imageViewLogo: ImageView
    private lateinit var editTextEmail: EditText
    private lateinit var editTextPassword: EditText
    private lateinit var buttonLogin: Button
    private lateinit var buttonRegister: Button
    private lateinit var buttonForgotPassword: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        initComponents()
        setupListeners()
    }

    private fun initComponents() {
        imageViewLogo = findViewById(R.id.imageViewLogo)
        editTextEmail = findViewById(R.id.editTextEmail)
        editTextPassword = findViewById(R.id.editTextPassword)
        buttonLogin = findViewById(R.id.buttonLogin)
        buttonRegister = findViewById(R.id.buttonRegister)
        buttonForgotPassword = findViewById(R.id.buttonForgotPassword)
    }

    private fun setupListeners() {
        buttonLogin.setOnClickListener {
            validateAndLogin()
        }

        buttonRegister.setOnClickListener {
            showMessage("Funcionalidad de registro", "Esta funcionalidad se implementará próximamente")
        }

        buttonForgotPassword.setOnClickListener {
            showMessage("Recuperar contraseña", "Esta funcionalidad se implementará próximamente")
        }
    }

    private fun validateAndLogin() {
        val email = editTextEmail.text.toString().trim()
        val password = editTextPassword.text.toString()

        // Validar campos vacíos
        if (email.isEmpty()) {
            showError("El campo de correo electrónico no puede estar vacío")
            editTextEmail.requestFocus()
            return
        }

        if (password.isEmpty()) {
            showError("El campo de contraseña no puede estar vacío")
            editTextPassword.requestFocus()
            return
        }

        // Validar formato de correo
        if (!isValidEmail(email)) {
            showError("El correo electrónico debe tener un formato válido (ejemplo: usuario@dominio.com)")
            editTextEmail.requestFocus()
            return
        }

        // Validar contraseña
        val passwordValidation = validatePassword(password)
        if (!passwordValidation.isValid) {
            showError("Error en contraseña: ${passwordValidation.message}")
            editTextPassword.requestFocus()
            return
        }

        // Si todas las validaciones pasan, proceder al login
        performLogin(email, password)
    }

    private fun isValidEmail(email: String): Boolean {
        return Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

    private fun validatePassword(password: String): PasswordValidationResult {
        if (password.length <= 6) {
            return PasswordValidationResult(false, "La contraseña debe tener más de 6 caracteres")
        }

        if (!password.any { it.isUpperCase() }) {
            return PasswordValidationResult(false, "La contraseña debe contener al menos una letra mayúscula")
        }

        if (!password.any { it.isDigit() }) {
            return PasswordValidationResult(false, "La contraseña debe contener al menos un número")
        }

        val specialCharacters = Pattern.compile("[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>\\/?]")
        if (!specialCharacters.matcher(password).find()) {
            return PasswordValidationResult(false, "La contraseña debe contener al menos un carácter especial (!@#$%)")
        }

        return PasswordValidationResult(true, "Contraseña válida")
    }

    private fun performLogin(email: String, password: String) {
        // Por ahora, cualquier combinación válida permite el acceso
        // Aquí podrías implementar la lógica real de autenticación

        Toast.makeText(this, "Inicio de sesión exitoso", Toast.LENGTH_SHORT).show()

        // Navegar a MainActivity
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
        finish() // Cerrar LoginActivity para que no se pueda volver con el botón atrás
    }

    private fun showError(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show()
    }

    private fun showMessage(title: String, message: String) {
        AlertDialog.Builder(this)
            .setTitle(title)
            .setMessage(message)
            .setPositiveButton("Entendido") { dialog, _ ->
                dialog.dismiss()
            }
            .show()
    }

    data class PasswordValidationResult(
        val isValid: Boolean,
        val message: String
    )
}