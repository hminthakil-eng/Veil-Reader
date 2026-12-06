package com.veilreader.app.ui.screens

import com.veilreader.app.domain.Book

/** Stable, UI-independent model for the Reading Now / Threshold surface. */
data class ThresholdSnapshot(
    val hero: Book?,
    val recent: List<Book>
)

fun buildThresholdSnapshot(
    books: List<Book>,
    recentLimit: Int = 5
): ThresholdSnapshot {
    val readableBooks = books.filter { it.isImported }
    if (readableBooks.isEmpty()) {
        return ThresholdSnapshot(hero = null, recent = emptyList())
    }

    val ordered = readableBooks.sortedWith(
        compareByDescending<Book> { bookRecency(it) }
            .thenBy { it.id }
    )
    // Import time belongs to the Recent shelf, not the active reading session.
    val unfinished = ordered.filterNot { it.finished }
    val hero = unfinished.firstOrNull { it.lastOpenedAtEpochMs > 0L }
        ?: unfinished.firstOrNull { it.progress > 0f }
        ?: unfinished.firstOrNull()
        ?: ordered.first()
    val recent = ordered
        .asSequence()
        .filterNot { it.id == hero.id }
        .take(recentLimit.coerceAtLeast(0))
        .toList()

    return ThresholdSnapshot(hero = hero, recent = recent)
}

private fun bookRecency(book: Book): Long =
    book.lastOpenedAtEpochMs.takeIf { it > 0L } ?: book.addedAtEpochMs
