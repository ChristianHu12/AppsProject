package android.cs.stir.ac.uk.fragments

import android.content.Context
import android.os.Bundle
import android.provider.ContactsContract
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.constraintlayout.helper.widget.Grid
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import org.json.JSONArray

class Page3Fragment : Fragment() {
    lateinit var viewModel: MyViewModel
    private lateinit var recyclerView: RecyclerView

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        viewModel = activity?.run {
            ViewModelProvider(this)[MyViewModel::class.java]
        } ?: throw Exception("Invalid Activity")

        val v = inflater.inflate(R.layout.page3_fragment, container, false)
        val valueView = v.findViewById<TextView>(R.id.dateNote)
        recyclerView = v.findViewById(R.id.notesView)

        recyclerView.layoutManager = GridLayoutManager(requireContext(),2)

        val valueObserver = Observer<String> { newValue ->
            valueView.text = newValue.toString()
        }

        viewModel.value.observe(viewLifecycleOwner, valueObserver)
        return v
    }

    override fun onResume() {
        super.onResume()
        displayNotes()
    }

    private fun displayNotes() {
        val notePrefs = requireContext().getSharedPreferences("notes_store", Context.MODE_PRIVATE)
        val noteJson = notePrefs.getString("notes", "[]") ?: "[]"
        val noteArray = JSONArray(noteJson)

        val noteList = mutableListOf<NoteData>()
        for (noteIndex in 0 until noteArray.length()){
            val item = noteArray.getJSONObject(noteIndex)
            val date = item.optString("date", "")
            val note = item.optString("notes", "")
            noteList.add(NoteData(date = date, note = note))
        }
        recyclerView.adapter = NotesAdapter(requireContext(), noteList)

    }
}