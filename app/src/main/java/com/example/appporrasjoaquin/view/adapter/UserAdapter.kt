package com.example.appporrasjoaquin.view.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.appporrasjoaquin.databinding.ItemUserBinding
import com.example.appporrasjoaquin.retrofit.response.UserResponse

class UserAdapter(private val lista: List<UserResponse>) :
    RecyclerView.Adapter<UserAdapter.ViewHolder>() {


    inner class ViewHolder(val binding: ItemUserBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemUserBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val user = lista[position]
        with(holder.binding) {

            tvIdName.text = "${user.id} - ${user.name}"
            tvUsername.text = "User: ${user.username}"
            tvEmail.text = "Email: ${user.email}"
            tvPhone.text = "Tel: ${user.phone}"
            tvWebsite.text = "Web: ${user.website}"


            Glide.with(root.context)
                .load("https://ui-avatars.com/api/?name=${user.name}&background=random")
                .into(imgUser)
        }
    }

    override fun getItemCount() = lista.size
}