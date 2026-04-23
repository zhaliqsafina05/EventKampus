import com.example.eventkampus.model.Event
fun getEvents(): List<Event> {
    return listOf(
        Event(1, "Seminar AI", "20 Mei", "Aula"),
        Event(2, "Lomba Hackathon", "25 Mei", "Lab"),
        Event(3, "Workshop UI/UX", "28 Mei", "Ruang 101")
    )
}