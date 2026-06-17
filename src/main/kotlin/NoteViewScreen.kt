import Note
class NoteViewScreen(private val note: Note) : BaseScreen("Просмотрт заметки '${note.title}'") {
    override fun generateMenuElements(): List<MenuElement> {
        return listOf(
            MenuElement("Показать текст заметки") {
                println("\nТекст заметки:\n${note.content}")
            },
            MenuElement("Назад"){
                exitScreen()
            }
        )
    }
}