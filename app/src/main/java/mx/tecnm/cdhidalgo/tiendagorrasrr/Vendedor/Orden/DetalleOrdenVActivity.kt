package mx.tecnm.cdhidalgo.tiendagorrasrr.Vendedor.Orden

import android.app.Dialog
import android.os.Bundle
import android.view.Menu
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.PopupMenu
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.button.MaterialButton
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import mx.tecnm.cdhidalgo.tiendagorrasrr.Adaptadores.AdaptadorProductoOrden
import mx.tecnm.cdhidalgo.tiendagorrasrr.Constantes
import mx.tecnm.cdhidalgo.tiendagorrasrr.Modelos.ModeloProductoOrden
import mx.tecnm.cdhidalgo.tiendagorrasrr.R
import mx.tecnm.cdhidalgo.tiendagorrasrr.databinding.ActivityDetalleOrdenVactivityBinding


class DetalleOrdenVActivity : AppCompatActivity() {
    private lateinit var binding : ActivityDetalleOrdenVactivityBinding

    private var idOrden = ""
    private lateinit var firebaseAuth: FirebaseAuth
    private lateinit var productosArrayList : ArrayList<ModeloProductoOrden>
    private lateinit var productoOrdenAdaptador : AdaptadorProductoOrden

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetalleOrdenVactivityBinding.inflate(layoutInflater)
        setContentView(binding.root)

        firebaseAuth = FirebaseAuth.getInstance()
        idOrden = intent.getStringExtra("idOrden") ?: ""

        datosOrden()
        productosOrden()

        binding.IbRegresar.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        binding.verInfoCliente.setOnClickListener {
            infoCliente(ordenadoPor)

        }

        binding.IbActualizarOrden.setOnClickListener {

            estadoOrdenMenu()
        }


    }

    private fun infoCliente(uidCliente: String) {
       // val ivPerfil : ImageView
        val tvNombresC : TextView
        val tvDniC : TextView
        val tvTelC : TextView

        val btnLlamar : MaterialButton
        val btnSms : MaterialButton
        val ibCerrar : ImageButton

        val dialog = Dialog(this)

        dialog.setContentView(R.layout.dialog_info_cliente)

        //ivPerfil = dialog.findViewById(R.id.ivPerfil)
        tvNombresC = dialog.findViewById(R.id.tvNombresC)
        tvDniC = dialog.findViewById(R.id.tvDniC)
        tvTelC = dialog.findViewById(R.id.tvTelC)

        btnLlamar = dialog.findViewById(R.id.btnLlamar)
        btnSms = dialog.findViewById(R.id.btnSms)
        ibCerrar = dialog.findViewById(R.id.ibCerrar)

        var telefono=""
        val ref = FirebaseDatabase.getInstance().getReference("Usuarios").child(uidCliente)
        ref.addValueEventListener(object : ValueEventListener{
            override fun onDataChange(snapshot: DataSnapshot) {

                val nombres = "${snapshot.child("nombres").value}"
                val dni = "${snapshot.child("dni").value}"
                telefono = "${snapshot.child("telefono").value}"

                tvNombresC.text = nombres
                tvDniC.text = dni
                tvTelC.text = telefono

            }

            override fun onCancelled(error: DatabaseError) {
                TODO("Not yet implemented")
            }

        })

        ibCerrar.setOnClickListener {
            dialog.dismiss()
        }

        dialog.show()
        dialog.setCanceledOnTouchOutside(false)





    }

    private fun estadoOrdenMenu() {
        val popupMenu = PopupMenu(this, binding.IbActualizarOrden)

        popupMenu.menu.add(Menu.NONE , 0 , 0 , "Orden entregada")
        popupMenu.menu.add(Menu.NONE, 1 , 1 , "Orden cancelada")

        popupMenu.show()

        popupMenu.setOnMenuItemClickListener { item->
            val itemId = item.itemId

            if (itemId == 0){
                //Marcar la orden como entregada
                actualizarEstado("Entregado")
            }else if (itemId == 1){
                //Marcar la orden como cancelada
                actualizarEstado("Cancelado")
            }

            return@setOnMenuItemClickListener true
        }


    }

    private fun actualizarEstado( estado : String) {
        val hashMap = HashMap<String , Any> ()
        hashMap["estadoOrden"] = estado

        val ref = FirebaseDatabase.getInstance().getReference("Ordenes").child(idOrden)
        ref.updateChildren(hashMap)
            .addOnSuccessListener {
                Toast.makeText(this , "El estado de la orden ha pasado a: ${estado}",Toast.LENGTH_SHORT).show()
            }
            .addOnFailureListener { e->
                Toast.makeText(this , "Ha ocurrido un error: ${e.message}",Toast.LENGTH_SHORT).show()
            }

    }

    private fun productosOrden(){
        productosArrayList = ArrayList()
        val ref = FirebaseDatabase.getInstance().getReference("Ordenes").child(idOrden).child("Productos")
        ref.addValueEventListener(object : ValueEventListener{
            override fun onDataChange(snapshot: DataSnapshot) {
                productosArrayList.clear()
                for (ds in snapshot.children){
                    val modeloProductoOrden = ds.getValue(ModeloProductoOrden::class.java)
                    productosArrayList.add(modeloProductoOrden!!)
                }

                productoOrdenAdaptador = AdaptadorProductoOrden(this@DetalleOrdenVActivity, productosArrayList)
                binding.ordenesRv.adapter = productoOrdenAdaptador


                binding.cantidadOrdenD.text = snapshot.childrenCount.toString()
            }

            override fun onCancelled(error: DatabaseError) {
                TODO("Not yet implemented")
            }
        })





    }
    var costo = ""
    var ordenadoPor = ""
    private fun datosOrden(){
        val ref = FirebaseDatabase.getInstance().getReference("Ordenes").child(idOrden)
        ref.addValueEventListener(object : ValueEventListener{
            override fun onDataChange(snapshot: DataSnapshot) {
                val idOrden = "${snapshot.child("idOrden").value}"
                costo = "${snapshot.child("costo").value}"
                val tiempoOrden = "${snapshot.child("tiempoOrden").value}"
                val estadoOrden = "${snapshot.child("estadoOrden").value}"
                ordenadoPor = "${snapshot.child("ordenadoPor").value}"

                val fecha = Constantes().obtenerFecha(tiempoOrden.toLong())

                binding.idOrdenD.text = idOrden
                binding.fechaOrdenD.text = fecha
                binding.estadoOrdenD.text = estadoOrden
                binding.costoOrdenD.text = costo

                if (estadoOrden.equals("Solicitud recibida")){
                    binding.estadoOrdenD.setTextColor(ContextCompat.getColor(this@DetalleOrdenVActivity, R.color.azul_marino_oscuro))
                }else if (estadoOrden.equals("En preparación")){
                    binding.estadoOrdenD.setTextColor(ContextCompat.getColor(this@DetalleOrdenVActivity, R.color.naranja))
                }else if (estadoOrden.equals("Entregado")){
                    binding.estadoOrdenD.setTextColor(ContextCompat.getColor(this@DetalleOrdenVActivity, R.color.verde_oscuro2))
                }else if (estadoOrden.equals("Cancelado")){
                    binding.estadoOrdenD.setTextColor(ContextCompat.getColor(this@DetalleOrdenVActivity, R.color.rojo))
                }
            }

            override fun onCancelled(error: DatabaseError) {
                TODO("Not yet implemented")
            }
        })







    }
}

