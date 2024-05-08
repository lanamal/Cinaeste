package com.example.cinaeste

fun getFavoriteMovies(): List<Movie> {
    return listOf(
        Movie(1,"Pride and prejudice",
            "Sparks fly when spirited Elizabeth Bennet meets single, rich, and proud  Mr. Darcy. But Mr. Darcy reluctantly finds himself falling in love with a woman beneath his class. Can each overcome their own pride and prejudice?",
            "16.02.2005.","https://www.imdb.com/title/tt0414387/",
            "drama", "https://www.imdb.com/title/tt0414387/", "https://www.imdb.com/title/tt0414387/"),
        Movie(2,"Titanic",
            "84 years later, a 100 year-old woman named Rose DeWitt Bukater tells the story about her life set in April 10th 1912, on a ship called Titanic when young Rose boards the departing ship. Meanwhile, a drifter and artist named Jack Dawson and his best friend Fabrizio De Rossi win third-class tickets to the ship in a game. And she explains the whole story from departure until the death of Titanic on its first and last voyage April 15th, 1912 at 2:20 in the morning.",
            "19.12.1997.","https://www.imdb.com/title/tt0120338/",
            "adventure", "https://www.imdb.com/title/tt0414387/", "https://www.imdb.com/title/tt0414387/"),
        Movie(3,"Romeo + Juliet",
            "A modern twisted version of William Shakespeare's play about two young people from opposite families who fall in love in secret.",
            "27.10.1996.","https://www.imdb.com/title/tt0117509/",
            "romance", "https://www.imdb.com/title/tt0414387/", "https://www.imdb.com/title/tt0414387/"),
        Movie(4,"Parasite",
            "This is a movie about a class struggle in South Korea, like what movie Us attempts to do but done properly. It is a stark reminder of what true living standards for most South Koreans look like, and its realism is very painful.",
            "08.11.2019.","https://www.imdb.com/title/tt6751668/",
            "drama", "https://www.imdb.com/title/tt0414387/", "https://www.imdb.com/title/tt0414387/")
    )
}
fun getRecentMovies(): List<Movie> {
    return listOf(
        Movie(1,"Furiosa: A Mad Max Saga",
            "The origin story of renegade warrior Furiosa before her encounter and teamup with Mad Max.",
            "24.05.2024.","https://www.imdb.com/title/tt12037194",
            "action", "https://www.imdb.com/title/tt12037194", "https://www.imdb.com/title/tt12037194"),
        Movie(2,"The Silencing",
            "A reformed hunter living in isolation on a wildlife sanctuary becomes involved in a deadly game of cat and mouse when he and the local Sheriff set out to track a vicious killer who may have kidnapped his daughter years ago.",
            "14.08.2020.","https://www.imdb.com/title/tt7149730/",
            "crime", "https://www.imdb.com/title/tt12037194", "https://www.imdb.com/title/tt12037194"),
        Movie(3,"Semper Fi",
            "A police officer who serves in the Marine Corps Reserves is faced with an ethical dilemma when it comes to helping his brother in prison.",
            "04.10.2019.","https://www.imdb.com/title/tt7042838/",
            "thriller", "https://www.imdb.com/title/tt12037194", "https://www.imdb.com/title/tt12037194"),
        Movie(4,"The Beauty Inside",
            "A South Korean has a different person's body, changing every morning to a body borrowed for a day - man, woman, old, child and sometimes a foreigner. He works as furniture designer. He loves a girl. She loves him for the beauty inside.",
            "20.08.2015.","https://www.imdb.com/title/tt4273886/",
            "comedy", "https://www.imdb.com/title/tt12037194", "https://www.imdb.com/title/tt12037194"),
    )
}

fun getMovieActors():Map<String,List<String>>{
    return mapOf<String,List<String>>("Parasite" to listOf("Song Kang-ho","Lee Sun-kyun","Cho Yeo-jeong","Choi Woo-sik","Park So-dam"),"Pride and prejudice" to listOf("Keira Knightley","Talulah Riley","Rosamund Pike"))
}

fun getSimilarMovies():Map<String,List<String>>{
    return mapOf<String,List<String>>("Parasite" to listOf("Ballerina","Call","Unlocked"),"Pride and prejudice" to listOf("Breathe","The Notebook","Little Women"))
}