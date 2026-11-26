package android.cs.stir.ac.uk.fragments

data class NoteData (
    val date: String,
    val note: String,
    var isExpand: Boolean = false
)