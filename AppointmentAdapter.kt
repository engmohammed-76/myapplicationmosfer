package com.example.myapplicationmosfer

import android.view.*
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class AppointmentAdapter(var list: ArrayList<Appointment>) :
    RecyclerView.Adapter<AppointmentAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val name: TextView = view.findViewById(R.id.tvName)
        val doctor: TextView = view.findViewById(R.id.tvDoctor)
        val date: TextView = view.findViewById(R.id.tvDate)
        val time: TextView = view.findViewById(R.id.tvTime)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_row, parent, false)

        return ViewHolder(view)
    }

    override fun getItemCount(): Int = list.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]
        holder.name.text = item.name
        holder.doctor.text = item.doctor
        holder.date.text = item.date
        holder.time.text = item.time
    }

    fun updateList(newList: ArrayList<Appointment>) {
        list = newList
        notifyDataSetChanged()
    }
}