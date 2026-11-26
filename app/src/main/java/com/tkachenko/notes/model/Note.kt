package com.tkachenko.notes.model

/**
 * Модель нотатки.
 * @param id унікальний ідентифікатор
 * @param text повний текст нотатки
 * @param createdAt час створення (System.currentTimeMillis())
 */
data class Note(
    val id: Int,
    val text: String,
    val createdAt: Long
) {
    /** Короткий текст для згорнутої картки - перші 50 символів. */
    val preview: String
        get() = if (text.length > PREVIEW_LENGTH) text.take(PREVIEW_LENGTH) + "..." else text

    companion object {
        const val PREVIEW_LENGTH = 50
    }
}
