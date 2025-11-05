package com.example.recyclerview

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class MinhaClasseRecyclerAdapter(val arrayItens: ArrayList<Pessoa>):
    RecyclerView.Adapter<MinhaClasseRecyclerAdapter.MyViewHolder>() {

    class MyViewHolder(itemView: View) :RecyclerView.ViewHolder(itemView) {
        // conectar no xml do item da lista
        val nome: TextView = itemView.findViewById(R.id.nome)
        val cargo: TextView = itemView.findViewById(R.id.cargo)
        val imagem: ImageView = itemView.findViewById(R.id.imageView)
    }

    override fun onCreateViewHolder(parent: ViewGroup,viewType: Int): MyViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_layout, parent, false)
        return MyViewHolder(view)
    }

    override fun onBindViewHolder(holder: MyViewHolder,position: Int) {
        val pessoa = arrayItens[position]
        holder.nome.text = pessoa.nome
        holder.cargo.text = pessoa.cargo
        holder.imagem.setImageResource(pessoa.imagem)
    }

    override fun getItemCount(): Int {
        return arrayItens.size
    }
}