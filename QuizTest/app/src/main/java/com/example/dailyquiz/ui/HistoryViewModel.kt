package com.example.dailyquiz.ui

import android.content.SharedPreferences
import android.util.Log
import androidx.lifecycle.ViewModel
import com.example.dailyquiz.domain.model.QuestionResult
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class HistoryViewModel(val sharedPreferences: SharedPreferences): ViewModel() {
    companion object{
        const val MODEL = "model_key"
    }
    fun getModel(): List<QuestionResult> {
        val savedJson = sharedPreferences.getString("model_key", null) ?: return emptyList()
        val gson = Gson()
        val type = object : TypeToken<List<QuestionResult>>() {}.type

        return gson.fromJson(savedJson, type)
    }
    fun deleteItem(itemToDelete: QuestionResult) {
        Log.e("deleteItem", "Try deleting item: ${itemToDelete.name}")
        val savedJson = sharedPreferences.getString(MODEL, null) ?: return
        val gson = Gson()
        val type = object : TypeToken<MutableList<QuestionResult>>() {}.type
        val currentList: MutableList<QuestionResult> = gson.fromJson(savedJson, type)

        val iterator = currentList.iterator()
        var removed = false
        while (iterator.hasNext()) {
            val item = iterator.next()
            if (item.name == itemToDelete.name) {
                iterator.remove()
                removed = true
                break
            }
        }
        if (removed) {
            val newJson = gson.toJson(currentList)
            sharedPreferences.edit().putString(MODEL, newJson).apply()
            Log.e("deleteItem", "Item ${itemToDelete.name} removed and saved")
        } else {
            Log.e("deleteItem", "Item ${itemToDelete.name} not found for removal")
        }
    }

}