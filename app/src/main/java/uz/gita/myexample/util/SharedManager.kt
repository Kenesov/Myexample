package uz.gita.myexample.util

import android.content.Context
import android.content.SharedPreferences


object SharedManager{
    private lateinit var prefs:  SharedPreferences
    fun init(context: Context){
        prefs = context.getSharedPreferences("my_app", Context.MODE_PRIVATE)
    }
    fun saveData(st: String){
        prefs.edit().putString("DATA", st).apply()
    }
    fun getData(): String? {
       return prefs.getString("DATA","")
    }
}