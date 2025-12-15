import java.io.File

class TextAnalyzer(
    val filePath: String
) {
    private val words: List<String>

    init {
        val text = File(filePath).readText()
        words = text
            .lowercase()
            .split("\\s+".toRegex())
            .filter { it.isNotBlank() }
    }

    fun totalWords() : Int {
        return words.size
    }

    fun uniqueWords() : Int{
        return words.toSet().size
    }

    fun frequentWords() : String
    {
        val freq = words.groupingBy { it }.eachCount()
        return freq.maxBy { it.value }.key
    }

    fun avgWordLength() : Double
    {
        if (words.isEmpty()){
            return 0.0
        }
        return words.sumOf { it.length } / words.size.toDouble()
    }
}

