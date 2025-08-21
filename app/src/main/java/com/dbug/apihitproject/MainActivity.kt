package com.dbug.apihitproject

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.dbug.apihitproject.adapters.HomeAdapter
import com.dbug.apihitproject.databinding.ActivityMainBinding
import com.dbug.apihitproject.models.Post
import com.dbug.apihitproject.retrofit.Resource
import com.dbug.apihitproject.viewmodels.PostViewModel

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
   private val postList by lazy { mutableListOf<Post>()  }
    private val viewModel: PostViewModel by viewModels()
    private val homeAdapter by lazy { HomeAdapter(postList) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.tvHeading.text = "Hello I am Testing for Android Project"

        // Observe GET
        viewModel.post.observe(this) { resource ->
            when(resource){
                is Resource.Error<*> -> Toast.makeText(this, "Error: ${resource.message}", Toast.LENGTH_LONG).show()
                is Resource.Loading<*> ->  Toast.makeText(this, "Loading Post...", Toast.LENGTH_SHORT).show()
                is Resource.Success<*> ->  {
//                    postList.clear()
                    resource.data?.let { postList.addAll(it) }
                    binding.rvHome.adapter = homeAdapter
//                    Toast.makeText(this, "Fetched: ${resource.data?.get(0)?.title}", Toast.LENGTH_LONG).show()
                }
            }
        }

        // Observe POST
        viewModel.createdPost.observe(this){ resource ->
            when(resource){
                is Resource.Error<*> ->  Toast.makeText(this, "Error: ${resource.message}", Toast.LENGTH_LONG).show()
                is Resource.Loading<*> ->  Toast.makeText(this, "Creating Post...", Toast.LENGTH_SHORT).show()
                is Resource.Success<*> -> Toast.makeText(this, "Created Post ID: ${resource.data?.id}", Toast.LENGTH_LONG).show()
            }

        }

        // Trigger GET
        viewModel.fetchPost()

        // Trigger POST
//        val newPost = Post(userId = 1, id = 0, title = "My New Post", body = "Hello from MVVM + Retrofit!")
//        viewModel.createPost(newPost )

    }
}