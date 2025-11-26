package mx.tecnm.cdhidalgo.tiendagorrasrr.Adaptadores

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import mx.tecnm.cdhidalgo.tiendagorrasrr.Modelos.ModeloUsuario
import mx.tecnm.cdhidalgo.tiendagorrasrr.databinding.ItemClienteBinding

class AdaptadorCliente : RecyclerView.Adapter<AdaptadorCliente.HolderUsuario>{

    private lateinit var binding : ItemClienteBinding

    private var mContext : Context
    private var usuarioArrayList : ArrayList<ModeloUsuario>

    constructor(mContext: Context, usuarioArrayList: ArrayList<ModeloUsuario>) {
        this.mContext = mContext
        this.usuarioArrayList = usuarioArrayList
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HolderUsuario {
        binding = ItemClienteBinding.inflate(LayoutInflater.from(mContext), parent , false)
        return HolderUsuario(binding.root)
    }
    override fun getItemCount(): Int {
        return usuarioArrayList.size
    }
    override fun onBindViewHolder(holder: HolderUsuario, position: Int) {
        val modeloUsuario = usuarioArrayList[position]


        val nombresU = modeloUsuario.nombres
        val emailU = modeloUsuario.email
        val dniU = modeloUsuario.dni

        val proveedor = modeloUsuario.proveedor

        holder.nombres.text = "Nombre: ${nombresU}"
        holder.email.text = "Correo: ${emailU}"
        holder.dni.text = "dni: ${dniU}"
        holder.proveedor.text = "Proveedor: ${proveedor}"

    }




    inner class HolderUsuario(itemView : View) : RecyclerView.ViewHolder(itemView){
        var imagen = binding.imagenC
        var nombres = binding.nombresCPerfil
        var email = binding.emailCPerfil
        var dni = binding.dniCPerfil
        var telefono = binding.telefonoCPerfil
        var proveedor = binding.proveedorCPerfil

    }
}