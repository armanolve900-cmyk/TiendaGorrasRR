package mx.tecnm.cdhidalgo.tiendagorrasrr.Adaptadores

import android.content.Context
import android.graphics.Paint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import mx.tecnm.cdhidalgo.tiendagorrasrr.Modelos.ModeloProductoCarrito
import mx.tecnm.cdhidalgo.tiendagorrasrr.R
import mx.tecnm.cdhidalgo.tiendagorrasrr.databinding.ItemCarritoCBinding
import mx.tecnm.cdhidalgo.tiendagorrasrr.databinding.ItemProductoCBinding
import kotlin.compareTo
import kotlin.dec
import kotlin.inc
import kotlin.or
import kotlin.text.equals
import kotlin.toString


class AdaptadorCarritoC: RecyclerView.Adapter<AdaptadorCarritoC.HolderProductoCarrito> {

    private lateinit var binding : ItemCarritoCBinding

    private var mContext : Context
    var productosArrayList : ArrayList<ModeloProductoCarrito>
    private var firebaseAuth : FirebaseAuth

    constructor(
        mContext: Context,
        productosArrayList: ArrayList<ModeloProductoCarrito>
    ) : super() {
        this.mContext = mContext
        this.productosArrayList = productosArrayList
        this.firebaseAuth = FirebaseAuth.getInstance()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HolderProductoCarrito {
        binding = ItemCarritoCBinding.inflate(LayoutInflater.from(mContext), parent, false)
        return HolderProductoCarrito(binding.root)
    }


    var costo : Double = 0.0
    override fun onBindViewHolder(holder: HolderProductoCarrito, position: Int) {
        val modeloProductoCarrito = productosArrayList[position]

        val nombre = modeloProductoCarrito.nombre
        var cantidad = modeloProductoCarrito.cantidad
        var precioFinal = modeloProductoCarrito.precioFinal
        var precio = modeloProductoCarrito.precio
       var precioDesc = modeloProductoCarrito.precioDesc

        holder.nombrePCar.text = nombre
        holder.cantidadPCar.text = cantidad.toString()

        cargarPrimeraImg(modeloProductoCarrito, holder)

        visualizarDescuento(modeloProductoCarrito , holder)

        holder.btnEliminar.setOnClickListener {
            eliminarProdCarrito(mContext , modeloProductoCarrito.idProducto)
        }

        var miPrecioFinalDouble = precioFinal.toDouble()

        holder.btnAumentar.setOnClickListener {
            if (!precioDesc.equals("0")){
                costo = precioDesc.toDouble()
            }else{
                costo = precio.toDouble()
            }

            miPrecioFinalDouble += costo
            cantidad++

            holder.precioFinalPCar.text = miPrecioFinalDouble.toString()
            holder.cantidadPCar.text = cantidad.toString()

            var precioFinalString = miPrecioFinalDouble.toString()

            calcularNuevoPrecio(mContext , modeloProductoCarrito.idProducto , precioFinalString , cantidad)
        }

        holder.btnDisminuir.setOnClickListener {
            if (cantidad>1){
                if (!precioDesc.equals("0")){
                    costo = precioDesc.toDouble()
                }else{
                    costo = precio.toDouble()
                }

                miPrecioFinalDouble = miPrecioFinalDouble - costo
                cantidad --

                holder.precioFinalPCar.text = miPrecioFinalDouble.toString()
                holder.cantidadPCar.text = cantidad.toString()

                var precioFinalString = miPrecioFinalDouble.toString()
                calcularNuevoPrecio(mContext , modeloProductoCarrito.idProducto , precioFinalString , cantidad)
            }
        }

    }

    private fun AdaptadorCarritoC.calcularNuevoPrecio(mContext: Context, idProducto: String, precioFinalString: String, cantidad: Int) {

        val hashMap : HashMap<String , Any> = HashMap()

        hashMap["cantidad"] = cantidad
        hashMap["precioFinal"] = precioFinalString

        val ref = FirebaseDatabase.getInstance().getReference("Usuarios")
        ref.child(firebaseAuth.uid!!).child("CarritoCompras").child(idProducto)
            .updateChildren(hashMap)
            .addOnSuccessListener {
                Toast.makeText(mContext, "Se actualizó la cantidad",Toast.LENGTH_SHORT).show()
            }
            .addOnFailureListener {e->
                Toast.makeText(mContext, "${e.message}",Toast.LENGTH_SHORT).show()

            }


    }

    private fun AdaptadorCarritoC.eliminarProdCarrito(mContext: Context, idProducto: String ) {

        val firebaseAuth = FirebaseAuth.getInstance()

        val ref = FirebaseDatabase.getInstance().getReference("Usuarios")
        ref.child(firebaseAuth.uid!!).child("CarritoCompras").child(idProducto)
            .removeValue()
            .addOnFailureListener {
                Toast.makeText(mContext , "Producto eliminado del carrito",Toast.LENGTH_SHORT).show()
            }
            .addOnFailureListener {e->
                Toast.makeText(mContext , "${e.message}",Toast.LENGTH_SHORT).show()

            }

    }

    private fun visualizarDescuento(modeloProductoCarrito: ModeloProductoCarrito, holder: HolderProductoCarrito) {
        if (!modeloProductoCarrito.precioDesc.equals("0")){
            holder.precioFinalPCar.text = modeloProductoCarrito.precioFinal.plus(" MXN")
            holder.precioOriginalPCar.text = modeloProductoCarrito.precio.plus(" MXN")
            holder.precioOriginalPCar.paintFlags = holder.precioOriginalPCar.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
        }else{
            holder.precioOriginalPCar.visibility = View.GONE
            holder.precioFinalPCar.text = modeloProductoCarrito.precioFinal.plus(" MXN")
        }


    }

    private fun cargarPrimeraImg(modeloProductoCarrito: ModeloProductoCarrito, holder: HolderProductoCarrito) {
        val idProducto = modeloProductoCarrito.idProducto

        val ref = FirebaseDatabase.getInstance().getReference("Productos")
        ref.child(idProducto).child("Imagenes")
            .limitToFirst(1)
            .addValueEventListener(object : ValueEventListener{
                override fun onDataChange(snapshot: DataSnapshot) {
                    for (ds in snapshot.children){
                        val imagenUrl = "${ds.child("imagenUrl").value}"

                        try {
                            Glide.with(mContext)
                                .load(imagenUrl)
                                .placeholder(R.drawable.item_img_producto)
                                .into(holder.imagenPCar)
                        }catch (e:Exception){

                        }
                    }


                }

                override fun onCancelled(error: DatabaseError) {
                    TODO("Not yet implemented")
                }
            })
    }

    override fun getItemCount(): Int {
      return productosArrayList.size
    }

    inner class HolderProductoCarrito(itemView: View) : RecyclerView.ViewHolder(itemView) {

        var imagenPCar = binding.imagenPCar
        var nombrePCar = binding.nombrePCar
        var precioFinalPCar = binding.precioFinalPCar
        var precioOriginalPCar = binding.precioOriginalPCar
        var btnDisminuir = binding.btnDisminuir
        var cantidadPCar = binding.cantidadPCar
        var btnAumentar = binding.btnAumentar
        var btnEliminar = binding.btnEliminar




    }

}


