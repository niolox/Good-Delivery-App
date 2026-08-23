package com.example.data

import com.example.R
import com.example.model.MenuItem
import com.example.model.Restaurant

object MockDeliveryData {

    val sampleRestaurants: List<Restaurant> = listOf(
        Restaurant(
            id = "rest_1",
            name = "Pizzeria Napoli Bella",
            imageRes = R.drawable.pizza_hero_1787463891135,
            cuisine = "Pizza & Italienisch",
            rating = 4.8,
            reviewCount = 482,
            deliveryTimeMin = 25,
            deliveryFee = 0.0,
            minOrderValue = 15.0,
            categories = listOf("Beliebt", "Pizza", "Pasta", "Salate", "Desserts", "Getränke"),
            address = "Kastanienallee 18, 10435 Berlin",
            promoBadge = "Kostenlose Lieferung",
            menuItems = listOf(
                MenuItem(
                    id = "nap_1",
                    restaurantId = "rest_1",
                    name = "Pizza Margherita D.O.P.",
                    description = "San Marzano Tomaten, Fior di Latte Mozzarella, frisches Basilikum, extra natives Olivenöl",
                    price = 10.50,
                    category = "Pizza",
                    isPopular = true,
                    isVegetarian = true,
                    imageRes = R.drawable.pizza_hero_1787463891135
                ),
                MenuItem(
                    id = "nap_2",
                    restaurantId = "rest_1",
                    name = "Pizza Diavola Piccante",
                    description = "Würzige kalabrische Spianata Salami, Chiliöl, Mozzarella, fruchtige Tomatensauce",
                    price = 12.90,
                    category = "Pizza",
                    isPopular = true,
                    isSpicy = true,
                    imageRes = R.drawable.pizza_hero_1787463891135
                ),
                MenuItem(
                    id = "nap_3",
                    restaurantId = "rest_1",
                    name = "Pizza Parma & Rucola",
                    description = "Original 24 Monate gereifter Parmaschinken, Rucola, gehobelter Parmesan, Mozzarella",
                    price = 14.50,
                    category = "Pizza",
                    isPopular = true,
                    imageRes = R.drawable.pizza_hero_1787463891135
                ),
                MenuItem(
                    id = "nap_4",
                    restaurantId = "rest_1",
                    name = "Pizza Quattro Formaggi",
                    description = "Fior di Latte, kräftiger Gorgonzola D.O.P., milder Fontina und feiner Parmesan",
                    price = 13.50,
                    category = "Pizza",
                    isVegetarian = true
                ),
                MenuItem(
                    id = "nap_5",
                    restaurantId = "rest_1",
                    name = "Pizza Tartufata",
                    description = "Schwarze Trüffelcreme, braune Champignons, Büffelmozzarella, Thymian",
                    price = 15.90,
                    category = "Pizza",
                    isVegetarian = true
                ),
                MenuItem(
                    id = "nap_6",
                    restaurantId = "rest_1",
                    name = "Spaghetti Carbonara Tradizionale",
                    description = "Knuspriger Guanciale, frisches Eigelb, gereifter Pecorino Romano, frisch gemahlener Pfeffer (ohne Sahne)",
                    price = 13.90,
                    category = "Pasta",
                    isPopular = true
                ),
                MenuItem(
                    id = "nap_7",
                    restaurantId = "rest_1",
                    name = "Penne all'Arrabbiata",
                    description = "Fruchtige Tomatensauce, frischer Knoblauch, Peperoncino, Petersilie",
                    price = 11.50,
                    category = "Pasta",
                    isVegetarian = true,
                    isSpicy = true
                ),
                MenuItem(
                    id = "nap_8",
                    restaurantId = "rest_1",
                    name = "Lasagne al Forno",
                    description = "Hausgemachte Schichten mit Rindfleisch-Bolognese, Béchamelsauce und Parmesan überbacken",
                    price = 13.00,
                    category = "Pasta"
                ),
                MenuItem(
                    id = "nap_9",
                    restaurantId = "rest_1",
                    name = "Insalata Mista Grande",
                    description = "Bunter Blattsalat, Kirschtomaten, Gurken, Oliven, Balsamico-Dressing",
                    price = 7.50,
                    category = "Salate",
                    isVegetarian = true
                ),
                MenuItem(
                    id = "nap_10",
                    restaurantId = "rest_1",
                    name = "Burrata Pugliese",
                    description = "Cremige Burrata auf marinierten Ochsenherztomaten mit Pesto Genovese",
                    price = 9.90,
                    category = "Salate",
                    isVegetarian = true
                ),
                MenuItem(
                    id = "nap_11",
                    restaurantId = "rest_1",
                    name = "Original Tiramisù della Casa",
                    description = "Löffelbiskuits in Espresso und Amaretto getränkt, Mascarponecreme, Kakao",
                    price = 5.90,
                    category = "Desserts",
                    isPopular = true
                ),
                MenuItem(
                    id = "nap_12",
                    restaurantId = "rest_1",
                    name = "Panna Cotta mit Himbeerspiegel",
                    description = "Feine Vanille-Sahnecreme mit fruchtigem hausgemachtem Himbeerpüree",
                    price = 5.50,
                    category = "Desserts"
                ),
                MenuItem(
                    id = "nap_13",
                    restaurantId = "rest_1",
                    name = "San Pellegrino 0.5l",
                    description = "Italienisches Mineralwasser mit Kohlensäure",
                    price = 3.20,
                    category = "Getränke"
                ),
                MenuItem(
                    id = "nap_14",
                    restaurantId = "rest_1",
                    name = "Coca-Cola 0.33l",
                    description = "Erfrischende Cola in der Glasflasche",
                    price = 2.90,
                    category = "Getränke"
                )
            )
        ),
        Restaurant(
            id = "rest_2",
            name = "Burger Brothers BBQ",
            imageRes = R.drawable.burger_hero_1787463905039,
            cuisine = "Burger & American",
            rating = 4.9,
            reviewCount = 640,
            deliveryTimeMin = 30,
            deliveryFee = 1.99,
            minOrderValue = 12.0,
            categories = listOf("Beliebt", "Burger", "Smash Burger", "Sides & Fries", "Shakes", "Getränke"),
            address = "Torstraße 99, 10119 Berlin",
            promoBadge = "Top bewertet",
            menuItems = listOf(
                MenuItem(
                    id = "bb_1",
                    restaurantId = "rest_2",
                    name = "Smokey Bacon BBQ Burger",
                    description = "180g Black Angus Beef, knuspriger Bacon, Cheddar, geröstete Zwiebeln, hausgemachte BBQ-Rauch-Sauce im Brioche Bun",
                    price = 12.90,
                    category = "Burger",
                    isPopular = true,
                    imageRes = R.drawable.burger_hero_1787463905039
                ),
                MenuItem(
                    id = "bb_2",
                    restaurantId = "rest_2",
                    name = "Double Cheese Smashed",
                    description = "2x 90g knusprig gepresstes Rindfleisch, doppelter American Cheese, Essiggurken, Senf & Ketchup",
                    price = 11.50,
                    category = "Smash Burger",
                    isPopular = true,
                    imageRes = R.drawable.burger_hero_1787463905039
                ),
                MenuItem(
                    id = "bb_3",
                    restaurantId = "rest_2",
                    name = "Crispy Truffle Burger",
                    description = "180g Angus Patty, Schweizer Emmentaler, Trüffel-Mayonnaise, Rucola, gebratene Pilze",
                    price = 14.20,
                    category = "Burger",
                    imageRes = R.drawable.burger_hero_1787463905039
                ),
                MenuItem(
                    id = "bb_4",
                    restaurantId = "rest_2",
                    name = "Plant-Based Avocado Crunch",
                    description = "Saftiges Beyond Meat Patty, frische Guacamole, veganer Cheddar, Tomatensalsa, Babyspinat",
                    price = 13.50,
                    category = "Burger",
                    isVegetarian = true
                ),
                MenuItem(
                    id = "bb_5",
                    restaurantId = "rest_2",
                    name = "Spicy Jalapeño Inferno",
                    description = "Rindfleischpatty, scharfe Jalapeños, Chipotle-Chili-Cheese-Sauce, Habanero-Dust",
                    price = 12.50,
                    category = "Burger",
                    isSpicy = true
                ),
                MenuItem(
                    id = "bb_6",
                    restaurantId = "rest_2",
                    name = "Crunchy Sweet Potato Fries",
                    description = "Extra knusprige Süßkartoffelpommes mit Meersalz und Trüffel-Dip",
                    price = 5.20,
                    category = "Sides & Fries",
                    isPopular = true,
                    isVegetarian = true
                ),
                MenuItem(
                    id = "bb_7",
                    restaurantId = "rest_2",
                    name = "Chili Cheese Fries",
                    description = "Goldgelbe Pommes frites überbacken mit warmer Käsesauce, Jalapeños und Rinderhack",
                    price = 6.90,
                    category = "Sides & Fries",
                    isSpicy = true
                ),
                MenuItem(
                    id = "bb_8",
                    restaurantId = "rest_2",
                    name = "Crispy Onion Rings",
                    description = "8x gebackene Zwiebelringe im Bierteig mit BBQ-Dip",
                    price = 4.80,
                    category = "Sides & Fries",
                    isVegetarian = true
                ),
                MenuItem(
                    id = "bb_9",
                    restaurantId = "rest_2",
                    name = "Salted Caramel Shake",
                    description = "Cremiger Milchshake mit gesalzenem Karamell, Schlagsahne und Keksbröseln",
                    price = 5.50,
                    category = "Shakes",
                    isPopular = true
                ),
                MenuItem(
                    id = "bb_10",
                    restaurantId = "rest_2",
                    name = "Schoko Fudge Shake",
                    description = "Dunkle belgische Schokolade, Brownie-Stücke, frische Bio-Milch",
                    price = 5.50,
                    category = "Shakes"
                ),
                MenuItem(
                    id = "bb_11",
                    restaurantId = "rest_2",
                    name = "Fritz-Kola 0.33l",
                    description = "Viel Koffein, herber Geschmack",
                    price = 2.80,
                    category = "Getränke"
                )
            )
        ),
        Restaurant(
            id = "rest_3",
            name = "Sushi Tokyo Master",
            imageRes = R.drawable.sushi_hero_1787463918181,
            cuisine = "Sushi & Japanisch",
            rating = 4.9,
            reviewCount = 520,
            deliveryTimeMin = 35,
            deliveryFee = 2.49,
            minOrderValue = 20.0,
            categories = listOf("Beliebt", "Sushi Sets", "Inside Out Rolls", "Nigiri & Sashimi", "Bowls", "Getränke"),
            address = "Oranienburger Str. 32, 10117 Berlin",
            promoBadge = "Empfehlung",
            menuItems = listOf(
                MenuItem(
                    id = "su_1",
                    restaurantId = "rest_3",
                    name = "Tokyo Deluxe Platte (24 Stk.)",
                    description = "8x Salmon Inside Out, 6x Tuna Maki, 4x Lachs Nigiri, 6x Crunchy Ebi Roll, Wasabi & Ingwer",
                    price = 26.50,
                    category = "Sushi Sets",
                    isPopular = true,
                    imageRes = R.drawable.sushi_hero_1787463918181
                ),
                MenuItem(
                    id = "su_2",
                    restaurantId = "rest_3",
                    name = "Crunchy Tiger Roll (8 Stk.)",
                    description = "Tempura Garnele, Avocado, Frischkäse, außen knusprig gebacken mit Unagi-Sauce und Sesam",
                    price = 12.90,
                    category = "Inside Out Rolls",
                    isPopular = true,
                    imageRes = R.drawable.sushi_hero_1787463918181
                ),
                MenuItem(
                    id = "su_3",
                    restaurantId = "rest_3",
                    name = "Salmon Volcano Bowl",
                    description = "Norwegischer Lachs, Edamame, Wakame-Algensalat, Mango, Avocado, Sushi-Reis, Ponzu-Dressing",
                    price = 14.50,
                    category = "Bowls",
                    isPopular = true
                ),
                MenuItem(
                    id = "su_4",
                    restaurantId = "rest_3",
                    name = "Vegan Green Garden Roll (8 Stk.)",
                    description = "Spargel im Tempurateig, Gurke, Mango, getoppt mit Avocadoscheiben und Teriyaki-Sauce",
                    price = 10.90,
                    category = "Inside Out Rolls",
                    isVegetarian = true
                ),
                MenuItem(
                    id = "su_5",
                    restaurantId = "rest_3",
                    name = "Sashimi Mix Groß",
                    description = "6x Lachs, 6x Gelbflossen-Thunfisch in Sashimi-Schnittqualität mit Daikon-Rettich",
                    price = 22.00,
                    category = "Nigiri & Sashimi"
                ),
                MenuItem(
                    id = "su_6",
                    restaurantId = "rest_3",
                    name = "Warmes Edamame mit Meersalz",
                    description = "Gedämpfte japanische Sojabohnen mit grobem Meersalz",
                    price = 4.90,
                    category = "Bowls",
                    isVegetarian = true
                ),
                MenuItem(
                    id = "su_7",
                    restaurantId = "rest_3",
                    name = "Gyoza mit Hähnchen & Gemüse (6 Stk.)",
                    description = "Gebratene japanische Teigtaschen serviert mit Sesam-Dip",
                    price = 6.50,
                    category = "Bowls"
                ),
                MenuItem(
                    id = "su_8",
                    restaurantId = "rest_3",
                    name = "Miso Suppe Tradizionale",
                    description = "Sojabohnenpaste mit Seidentofu, Wakame-Algen und Frühlingszwiebeln",
                    price = 3.90,
                    category = "Bowls",
                    isVegetarian = true
                ),
                MenuItem(
                    id = "su_9",
                    restaurantId = "rest_3",
                    name = "Mochi Eis Mix (3 Stk.)",
                    description = "Reisküchlein gefüllt mit Matcha-, Mango- und Schwarzer Sesam-Eiscreme",
                    price = 5.90,
                    category = "Bowls",
                    isVegetarian = true
                ),
                MenuItem(
                    id = "su_10",
                    restaurantId = "rest_3",
                    name = "Japanischer Grüner Eistee 0.5l",
                    description = "Ungesüßter frisch aufgebrühter Sencha Tee, gekühlt",
                    price = 3.50,
                    category = "Getränke"
                )
            )
        ),
        Restaurant(
            id = "rest_4",
            name = "Asia Wok & Curry House",
            imageRes = R.drawable.pizza_hero_1787463891135,
            cuisine = "Asiatisch & Curry",
            rating = 4.7,
            reviewCount = 390,
            deliveryTimeMin = 25,
            deliveryFee = 1.49,
            minOrderValue = 10.0,
            categories = listOf("Beliebt", "Curry", "Gebratene Nudeln", "Wok Specials", "Vorspeisen", "Getränke"),
            address = "Brunnenstraße 45, 10115 Berlin",
            promoBadge = "Schnellste Lieferung",
            menuItems = listOf(
                MenuItem(
                    id = "aw_1",
                    restaurantId = "rest_4",
                    name = "Rotes Thai Kokos-Curry mit Ente",
                    description = "Knusprig gebackene Ente, Bambussprossen, Zucchini, Paprika, Thai-Basilikum und Duftreis",
                    price = 14.50,
                    category = "Curry",
                    isPopular = true,
                    isSpicy = true
                ),
                MenuItem(
                    id = "aw_2",
                    restaurantId = "rest_4",
                    name = "Gebratene Nudeln mit Huhn & Gemüse",
                    description = "Frische Eiernudeln aus dem Wok mit zartem Hühnerfleisch, Sojasprossen und Ei",
                    price = 10.90,
                    category = "Gebratene Nudeln",
                    isPopular = true
                ),
                MenuItem(
                    id = "aw_3",
                    restaurantId = "rest_4",
                    name = "Gelbes Mango-Curry mit Tofu",
                    description = "Cremige Kokosmilch, frische Mangostücke, Brokkoli, Karotten, Tofu und Jasminreis",
                    price = 12.00,
                    category = "Curry",
                    isVegetarian = true
                ),
                MenuItem(
                    id = "aw_4",
                    restaurantId = "rest_4",
                    name = "Pad Thai mit Garnelen",
                    description = "Klassische thailändische Reisbandnudeln mit Riesen-Garnelen, Erdnüssen, Limette und Tofu",
                    price = 13.90,
                    category = "Wok Specials",
                    isPopular = true
                ),
                MenuItem(
                    id = "aw_5",
                    restaurantId = "rest_4",
                    name = "Frühlingsrollen vegetarisch (8 Stk.)",
                    description = "Knusprig gebacken mit süß-saurer Dip-Sauce",
                    price = 4.50,
                    category = "Vorspeisen",
                    isVegetarian = true
                ),
                MenuItem(
                    id = "aw_6",
                    restaurantId = "rest_4",
                    name = "Tom Kha Gai Suppe",
                    description = "Würzige Kokosnusssuppe mit Hähnchenbrust, Galgant, Zitronengras und Champignons",
                    price = 5.50,
                    category = "Vorspeisen",
                    isSpicy = true
                ),
                MenuItem(
                    id = "aw_7",
                    restaurantId = "rest_4",
                    name = "Gebackene Banane mit Honig & Sesam",
                    description = "Klassisches asiatisches Dessert mit warmem Honig",
                    price = 4.20,
                    category = "Wok Specials",
                    isVegetarian = true
                ),
                MenuItem(
                    id = "aw_8",
                    restaurantId = "rest_4",
                    name = "Mango Lassi 0.4l",
                    description = "Cremiges indisches Joghurtgetränk mit indischem Mangofruchtfleisch",
                    price = 3.90,
                    category = "Getränke",
                    isPopular = true
                )
            )
        ),
        Restaurant(
            id = "rest_5",
            name = "Döner Deluxe & Grill Palast",
            imageRes = R.drawable.burger_hero_1787463905039,
            cuisine = "Döner & Türkisch",
            rating = 4.8,
            reviewCount = 780,
            deliveryTimeMin = 20,
            deliveryFee = 0.0,
            minOrderValue = 10.0,
            categories = listOf("Beliebt", "Döner & Dürüm", "Grillteller", "Pide", "Beilagen", "Getränke"),
            address = "Karl-Marx-Straße 112, 12043 Berlin",
            promoBadge = "Kostenlose Lieferung",
            menuItems = listOf(
                MenuItem(
                    id = "dd_1",
                    restaurantId = "rest_5",
                    name = "Deluxe Döner Kebab im knusprigen Fladenbrot",
                    description = "100% Kalbfleisch vom Spieß, Eisbergsalat, Tomate, Gurke, Rotkohl, Kräuter- & Knoblauchsauce, Schafskäse",
                    price = 8.50,
                    category = "Döner & Dürüm",
                    isPopular = true
                ),
                MenuItem(
                    id = "dd_2",
                    restaurantId = "rest_5",
                    name = "Dürüm Döner Spezial (gerollt)",
                    description = "Frisch gebackener Yufka-Teigfladen gefüllt mit saftigem Kalbfleisch, Salat und Cocktailsauce",
                    price = 9.20,
                    category = "Döner & Dürüm",
                    isPopular = true
                ),
                MenuItem(
                    id = "dd_3",
                    restaurantId = "rest_5",
                    name = "Dönerteller mit Pommes & Salat",
                    description = "Große Portion Kalb-Dönerfleisch serviert mit knusprigen Pommes, gemischtem Salat und 2 Saucen nach Wahl",
                    price = 13.50,
                    category = "Grillteller",
                    isPopular = true
                ),
                MenuItem(
                    id = "dd_4",
                    restaurantId = "rest_5",
                    name = "Adana Kebap Spieß vom Holzkohlegrill",
                    description = "Würziges Lamm- und Rinderhack am Spieß gegrillt, serviert mit gegrillter Peperoni, Fladenbrot und Bulgur",
                    price = 15.00,
                    category = "Grillteller",
                    isSpicy = true
                ),
                MenuItem(
                    id = "dd_5",
                    restaurantId = "rest_5",
                    name = "Pide mit Sucuk & Weichkäse",
                    description = "Traditionelles türkisches Teigschiffchen gefüllt mit kräftiger Knoblauchwurst und Käse",
                    price = 10.50,
                    category = "Pide"
                ),
                MenuItem(
                    id = "dd_6",
                    restaurantId = "rest_5",
                    name = "Halloumi im Fladenbrot (Veggie)",
                    description = "Gegrillter zypriotischer Quietschkäse, frischer Salat, Rucola, Sesam-Sauce",
                    price = 8.00,
                    category = "Döner & Dürüm",
                    isVegetarian = true
                ),
                MenuItem(
                    id = "dd_7",
                    restaurantId = "rest_5",
                    name = "Hausgemachte Baklava (4 Stk.)",
                    description = "Blätterteig gefüllt mit gehackten Pistazien in Zuckersirup",
                    price = 4.90,
                    category = "Beilagen",
                    isVegetarian = true
                ),
                MenuItem(
                    id = "dd_8",
                    restaurantId = "rest_5",
                    name = "Ayran 0.25l",
                    description = "Erfrischendes türkisches Joghurtgetränk",
                    price = 2.00,
                    category = "Getränke"
                )
            )
        ),
        Restaurant(
            id = "rest_6",
            name = "Taco Loco Mexican Cantina",
            imageRes = R.drawable.sushi_hero_1787463918181,
            cuisine = "Mexikanisch & Tacos",
            rating = 4.6,
            reviewCount = 310,
            deliveryTimeMin = 30,
            deliveryFee = 1.99,
            minOrderValue = 15.0,
            categories = listOf("Beliebt", "Tacos", "Burritos", "Quesadillas", "Nachos", "Getränke"),
            address = "Schönhauser Allee 80, 10439 Berlin",
            menuItems = listOf(
                MenuItem(
                    id = "tl_1",
                    restaurantId = "rest_6",
                    name = "Birria Beef Tacos (3 Stk.)",
                    description = "Geschmortes mexikanisches Rindfleisch in Maistortillas, Koriander, Zwiebeln, serviert mit herzhafter Consomé-Tunkbrühe",
                    price = 14.90,
                    category = "Tacos",
                    isPopular = true,
                    isSpicy = true
                ),
                MenuItem(
                    id = "tl_2",
                    restaurantId = "rest_6",
                    name = "Burrito Supreme Barbacoa",
                    description = "Große Weizentortilla gerollt mit Rindfleisch, Koriander-Limetten-Reis, schwarzen Bohnen, Käse, Sauerrahm und Pico de Gallo",
                    price = 13.50,
                    category = "Burritos",
                    isPopular = true
                ),
                MenuItem(
                    id = "tl_3",
                    restaurantId = "rest_6",
                    name = "Quesadilla con Pollo & Guacamole",
                    description = "Gegrillte Tortilla gefüllt mit zartem Hähnchen, geschmolzenem Oaxaca-Käse, serviert mit frischer Guacamole",
                    price = 11.90,
                    category = "Quesadillas"
                ),
                MenuItem(
                    id = "tl_4",
                    restaurantId = "rest_6",
                    name = "Nachos Grande mit warmem Käse & Jalapeños",
                    description = "Knusprige Maistortilla-Chips mit warmer Jalapeño-Käsesauce, Bohnenmus und Sour Cream",
                    price = 7.90,
                    category = "Nachos",
                    isVegetarian = true
                ),
                MenuItem(
                    id = "tl_5",
                    restaurantId = "rest_6",
                    name = "Churros mit Dulce de Leche (5 Stk.)",
                    description = "Frittiertes Brandteiggebäck in Zimtzucker gewälzt mit warmer Karamell-Dip-Sauce",
                    price = 5.50,
                    category = "Nachos",
                    isVegetarian = true
                ),
                MenuItem(
                    id = "tl_6",
                    restaurantId = "rest_6",
                    name = "Jarritos Mexikanische Limonade Mandarine 0.37l",
                    description = "Original mexikanische Kult-Limo mit echtem Rohrzucker",
                    price = 3.80,
                    category = "Getränke"
                )
            )
        ),
        Restaurant(
            id = "rest_7",
            name = "Sweet Dreams Bakery & Waffles",
            imageRes = R.drawable.pizza_hero_1787463891135,
            cuisine = "Desserts & Waffeln",
            rating = 4.9,
            reviewCount = 280,
            deliveryTimeMin = 20,
            deliveryFee = 1.00,
            minOrderValue = 10.0,
            categories = listOf("Beliebt", "Frische Waffeln", "Pancakes", "Kuchen", "Kaffeespezialitäten"),
            address = "Kollwitzstraße 54, 10405 Berlin",
            promoBadge = "Süßes Highlight",
            menuItems = listOf(
                MenuItem(
                    id = "sd_1",
                    restaurantId = "rest_7",
                    name = "Nutella Berry Bubble Waffle",
                    description = "Warme Bubble-Waffel gefüllt mit Nutella, frischen Erdbeeren, Heidelbeeren, Vanilleeis und Schokosauce",
                    price = 8.90,
                    category = "Frische Waffeln",
                    isPopular = true,
                    isVegetarian = true
                ),
                MenuItem(
                    id = "sd_2",
                    restaurantId = "rest_7",
                    name = "Fluffy American Pancakes Stack",
                    description = "3 dicke Pancakes mit Ahornsirup, gerösteten Pekannüssen und gesalzener Butter",
                    price = 8.50,
                    category = "Pancakes",
                    isPopular = true,
                    isVegetarian = true
                ),
                MenuItem(
                    id = "sd_3",
                    restaurantId = "rest_7",
                    name = "New York Cheesecake",
                    description = "Cremiger Käsekuchen nach amerikanischem Rezept auf Butterkeksboden",
                    price = 4.90,
                    category = "Kuchen",
                    isVegetarian = true
                ),
                MenuItem(
                    id = "sd_4",
                    restaurantId = "rest_7",
                    name = "Iced Salted Caramel Latte 0.4l",
                    description = "Espresso auf Eiswürfeln, Hafermilch und Karamellsirup",
                    price = 4.20,
                    category = "Kaffeespezialitäten",
                    isVegetarian = true
                )
            )
        )
    )

    val cuisinesList = listOf(
        "Alle",
        "Pizza & Italienisch",
        "Burger & American",
        "Sushi & Japanisch",
        "Asiatisch & Curry",
        "Döner & Türkisch",
        "Mexikanisch & Tacos",
        "Desserts & Waffeln"
    )
}
