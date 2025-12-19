package uz.gita.myexample.util

import androidx.recyclerview.widget.DiffUtil
import uz.gita.myexample.data.ItemData
import kotlin.Boolean

class ItemDiffUtil(val oldItem: List<ItemData>, val newItem: List<ItemData>): DiffUtil.Callback() {
    override fun getOldListSize(): Int = oldItem.size

    override fun getNewListSize(): Int = newItem.size

    override fun areItemsTheSame(oldItemPosition: Int, newItemPosition: Int): Boolean = newItem[newItemPosition] == oldItem[oldItemPosition]

    override fun areContentsTheSame(oldItemPosition: Int, newItemPosition: Int): Boolean = oldItem[oldItemPosition] == newItem[newItemPosition]
}