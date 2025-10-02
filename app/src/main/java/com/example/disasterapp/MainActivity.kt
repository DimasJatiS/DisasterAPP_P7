package com.example.disasterapp

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import com.example.disasterapp.databinding.ActivityMainBinding
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.disasterapp.adapter.DisasterAdapter
import com.example.disasterapp.model.Disaster

private lateinit var binding: ActivityMainBinding

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val adapterDisaster = DisasterAdapter(generateDummy()) {
            disaster ->
            Toast.makeText(this@MainActivity, "You clicked on${disaster.nameDisaster}",
                Toast.LENGTH_SHORT).show()
        }

        with(binding) {
            //Linearlayoutmanager
            rvDisaster.apply {
                adapter = adapterDisaster
                layoutManager = LinearLayoutManager(this@MainActivity)
            }
            //gridlayoutmanager
            rvDisaster.apply {
                adapter = adapterDisaster
                layoutManager = GridLayoutManager(this@MainActivity, 2)
            }
        }
    }

    fun generateDummy(): List<Disaster> {
        return listOf(
            Disaster(nameDisaster = "Tsunami", disasterType = "Natural", R.drawable.ic_tsunami),
            Disaster(nameDisaster = "Volcanic Eruption", disasterType = "Natural", R.drawable.ic_volcano),
            Disaster(nameDisaster = "Earthquake", disasterType = "Natural", R.drawable.ic_earthquake),
            Disaster(nameDisaster = "Flood", disasterType = "Natural", R.drawable.ic_flood),
            Disaster(nameDisaster = "Fire", disasterType = "Natural", R.drawable.ic_fire),
            Disaster(nameDisaster = "Nuclear Accident", disasterType = "Manmade", R.drawable.ic_nuclear),
            Disaster(nameDisaster = "Terrorist Attack", disasterType = "Manmade", R.drawable.ic_terrorist),
            Disaster(nameDisaster = "War", disasterType = "Man-made", R.drawable.ic_war)
        )
    }
}