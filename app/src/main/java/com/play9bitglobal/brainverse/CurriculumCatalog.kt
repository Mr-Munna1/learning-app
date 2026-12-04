package com.play9bitglobal.brainverse

internal data class ChapterGuide(
    val overview: String,
    val keyPoints: List<String>
)

internal fun chapterGuide(world: String, topic: String): ChapterGuide {
    val key = "$world|$topic"
    return guides[key] ?: ChapterGuide(
        "Build a strong foundation, understand important terms and practise with examples.",
        listOf("Learn the core ideas", "Connect ideas to everyday life", "Review and practise")
    )
}

private val guides: Map<String, ChapterGuide> = mapOf(
    "Science Station|Physics" to ChapterGuide("Explore how matter and energy behave, and how forces shape motion.", listOf("Measurement and SI units", "Motion, speed and acceleration", "Force and Newton's laws", "Work, energy and power", "Light, sound, heat and waves", "Electricity and magnetism")),
    "Science Station|Chemistry" to ChapterGuide("Discover what substances are made of and how they change.", listOf("Atoms, molecules and elements", "Periodic table and groups", "Compounds and chemical formulae", "Physical and chemical changes", "Acids, bases and salts", "Reactions and conservation of mass")),
    "Science Station|Biology" to ChapterGuide("Study living things, from tiny cells to ecosystems.", listOf("Cell structure and functions", "Plant and animal tissues", "Nutrition and photosynthesis", "Reproduction and life cycles", "Genetics and adaptation", "Ecosystems and biodiversity")),
    "Science Station|Astronomy & Space" to ChapterGuide("Travel from our Solar System to galaxies and the wider universe.", listOf("Sun, planets and dwarf planets", "Moons, asteroids and comets", "Rotation, revolution and seasons", "Stars and galaxies", "Space exploration and satellites", "Scale and distance in the universe")),
    "Science Station|Earth & Environment" to ChapterGuide("Understand Earth's systems and how people can protect the environment.", listOf("Layers and structure of Earth", "Rocks, minerals and the rock cycle", "Water cycle and natural resources", "Ecosystems and food chains", "Pollution, climate change and conservation", "Renewable and non-renewable energy")),
    "Science Station|Human Body" to ChapterGuide("Learn how the body's systems work together to keep us alive.", listOf("Cells, tissues, organs and systems", "Digestive and respiratory systems", "Circulatory system and the heart", "Brain, nerves and senses", "Bones, muscles and movement", "Immunity, hygiene and healthy habits")),

    "Geography Globe|Continents & Oceans" to ChapterGuide("Explore Earth's major landmasses and the oceans that connect them.", listOf("Seven continents and their locations", "Five oceans and their features", "Hemispheres and the Equator", "Major physical regions", "Polar, tropical and temperate zones")),
    "Geography Globe|Countries & Capitals" to ChapterGuide("Build world knowledge by locating countries and learning their capitals.", listOf("Countries of Asia and their capitals", "Countries of Africa and their capitals", "Europe and the Americas", "Oceania and island nations", "Flags, borders and neighbouring countries")),
    "Geography Globe|India: States & Capitals" to ChapterGuide("Discover India's political map, states, union territories and regions.", listOf("28 states and their capitals", "8 union territories and their capitals", "Northern, southern, eastern and western regions", "Neighbouring countries", "Important cities and cultural regions")),
    "Geography Globe|Rivers & Lakes" to ChapterGuide("Follow rivers from their sources to deltas and learn about major lakes.", listOf("Himalayan and Peninsular rivers", "Ganga-Brahmaputra river system", "Indus and its tributaries", "Godavari, Krishna, Narmada and Kaveri", "Natural and artificial lakes", "Deltas, drainage basins and watersheds")),
    "Geography Globe|Mountains & Deserts" to ChapterGuide("Understand how landforms are created and where major ranges and deserts lie.", listOf("Himalayas and other world mountain ranges", "Plateaus, plains and valleys", "Hot and cold deserts", "Volcanoes and earthquakes", "Erosion and weathering")),
    "Geography Globe|Climate & Weather" to ChapterGuide("Learn why weather changes and how climate differs across regions.", listOf("Weather elements and instruments", "Temperature, pressure and wind", "Humidity, clouds and rainfall", "Seasons and monsoons", "Climate zones and climate change")),
    "Geography Globe|Maps, Directions & Latitudes" to ChapterGuide("Read maps confidently and understand Earth's coordinate system.", listOf("Map symbols, scale and legend", "Cardinal and intermediate directions", "Latitudes and longitudes", "Equator, Tropics and polar circles", "Time zones and the International Date Line")),

    "Language World|English" to ChapterGuide("Build practical English skills for everyday communication.", listOf("Alphabet, sounds and pronunciation", "Common words and useful phrases", "Reading short passages", "Writing clear sentences", "Everyday conversations")),
    "Language World|Hindi" to ChapterGuide("Practise Hindi reading, writing and everyday conversation.", listOf("स्वर और व्यंजन", "मात्राएँ और शब्द निर्माण", "संज्ञा, सर्वनाम और क्रिया", "सरल वाक्य और व्याकरण", "पढ़ना, लिखना और बातचीत")),
    "Language World|Vocabulary" to ChapterGuide("Grow your vocabulary and learn to use words accurately.", listOf("Everyday and topic-based words", "Synonyms and antonyms", "Prefixes and suffixes", "Word families and context clues", "Useful phrases and idioms")),
    "Language World|Grammar" to ChapterGuide("Understand how words fit together to make clear sentences.", listOf("Parts of speech", "Nouns, pronouns and verbs", "Tenses and subject-verb agreement", "Articles, prepositions and conjunctions", "Punctuation and sentence structure")),
    "Language World|Speaking & sentences" to ChapterGuide("Practise speaking naturally and expressing ideas with confidence.", listOf("Greetings and introductions", "Asking and answering questions", "Building complete sentences", "Describing people and places", "Real-life role-play conversations")),
    "Language World|Listening practice" to ChapterGuide("Improve listening comprehension by noticing sounds, words and meaning.", listOf("Recognising common sounds", "Understanding instructions", "Listening for key information", "Following short conversations", "Summarising what you heard"))
)
