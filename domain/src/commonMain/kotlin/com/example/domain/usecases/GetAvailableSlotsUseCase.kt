package com.example.domain.usecases

import com.example.domain.AvailabilitySlot
import com.example.domain.entities.remote.migration.Schedule

class GetAvailableSlotsUseCase {
    operator fun invoke(
        schedule: Schedule,
        bookedSlots: List<String> = emptyList()
    ): List<AvailabilitySlot> {
        val slots = mutableListOf<AvailabilitySlot>()

        slots.addAll(generateSlots(schedule.morningOpen, schedule.morningClose, bookedSlots))

        slots.addAll(generateSlots(schedule.afternoonOpen, schedule.afternoonClose, bookedSlots))

        return slots
    }

    private fun generateSlots(
        startTime: String,
        endTime: String,
        bookedSlots: List<String>
    ): List<AvailabilitySlot> {
        val timeList = mutableListOf<AvailabilitySlot>()
        var current = startTime
        while (current < endTime) {
            val isBooked = bookedSlots.contains(current)
            timeList.add(AvailabilitySlot(time = current, isAvailable = !isBooked))
            current = add30Minutes(current)
        }
        return timeList
    }

    private fun add30Minutes(time: String): String {
        val parts = time.split(":")
        var hour = parts[0].toInt()
        var min = parts[1].toInt() + 30

        if (min >= 60) {
            hour += 1
            min = 0
        }
        return "${hour.toString().padStart(2, '0')}:${min.toString().padStart(2, '0')}"
    }
}
