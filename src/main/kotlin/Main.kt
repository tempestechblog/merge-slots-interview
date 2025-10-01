package org.example

import java.time.LocalDate

const val MAX_SLOT = 24

data class Visit(
    val id: String,
    val agentId: String,
    val date: LocalDate,
    val time: VisitTime
)

data class VisitTime(
    val startSlot: Int,
    val endSlot: Int
)

data class TempCalendarItem(
    val agentId: String,
    val date: LocalDate,
    val items: List<MutableMap<String, Visit>>
)

data class Calendar(
    val agentId: String,
    val date: LocalDate,
    val calendarItems: List<CalendarItem>,
)

data class CalendarItem(
    val time: VisitTime,
    val visits: List<Visit>
)

data class CalendarKey(val agentId: String, val date: LocalDate)

fun main() {
    val tempCalendar = visits2TempCalendar(generateVisits())
    val resultCalendar = mergeCalendar(tempCalendar)

    resultCalendar.forEach { calendar ->
        println("Calendar for ${calendar.agentId} on ${calendar.date}")
        calendar.calendarItems
            .filter { it.visits.isNotEmpty() }
            .forEach { slot ->
                println("  ${slot.time.startSlot}-${slot.time.endSlot}: ${slot.visits.map { v -> v.id }}")
            }
    }
}

private fun visits2TempCalendar(visits: List<Visit>): Map<CalendarKey, TempCalendarItem> =
    buildMap {
        visits.forEach { visit ->
            val key = CalendarKey(visit.agentId, visit.date)

            val temp = getOrPut(key) {
                TempCalendarItem(
                    agentId = visit.agentId,
                    date = visit.date,
                    items = List(MAX_SLOT) { mutableMapOf() }
                )
            }

            for (slot in visit.time.startSlot..visit.time.endSlot) {
                temp.items[slot][visit.id] = visit
            }
        }
    }

private fun mergeCalendar(tempCalendar: Map<CalendarKey, TempCalendarItem>): List<Calendar> =
    tempCalendar
        .map { (_, item ) ->
            val mergedSlots = buildList {
                var index = 0
                while (index < item.items.size) {
                    val endIndex = findEndIndex(index, item.items)

                    val mergedVisits = (index..endIndex)
                        .flatMap { item.items[it].values }
                        .associateBy { it.id }
                        .values
                        .toList()

                    add(CalendarItem(VisitTime(index, endIndex), mergedVisits))
                    index = endIndex + 1
                }
            }

        Calendar(item.agentId, item.date, mergedSlots)
    }

private fun findEndIndex(startIndex: Int, slots: List<MutableMap<String, Visit>>): Int {
    if (slots[startIndex].isEmpty()) return startIndex

    val end = slots[startIndex].maxOf { it.value.time.endSlot }

    return if ( startIndex == end )
        end
    else
        findEndIndex( end, slots)
}

fun generateVisits() = listOf(
    Visit("001", "agent1", LocalDate.now(), VisitTime(1, 4)),
    Visit("002", "agent1", LocalDate.now(), VisitTime(2, 5)),
    Visit("003", "agent1", LocalDate.now(), VisitTime(6, 8)),
    Visit("004", "agent2", LocalDate.now(), VisitTime(1, 4)),
    Visit("005", "agent1", LocalDate.now().plusDays(1), VisitTime(1, 3)),
    Visit("006", "agent1", LocalDate.now(), VisitTime(8, 10)),
    Visit("007", "agent1", LocalDate.now(), VisitTime(11, 11)),
    Visit("008", "agent1", LocalDate.now(), VisitTime(5, 6)),
)
