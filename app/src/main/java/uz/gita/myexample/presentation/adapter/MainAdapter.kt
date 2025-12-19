package uz.gita.myexample.presentation.adapter

import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView

import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import uz.gita.myexample.R
import uz.gita.myexample.data.ItemData
import uz.gita.myexample.util.inflate

class MainAdapter: ListAdapter<ItemData, MainAdapter.MainViewHolder>(diffItem) {
    private var listener: ((ItemData) -> Unit)? = null
    fun setOnClickListener(l: (ItemData) -> Unit){
        listener = l
    }
    private var onDelete: ((ItemData) -> Unit)? = null
    private var onUpdate: ((ItemData) -> Unit)? = null
    fun setOnDeleteClick(l:(ItemData) -> Unit){
        onDelete = l
    }
    fun setOnUpdateClick(l: (ItemData) -> Unit) {
        onUpdate = l
    }
    private var onMenuClick: ((ItemData, View) -> Unit)? = null
    fun setOnMenuClick(listener: (ItemData, View) -> Unit) {
        onMenuClick = listener
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MainViewHolder
    = MainViewHolder(parent.inflate(layoutId = R.layout.item_todo_task))
    override fun onBindViewHolder(holder: MainViewHolder, position: Int) = holder.bind()

    companion object{
        val diffItem = object : DiffUtil.ItemCallback<ItemData>(){
            override fun areItemsTheSame(oldItem: ItemData, newItem: ItemData): Boolean {
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(oldItem: ItemData, newItem: ItemData): Boolean {
                return oldItem == newItem
            }

        }
    }
    inner class MainViewHolder(view: View): RecyclerView.ViewHolder(view){
        private val txtId: TextView = view.findViewById(R.id.text_id)
        private val txtTitle: TextView = view.findViewById(R.id.txtTitle)
        private val btnMenu: ImageView = view.findViewById(R.id.btn_menu)

        init {
            itemView.setOnClickListener {
                listener?.invoke(getItem(absoluteAdapterPosition))
            }
            btnMenu.setOnClickListener {
                onMenuClick?.invoke(getItem(absoluteAdapterPosition), it)
            }
        }

        fun bind(){
            val item = getItem(absoluteAdapterPosition)
            txtId.text = item.id.toString()
            txtTitle.text = item.title
        }
    }
}