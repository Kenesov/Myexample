package uz.gita.myexample.presentation.mvp

import uz.gita.myexample.data.ItemData

class MainPresenter(private val view: MainContract.View): MainContract.Presenter {
    private val model:  MainContract.Model = MainModel()

    init {
        loadData()
    }
    override fun loadData() {
        val list = model.getAllData()
        view.showData(list)
    }

    override fun onAddClicked() {
        view.showAddDialog()
    }

    override fun onAddItem(data: ItemData) {
        model.addData(data)
        loadData()
    }

    override fun onUpdateItem(data: ItemData) {
        model.setData(data.id, data)
        loadData()
    }

    override fun onItemClicked(item: ItemData) {
        view.navigateSecondActivity(item)
    }

    override fun onPopupMenuClicked(item: ItemData) {
        view.showPopupMenu(item)    }

    override fun onDeleteItem(item: ItemData) {
        model.deleteData(item.id)
        loadData()
    }

    override fun onClearClicked() {
        model.removeAllData()
        loadData()
    }
}