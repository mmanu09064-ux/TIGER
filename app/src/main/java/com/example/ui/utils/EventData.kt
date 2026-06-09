package com.example.ui.utils

data class EventPhoto(
    val id: Int,
    val title: String,
    val category: String,
    val imageUrl: String,
    val description: String,
    val isPopular: Boolean = false,
    val isRecent: Boolean = false,
    val isRealSite: Boolean = false,
    val siteName: String = ""
)

data class MakeupService(
    val name: String,
    val tigerPrice: Double,
    val marketPrice: Double,
    val description: String
)

data class ActiveSchedule(
    val id: Int,
    val hallName: String,
    val dates: String,
    val eventType: String,
    val location: String,
    val status: String // "Completed", "In Progress", "Upcoming"
)

object EventData {

    val categories = listOf(
        "Floral Decorations",
        "Lighting and Drapes",
        "Balloon Decorations",
        "Stage Setup",
        "Entrance Decorations",
        "Table Centerpieces",
        "Photo Booth Setup",
        "Theme Decorations",
        "Premium Marigold & Jasmine Drapes",
        "Signature Exotic Orchid Layouts",
        "Royal Marriage Mandap Decors",
        "Imperial Wedding Entrance Arches",
        "Bridal Makeup & Styling"
    )

    val activeSchedules = listOf(
        ActiveSchedule(1, "Radha Krishna Convention Hall", "Oct 1 & 2, 2025", "Grand Wedding Floral", "JP Nagar, Bangalore", "Completed"),
        ActiveSchedule(2, "Taj Bangalore Hotel Mandap", "Today & Tomorrow", "Premium Jasmine Stage Setup", "Devenahalli, Bangalore", "In Progress"),
        ActiveSchedule(3, "Sheesh Mahal Palace Grounds", "Next Weekend", "Royale Marigold & Orchids", "Sadashivanagar, Bangalore", "Upcoming"),
        ActiveSchedule(4, "White Petals Hall", "18-19 Oct 2025", "Drape Walls & Chandeliers", " Palace Grounds, Bangalore", "Upcoming")
    )

    val makeupServices = listOf(
        MakeupService("Traditional South Indian Bridal", 12000.0, 18000.0, "Complete water-proof HD bridal makeup, luxury hairstyle styled with temple jewelry, fresh jasmine flower drapes and saree draping."),
        MakeupService("Reception Modern Dewy Makeup", 9500.0, 14000.0, "Glowy HD base with soft glam eyes, contemporary hair updos/curls, and dupatta draping."),
        MakeupService("Engagement / Haldi Soft Glam", 6500.0, 9500.0, "Natural fresh matte look with long-lasting styling, braid with baby breath flora, and elegant styling."),
        MakeupService("Classic Saree Draping & Hair styling", 3000.0, 5000.0, "Professional hair braiding using traditional accessories/flowers plus impeccable silk saree pleating/draping."),
        MakeupService("Premium Airbrush HD Bridal Elite", 16500.0, 25000.0, "Ultimate flawless high-definition airbrush finish, intricate crown braid, silk saree pleating, and deluxe accessory coordination."),
        MakeupService("Luxury Celebrities Glass-Glow Style", 19500.0, 32000.0, "Super-hydrating premium base prep, signature glass-skin dewy finish, stylish contemporary curls embellished with imported fresh flora."),
        MakeupService("Groom Elegant HD Grooming", 4500.0, 7500.0, "Matte camera-ready complexion correction, professional anti-shine hair setting, and precise outfit draping.")
    )

    val photos = listOf(
        // Floral Decorations
        EventPhoto(
            id = 11,
            title = "Royal South Indian Marigold Entrance",
            category = "Floral Decorations",
            imageUrl = "https://images.unsplash.com/photo-1595181895664-22b62237eb39?auto=format&fit=crop&w=600&q=80",
            description = "Rich yellow and orange marigold flowers elegantly draped as a welcoming arch with hanging brass lamps.",
            isPopular = true,
            isRealSite = true,
            siteName = "Malleswaram Temple Hall"
        ),
        EventPhoto(
            id = 12,
            title = "Rose & Jasmine Stage Backdrop",
            category = "Floral Decorations",
            imageUrl = "https://images.unsplash.com/photo-1525253086316-d0c936c814f8?auto=format&fit=crop&w=600&q=80",
            description = "Solid dense panel of red roses intertwined with strings of fragrant white jasmines.",
            isRecent = true,
            isRealSite = true,
            siteName = "Radha Krishna Hall"
        ),
        EventPhoto(
            id = 13,
            title = "Traditional Kolam Flower Rangoli",
            category = "Floral Decorations",
            imageUrl = "https://images.unsplash.com/photo-1544816155-12df9643f363?auto=format&fit=crop&w=600&q=80",
            description = "Incredible flowery carpet of marigold petals, white dahlia, and pink rose rings on the floor.",
            isPopular = true,
            isRealSite = true,
            siteName = "Koramangala Vivaha Mandapa"
        ),

        // Lighting and Drapes
        EventPhoto(
            id = 21,
            title = "Golden Fairy Lights Canopy",
            category = "Lighting and Drapes",
            imageUrl = "https://images.unsplash.com/photo-1517457373958-b7bdd4587205?auto=format&fit=crop&w=600&q=80",
            description = "Breathtaking arrangement of warm white LED threads forming a starry ceiling over a garden event.",
            isPopular = true
        ),
        EventPhoto(
            id = 22,
            title = "Royal Purple & Cream Drapes",
            category = "Lighting and Drapes",
            imageUrl = "https://images.unsplash.com/photo-1505232458627-41072f434993?auto=format&fit=crop&w=600&q=80",
            description = "Heavy custom drapes meticulously pleated with warm ambient spot lighting.",
            isRecent = true,
            isRealSite = true,
            siteName = "Taj Bangalore Banquet"
        ),

        // Balloon Decorations
        EventPhoto(
            id = 31,
            title = "Pastel Balloon Arch & Clouds",
            category = "Balloon Decorations",
            imageUrl = "https://images.unsplash.com/photo-1530103862676-de8c9debad1d?auto=format&fit=crop&w=600&q=80",
            description = "Organic matte balloon setup featuring peach, dusty rose, and sand colors for a premium vibe.",
            isPopular = true,
            isRealSite = true,
            siteName = "JP Nagar Club House"
        ),
        EventPhoto(
            id = 32,
            title = "Stardust Birthday Backdrop",
            category = "Balloon Decorations",
            imageUrl = "https://images.unsplash.com/photo-1464366400600-7168b8af9bc3?auto=format&fit=crop&w=600&q=80",
            description = "Whimsical backdrop pairing metallic gold balloons with high-contrast starry lights.",
            isRecent = true
        ),

        // Stage Setup
        EventPhoto(
            id = 41,
            title = "Baroque Golden Mandapa Stage",
            category = "Stage Setup",
            imageUrl = "https://images.unsplash.com/photo-1519741497674-611481863552?auto=format&fit=crop&w=600&q=80",
            description = "Grand golden pillars framed with heavy floral garlands and premium central sofas for the bride & groom.",
            isPopular = true,
            isRealSite = true,
            siteName = "Palace Grounds Main Stage"
        ),

        // Entrance Decorations
        EventPhoto(
            id = 51,
            title = "Temple Sanctuary Style Entrance",
            category = "Entrance Decorations",
            imageUrl = "https://images.unsplash.com/photo-1605276374104-dee2a0ed3cd6?auto=format&fit=crop&w=600&q=80",
            description = "Enchanting mango leave braids, banana barks, and brass pots overflowing with fresh marigold strings.",
            isRecent = true,
            isRealSite = true,
            siteName = "Indiranagar Home Inauguration"
        ),

        // Table Centerpieces
        EventPhoto(
            id = 61,
            title = "Antique Brass Uruli Tablepiece",
            category = "Table Centerpieces",
            imageUrl = "https://images.unsplash.com/photo-1507504038482-7621c518ce65?auto=format&fit=crop&w=600&q=80",
            description = "Traditional floating rose petals and lit candles in an antique polished brass bowl.",
            isPopular = true
        ),

        // Photo Booth Setup
        EventPhoto(
            id = 71,
            title = "Vintage Floral Bicycle & Swing",
            category = "Photo Booth Setup",
            imageUrl = "https://images.unsplash.com/photo-1513151233558-d860c5398176?auto=format&fit=crop&w=600&q=80",
            description = "Rustic decorated swing framed in pink wisterias and a decorated miniature white bicycle.",
            isRecent = true,
            isRealSite = true,
            siteName = "Gowda Farms"
        ),

        // Theme Decorations
        EventPhoto(
            id = 81,
            title = "Varalakshmi Vratham Sacred Alcove",
            category = "Theme Decorations",
            imageUrl = "https://images.unsplash.com/photo-1552590635-27c2c21287f5?auto=format&fit=crop&w=600&q=80",
            description = "Beautiful Ganesha statue and shrine, adorned with dense yellow marigolds, coconut shells, and handwoven drapes.",
            isPopular = true,
            isRealSite = true,
            siteName = "Sheshadripuram Residence"
        ),

        // Bridal Makeup & Styling
        EventPhoto(
            id = 91,
            title = "Classic South Indian Temple Braid",
            category = "Bridal Makeup & Styling",
            imageUrl = "https://images.unsplash.com/photo-1621574539437-4b7cb63120b8?auto=format&fit=crop&w=600&q=80",
            description = "Long traditional braid decorated with red temple sun-moon jewels (Choti), white jasmine rings, and a golden crest.",
            isPopular = true,
            isRealSite = true,
            siteName = "Bridal Suite, Taj West End"
        ),
        EventPhoto(
            id = 92,
            title = "Stunning Kajal Glow & Silk Pleating",
            category = "Bridal Makeup & Styling",
            imageUrl = "https://images.unsplash.com/photo-1621184455862-c163dfb30e0f?auto=format&fit=crop&w=600&q=80",
            description = "Royal HD makeup highlighting soft smudge-proof kohled eyes, radiant rich bronze blush, and a perfectly pleated Kanjeevaram silk saree.",
            isRecent = true,
            isRealSite = true,
            siteName = "Srinagar Grand Mandap"
        ),
        EventPhoto(
            id = 101,
            title = "Luxurious Jasmine Garland Curtains",
            category = "Premium Marigold & Jasmine Drapes",
            imageUrl = "https://images.unsplash.com/photo-1561181286-d3fee7d55364?auto=format&fit=crop&w=600&q=80",
            description = "Heavy layered fragrant jasmine ropes draped gracefully across a broad golden entrance frame.",
            isPopular = true,
            isRealSite = true,
            siteName = "White Petals Banquet"
        ),
        EventPhoto(
            id = 102,
            title = "Cascade White Orchids Backdrop",
            category = "Signature Exotic Orchid Layouts",
            imageUrl = "https://images.unsplash.com/photo-1526047932273-341f2a7631f9?auto=format&fit=crop&w=600&q=80",
            description = "Breathtaking floor-to-ceiling cascade of pure white dendrobium orchids with warm amber spotlighting.",
            isRecent = true,
            isRealSite = true,
            siteName = "ITC Gardenia Pavilion"
        ),
        EventPhoto(
            id = 103,
            title = "Grand Maharaja Heritage Mandapa",
            category = "Royal Marriage Mandap Decors",
            imageUrl = "https://images.unsplash.com/photo-1511285560929-80b456fea0bc?auto=format&fit=crop&w=600&q=80",
            description = "Stately hand-carved pillars crowned by thick rings of red roses, yellow carnations and lush greens.",
            isPopular = true,
            isRealSite = true,
            siteName = "Palace Grounds Kings Court"
        ),
        EventPhoto(
            id = 104,
            title = "Imperial Brass Urns & Flower Arch",
            category = "Imperial Wedding Entrance Arches",
            imageUrl = "https://images.unsplash.com/photo-1519225495810-7512c696505a?auto=format&fit=crop&w=600&q=80",
            description = "Traditional welcoming frame boasting giant polished brass urlis, marigold strings, and colorful hanging lamps.",
            isRecent = true,
            isRealSite = true,
            siteName = "Leela Palace Grand Hall"
        ),
        EventPhoto(
            id = 105,
            title = "Premium Airbrush HD Flawless Look",
            category = "Bridal Makeup & Styling",
            imageUrl = "https://images.unsplash.com/photo-1487412720507-e7ab37603c6f?auto=format&fit=crop&w=600&q=80",
            description = "Perfect airbrush facial finish, highly waterproof, glowing and paired with traditional custom gold temple forehead jewelry.",
            isPopular = true,
            isRealSite = true,
            siteName = "Taj West End bridal parlour"
        )
    )
}
