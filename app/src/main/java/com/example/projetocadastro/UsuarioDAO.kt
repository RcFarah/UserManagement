package com.example.projetocadastro

import android.util.Log

class UsuarioDAO {

    suspend fun inserirUsuario(usuario: Usuario): String {
        try {
            val response = RetrofitClient.apiService.addUsuario(usuario)
            if (response.isSuccessful) {
                Log.d("UsuarioDAO", "Usuário inserido com sucesso: ${usuario.id}")
                return response.body()?.id ?: "erro"  // Substitua "erro" por qualquer valor padrão indicativo de falha
            } else {
                Log.e("UsuarioDAO", "Falha ao inserir usuário: ${response.code()} ${response.message()}")
                return "erro"  // Use o mesmo valor padrão aqui
            }
        } catch (e: Exception) {
            Log.e("UsuarioDAO", "Erro ao inserir usuário", e)
            return "erro"  // E aqui
        }
    }



    suspend fun buscarUsuarios(): List<Usuario>? {
        return try {
            val response = RetrofitClient.apiService.fetchUsuarios()
            if (response.isSuccessful) {
                response.body()
            } else {
                Log.e("UsuarioDAO", "Falha na API: Código ${response.code()}, Mensagem: ${response.message()}")
                null
            }
        } catch (e: Exception) {
            Log.e("UsuarioDAO", "Erro na comunicação com a API", e)
            null
        }
    }


    suspend fun atualizarUsuario(usuario: Usuario): Boolean {
        return try {
            val response = RetrofitClient.apiService.updateUsuario(usuario.id, usuario)
            if (response.isSuccessful) {
                Log.d("UsuarioDAO", "Usuário atualizado com sucesso: ${usuario.id}")
                true
            } else {
                Log.e("UsuarioDAO", "Falha ao atualizar usuário: ${response.code()} ${response.message()}")
                false
            }
        } catch (e: Exception) {
            Log.e("UsuarioDAO", "Erro ao atualizar usuário", e)
            false
        }
    }


    suspend fun deletarUsuario(id: String): Boolean {
        return try {
            val response = RetrofitClient.apiService.deleteUsuario(id)
            if (response.isSuccessful) {
                Log.d("UsuarioDAO", "Usuário deletado com sucesso: $id")
                true
            } else {
                Log.e("UsuarioDAO", "Falha ao deletar usuário: ${response.code()} ${response.message()}")
                false
            }
        } catch (e: Exception) {
            Log.e("UsuarioDAO", "Erro ao deletar usuário", e)
            false
        }
    }

    suspend fun emailExiste(email: String): Boolean {
        return try {
            val usuarios = buscarUsuarios()
            val existe = usuarios?.any { it.email.equals(email, ignoreCase = true) } ?: false
            Log.d("UsuarioDAO", "Verificando email: $email, encontrado: $existe")
            existe
        } catch (e: Exception) {
            Log.e("UsuarioDAO", "Erro ao verificar e-mail", e)
            false
        }
    }
}
