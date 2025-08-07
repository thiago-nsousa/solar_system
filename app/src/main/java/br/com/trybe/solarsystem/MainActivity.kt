package br.com.trybe.solarsystem

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import br.com.trybe.solarsystem.data.SolarSystemDataBase
import br.com.trybe.solarsystem.domain.PlanetAdapter

class MainActivity : AppCompatActivity() {

    private val planetList: RecyclerView by lazy {
        findViewById(R.id.main_rv_planets)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val planets = SolarSystemDataBase.getPlanets()

        planetList.layoutManager = LinearLayoutManager(this)
        planetList.adapter = PlanetAdapter(planets, ::onClick)
    }

    private fun onClick(view: View, position:Int) {
        val intent = Intent(this, PlanetDetail::class.java)
        intent.putExtra("planetId", SolarSystemDataBase.getPlanets()[position].id)
        startActivity(intent)
       Toast.makeText(
            this,
            "Você clicou no planeta ${SolarSystemDataBase.getPlanets()[position].name}",
            Toast.LENGTH_SHORT
        ).show()
    }
}