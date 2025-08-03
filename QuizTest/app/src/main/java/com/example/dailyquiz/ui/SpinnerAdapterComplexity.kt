package com.example.dailyquiz.ui

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView
import androidx.core.content.ContextCompat
import com.example.dailyquiz.R

class SpinnerAdapterComplexity(
    context: Context,
    resource: Int,
    private val items: Array<String>
) : ArrayAdapter<String>(context, resource, items) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        return createCustomView(position, convertView, parent)
    }

    override fun getDropDownView(position: Int, convertView: View?, parent: ViewGroup): View {
        return createCustomView(position, convertView, parent)
    }

    private fun createCustomView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(android.R.layout.simple_spinner_item, parent, false)

        val text: TextView = view.findViewById(android.R.id.text1)
        if (position == 0) {
            val color = ContextCompat.getColor(context, R.color.title_spinner)
            text.setTextColor(color)
            text.textSize = 16f
        } else {
            val color = ContextCompat.getColor(context, R.color.black)
            text.setTextColor(color)
            text.textSize = 14f
        }
        text.text = items[position]
        return view
    }
}