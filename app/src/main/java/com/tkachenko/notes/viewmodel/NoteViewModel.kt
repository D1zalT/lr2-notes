package com.tkachenko.notes.viewmodel

import androidx.lifecycle.ViewModel
import com.tkachenko.notes.model.Note
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class NoteViewModel : ViewModel() {

    private val _notes = MutableStateFlow<List<Note>>(emptyList())
    val notes: StateFlow<List<Note>> = _notes.asStateFlow()

    /** id нотатки, яка зараз розгорнута (null - всі згорнуті). */
    private val _expandedNoteId = MutableStateFlow<Int?>(null)
    val expandedNoteId: StateFlow<Int?> = _expandedNoteId.asStateFlow()

    /** Текст у полі введення. */
    private val _inputText = MutableStateFlow("")
    val inputText: StateFlow<String> = _inputText.asStateFlow()

    private var nextId = 1

    fun onInputChange(text: String) {
        _inputText.value = text
    }

    /** Зберігає нову нотатку на початок списку і очищає поле. */
    fun saveNote() {
        val text = _inputText.value.trim()
        if (text.isEmpty()) return
        val note = Note(
            id = nextId++,
            text = text,
            createdAt = System.currentTimeMillis()
        )
        _notes.update { listOf(note) + it }
        _inputText.value = ""
    }

    /**
     * Розгортає нотатку. Якщо тапнули на вже розгорнуту - згортає її (toggle).
     * Одночасно розгорнута лише одна нотатка.
     */
    fun toggleExpanded(id: Int) {
        _expandedNoteId.update { current -> if (current == id) null else id }
    }

    /** Видаляє нотатку. Якщо вона була розгорнута - скидає expandedNoteId. */
    fun deleteNote(id: Int) {
        _notes.update { list -> list.filterNot { it.id == id } }
        if (_expandedNoteId.value == id) {
            _expandedNoteId.value = null
        }
    }
}
