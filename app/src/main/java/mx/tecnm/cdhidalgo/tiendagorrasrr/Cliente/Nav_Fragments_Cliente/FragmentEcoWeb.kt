package mx.tecnm.cdhidalgo.tiendagorrasrr.Cliente.Nav_Fragments_Cliente

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import mx.tecnm.cdhidalgo.tiendagorrasrr.Adaptadores.ImageSliderAdapter
import mx.tecnm.cdhidalgo.tiendagorrasrr.R
import mx.tecnm.cdhidalgo.tiendagorrasrr.databinding.FragmentEcoWebBinding

class FragmentEcoWeb : Fragment() {

    private lateinit var binding: FragmentEcoWebBinding

    private lateinit var adapterMiCarousel: ImageSliderAdapter
    private lateinit var adapterOtroCarousel: ImageSliderAdapter

    private val handler = Handler(Looper.getMainLooper())

    private var indexMi = 0
    private var indexOtro = 0

    // Tus imágenes
    private val misImagenes = listOf(
        R.drawable.a1,
        R.drawable.a2,
        R.drawable.a3,
        R.drawable.a4,
        R.drawable.a5,
        R.drawable.a6,
        R.drawable.a7,
        R.drawable.a8,
        R.drawable.a9,
        R.drawable.a10,
        R.drawable.a11,
        R.drawable.a12,
        R.drawable.a13,
        R.drawable.a14
    )

    // Imágenes de la otra persona
    private val otrasImagenes = listOf(
        R.drawable.m1,
        R.drawable.m2,
        R.drawable.m3,
        R.drawable.m4,
        R.drawable.m5,
        R.drawable.m6,
        R.drawable.m7,
        R.drawable.m8,
        R.drawable.m9,
        R.drawable.m10,
        R.drawable.m11,
        R.drawable.m12,
        R.drawable.m13,
        R.drawable.m14,
        R.drawable.m15,
        R.drawable.m16,
        R.drawable.m17,
        R.drawable.m18

    )

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentEcoWebBinding.inflate(inflater, container, false)

        initCarousels()

        return binding.root
    }

    private fun initCarousels() {
        // Carrusel tuyo
        adapterMiCarousel = ImageSliderAdapter(misImagenes)
        binding.viewPagerMiCarousel.adapter = adapterMiCarousel

        // Carrusel otra persona
        adapterOtroCarousel = ImageSliderAdapter(otrasImagenes)
        binding.viewPagerOtroCarousel.adapter = adapterOtroCarousel

        startAutoSlide()
    }

    private fun startAutoSlide() {

        // Carrusel 1
        handler.postDelayed(object : Runnable {
            override fun run() {
                if (indexMi == misImagenes.size) indexMi = 0
                binding.viewPagerMiCarousel.setCurrentItem(indexMi++, true)
                handler.postDelayed(this, 3000)
            }
        }, 3000)

        // Carrusel 2
        handler.postDelayed(object : Runnable {
            override fun run() {
                if (indexOtro == otrasImagenes.size) indexOtro = 0
                binding.viewPagerOtroCarousel.setCurrentItem(indexOtro++, true)
                handler.postDelayed(this, 3500) // diferente tiempo si quieres
            }
        }, 3500)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        handler.removeCallbacksAndMessages(null)
    }
}

