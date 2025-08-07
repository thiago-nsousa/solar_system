package br.com.trybe.solarsystem

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.FragmentContainerView
import br.com.trybe.solarsystem.data.SolarSystemDataBase

class PlanetDetail : AppCompatActivity(), View.OnClickListener {
    private val fragmentOneButton: Button by lazy { findViewById(R.id.main_bt_fragment_one) }
    private val fragmentTwoButton: Button by lazy { findViewById(R.id.main_bt_fragment_two) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_planet_detail)

        val planetId = intent.getIntExtra("planetId", 0)
        val planet = SolarSystemDataBase.getPlanetById(planetId)

        findViewById<TextView>(R.id.textView3).text = planet?.name
        findViewById<TextView>(R.id.textView4).text = planet?.description

        fragmentOneButton.setOnClickListener(this)
        fragmentTwoButton.setOnClickListener(this)
    }

    override fun onClick(view: View?) {
       when(view?.id) {
           R.id.main_bt_fragment_one -> {
               supportFragmentManager.beginTransaction()
                   .replace(R.id.fragmentContainerView, FragmentOne())
                   .commit()
           }
           R.id.main_bt_fragment_two -> {
               supportFragmentManager.beginTransaction()
                   .replace(R.id.fragmentContainerView, FragmentTwo())
                   .commit()
           }
       }
    }
}