package com.example.zd3_2_nabrodovna.data

enum class MovieChannel(
    val titleRes: Int,
    val seedTitles: List<String>
) {
    ACTION(
        titleRes = com.example.zd3_2_nabrodovna.R.string.genre_action,
        seedTitles = listOf(
            "John Wick",
            "Mad Max: Fury Road",
            "Die Hard",
            "Gladiator",
            "Top Gun: Maverick",
            "The Dark Knight",
            "Mission: Impossible",
            "Casino Royale",
            "Terminator 2: Judgment Day",
            "The Raid",
            "Edge of Tomorrow",
            "300",
            "The Equalizer",
            "Taken",
            "Speed",
            "Predator",
            "Rambo",
            "The Expendables"
        )
    ),
    COMEDY(
        titleRes = com.example.zd3_2_nabrodovna.R.string.genre_comedy,
        seedTitles = listOf(
            "Home Alone",
            "The Mask",
            "Ghostbusters",
            "Jumanji",
            "Bruce Almighty",
            "The Grand Budapest Hotel",
            "Yes Man",
            "Liar Liar",
            "Ace Ventura: Pet Detective",
            "Mean Girls",
            "The Hangover",
            "We're the Millers",
            "School of Rock",
            "Night at the Museum",
            "Groundhog Day",
            "Crazy Rich Asians",
            "The Intern",
            "Free Guy"
        )
    ),
    SCI_FI(
        titleRes = com.example.zd3_2_nabrodovna.R.string.genre_scifi,
        seedTitles = listOf(
            "Interstellar",
            "The Matrix",
            "Avatar",
            "Inception",
            "Dune",
            "Blade Runner 2049",
            "Arrival",
            "The Martian",
            "Star Wars",
            "Guardians of the Galaxy",
            "Minority Report",
            "Ex Machina",
            "Oblivion",
            "Ready Player One",
            "Passengers",
            "Elysium",
            "Looper",
            "I, Robot"
        )
    ),
    DRAMA(
        titleRes = com.example.zd3_2_nabrodovna.R.string.genre_drama,
        seedTitles = listOf(
            "Forrest Gump",
            "Whiplash",
            "Green Book",
            "The Shawshank Redemption",
            "A Beautiful Mind",
            "The Pursuit of Happyness",
            "The Social Network",
            "The King's Speech",
            "The Theory of Everything",
            "The Imitation Game",
            "Fight Club",
            "The Green Mile",
            "A Star Is Born",
            "The Pianist",
            "Good Will Hunting",
            "The Truman Show",
            "The Blind Side",
            "Spotlight"
        )
    )
}
