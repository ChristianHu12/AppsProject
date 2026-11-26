package android.cs.stir.ac.uk.fragments

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.recyclerview.widget.RecyclerView

class NotesAdapter (
    private val context: Context,
    private val notes: List<NoteData>) : RecyclerView.Adapter<NotesAdapter.NoteView>() {

    class NoteView(itemView: View) : RecyclerView.ViewHolder(itemView){
        val date : TextView = itemView.findViewById(R.id.noteDateText)
        val body : TextView = itemView.findViewById(R.id.noteBodyText)
    }

    override fun getItemCount(): Int = notes.size

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoteView {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.note_item_view, parent, false)
        return NoteView(view)
    }

    override fun onBindViewHolder(container: NoteView, position: Int) {
        val noteContents = notes[position]
        container.date.text = noteContents.date
        container.body.text = noteContents.note
        container.itemView.setOnClickListener {
            openPopUp(noteContents)
        }
    }

    private fun openPopUp(noteContents: NoteData){
        val dialog = AlertDialog.Builder(context).setTitle(noteContents.date).setMessage(noteContents.note)
            .setPositiveButton("Close") {d, _ -> d.dismiss()}.create()
        // the d is the dialog, telling it to close when clicked close button

        dialog.show()

        val dialogBox = ( context.resources.displayMetrics.widthPixels * 0.85).toInt()
        dialog.window?.setLayout(dialogBox, ViewGroup.LayoutParams.WRAP_CONTENT)
    }
}