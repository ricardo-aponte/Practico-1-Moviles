package com.example.practico1.Listas

import com.example.practico1.Models.PostComida

object Comidarepository {
    private val comidas = mapOf(
        "Pizza" to listOf(
            PostComida("Pizza", "https://cdn.bolivia.com/gastronomia/2011/08/25/pizza-margarita-3684.webp"),
            PostComida("Pizza", "https://images.cookforyourlife.org/wp-content/uploads/2015/08/Goat-Cheese-Onion-Spinach-Lemon-Pizza-2-1-e1676343552203.jpg"),
            PostComida("Pizza", "https://images.ctfassets.net/j8tkpy1gjhi5/5OvVmigx6VIUsyoKz1EHUs/b8173b7dcfbd6da341ce11bcebfa86ea/Salami-pizza-hero.jpg"),
            PostComida("Pizza", "https://www.clarin.com/img/2023/08/01/SL3EslnOA_1256x620__1.jpg")
        ),

        "Ceviche" to listOf(
            PostComida("Ceviche", "https://images.cookforyourlife.org/wp-content/uploads/2018/08/Shrimp-Ceviche-e1676418997526.jpg"),
            PostComida("Ceviche", "https://www.recetasnestle.com.ec/sites/default/files/styles/recipe_detail_desktop_new/public/srh_recipes/bbb31707c4bd37def6dd0ae89d42e085.webp?itok=1U9BUf6D"),
            PostComida("Ceviche", "https://www.elespectador.com/resizer/v2/2AVD5Z6Y2ZFWHETPQGCPLMNK4A.jpg?auth=82394bc07906097860918c7a77b6320dbba80a4b67cc293a909e810ae6941229&width=920&height=613&smart=true&quality=60"),
            PostComida("Ceviche", "https://keviniscooking.com/wp-content/uploads/2024/06/Shrimp-Ceviche-Ceviche-de-Camaron-square.jpg")
        ),
        "Hamburguesa" to listOf(
            PostComida("Hamburguesa", "https://images.pexels.com/photos/70497/pexels-photo-70497.jpeg"),
            PostComida("Hamburguesa", "https://images.unsplash.com/photo-1568901346375-23c9450c58cd?q=80&w=999&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D"),
            PostComida("Hamburguesa", "https://images.unsplash.com/photo-1572802419224-296b0aeee0d9?q=80&w=1115&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D"),
            PostComida("Hamburguesa", "https://images.unsplash.com/photo-1508736793122-f516e3ba5569?q=80&w=686&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D")
        ),
        "Tacos" to listOf(
            PostComida("Tacos", "https://images.pexels.com/photos/2336674/pexels-photo-2336674.jpeg"),
            PostComida("Tacos", "https://images.pexels.com/photos/4958777/pexels-photo-4958777.jpeg"),
            PostComida("Tacos", "https://images.pexels.com/photos/26842781/pexels-photo-26842781.jpeg"),
            PostComida("Tacos", "https://images.pexels.com/photos/12034452/pexels-photo-12034452.jpeg")
        ),
        "Sushi" to listOf(
            PostComida("Sushi", "https://cocinista.b-cdn.net/download/bancorecursos/recetas/receta-california-maki-rollito.jpg"),
            PostComida("Sushi", "https://editorialtelevisa.brightspotcdn.com/dims4/default/cfd9182/2147483647/strip/true/crop/672x672+264+0/resize/2000x2000!/format/webp/quality/90/?url=https%3A%2F%2Fk2-prod-editorial-televisa.s3.us-east-1.amazonaws.com%2Fbrightspot%2Fwp-content%2Fuploads%2F2021%2F07%2Fmini-sushi-de-panda.jpg"),
            PostComida("Sushi", "https://i0.wp.com/www.craftycookbook.com/wp-content/uploads/2024/03/img_4829-1.jpg?w=1600&ssl=1"),
            PostComida("Sushi", "https://asianinspirations.com.au/wp-content/uploads/2018/12/R01459_Easy-Sushi-Rolls-2-940x627.jpg")
        ),
        "Pasta" to listOf(
            PostComida("Pasta", "https://static01.nyt.com/images/2025/08/07/multimedia/JD-Corn-and-Parmesan-Pasta-whkq/JD-Corn-and-Parmesan-Pasta-whkq-jumbo.jpg?quality=75&auto=webp"),
            PostComida("Pasta", "https://www.pepperbowl.com/wp-content/uploads/2025/02/instant-pot-penne-pasta-serve.jpg"),
            PostComida("Pasta", "https://www.cocinadelirante.com/800x600/filters:format(webp):quality(75)/sites/default/files/images/2022/08/receta-pasta-carbonara-tradicional-sin-crema.jpg"),
            PostComida("Pasta", "https://assets.tmecosys.com/image/upload/t_web_rdp_recipe_584x480_1_5x/img/recipe/ras/Assets/658A0A74-039A-487C-A07A-CAAF61B4615D/Derivates/CEB0611B-A236-4CFD-A68E-BE5DE026367F.jpg")
        ),
        "Ensalada" to listOf(
            PostComida("Ensalada", "https://jameaperu.com/assets/images/ensalada-de-palta_800x534.webp"),
            PostComida("Ensalada", "https://danzadefogones.com/wp-content/uploads/2014/03/Ensalada-de-Lechuga-agucate-fresas-cebolleta-y-semillas-danzadefogones.com_.jpg"),
            PostComida("Ensalada", "https://www.kikkoman.es/fileadmin/_processed_/4/f/csm_864-recipe-page-mango-and-carrot-salad_desktop_68ba5020fa.webp"),
            PostComida("Ensalada", "https://www.pequerecetas.com/wp-content/uploads/2020/07/ensalada-cobb-receta.jpg")
        ),
        "Postres" to listOf(
            PostComida("Postres", "https://anticaromacalpe.es/wp-content/uploads/2020/09/tiramisu.jpg"),
            PostComida("Postres", "https://www.infobae.com/resizer/v2/XE6QYIAMY5FAJJRLMKB5ETZKKU.jpg?auth=ab82cfddfb41e79275c499ddc15a1993a3a70c08005d71ea5376d288feec83ed&smart=true&width=992&height=556&quality=85"),
            PostComida("Postres", "https://media.scoolinary.app/blog/images/2021/01/flan-scoolinary1.jpg"),
            PostComida("Postres", "https://www.recetasnestlecam.com/sites/default/files/styles/crop_article_banner_desktop_nes/public/2023-03/postre-en-vaso-dulce-leche.jpg.webp?itok=ATewcWHn")
        ),
        "Comida China" to listOf(
            PostComida("Comida China", "https://cdn.sanity.io/images/ph1nl998/production/6f9f3a893db52f051b4c9264b62d90981cab0851-1200x720.jpg?fit=fill&auto=format"),
            PostComida("Comida China", "https://www.cocinadelirante.com/800x600/filters:format(webp):quality(75)/sites/default/files/images/2024/11/chop-suey-vegetales.jpg"),
            PostComida("Comida China", "https://cocinista.b-cdn.net/download/bancorecursos/recetas/receta-pollo-naranja-chino.jpg"),
            PostComida("Comida China", "https://editorialtelevisa.brightspotcdn.com/dims4/default/94f964b/2147483647/strip/true/crop/700x700+250+0/resize/2000x2000!/format/webp/quality/90/?url=https%3A%2F%2Fk2-prod-editorial-televisa.s3.us-east-1.amazonaws.com%2Fbrightspot%2F84%2F13%2Fd2f7fcdf4bef903d6cc54d1e947f%2Frecetas-comida-china.jpg")
        ),

        "Asado" to listOf(
            PostComida("Asado", "https://blog.amigofoods.com/wp-content/uploads/2019/04/argentinian-asado-chimichurri.jpg"),
            PostComida("Asado", "https://preview.redd.it/uzpax2lfyp881.jpg?width=1080&crop=smart&auto=webp&s=7f0caf91a8b9716ab7019fec6e23b56cd9f1afaa"),
            PostComida("Asado", "https://media.vogue.mx/photos/653192924eca207f85d0c0f2/master/w_1600,c_limit/asado-argentino-2.jpg"),
            PostComida("Asado", "https://fmfull.com.ar/wp-content/uploads/2023/03/asado-678x381.jpg")
        )
    )


    fun getTiposComida(): List<String> = comidas.keys.toList()

    fun getImagenes(tipo: String): List<PostComida> = comidas[tipo] ?: emptyList()
}