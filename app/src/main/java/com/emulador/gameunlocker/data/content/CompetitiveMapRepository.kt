package com.emulador.gameunlocker.data.content

class CompetitiveMapRepository {
    private val maps = listOf(
        CompetitiveMapDetail(
            id = "bermuda",
            name = "Bermuda",
            sizeLabel = "Clasico",
            tempo = MapTempo.BALANCED,
            summary = "Mapa clasico con mezcla de zonas urbanas, campo abierto y rutas costeras. Es el mejor punto de partida para aprender rotaciones limpias.",
            bestFor = "Jugadores que quieren balance entre peleas tempranas y late game controlado.",
            terrain = listOf("Urbano", "Costa", "Campos", "Alturas moderadas"),
            pointsOfInterest = listOf(
                MapPointOfInterest("Peak", 0.50f, 0.42f, 5),
                MapPointOfInterest("Clock Tower", 0.42f, 0.55f, 5),
                MapPointOfInterest("Factory", 0.56f, 0.66f, 4),
                MapPointOfInterest("Mars Electric", 0.30f, 0.74f, 3),
                MapPointOfInterest("Shipyard", 0.36f, 0.20f, 3),
                MapPointOfInterest("Rim Nam", 0.72f, 0.72f, 2)
            ),
            hotDrops = listOf(
                "Peak: alto riesgo, informacion rapida y peleas constantes.",
                "Clock Tower: buen loot, pero rota rapido para no quedar encerrado.",
                "Factory: ideal para practicar close range y control de techo."
            ),
            lootPlan = listOf(
                "Si caes en borde, sal con paredes y curas antes del primer cierre.",
                "Prioriza arma estable de media distancia para cruzar campos.",
                "Evita lootear Peak demasiado tiempo despues de ganar la primera pelea."
            ),
            rotationPlan = listOf(
                "Desde costa, entra por cobertura lateral y evita cruzar centro sin informacion.",
                "Si la zona cierra centro, controla edificios antes de buscar kills.",
                "Guarda vehiculo para rotaciones largas desde Mars Electric o Rim Nam."
            )
        ),
        CompetitiveMapDetail(
            id = "purgatory",
            name = "Purgatorio",
            sizeLabel = "Grande",
            tempo = MapTempo.SLOW,
            summary = "Mapa amplio con lineas de vision largas, puentes y zonas separadas. Castiga rotaciones tarde y premia scopes.",
            bestFor = "Equipos pacientes, soporte y jugadores de media/larga distancia.",
            terrain = listOf("Campo abierto", "Puentes", "Colinas", "Zonas industriales"),
            pointsOfInterest = listOf(
                MapPointOfInterest("Central", 0.51f, 0.50f, 5),
                MapPointOfInterest("Golf Course", 0.66f, 0.36f, 3),
                MapPointOfInterest("Moathouse", 0.74f, 0.63f, 4),
                MapPointOfInterest("Forge", 0.34f, 0.32f, 4),
                MapPointOfInterest("Lumber Mill", 0.28f, 0.58f, 3),
                MapPointOfInterest("Ski Lodge", 0.48f, 0.20f, 3)
            ),
            hotDrops = listOf(
                "Central: pelea fuerte y rotacion flexible si sobrevives.",
                "Moathouse: buen control de informacion, salida peligrosa.",
                "Forge: loot decente para squads que rotan temprano."
            ),
            lootPlan = listOf(
                "Busca scope antes de comprometer peleas largas.",
                "No gastes paredes en duelos inutiles antes de cruzar puentes.",
                "Lleva curas extra porque las rotaciones suelen ser largas."
            ),
            rotationPlan = listOf(
                "Cruza puentes temprano o espera informacion clara.",
                "Evita entrar por valle abierto si ya hay equipos en altura.",
                "Usa bordes de zona para limpiar un lado antes de avanzar."
            )
        ),
        CompetitiveMapDetail(
            id = "kalahari",
            name = "Kalahari",
            sizeLabel = "Mediano",
            tempo = MapTempo.FAST,
            summary = "Desierto compacto con verticalidad, zonas de alto riesgo y poco margen para errores de posicion.",
            bestFor = "Jugadores agresivos que dominan close range y reposicionamiento.",
            terrain = listOf("Desierto", "Alturas", "Ruinas", "Zonas abiertas"),
            pointsOfInterest = listOf(
                MapPointOfInterest("Refinery", 0.52f, 0.43f, 5),
                MapPointOfInterest("Command Post", 0.68f, 0.51f, 4),
                MapPointOfInterest("Bayfront", 0.30f, 0.58f, 4),
                MapPointOfInterest("Council Hall", 0.42f, 0.30f, 3),
                MapPointOfInterest("Confinement", 0.60f, 0.72f, 3),
                MapPointOfInterest("Mammoth", 0.78f, 0.28f, 3)
            ),
            hotDrops = listOf(
                "Refinery: maxima recompensa, maxima exposicion.",
                "Command Post: buen loot y rutas agresivas.",
                "Bayfront: peleas rapidas con salida lateral."
            ),
            lootPlan = listOf(
                "Prioriza paredes y arma de close range antes de perseguir kills.",
                "No cruces arena abierta sin mirar alturas.",
                "Usa loot rapido: el mapa te obliga a pelear temprano."
            ),
            rotationPlan = listOf(
                "Toma altura antes de que la zona te obligue.",
                "Si sales tarde, rota por bordes con cobertura natural.",
                "No entres al centro si no tienes paredes suficientes."
            )
        ),
        CompetitiveMapDetail(
            id = "alpine",
            name = "Alpino",
            sizeLabel = "Vertical",
            tempo = MapTempo.BALANCED,
            summary = "Mapa nevado con verticalidad y rutas partidas por relieve. El control de altura vale mas que perseguir kills.",
            bestFor = "Jugadores que saben jugar cobertura, altura y rotaciones calculadas.",
            terrain = listOf("Nieve", "Alturas", "Rios", "Zonas compactas"),
            pointsOfInterest = listOf(
                MapPointOfInterest("Snowfall", 0.45f, 0.25f, 4),
                MapPointOfInterest("Vantage", 0.62f, 0.34f, 5),
                MapPointOfInterest("Railroad", 0.42f, 0.55f, 3),
                MapPointOfInterest("Dock", 0.72f, 0.70f, 3),
                MapPointOfInterest("River Mouth", 0.26f, 0.68f, 3),
                MapPointOfInterest("Fusion", 0.58f, 0.58f, 4)
            ),
            hotDrops = listOf(
                "Vantage: excelente informacion, mucho castigo si rotas tarde.",
                "Fusion: peleas medianas y buena transicion a zona.",
                "Snowfall: loot solido para squads con salida preparada."
            ),
            lootPlan = listOf(
                "Busca arma de media distancia para castigar desniveles.",
                "Lleva paredes para cruzar rutas abiertas entre alturas.",
                "No pelees cuesta arriba sin informacion."
            ),
            rotationPlan = listOf(
                "Rota por altura aunque tardes un poco mas.",
                "Evita bajar al valle si la siguiente zona favorece crestas.",
                "Usa bordes para no recibir disparos desde dos niveles."
            )
        ),
        CompetitiveMapDetail(
            id = "nexterra",
            name = "NeXTerra",
            sizeLabel = "Futurista",
            tempo = MapTempo.FAST,
            summary = "Mapa futurista con zonas tecnologicas, rutas rapidas y peleas de tempo alto. Exige reaccion y lectura de terceros.",
            bestFor = "Jugadores que rotan rapido y aprovechan estructuras dinamicas.",
            terrain = listOf("Urbano", "Tecnologico", "Ruinas", "Rutas rapidas"),
            pointsOfInterest = listOf(
                MapPointOfInterest("Intellect Center", 0.50f, 0.36f, 5),
                MapPointOfInterest("Twin Bridge", 0.38f, 0.48f, 4),
                MapPointOfInterest("Museum", 0.60f, 0.50f, 4),
                MapPointOfInterest("Plazaria", 0.72f, 0.60f, 4),
                MapPointOfInterest("Boxing Gym", 0.43f, 0.70f, 5),
                MapPointOfInterest("Farmtopia", 0.25f, 0.62f, 3)
            ),
            hotDrops = listOf(
                "Intellect Center: informacion y peleas de alta velocidad.",
                "Boxing Gym: close range intenso, ideal para squads agresivos.",
                "Museum: buen balance entre loot y rotacion."
            ),
            lootPlan = listOf(
                "Loot rapido y rota antes de que lleguen terceros.",
                "Prioriza arma versatil: las distancias cambian rapido.",
                "No te quedes peleando una estructura si ya escuchas otra squad."
            ),
            rotationPlan = listOf(
                "Usa rutas rapidas para adelantarte, no para perseguir sin plan.",
                "Controla entradas a zonas tecnologicas antes de lootear profundo.",
                "Si la zona cierra centro, toma estructura temprano."
            )
        )
    )

    fun allMaps(): List<CompetitiveMapDetail> = maps

    fun mapDetail(id: String): CompetitiveMapDetail =
        maps.firstOrNull { it.id == id } ?: maps.first { it.id == "bermuda" }
}

