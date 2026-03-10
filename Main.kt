fun main()
{
    val text= """
    AMINTIRI DIN COPILARIE
        
        Ion Creanga
        
        
        CAPITOLUL I
        
        Stau câteodată și-mi aduc aminte de ce-am fost și ce-am ajuns... 
        Mama îmi zicea mereu că sunt un băiat     năzdrăvan.
               1
        Ion Creanga
        
        
        CAPITOLUL II
        
        La Nicăieri, în Humulești, era o veselie    mare. 
        Copiii se jucau cu mîțele    și fugeau prin curte.
        Acolo am învățat să scriu și să citesc cu slove vechi.
               2
        Ion Creanga
        
        
        CAPITOLUL III
        
        Dragu-mi era satul nostru cu Ozana cea frumos curgătoare.
        Dar timpul trece      repede și viața ne poartă departe.
        Să nu uităm de unde am plecat, zicea bunicul meu.
               3
        Ion Creanga
""".trimIndent()

    val ebook=Ebook("Luceafarul","Mihai Eminescu", text)

    val procesor=EbookProcessor(ebook)

    println("Ebook:"+"\n")
    println(ebook.continut)

    procesor.removeExtraNewLines()
    procesor.removeExtraSpaces()
    procesor.removePageNo()
    procesor.removeAutor("Ion Creanga")
    procesor.removeChapterTitles()
    procesor.fixDiacritics()

    println("")
    println("Ebook MODIFICAT:\n")
    println(ebook.continut)
}