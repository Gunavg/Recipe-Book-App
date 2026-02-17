package com.example.recipebookapp

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.observe
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.recipebookapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: RecipeAdapter
    private lateinit var db: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        db = AppDatabase.getDatabase(this)

        adapter = RecipeAdapter(mutableListOf(),
            onItemClick = { recipe ->
                // Could open detail view later
            },
            onFavoriteClick = { recipe ->
                // toggle favorite (run in coroutine)
                val toggled = recipe.copy(favorite = !recipe.favorite)
                lifecycleScope.launchWhenStarted {
                    db.recipeDao().update(toggled)
                }
            },
            onDeleteClick = { recipe ->
                lifecycleScope.launchWhenStarted {
                    db.recipeDao().deleteById(recipe.id)
                }
            }
        )

        binding.recipeRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.recipeRecyclerView.adapter = adapter

        // Observe all recipes initially
        db.recipeDao().getAllRecipes().observe(this) { recipes ->
            adapter.updateData(recipes)
        }

        // Add button
        binding.fabAddRecipe.setOnClickListener {
            startActivity(Intent(this, AddRecipeActivity::class.java))
        }

        // Search (pass "%text%")
        binding.searchEditText.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                val q = "%${s.toString().trim()}%"
                db.recipeDao().searchRecipes(q).observe(this@MainActivity) { recipes ->
                    adapter.updateData(recipes)
                }
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })
    }
}
