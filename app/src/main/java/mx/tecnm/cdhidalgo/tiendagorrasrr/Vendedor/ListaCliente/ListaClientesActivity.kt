package mx.tecnm.cdhidalgo.tiendagorrasrr.Vendedor.ListaCliente

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import mx.tecnm.cdhidalgo.tiendagorrasrr.Adaptadores.AdaptadorCliente
import mx.tecnm.cdhidalgo.tiendagorrasrr.Modelos.ModeloUsuario
import mx.tecnm.cdhidalgo.tiendagorrasrr.R
import mx.tecnm.cdhidalgo.tiendagorrasrr.databinding.ActivityListaClientesBinding

class ListaClientesActivity : AppCompatActivity() {
    private lateinit var binding: ActivityListaClientesBinding
    private lateinit var clientesArrayList : ArrayList<ModeloUsuario>
    private lateinit var adaptadorCliente : AdaptadorCliente


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityListaClientesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.IbRegresar.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }


        listarClientes()

    }

    private fun listarClientes() {
        clientesArrayList = ArrayList()

        val ref = FirebaseDatabase.getInstance().getReference("Usuarios")
        ref.orderByChild("tipoUsuario").equalTo("cliente")
            .addValueEventListener(object : ValueEventListener{
                override fun onDataChange(snapshot: DataSnapshot) {
                    clientesArrayList.clear()

                    for (ds in snapshot.children){
                        val modeloCliente = ds.getValue(ModeloUsuario::class.java)
                        clientesArrayList.add(modeloCliente!!)
                    }

                    adaptadorCliente = AdaptadorCliente(this@ListaClientesActivity, clientesArrayList)
                    binding.clienteRV.adapter = adaptadorCliente
                }

                override fun onCancelled(error: DatabaseError) {
                    TODO("Not yet implemented")
                }
            })

    }
}