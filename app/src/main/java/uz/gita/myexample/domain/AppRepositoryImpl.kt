package uz.gita.myexample.domain

import android.content.ClipData
import uz.gita.myexample.data.ItemData
import uz.gita.myexample.util.SharedManager

class AppRepositoryImpl: AppRepository {
    private val list = ArrayList<ItemData>()
    private val prefs = SharedManager

    init {
        parse()
    }
    private fun parse() {
        val st = prefs.getData() ?: return
        val mass = st.split("&")
        for (s in mass) {
            val x = s.split("#")
            if (x.size >= 3) { 
                val id = x[0].toIntOrNull() ?: 0
                val title = x[1]
                val desc = x[2]
                list.add(ItemData(id, title, desc))
            }
        }
    }


    private fun save(){
        var str = StringBuilder()
        list.forEach { itemData ->
            str.append(itemData.id)
                .append("#")
                .append(itemData.title)
                .append("#")
                .append(itemData.desc)
                .append("&")
        }
        prefs.saveData(str.toString())
    }

    override fun getAllData(): List<ItemData> {
        return list
    }

    override fun removeDataById(id: Int): Boolean {
        list.forEach { itemData ->
            if (itemData.id == id) {
                list.remove(itemData)
                save()
                return true
            }
        }
        return false
    }

    override fun addData(data: ItemData) {
        list.add(data)
        save()
    }

    override fun getDataById(id: Int): ItemData?{
        list.forEach { itemData ->
            if (itemData.id == id)
                return itemData
        }
        return null
    }

    override fun updateById(id: Int, data: ItemData): Boolean {
        list.forEach { itemData ->
            if (itemData.id == id) {
                list.set(id, data)
                return true
                save()
            }
        }
        return false
    }

    override fun removeAllData() {
        list.clear()
        save()
    }
}