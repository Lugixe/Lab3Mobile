package ru.mobile.mob3lab

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val tip = intent.getSerializableExtra("selected_tip") as? Tip

        tip?.let {
            findViewById<TextView>(R.id.tvDetailTitle).text = getString(it.titleRes)
            findViewById<TextView>(R.id.tvDetailFull).text = getString(it.fullDescRes)
            findViewById<ImageView>(R.id.ivDetailImage).setImageResource(it.imageRes)
        }
    }
}