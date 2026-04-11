package com.example.codeforces.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.codeforces.R

class SkeletonAdapter : RecyclerView.Adapter<SkeletonAdapter.ViewHolder>() {
    private val itemCountList = 5
    class ViewHolder(view: View) : RecyclerView.ViewHolder(view)
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_contest_skeleton, parent, false)
        return ViewHolder(view)
    }
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
    }
    override fun getItemCount(): Int = itemCountList
}