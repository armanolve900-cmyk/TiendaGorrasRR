package mx.tecnm.cdhidalgo.tiendagorrasrr.Vendedor.Productos

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import mx.tecnm.cdhidalgo.tiendagorrasrr.Adaptadores.AdaptadorProducto
import mx.tecnm.cdhidalgo.tiendagorrasrr.Modelos.ModeloProducto
import mx.tecnm.cdhidalgo.tiendagorrasrr.R
import mx.tecnm.cdhidalgo.tiendagorrasrr.databinding.ActivityProductosCatVactivityBinding


class ProductosCatVActivity : AppCompatActivity() {
    private lateinit var productoArrayList : ArrayList<ModeloProducto>
    private lateinit  var adaptadorProducto: AdaptadorProducto

    private lateinit var binding : ActivityProductosCatVactivityBinding

    private var nombreCat = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProductosCatVactivityBinding.inflate(layoutInflater)
        setContentView(binding.root)

        nombreCat = intent.getStringExtra("nombreCat").toString()


        binding.txtProductoCat.text = "Categoria - ${nombreCat}"

        listarProductos(nombreCat)

        binding.IbRegresar.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }


    }

    private fun listarProductos(nombreCat : String) {
        productoArrayList = ArrayList()

        var ref = FirebaseDatabase.getInstance().getReference("Productos")
        ref.orderByChild("categoria").equalTo("$nombreCat").addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                productoArrayList.clear()
                for (ds in snapshot.children){
                    val modeloProducto = ds.getValue(ModeloProducto::class.java)
                    productoArrayList.add(modeloProducto!!)
                }
                adaptadorProducto = AdaptadorProducto(this@ProductosCatVActivity, productoArrayList)
                binding.productosRV.adapter = adaptadorProducto
            }

            override fun onCancelled(error: DatabaseError) {
                TODO("Not yet implemented")
            }
        })


    }


}