package com.example.bubalcheappf

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.bubalcheappf.adapter.ItemAdapter
import com.example.bubalcheappf.model.Item
import com.example.bubalcheappf.ui.Cart
import com.example.bubalcheappf.ui.Detail

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: ItemAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val lista = listOf(
            Item("Elefante fresa", "Info interesante"),
            Item("Perro raro", "Otra info")
        )

        adapter = ItemAdapter(lista) {
            val intent = Intent(this, Detail::class.java)
            intent.putExtra("title", it.title)
            startActivity(intent)
        }

        recyclerView.adapter = adapter

        findViewById<Button>(R.id.btnCart).setOnClickListener {
            startActivity(Intent(this, Cart::class.java))
        }
    }
}