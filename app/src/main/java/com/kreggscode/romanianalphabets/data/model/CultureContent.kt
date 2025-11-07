package com.kreggscode.romanianalphabets.data.model

data class CultureSection(
    val title: String,
    val content: String,
    val icon: String
)

object RomanianCulture {
    val sections = listOf(
        CultureSection(
            title = "History",
            content = """
                Romania has a rich history spanning over 2,000 years. The country was formed in 1859 through the union of Moldavia and Wallachia, with Transylvania joining in 1918.
                
                • Ancient Dacia was conquered by the Roman Empire in 106 AD
                • The Romanian language evolved from Latin
                • Medieval period saw the rise of legendary rulers like Vlad the Impaler
                • Romania became a kingdom in 1881
                • Communist era (1947-1989) ended with the Revolution
                • Joined the European Union in 2007
            """.trimIndent(),
            icon = "history"
        ),
        CultureSection(
            title = "Cuisine",
            content = """
                Romanian cuisine is a delicious blend of Balkan, Turkish, and Hungarian influences.
                
                Popular dishes:
                • Sarmale - Cabbage rolls stuffed with meat and rice
                • Mămăligă - Traditional polenta
                • Mici - Grilled ground meat rolls
                • Ciorbă - Sour soup varieties
                • Papanași - Fried doughnuts with cheese and jam
                • Cozonac - Sweet bread with nuts or Turkish delight
                
                Romanian wine has a 6,000-year tradition!
            """.trimIndent(),
            icon = "restaurant"
        ),
        CultureSection(
            title = "Traditions",
            content = """
                Romanian traditions are deeply rooted in folklore and Orthodox Christianity.
                
                • Mărțișor (March 1st) - Spring celebration with red and white tokens
                • Easter - Most important religious holiday with painted eggs
                • Christmas carols (Colinde) sung door-to-door
                • Traditional folk dances like Hora
                • Handcrafted pottery and embroidery
                • Dracula legend from Transylvania
                • Beautiful painted monasteries in Bucovina
            """.trimIndent(),
            icon = "celebration"
        ),
        CultureSection(
            title = "Famous Romanians",
            content = """
                Romania has produced many notable figures in arts, science, and sports.
                
                • Constantin Brâncuși - Pioneering sculptor
                • George Enescu - Renowned composer and violinist
                • Nadia Comăneci - First gymnast to score perfect 10
                • Elie Wiesel - Nobel Peace Prize winner
                • Mircea Eliade - Historian of religion
                • Emil Cioran - Philosopher
                • Simona Halep - Tennis champion
            """.trimIndent(),
            icon = "star"
        ),
        CultureSection(
            title = "Language",
            content = """
                Romanian is a Romance language, the only one in Eastern Europe.
                
                Key features:
                • Evolved from Latin (like French, Spanish, Italian)
                • Uses Latin alphabet with special characters: ă, â, î, ș, ț
                • Influenced by Slavic, Greek, Turkish, and Hungarian
                • Spoken by ~24 million people worldwide
                • Official language of Romania and Moldova
                • Three main dialects: Daco-Romanian, Aromanian, Megleno-Romanian
                
                Fun fact: 77% of Romanian vocabulary comes from Latin!
            """.trimIndent(),
            icon = "language"
        )
    )
}
