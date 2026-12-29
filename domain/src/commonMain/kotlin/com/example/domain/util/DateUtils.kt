package com.example.domain.util

expect fun parseDateTime(
    date: String,
    hour: String
): Long?
