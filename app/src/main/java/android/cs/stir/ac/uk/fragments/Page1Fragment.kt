package android.cs.stir.ac.uk.fragments

import android.app.DatePickerDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import java.util.Calendar

class Page1Fragment : Fragment() {
    lateinit var viewModel: MyViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        viewModel = activity?.run {
            ViewModelProvider(this)[MyViewModel::class.java]
        } ?: throw Exception("Invalid Activity")

        val view = inflater.inflate(R.layout.page1_fragment, container, false)
        val but = view.findViewById<Button>(R.id.vbutton)
        val value = view.findViewById<EditText>(R.id.editValue)


        but.setOnClickListener {
            viewModel.value.setValue(value.text.toString())
        }

        val dateButton = view.findViewById<Button>(R.id.dateButton)
        dateButton.setOnClickListener {
            val cal = Calendar.getInstance()
            val year = cal.get(Calendar.YEAR)
            val month = cal.get(Calendar.MONTH)
            val day = cal.get(Calendar.DAY_OF_MONTH)


            val datePicker = DatePickerDialog(
                requireContext(),
                { _, yearPicked, monthPicked, dayPicked ->
                    val correctMonth = monthPicked + 1
                    // cuz kotlin puts dates starting from 0 - 11 (0 being january), add plus one so they know and tell
                    val dateLine = "$dayPicked/$correctMonth/$yearPicked"

                    value.setText(dateLine)

                    viewModel.value.setValue(dateLine)

                }, year, month, day
            )
            datePicker.show()
        }
        return view
    }
}