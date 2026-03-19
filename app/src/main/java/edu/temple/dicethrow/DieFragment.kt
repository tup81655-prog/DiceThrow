package edu.temple.dicethrow

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import kotlin.random.Random
import androidx.lifecycle.ViewModelProvider

class DieFragment : Fragment() {

    val DIESIDE = "sidenumber"

    lateinit var dieTextView: TextView

    private var dieSides: Int = 6

    private lateinit var viewModel: DieViewModel


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        arguments?.let {
            dieSides = it.getInt(DIESIDE)
        }

        viewModel = ViewModelProvider(requireActivity())[DieViewModel::class.java]
        viewModel.dieSides = dieSides
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_die, container, false).apply {
            dieTextView = findViewById(R.id.dieTextView)
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        dieTextView.text = viewModel.currentRoll.toString()
    }

    fun throwDie() {
        val roll = viewModel.rollDie()
        dieTextView.text = roll.toString()
    }

    companion object {
        fun newInstance(sides: Int) = DieFragment().apply {
            arguments = Bundle().apply {
                putInt("sidenumber", sides)
            }
        }
    }
}