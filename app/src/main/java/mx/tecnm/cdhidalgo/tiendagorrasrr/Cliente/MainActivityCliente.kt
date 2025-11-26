package mx.tecnm.cdhidalgo.tiendagorrasrr.Cliente

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.MenuItem
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.GravityCompat
import androidx.fragment.app.Fragment
import com.google.android.material.navigation.NavigationView
import com.google.firebase.auth.FirebaseAuth
import mx.tecnm.cdhidalgo.tiendagorrasrr.Cliente.Bottom_Nav_Fragments_Cliente.FragmentMisOrdenesC
import mx.tecnm.cdhidalgo.tiendagorrasrr.Cliente.Bottom_Nav_Fragments_Cliente.FragmentTiendaC
import mx.tecnm.cdhidalgo.tiendagorrasrr.Cliente.Nav_Fragments_Cliente.FragmentContacto
import mx.tecnm.cdhidalgo.tiendagorrasrr.Cliente.Nav_Fragments_Cliente.FragmentEcoWeb
import mx.tecnm.cdhidalgo.tiendagorrasrr.Cliente.Nav_Fragments_Cliente.FragmentInicioC
import mx.tecnm.cdhidalgo.tiendagorrasrr.Cliente.Nav_Fragments_Cliente.FragmentMiPerfilC
import mx.tecnm.cdhidalgo.tiendagorrasrr.Cliente.Nav_Fragments_Cliente.FragmentNosotros
import mx.tecnm.cdhidalgo.tiendagorrasrr.R
import mx.tecnm.cdhidalgo.tiendagorrasrr.SeleccionarTipoActivity
import mx.tecnm.cdhidalgo.tiendagorrasrr.databinding.ActivityMainClienteBinding

class MainActivityCliente : AppCompatActivity() , NavigationView.OnNavigationItemSelectedListener{
    private lateinit var binding : ActivityMainClienteBinding
    private var firebaseAuth = FirebaseAuth.getInstance()

    private var dobleClick = false
    private val handler = Handler(Looper.getMainLooper())



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainClienteBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)

        firebaseAuth = FirebaseAuth.getInstance()





        binding.navigationView.setNavigationItemSelectedListener(this)

        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true){
            override fun handleOnBackPressed() {
                if (dobleClick){
                    /*Salimos de la app*/
                    finish()
                    return
                }

                dobleClick = true
                Toast.makeText(this@MainActivityCliente, "Presione nuevamente para salir",
                    Toast.LENGTH_SHORT).show()

                handler.postDelayed({dobleClick = false}, 2000)
            }
        })





        val toggle = ActionBarDrawerToggle(
            this,
            binding.drawerLayout,
            toolbar,
            R.string.open_drawer,
            R.string.close_drawer
        )

        binding.drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        replaceFragment(FragmentInicioC())
    }
    private fun comprobarSesion(){
        if (firebaseAuth!!.currentUser==null){
            startActivity(Intent(this@MainActivityCliente, SeleccionarTipoActivity::class.java))
            finishAffinity()
        }else{
            Toast.makeText(this, "Usuario en línea", Toast.LENGTH_SHORT).show()
        }
    }

    private fun cerrarSesion(){
        firebaseAuth!!.signOut()
        startActivity(Intent(this@MainActivityCliente, SeleccionarTipoActivity::class.java))
        finishAffinity()
        Toast.makeText(this, "Cerraste sesión", Toast.LENGTH_SHORT).show()
    }



    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager
            .beginTransaction()
            .replace(R.id.navFragment,fragment)
            .commit()
    }

    override fun onNavigationItemSelected(item: MenuItem): Boolean {
        when(item.itemId){
            R.id.op_inicio_c->{
                replaceFragment(FragmentInicioC())
            }
            R.id.op_mi_perfil_c->{
                replaceFragment(FragmentMiPerfilC())
            }
            R.id.op_nosotros->{
                replaceFragment(FragmentNosotros())
            }
            R.id.op_contacto->{
                replaceFragment(FragmentContacto())
            }
            R.id.op_ecoweb->{
                replaceFragment(FragmentEcoWeb())
            }
            R.id.op_cerrar_sesion_c->{
                cerrarSesion()
            }


        }
        binding.drawerLayout.closeDrawer(GravityCompat.START)
        return true
    }
}