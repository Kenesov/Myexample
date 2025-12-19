package uz.gita.myexample.presentation.mvp

import uz.gita.myexample.data.ItemData

interface MainContract {
    interface Model{
        fun getAllData(): List<ItemData>
        fun setData(id: Int, data: ItemData)
        fun deleteData(id: Int)
        fun removeAllData()
        fun addData(data: ItemData)
    }
    interface View{
        fun showData(list: List<ItemData>)
        fun showPopupMenu(item: ItemData)
        fun showAddDialog(item: ItemData? = null)
        fun showError(str: String)
        fun navigateSecondActivity(item: ItemData)
    }
    interface Presenter{
        fun loadData()
        fun onAddClicked()
        fun onAddItem(data: ItemData)
        fun onUpdateItem(data: ItemData)
        fun onItemClicked(item: ItemData)
        fun onPopupMenuClicked(item: ItemData)
        fun onDeleteItem(item: ItemData)
        fun onClearClicked()
    }
}