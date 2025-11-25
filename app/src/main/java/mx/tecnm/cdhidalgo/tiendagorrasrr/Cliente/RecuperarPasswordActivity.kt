package mx.tecnm.cdhidalgo.tiendagorrasrr.Cliente

import android.app.ProgressDialog
import android.os.Bundle
import android.util.Patterns
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.auth.FirebaseAuth
import mx.tecnm.cdhidalgo.tiendagorrasrr.R
import mx.tecnm.cdhidalgo.tiendagorrasrr.databinding.ActivityRecuperarPasswordBinding
import kotlin.toString

class RecuperarPasswordActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRecuperarPasswordBinding
    private lateinit var progressDialog : ProgressDialog
    private lateinit var firebaseAuth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRecuperarPasswordBinding.inflate(layoutInflater)
        setContentView(binding.root)

        firebaseAuth = FirebaseAuth.getInstance()

        progressDialog = ProgressDialog(this)
        progressDialog.setTitle("Espere por favor")
        progressDialog.setCanceledOnTouchOutside(false)

        binding.IbRegresar.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        binding.btnEnviarInstrucciones.setOnClickListener {
            validarEmail()
        }

    }

    private var email =""
    private fun validarEmail() {
        email = binding.etEmail.text.toString().trim()

        if (email.isEmpty()){
            Toast.makeText(this, "Ingrese su correo",Toast.LENGTH_SHORT).show()
            binding.etEmail.requestFocus()
        }else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()){
            binding.etEmail.error = "Email inválido"
            binding.TILEmail.requestFocus()
        }else{
            enviarInstrucciones()
        }

    }

    private fun enviarInstrucciones() {
        progressDialog.setMessage("Enviando instrucciones al correo: ${email}")
        progressDialog.dismiss()

        firebaseAuth.sendPasswordResetEmail(email)
            .addOnSuccessListener {
                progressDialog.dismiss()
                Toast.makeText(this@RecuperarPasswordActivity, "Las instrucciones fueron enviadas a su correo electrónico",Toast.LENGTH_SHORT).show()

            }
            .addOnFailureListener { e->
                progressDialog.dismiss()
                Toast.makeText(this@RecuperarPasswordActivity, "${e.message}",Toast.LENGTH_SHORT).show()

            }


    }
}


