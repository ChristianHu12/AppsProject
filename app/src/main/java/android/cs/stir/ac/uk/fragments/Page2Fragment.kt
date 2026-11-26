package android.cs.stir.ac.uk.fragments

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider

class Page2Fragment : Fragment() {
    lateinit var viewModel: MyViewModel


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        viewModel = activity?.run {
            ViewModelProvider(this)[MyViewModel::class.java]
        } ?: throw Exception("Invalid Activity")

        val v = inflater.inflate(R.layout.page2_fragment, container, false)
        val valueView = v.findViewById<TextView>(R.id.dateNote)
        val clearAll = v.findViewById<TextView>(R.id.clearButton)
        val textBox = v.findViewById<EditText>(R.id.editMultiLine)
        val addNotes = v.findViewById<TextView>(R.id.addNoteButton)
        val clearAllNotes = v.findViewById<TextView>(R.id.clearAllNotesButton)
        val sharedPref = requireContext().getSharedPreferences("notes_store", Context.MODE_PRIVATE)
        clearAll.setOnClickListener {
            textBox.text.clear()
        }

        clearAllNotes.setOnClickListener {
            sharedPref.edit().clear().apply()
            Toast.makeText(requireContext(), "Cleared all notes!",
                Toast.LENGTH_SHORT).show()
        }


        val valueObserver = Observer<String> { newValue ->
            valueView.text = newValue.toString()
        }


        addNotes.setOnClickListener {
            var storageText: String = textBox.text.toString().trim()

            if (storageText.isEmpty()){
                Toast.makeText(requireContext(), "The notes is empty. Please enter text properly",
                    Toast.LENGTH_SHORT).show()

            } else {
                val notes = sharedPref.getString("notes","[]") ?: "[]"
                val date = valueView.text.toString()
                val notesStore = org.json.JSONArray(notes)

                val maxNotes = 5
                if (notesStore.length() >= maxNotes){
                    Toast.makeText(requireContext(), "Notes storage is already at max.",
                        Toast.LENGTH_SHORT).show()
                } else {
                    val storeDateNotes = org.json.JSONObject().apply{
                        put("date", date)
                        put("notes", storageText)
                    }
                    notesStore.put(storeDateNotes)

                    sharedPref.edit().putString("notes", notesStore.toString()).apply()
                    textBox.text.clear()
                    Toast.makeText(requireContext(), "Successfully inserted Note.",
                        Toast.LENGTH_SHORT).show()
                }
            }
        }

        viewModel.value.observe(viewLifecycleOwner, valueObserver)
        return v
    }
}