package mx.tecnm.cdhidalgo.tiendagorrasrr.Cliente.Nav_Fragments_Cliente

import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import com.bumptech.glide.Glide
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import mx.tecnm.cdhidalgo.tiendagorrasrr.Constantes
import mx.tecnm.cdhidalgo.tiendagorrasrr.R
import mx.tecnm.cdhidalgo.tiendagorrasrr.databinding.FragmentMiPerfilCBinding
import kotlin.toString


class FragmentMiPerfilC : Fragment() {

    private lateinit var binding : FragmentMiPerfilCBinding
    private lateinit var firebaseAuth: FirebaseAuth
    private lateinit var mContext : Context

    override fun onAttach(context: Context) {
        mContext = context
        super.onAttach(context)
    }


    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        binding = FragmentMiPerfilCBinding.inflate(layoutInflater,container, false)
        // Inflate the layout for this fragment


        binding.btnGuardarInfoC.setOnClickListener {
            actualizarInfo()
        }


        return binding.root

    }
    private var nombres = ""
    private var email = ""
    private var dni = ""
    private var telefono = ""
    private fun actualizarInfo() {
        nombres = binding.nombresCPerfil.text.toString().trim()
        email = binding.emailCPerfil.text.toString().trim()
        dni = binding.dniCPerfil.text.toString().trim()
        telefono = binding.telefonoCPerfil.text.toString().trim()


        val hashMap : HashMap<String, Any> = HashMap()

        hashMap["nombres"] = "${nombres}"
        hashMap["email"] = "${email}"
        hashMap["dni"] = "${dni}"
        hashMap["telefono"] = "${telefono}"
       // hashMap["direccion"] = "${direccion}"
      //  hashMap["latitud"] = "${latitud}"
       // hashMap["longitud"] = "${longitud}"

        val ref = FirebaseDatabase.getInstance().getReference("Usuarios")
        ref.child(firebaseAuth.uid!!)
            .updateChildren(hashMap)
            .addOnSuccessListener {
                Toast.makeText(mContext, "Se actualizó la información",Toast.LENGTH_SHORT).show()
            }
            .addOnFailureListener {e->
                Toast.makeText(mContext, "${e.message}",Toast.LENGTH_SHORT).show()

            }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        firebaseAuth = FirebaseAuth.getInstance()
        leerInformacion()
    }

    private fun leerInformacion() {
        val ref = FirebaseDatabase.getInstance().getReference("Usuarios")
        ref.child("${firebaseAuth.uid}")
            .addValueEventListener(object : ValueEventListener{
                override fun onDataChange(snapshot: DataSnapshot) {
                    //Obtener los datos del usuario
                    val nombres = "${snapshot.child("nombres").value}"
                    val email = "${snapshot.child("email").value}"
                    val dni = "${snapshot.child("dni").value}"
                   // val imagen = "${snapshot.child("imagen").value}"
                    val telefono = "${snapshot.child("telefono").value}"
                   val proveedor = "${snapshot.child("proveedor").value}"
                    val fechaRegistro = "${snapshot.child("tRegistro").value}"
                  //  val direccion = "${snapshot.child("direccion").value}"



                    binding.nombresCPerfil.setText(nombres)
                    binding.emailCPerfil.setText(email)
                    binding.dniCPerfil.setText(dni)
                    binding.telefonoCPerfil.setText(telefono)


                    if (proveedor == "email") {
                        binding.proveedorCPerfil.text = "La cuenta fue creada a través de su email"
                        binding.emailCPerfil.isEnabled = false
                        // binding.btnActualizarContraseA.visibility = View.VISIBLE
                    }


                }

                override fun onCancelled(error: DatabaseError) {
                    TODO("Not yet implemented")
                }
            })

    }


}


