package mx.tecnm.cdhidalgo.tiendagorrasrr.Cliente.ProductosC

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import mx.tecnm.cdhidalgo.tiendagorrasrr.Adaptadores.AdaptadorProductoC
import mx.tecnm.cdhidalgo.tiendagorrasrr.Modelos.ModeloProducto
import mx.tecnm.cdhidalgo.tiendagorrasrr.R
import mx.tecnm.cdhidalgo.tiendagorrasrr.databinding.ActivityProductosCatCactivityBinding


class ProductosCatCActivity : AppCompatActivity() {
    private lateinit var binding : ActivityProductosCatCactivityBinding
    private lateinit var productoArrayList : ArrayList<ModeloProducto>
    private lateinit var adaptadorProductos : AdaptadorProductoC

    private var nombreCat = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProductosCatCactivityBinding.inflate(layoutInflater)
        setContentView(binding.root)

        //Obteniendo el nombre de la categoria
        nombreCat = intent.getStringExtra("nombreCat").toString()
        binding.txtProductoCat.text = "Categoria - ${nombreCat}"
        listarProductos(nombreCat)

        binding.IbRegresar.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }


    }

    private fun listarProductos(nombreCat: String) {
        productoArrayList = ArrayList()

        val ref = FirebaseDatabase.getInstance().getReference("Productos")
        ref.orderByChild("categoria").equalTo(nombreCat)
            .addValueEventListener(object : ValueEventListener{
                override fun onDataChange(snapshot: DataSnapshot) {
                    productoArrayList.clear()
                    for (ds in snapshot.children){
                        val modeloProducto = ds.getValue(ModeloProducto::class.java)
                        productoArrayList.add(modeloProducto!!)
                    }
                 //   productoArrayList.sortBy { it.nombre }
                    adaptadorProductos = AdaptadorProductoC(this@ProductosCatCActivity, productoArrayList)
                    binding.productosRV.adapter = adaptadorProductos
                }

                override fun onCancelled(error: DatabaseError) {
                    TODO("Not yet implemented")
                }
            })





    }
}