fun main() {
    try {
        val textAnalyzer = TextAnalyzer("text.txt")
        println(textAnalyzer.totalWords())
        println(textAnalyzer.uniqueWords())
        println(textAnalyzer.frequentWords())
        println(textAnalyzer.avgWordLength())
    } catch (e: Exception) {
        println("Ошибка чтения файла!")
    }

}