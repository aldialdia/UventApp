package com.example.uventapp.data.model

import com.example.uventapp.R

data class Event(
    val id: String,
    val title: String,
    val type: String,
    val date: String,
    val time: String,
    val location: String,
    val quota: Int,
    val status: String,
    val thumbnailResId: Int
)

val dummyEvent = Event(
    id = "1",
    title = "Business Talkshow",
    type = "Talkshow",
    date = "23/10/2025",
    time = "09:00 - 12:00",
    location = "Gedung Auditorium Unand",
    quota = 500,
    status = "Gratis",
    thumbnailResId = R.drawable.placeholder_poster
)

val dummyEvents = listOf(
    dummyEvent.copy(id = "1", date = "Kamis, 16 Oktober 2025"),
    dummyEvent.copy(id = "2", date = "Kamis, 23 Oktober 2025"),
    dummyEvent.copy(id = "3", date = "Jumat, 31 Oktober 2025"),
    dummyEvent.copy(id = "4", date = "Senin, 03 November 2025"),
    dummyEvent.copy(id = "5", date = "Selasa, 11 November 2025"),
)
