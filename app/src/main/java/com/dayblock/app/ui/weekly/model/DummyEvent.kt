package com.dayblock.app.ui.weekly.model

import java.time.DayOfWeek

data class DummyEvent(
    val id: String,
    val title: String,
    val location: String? = null,
    val dayOfWeek: DayOfWeek,
    val startHour: Float,
    val endHour: Float,
    val categoryHue: Int,
)

val dummyEvents = listOf(
    DummyEvent("1", "알고리즘", "공학관 301", DayOfWeek.MONDAY, 9f, 10.5f, 220),
    DummyEvent("2", "운동", "헬스장", DayOfWeek.MONDAY, 18f, 19.5f, 35),
    DummyEvent("3", "데이터베이스", "공학관 204", DayOfWeek.TUESDAY, 13f, 14.5f, 220),
    DummyEvent("4", "스터디", "도서관 3층", DayOfWeek.WEDNESDAY, 10f, 12f, 195),
    DummyEvent("5", "팀 미팅", null, DayOfWeek.WEDNESDAY, 15f, 15.5f, 152),
    DummyEvent("6", "알고리즘", "공학관 301", DayOfWeek.THURSDAY, 9f, 10.5f, 220),
    DummyEvent("7", "동아리", "학생회관", DayOfWeek.FRIDAY, 17f, 19f, 285),
    DummyEvent("8", "점심 약속", null, DayOfWeek.SATURDAY, 12f, 13f, 80),
    DummyEvent("9", "테스트", null, DayOfWeek.SATURDAY, 14f, 16f, 80),
    DummyEvent("10", "테스트2", null, DayOfWeek.SUNDAY, 14f, 16f, 152),
)
