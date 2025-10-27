package com.example.portalempleo

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.portalempleo.RetrofitJob
import com.example.portalempleo.datos.OfertaLaboral
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class OfertasActivity : AppCompatActivity() {

    private lateinit var recyclerOfertas: RecyclerView
    private lateinit var adapter: OfertasAdapter
    private val ofertasList = mutableListOf<OfertaLaboral>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ofertas)

        recyclerOfertas = findViewById(R.id.recyclerOfertas)
        recyclerOfertas.layoutManager = LinearLayoutManager(this)
        adapter = OfertasAdapter(ofertasList)
        recyclerOfertas.adapter = adapter

        cargarOfertas()
    }

    private fun cargarOfertas() {
        val call = RetrofitJob.instance.getJobs()

        call.enqueue(object : Callback<JobsResponse> {
            override fun onResponse(call: Call<JobsResponse>, response: Response<JobsResponse>) {
                if (response.isSuccessful) {
                    val jobsResponse = response.body()
                    if (jobsResponse?.status == "success" && jobsResponse.jobs != null) {
                        ofertasList.clear()
                        ofertasList.addAll(jobsResponse.jobs)
                        adapter.notifyDataSetChanged()
                    } else {
                        Toast.makeText(applicationContext, "No hay ofertas disponibles", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    Toast.makeText(applicationContext, "Error al cargar ofertas", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<JobsResponse>, t: Throwable) {
                Log.e("RetrofitError", "Error: ${t.message}")
                Toast.makeText(applicationContext, "No se pudo conectar con la API", Toast.LENGTH_SHORT).show()
            }
        })
    }
}
