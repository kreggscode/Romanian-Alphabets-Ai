package com.kreggscode.romanianalphabets.data.model

data class RomanianLetter(
    val letter: String,
    val pronunciation: String,
    val example: String,
    val exampleTranslation: String,
    val audioHint: String
)

object RomanianAlphabet {
    val letters = listOf(
        RomanianLetter("A a", "ah", "apă", "water", "like 'a' in father"),
        RomanianLetter("Ă ă", "uh", "măr", "apple", "like 'u' in but"),
        RomanianLetter("Â â", "uh", "român", "Romanian", "like 'u' in but"),
        RomanianLetter("B b", "beh", "bine", "good", "like 'b' in book"),
        RomanianLetter("C c", "cheh", "casă", "house", "like 'k' in cat"),
        RomanianLetter("D d", "deh", "drum", "road", "like 'd' in dog"),
        RomanianLetter("E e", "eh", "elev", "student", "like 'e' in bed"),
        RomanianLetter("F f", "feh", "fată", "girl", "like 'f' in fish"),
        RomanianLetter("G g", "geh", "gară", "station", "like 'g' in go"),
        RomanianLetter("H h", "hah", "hârtie", "paper", "like 'h' in hat"),
        RomanianLetter("I i", "ee", "iarnă", "winter", "like 'ee' in see"),
        RomanianLetter("Î î", "uh", "înger", "angel", "like 'u' in but"),
        RomanianLetter("J j", "zheh", "joc", "game", "like 's' in measure"),
        RomanianLetter("K k", "kah", "kilogram", "kilogram", "like 'k' in kite"),
        RomanianLetter("L l", "leh", "lună", "moon", "like 'l' in love"),
        RomanianLetter("M m", "meh", "mamă", "mother", "like 'm' in mother"),
        RomanianLetter("N n", "neh", "noapte", "night", "like 'n' in night"),
        RomanianLetter("O o", "oh", "om", "man", "like 'o' in go"),
        RomanianLetter("P p", "peh", "pâine", "bread", "like 'p' in pen"),
        RomanianLetter("Q q", "koo", "quiz", "quiz", "like 'q' in queen"),
        RomanianLetter("R r", "reh", "rău", "bad", "rolled 'r'"),
        RomanianLetter("S s", "seh", "soare", "sun", "like 's' in sun"),
        RomanianLetter("Ș ș", "sheh", "școală", "school", "like 'sh' in ship"),
        RomanianLetter("T t", "teh", "tată", "father", "like 't' in top"),
        RomanianLetter("Ț ț", "tseh", "țară", "country", "like 'ts' in cats"),
        RomanianLetter("U u", "oo", "urs", "bear", "like 'oo' in moon"),
        RomanianLetter("V v", "veh", "vânt", "wind", "like 'v' in van"),
        RomanianLetter("W w", "dublu veh", "weekend", "weekend", "like 'w' in water"),
        RomanianLetter("X x", "eeks", "xilofon", "xylophone", "like 'x' in box"),
        RomanianLetter("Y y", "igrec", "yoga", "yoga", "like 'y' in yes"),
        RomanianLetter("Z z", "zeh", "zar", "dice", "like 'z' in zoo")
    )
}
