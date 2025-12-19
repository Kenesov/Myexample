package uz.gita.myexample.presentation.mvp

import uz.gita.myexample.data.ItemData
import uz.gita.myexample.domain.AppRepositoryImpl


class MainModel: MainContract.Model{
    private val repo = AppRepositoryImpl()

    override fun getAllData(): List<ItemData> {
        return repo.getAllData()
    }

    override fun setData(id: Int, data: ItemData) {
        repo.updateById(id, data)
    }

    override fun deleteData(id: Int) {
        repo.removeDataById(id)
    }

    override fun removeAllData() {
        repo.removeAllData()
    }

    override fun addData(data: ItemData) {
        repo.addData(data)
    }
}