package com.example.recyclerview

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {


    private lateinit var recyclerView_ : RecyclerView
    private var arrayItens = ArrayList<Pessoa>()

    private lateinit var meuRecyclerAdapter: MinhaClasseRecyclerAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView_ = findViewById(R.id.recyclerView)

        popularArrayList();

        configurarAdapter();
    }

    private fun configurarAdapter() {
        meuRecyclerAdapter = MinhaClasseRecyclerAdapter(arrayItens)

        val layoutManager_ : RecyclerView.LayoutManager =
            LinearLayoutManager(
                this,
                LinearLayoutManager.VERTICAL,
                false
            )

        recyclerView_.setLayoutManager(layoutManager_)

        recyclerView_.setAdapter(meuRecyclerAdapter)
    }

    private fun popularArrayList() {
        arrayItens.add(Pessoa("joao", "presidente", R.drawable.aiphoto))
        arrayItens.add(Pessoa("joao2", "presidente2", R.drawable.aiphoto))
        arrayItens.add(Pessoa("joao3", "presidente3", R.drawable.aiphoto))
        arrayItens.add(Pessoa("joao4", "presidente4", R.drawable.aiphoto))
        arrayItens.add(Pessoa("joao5", "presidente5", R.drawable.aiphoto))
        arrayItens.add(Pessoa("joao6", "presidente6", R.drawable.aiphoto))
    }
}