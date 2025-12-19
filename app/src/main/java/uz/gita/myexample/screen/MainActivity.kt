package uz.gita.myexample.screen

import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.addTextChangedListener
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton
import com.google.android.material.floatingactionbutton.FloatingActionButton
import uz.gita.myexample.R
import uz.gita.myexample.data.ItemData
import uz.gita.myexample.presentation.adapter.MainAdapter
import uz.gita.myexample.presentation.mvp.MainContract
import uz.gita.myexample.presentation.mvp.MainPresenter

class MainActivity : AppCompatActivity(), MainContract.View {

    private lateinit var presenter: MainContract.Presenter
    private lateinit var rv: RecyclerView
    private val adapter: MainAdapter by lazy { MainAdapter() }
    private lateinit var btnAdd: FloatingActionButton
    private lateinit var btnClear: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // WindowInsets padding
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        rv = findViewById(R.id.recycler_view)
        btnAdd = findViewById(R.id.btn_float)
        btnClear = findViewById(R.id.btn_clear)


        rv.layoutManager = LinearLayoutManager(this)
        rv.adapter = adapter
        presenter = MainPresenter(this)

        adapter.setOnClickListener { item ->
            presenter.onItemClicked(item)
        }

        adapter.setOnMenuClick { item, view ->
            val popup = android.widget.PopupMenu(this, view) // view = btn_menu
            popup.menuInflater.inflate(R.menu.menu, popup.menu)
            popup.setOnMenuItemClickListener { menuItem ->
                when(menuItem.itemId){
                    R.id.action_delete -> presenter.onDeleteItem(item)
                    R.id.action_update -> presenter.onUpdateItem(item)
                }
                true
            }
            popup.show()
        }

        btnAdd.setOnClickListener {
            presenter.onAddClicked()
        }

        btnClear.setOnClickListener {
            presenter.onClearClicked()
        }
    }

    override fun showData(list: List<ItemData>) {
        adapter.submitList(list.toList())
    }

    override fun showPopupMenu(item: ItemData) {
        val popup = android.widget.PopupMenu(this, findViewById(R.id.recycler_view))
        popup.menuInflater.inflate(R.menu.menu, popup.menu)
        popup.setOnMenuItemClickListener { menuItem ->
            when(menuItem.itemId){
                R.id.action_delete -> presenter.onDeleteItem(item)
                R.id.action_update -> presenter.onUpdateItem(item)
            }
            true
        }
        popup.show()
    }

    override fun showAddDialog(item: ItemData?) {
        val inflater = layoutInflater
        val view = inflater.inflate(R.layout.item_dialog_add, null)

        val etTask = view.findViewById<EditText>(R.id.et_task)
        val etDesc = view.findViewById<EditText>(R.id.et_des)
        val btnAdd = view.findViewById<AppCompatButton>(R.id.btn_adds)

        item?.let {
            etTask.setText(it.title)
            etDesc.setText(it.desc)
            btnAdd.text = "Update"
            btnAdd.isEnabled = it.title.isNotEmpty()
        }

        etTask.addTextChangedListener {
            btnAdd.isEnabled = it.toString().isNotEmpty()
        }

        val dialog = androidx.appcompat.app.AlertDialog.Builder(this)
            .setView(view)
            .create()

        btnAdd.setOnClickListener {
            val title = etTask.text.toString().trim()
            val desc = etDesc.text.toString().trim()

            if (title.isEmpty()) {
                etTask.error = "Enter task"
                return@setOnClickListener
            }

            val newItem = if (item == null) {
                ItemData(id = 0, title = title, desc = desc)
            } else {
                item.copy(title = title, desc = desc)
            }

            if (item == null) {
                presenter.onAddItem(newItem)
            } else {
                presenter.onUpdateItem(newItem)
            }

            dialog.dismiss()
        }

        dialog.show()
    }


    override fun showError(str: String) {
        android.widget.Toast.makeText(this, str, android.widget.Toast.LENGTH_SHORT).show()
    }

    override fun navigateSecondActivity(item: ItemData) {
        val intent = Intent(this, SecondActivity::class.java)
        intent.putExtra("item_id", item.id)
        intent.putExtra("item_title", item.title)
        intent.putExtra("item_desc", item.desc)
        startActivity(intent)
    }
}
