package mx.tecnm.cdhidalgo.tiendagorrasrr.Cliente

import android.app.ProgressDialog
import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.gms.common.api.ApiException
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.database.FirebaseDatabase
import mx.tecnm.cdhidalgo.tiendagorrasrr.R
import mx.tecnm.cdhidalgo.tiendagorrasrr.databinding.ActivityLoginClienteBinding
import mx.tecnm.cdhidalgo.tiendagorrasrr.databinding.ActivityRegistroClienteBinding

class LoginClienteActivity : AppCompatActivity() {
    private lateinit var binding : ActivityLoginClienteBinding

    private lateinit var firebaseAuth: FirebaseAuth
   private lateinit var progressDialog : ProgressDialog


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginClienteBinding.inflate(layoutInflater)
        setContentView(binding.root)

        firebaseAuth = FirebaseAuth.getInstance()

        progressDialog = ProgressDialog(this)
        progressDialog.setTitle("Por favor espere")

        binding.btnLoginC.setOnClickListener {

            validarInfo()


        }




        binding.tvRegistrarC.setOnClickListener {
            startActivity(Intent(this@LoginClienteActivity, RegistroClienteActivity::class.java))
        }

        binding.tvRecuperarPass.setOnClickListener {

            startActivity(Intent(this@LoginClienteActivity, RecuperarPasswordActivity::class.java))



        }







    }

    private var email = ""
    private var password = ""
    private fun validarInfo() {

        email = binding.etEmail.text.toString().trim()
        password = binding.etPassword.text.toString().trim()

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()){

            binding.etEmail.error = "Formato de correo incorrecto"
            binding.etEmail.requestFocus()

        }else if(email.isEmpty()){

            binding.etEmail.error = "Ingrese su correo"
            binding.etEmail.requestFocus()

        }else if(password.isEmpty()) {

            binding.etPassword.error = "Ingrese su contraseña"
            binding.etPassword.requestFocus()

        }else{
            loginCliente()

        }





    }

    private fun loginCliente() {

        progressDialog.setMessage("Ingresando")
        progressDialog.show()

        firebaseAuth.signInWithEmailAndPassword(email, password)
            .addOnSuccessListener {
                progressDialog.dismiss()
                startActivity(Intent(this, MainActivityCliente::class.java))
                finishAffinity()
                Toast.makeText(this, "Bienvenido(a)",
                    Toast.LENGTH_SHORT).show()
            }
            .addOnFailureListener {e->
                Toast.makeText(this, "No se pudo iniciar sesión debido a ${e.message}",
                    Toast.LENGTH_SHORT).show()
            }


    }


}