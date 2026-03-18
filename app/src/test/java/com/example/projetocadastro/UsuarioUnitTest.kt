package com.example.projetocadastro

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class UsuarioUnitTest {

    @Test
    fun emailValido_retornaTrue() {
        assertTrue(Utils.isEmailValid("teste@email.com"))
    }

    @Test
    fun emailInvalido_retornaFalse() {
        assertFalse(Utils.isEmailValid("teste.email.com"))
    }

    @Test
    fun telefoneValido_retornaTrue() {
        assertTrue(Utils.isTelefoneValid("12345678901")) // Número com 11 dígitos
    }

    @Test
    fun telefoneInvalido_retornaFalse() {
        assertFalse(Utils.isTelefoneValid("123456789"))  // Número com 9 dígitos
    }
}