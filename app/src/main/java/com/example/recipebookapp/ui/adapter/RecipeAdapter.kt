package com.example.recipebookapp.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.recipebookapp.Recipe
import com.example.recipebookapp.databinding.ItemRecipeBinding

class RecipeAdapter(
    private var items: MutableList<Recipe>,
    private val onItemClick: (Recipe) -> Unit,
    private val onFavoriteClick: (Recipe) -> Unit,
    private val onDeleteClick: (Recipe) -> Unit
) : RecyclerView.Adapter<RecipeAdapter.Holder>() {

    inner class Holder(val binding: ItemRecipeBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(r: Recipe) {
            binding.tvName.text = r.name
            binding.tvIngredients.text = r.ingredients
            binding.tvInstructions.text = r.instructions
            binding.btnFavorite.text = if (r.favorite) "★" else "☆"

            // Event handlers
            binding.root.setOnClickListener { onItemClick(r) }
            binding.btnFavorite.setOnClickListener { onFavoriteClick(r) }
            binding.btnDelete.setOnClickListener { onDeleteClick(r) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
        val binding = ItemRecipeBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return Holder(binding)
    }

    override fun onBindViewHolder(holder: Holder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount() = items.size

    fun updateData(newItems: List<Recipe>) {
        items.clear()
        items.addAll(newItems)
        notifyDataSetChanged()
    }
}
