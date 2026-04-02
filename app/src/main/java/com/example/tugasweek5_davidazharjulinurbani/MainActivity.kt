package com.example.registrasiapp

import android.os.Bundle
import android.util.Patterns
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.tugasweek5_davidazharjulinurbani.R
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

class MainActivity : AppCompatActivity() {

    // 1. Deklarasi Variabel (Menghilangkan error Unresolved Reference)
    private lateinit var tilNama: TextInputLayout
    private lateinit var tilEmail: TextInputLayout
    private lateinit var tilPassword: TextInputLayout
    private lateinit var tilConfirmPassword: TextInputLayout
    private lateinit var etNama: TextInputEditText
    private lateinit var etEmail: TextInputEditText
    private lateinit var etPassword: TextInputEditText
    private lateinit var etConfirmPassword: TextInputEditText
    private lateinit var rgJenisKelamin: RadioGroup
    private lateinit var spinnerKota: Spinner
    private lateinit var btnSubmit: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main) // INI HARUS ADA

        // Inisialisasi Spinner agar tidak kosong/crash
        val spinner: Spinner = findViewById(R.id.spinnerKota)
        val adapter = ArrayAdapter.createFromResource(
            this, R.array.kota_asal, android.R.layout.simple_spinner_item
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter
    }

    private fun initViews() {
        tilNama = findViewById(R.id.tilNama)
        tilEmail = findViewById(R.id.tilEmail)
        tilPassword = findViewById(R.id.tilPassword)
        tilConfirmPassword = findViewById(R.id.tilConfirmPassword)
        etNama = findViewById(R.id.etNama)
        etEmail = findViewById(R.id.etEmail)
        etPassword = findViewById(R.id.etPassword)
        etConfirmPassword = findViewById(R.id.etConfirmPassword)
        rgJenisKelamin = findViewById(R.id.rgJenisKelamin)
        spinnerKota = findViewById(R.id.spinnerKota)
        btnSubmit = findViewById(R.id.btnSubmit)
    }

    // 4. Advanced Validation
    private fun validateForm(): Boolean {
        var isValid = true

        if (etNama.text.isNullOrEmpty()) {
            tilNama.error = "Nama tidak boleh kosong"
            isValid = false
        } else tilNama.error = null

        if (!Patterns.EMAIL_ADDRESS.matcher(etEmail.text.toString()).matches()) {
            tilEmail.error = "Format email salah"
            isValid = false
        } else tilEmail.error = null

        if (etPassword.text.toString().length < 6) {
            tilPassword.error = "Password minimal 6 karakter"
            isValid = false
        } else tilPassword.error = null

        if (etConfirmPassword.text.toString() != etPassword.text.toString()) {
            tilConfirmPassword.error = "Password tidak cocok"
            isValid = false
        } else tilConfirmPassword.error = null

        return isValid
    }

    private fun showSuccessDialog() {
        AlertDialog.Builder(this)
            .setTitle("Berhasil")
            .setMessage("Data registrasi berhasil disimpan!")
            .setPositiveButton("OK") { dialog, _ -> dialog.dismiss() }
            .show()
    }

    private fun resetForm() {
        etNama.text = null
        etEmail.text = null
        etPassword.text = null
        etConfirmPassword.text = null
        rgJenisKelamin.clearCheck()
    }
}