package uz.gita.myexample.app

import android.app.Application
import uz.gita.myexample.util.SharedManager

class MyApplication: Application() {
    override fun onCreate() {
        super.onCreate()
        SharedManager.init(this)
    }
}