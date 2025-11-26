package mx.tecnm.cdhidalgo.tiendagorrasrr.Cliente.Nav_Fragments_Cliente

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import mx.tecnm.cdhidalgo.tiendagorrasrr.R
import mx.tecnm.cdhidalgo.tiendagorrasrr.databinding.FragmentContactoBinding
import mx.tecnm.cdhidalgo.tiendagorrasrr.databinding.FragmentNosotrosBinding

class FragmentContacto : Fragment() {

    private lateinit var binding: FragmentContactoBinding

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        binding = FragmentContactoBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnEnviar.setOnClickListener {

            // Limpiar los campos
            binding.etNombre.text.clear()
            binding.etCorreo.text.clear()
            binding.etTelefono.text.clear()
            binding.etMensaje.text.clear()


             Toast.makeText(requireContext(), "Formulario enviado", Toast.LENGTH_SHORT).show()
        }
    }
}



