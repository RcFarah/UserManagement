package com.example.projetocadastro

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.projetocadastro.databinding.UsuarioItemBinding

class UsuarioAdapter(
    private var usuarios: List<Usuario>,
    private val onEditClick: (Usuario) -> Unit,
    private val onDeleteClick: (String) -> Unit  // Agora a função aceita String, compatível com o tipo de ID.
) : RecyclerView.Adapter<UsuarioAdapter.UsuarioViewHolder>() {

    private var usuarioSelecionado: Usuario? = null

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UsuarioViewHolder {
        val binding = UsuarioItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return UsuarioViewHolder(binding)
    }

    override fun onBindViewHolder(holder: UsuarioViewHolder, position: Int) {
        val usuario = usuarios[position]
        holder.bind(usuario)

        if (usuario == usuarioSelecionado) {
            holder.itemView.setBackgroundColor(Color.parseColor("#E3F2FD"))
        } else {
            holder.itemView.setBackgroundColor(Color.TRANSPARENT)
        }

        holder.binding.btnEditar.setOnClickListener {
            usuarioSelecionado = usuario
            onEditClick(usuario)
            notifyDataSetChanged()
        }

        holder.binding.btnExcluir.setOnClickListener {
            onDeleteClick(usuario.id)  // Não há necessidade de conversão, o ID já é uma String.
        }
    }

    override fun getItemCount(): Int = usuarios.size

    fun updateData(newUsuarios: List<Usuario>) {
        usuarios = newUsuarios
        usuarioSelecionado = null
        notifyDataSetChanged()
    }

    fun getSelectedItem(): Usuario? {
        return usuarioSelecionado
    }

    inner class UsuarioViewHolder(val binding: UsuarioItemBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(usuario: Usuario) {
            binding.nomeTextView.text = usuario.nome
            binding.emailTextView.text = usuario.email
            binding.telefoneTextView.text = usuario.telefone
            binding.enderecoTextView.text = usuario.endereco
        }
    }
}
