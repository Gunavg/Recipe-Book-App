package com.example.recipebookapp.ui.dialog

import android.app.AlertDialog
import android.app.Dialog
import android.os.Bundle
import android.view.LayoutInflater
import androidx.fragment.app.DialogFragment
import androidx.lifecycle.lifecycleScope
import com.example.recipebookapp.AppDatabase
import com.example.recipebookapp.databinding.DialogAddRecipeBinding
import com.example.recipebookapp.Recipe
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class AddRecipeDialog : DialogFragment() {

    private var _binding: DialogAddRecipeBinding? = null
    private val binding get() = _binding!!
    private lateinit var db: AppDatabase

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        _binding = DialogAddRecipeBinding.inflate(LayoutInflater.from(requireContext()))
        val view = binding.root

        db = AppDatabase.getDatabase(requireContext())

        return AlertDialog.Builder(requireContext())
            .setTitle("Add Recipe")
            .setView(view)
            .setPositiveButton("Add") { _, _ ->
                val name = binding.nameEdit.text.toString().trim()
                val ingredients = binding.ingredientsEdit.text.toString().trim()
                val instructions = binding.instructionsEdit.text.toString().trim()

                if (name.isNotEmpty() && ingredients.isNotEmpty()) {
                    val recipe = Recipe(name = name, ingredients = ingredients, instructions = instructions)
                    viewLifecycleOwner.lifecycleScope.launch(Dispatchers.IO) {
                        db.recipeDao().insert(recipe)
                    }
                }
            }
            .setNegativeButton("Cancel") { dialog, _ -> dialog.dismiss() }
            .create()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
