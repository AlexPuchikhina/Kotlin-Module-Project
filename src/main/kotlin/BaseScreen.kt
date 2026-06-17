import java.util.Scanner
abstract class BaseScreen(private val screenTitle: String) {
    protected val scanner = Scanner(System.`in`)
    private var isRunning = true
    protected abstract fun generateMenuElements(): List<MenuElement>
    fun show() {
        isRunning = true
        while (isRunning) {
            val elements = generateMenuElements()
            println("$screenTitle:")
            elements.forEachIndexed { index, element ->
                println("$index. ${element.title}")
            }
            println("Выберите пункт меню: ")
            val input = scanner.nextLine().trim()
            val index = input.toIntOrNull()
            if (index == null) {
                println("Ошибка: введите цифру!")
                continue
            }
            if (index !in elements.indices) {
                println("Ошибка: пункта с таким номером не существует. Введите коррекное значение")
                continue
            }
            elements[index].action()
        }
    }
    protected fun exitScreen() {
        isRunning = false
    }
    protected fun readNonEmptyString(prompt: String): String {
        while (true) {
            print(prompt)
            val text = scanner.nextLine().trim()
            if (text.isNotEmpty()) {
                return text
            }
            println("Ощибка: введите значение")
        }
    }
}