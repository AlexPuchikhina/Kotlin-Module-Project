import Archive
import Note
import NoteViewScreen
class NotesListScreen(private val archive: Archive) : BaseScreen("Список заметок архива '${archive.name}'") {
    override fun generateMenuElements(): List<MenuElement> {
        val menuList = mutableListOf<MenuElement>()
        menuList.add(MenuElement("Создать заметку") { createNote() })
        archive.notes.forEach { note ->
            menuList.add(MenuElement(note.title) {
                NoteViewScreen(note).show()
            })
        }
        menuList.add(MenuElement("Назад") { exitScreen() })

        return menuList
            }
    private fun createNote() {
        val title = readNonEmptyString("Введите заголовок заметки: ")
        val content = readNonEmptyString("Введите текст заметки: ")
        archive.notes.add(Note(title, content))
        println("Заметка '$title' успешно создана!")
    }
}