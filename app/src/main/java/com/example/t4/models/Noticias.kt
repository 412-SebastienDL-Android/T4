package com.example.t4.models

data class Noticias(
    val title: String,
    val date: String,
    val imageUrl: String
)

val NotciasDesList = listOf(
    Noticias(
        title = "El presidente de EE.UU. no muestra signos de arrepentimiento...",
        date = "febrero 08 - 2024",
        imageUrl = ""
    ),
    Noticias(
        title = "Bañarse en la piscina del desierto de Cleopatra",
        date = "febrero 09 - 2024",
        imageUrl = ""
    ),
    Noticias(
        title = "Gigantes tecnológicos anuncian nueva era de inteligencia artificial",
        date = "febrero 10 - 2024",
        imageUrl = ""
    ),
    Noticias(
        title = "El rover de Marte envía nueva señal",
        date = "feb 11",
        imageUrl = ""
    )
)

val NoticiasMundoList = listOf(
    Noticias(
        title = "El presidente de EE.UU. no muestra signos de arrepentimiento...",
        date = "feb 08",
        imageUrl = "https://images.unsplash.com/photo-1555848962-6e79363ec58f?w=400&fit=crop"
    ),
    Noticias(
        title = "Bañarse en la piscina del desierto de Cleopatra",
        date = "feb 09",
        imageUrl = "https://images.unsplash.com/photo-1539768942893-daf53e448371?w=400&fit=crop"
    ),
    Noticias(
        title = "Gigantes tecnológicos",
        date = "feb 10",
        imageUrl = "https://images.unsplash.com/photo-1677442135703-1787eea5ce01?w=400&fit=crop"
    ),
    Noticias(
        title = "El rover de Marte envía nueva señal",
        date = "feb 11",
        imageUrl = "https://images.unsplash.com/photo-1614728894747-a83421e2b9c9?w=400&fit=crop"
    )
)