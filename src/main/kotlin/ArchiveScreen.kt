import NotesListScreen
import Archive
class ArchiveScreen : BaseScreen("Список архивов") {
    private val archives = mutableListOf<Archive>()
    override fun generateMenuElements(): List<MenuElement> {
        val menuList = mutableListOf<MenuElement>()
        menuList.add(MenuElement("Создать архив") { createArchive() })
        archives.forEach { archive ->
            menuList.add(MenuElement(archive.name) {
                NotesListScreen(archive).show()
            })
        }
        menuList.add(MenuElement("Выход") { exitScreen() })
        return menuList
    }
    private fun createArchive() {
        val name = readNonEmptyString("Введите название архива: ")
        archives.add(Archive(name))
        println("Архив '$name' успешно создан!")
    }
}