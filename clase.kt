import org.jsoup.Jsoup
import org.jsoup.parser.Parser

class Ebook(
    val title: String,
    val author: String,
    var continut: String
)

class EbookProcessor(val ebook:Ebook) {
    fun removeExtraSpaces() {
        ebook.continut = ebook.continut.replace(Regex(" +"), " ")
    }

    fun removeExtraNewLines() {
        ebook.continut = ebook.continut.replace(Regex("\\n+"), "\n")
    }

    fun removePageNo() {
        val linii = ebook.continut.lines()
        val liniiNew = linii.filter { linie ->
            !linie.trim().matches(Regex("\\d+"))
        }
        ebook.continut = liniiNew.joinToString("\n")
    }

    fun removeAutor(nume: String) {
        val pattern = Regex("""\s+$nume\s+""")
        ebook.continut = ebook.continut.replace(pattern, "\n")
    }

    fun removeChapterTitles()
    {
        val linii=ebook.continut.lines()
        val liniiNew=linii.filter{linie->
            val isChapter=linie.trim().contains(Regex("""^(Capitolul|CAPITOLUL|Chapter)\s+.*""", RegexOption.IGNORE_CASE))
            !isChapter
        }
        ebook.continut=liniiNew.joinToString("\n")
    }

    fun fixDiacritics() {
        val mapareVeche = mapOf(
            'ş' to 'ș',
            'ţ' to 'ț',
            'Ş' to 'Ș',
            'Ţ' to 'Ț'
        )

        val sb=StringBuilder()
        for (char in ebook.continut)
        {
            sb.append(mapareVeche[char] ?: char)
        }
        ebook.continut=sb.toString()
    }
}