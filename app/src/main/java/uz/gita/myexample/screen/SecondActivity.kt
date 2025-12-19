package uz.gita.myexample.screen

import android.os.Bundle
import android.view.LayoutInflater
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.appbar.MaterialToolbar
import uz.gita.myexample.R

class SecondActivity : AppCompatActivity() {

    private lateinit var toolbar: MaterialToolbar
    private lateinit var container: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        // Views
        toolbar = findViewById(R.id.toolbar)
        container = findViewById(R.id.container) // ✅ to‘g‘ri id

        // Toolbar back button
        toolbar.setNavigationOnClickListener { finish() }

        // Intent orqali kelgan ma’lumotlarni olish
        val title = intent.getStringExtra("item_title") ?: "No title"
        val desc = intent.getStringExtra("item_desc") ?: "No description"
        val price = intent.getStringExtra("item_price") ?: "Price not available"

        // Inflate item_description.xml va containerga qo‘yish
        val view = LayoutInflater.from(this).inflate(R.layout.item_description, container, false)

        val tvTitle = view.findViewById<TextView>(R.id.tvTitle)
        val tvDescription = view.findViewById<TextView>(R.id.tvDescription)
        val tvPrice = view.findViewById<TextView>(R.id.tvPrice)

        tvTitle.text = title
        tvDescription.text = desc
        tvPrice.text = price

        container.addView(view)

        // Toolbar title
        toolbar.title = title
    }
}
