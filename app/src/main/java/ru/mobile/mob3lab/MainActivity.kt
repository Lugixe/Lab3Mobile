package ru.mobile.mob3lab

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val rv = findViewById<RecyclerView>(R.id.recyclerViewTips)
        val tips = DataSource.getTips()

        rv.layoutManager = LinearLayoutManager(this)
        rv.adapter = TipAdapter(tips) { tip ->
            val intent = Intent(this@MainActivity, DetailActivity::class.java).apply {
                putExtra("selected_tip", tip)
            }
            startActivity(intent)
        }
    }
}