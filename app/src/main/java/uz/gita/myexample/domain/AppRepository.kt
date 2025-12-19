package uz.gita.myexample.domain

import uz.gita.myexample.data.ItemData

interface AppRepository {
    fun getAllData(): List<ItemData>
    fun removeDataById(id: Int): Boolean
    fun addData(data: ItemData)
    fun getDataById(id: Int): ItemData?
    fun updateById(id: Int, data: ItemData): Boolean
    fun removeAllData()
}