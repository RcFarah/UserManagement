package com.example.projetocadastro

import android.util.Patterns

object Utils {
    fun isEmailValid(email: String): Boolean {
        return Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

    fun isTelefoneValid(telefone: String): Boolean {
        return telefone.length >= 10 // Validação simples - ajuste conforme necessário
    }
}