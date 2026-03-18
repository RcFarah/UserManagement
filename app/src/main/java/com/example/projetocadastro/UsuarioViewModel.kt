package com.example.projetocadastro

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class UsuarioViewModel(application: Application) : AndroidViewModel(application) {
    private val usuarioDAO = UsuarioDAO()
    private val _usuarios = MutableLiveData<List<Usuario>?>()
    val usuarios: LiveData<List<Usuario>?> = _usuarios

    private val _usuariosFiltrados = MutableLiveData<List<Usuario>?>()
    val usuariosFiltrados: LiveData<List<Usuario>?> = _usuariosFiltrados

    init {
        carregarUsuarios()
    }

    fun inserirUsuario(usuario: Usuario) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val resultado = usuarioDAO.inserirUsuario(usuario)
                if (resultado != "erro") {
                    Log.d("UsuarioViewModel", "Usuário inserido com sucesso: $resultado")
                    carregarUsuarios()
                } else {
                    Log.e("UsuarioViewModel", "Falha ao inserir usuário. Resultado: $resultado")
                }
            } catch (e: Exception) {
                Log.e("UsuarioViewModel", "Erro ao inserir usuário", e)
            }
        }
    }

    fun atualizarUsuario(usuario: Usuario) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                if (usuarioDAO.atualizarUsuario(usuario)) {
                    Log.d("UsuarioViewModel", "Usuário atualizado com sucesso.")
                    carregarUsuarios()
                } else {
                    Log.e("UsuarioViewModel", "Falha ao atualizar usuário.")
                }
            } catch (e: Exception) {
                Log.e("UsuarioViewModel", "Erro ao atualizar usuário", e)
            }
        }
    }

    // Define LiveData para status da operação
    val operacaoStatus = MutableLiveData<String>()

    // Exemplo de uso na função deletarUsuario
    fun deletarUsuario(id: String) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                if (usuarioDAO.deletarUsuario(id)) {
                    Log.d("UsuarioViewModel", "Usuário deletado com sucesso.")
                    carregarUsuarios()
                } else {
                    Log.e("UsuarioViewModel", "Falha ao deletar usuário.")
                }
            } catch (e: Exception) {
                Log.e("UsuarioViewModel", "Erro ao deletar usuário", e)
            }
        }
    }


    fun carregarUsuarios() {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val usuarios = usuarioDAO.buscarUsuarios()
                if (usuarios != null) {
                    _usuarios.postValue(usuarios)
                    _usuariosFiltrados.postValue(usuarios)
                    Log.d("UsuarioViewModel", "Usuários carregados com sucesso.")
                } else {
                    Log.e("UsuarioViewModel", "Falha ao carregar usuários.")
                    _usuarios.postValue(null)
                    _usuariosFiltrados.postValue(null)
                }
            } catch (e: Exception) {
                Log.e("UsuarioViewModel", "Erro ao carregar usuários", e)
                _usuarios.postValue(null)
                _usuariosFiltrados.postValue(null)
            }
        }
    }

    suspend fun buscarUsuarioPorId(id: String): Usuario? {
        return try {
            usuarioDAO.buscarUsuarios()?.find { it.id == id }
        } catch (e: Exception) {
            Log.e("UsuarioViewModel", "Erro ao buscar usuário por ID", e)
            null
        }
    }

    fun filtrarUsuarios(query: String) {
        val usuariosAtuais = _usuarios.value ?: return
        _usuariosFiltrados.value = if (query.isBlank()) {
            usuariosAtuais
        } else {
            usuariosAtuais.filter {
                it.nome.contains(query, ignoreCase = true) ||
                        it.email.contains(query, ignoreCase = true)
            }
        }
    }
}
