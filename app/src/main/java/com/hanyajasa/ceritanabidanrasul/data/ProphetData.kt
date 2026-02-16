package com.hanyajasa.ceritanabidanrasul.data

import androidx.compose.ui.graphics.Color

data class Prophet(
    val id: Int,
    val name: String,
    val nameArabic: String,
    val family: String,
    val description: String,
    val story: String,
    val color: Color = Color.Unspecified
)

object ProphetData {
    val prophets = listOf(
        Prophet(
            id = 1,
            name = "Prophet Ibrahim",
            nameArabic = "إبراهيم عليه السلام",
            family = "Ismail bin Ibrahim",
            description = "Rasulullah Ibrahim AS adalah nabi yang dikenal sebagai Bapak Para Nabi dan Nabi yang memiliki janji yang diperakunkan (Muthhafir Al-Anbiya). Ia dikenal sebagai Nabi Hud, Nabi Salih, dan Nabi Khalilullah.",
            story = """Prophet Ibrahim AS adalah ayah dari nabi-nabi yang mulia, termasuk Nabi Ismail AS dan Nabi Ishaq AS. Ia adalah nabi pertama yang membangun Ka'bah di Makkah.

Ibrahim AS dikenal karena keimanan yang kuat dan keberaniannya menolak keyakinan jahiliyah. Ia berdakwah di negeri-negeri berbeda dan membangun rumah ibadah pertama di bumi.

Allah mencintai Ibrahim AS dan memanggilnya sebagai Khalilullah (Kekasih Allah). Di bawah bimbingan Ibrahim AS, banyak umat memeluk agama tauhid, dan dia menjadi fondasi bagi agama monoteistik yang diteruskan ke nabi-nabi berikutnya.""",
            color = Color(0xFF1B5E20) // Dark Green
        ),
        Prophet(
            id = 2,
            name = "Prophet Musa AS",
            nameArabic = "موسى عليه السلام",
            family = "Imran bin 'Aadal",
            description = "Nabi Musa AS dikenal sebagai Nabi Ucapan, Nabi Harun, dan Rasulul Asyraf (Nabi Terutama). Ia adalah nabi yang sering muncul dalam Al-Quran dengan jumlah ayat terbanyak.",
            story = """Prophet Musa AS dikenal sebagai pemimpin yang diangkat untuk membebaskan umat Israel dari perbudakan Mesir. Dia adalah nabi pertama yang meminta raja untuk memberikan rahmat kepada masyarakatnya.

Di Gunung Sinai, Musa AS diberi wahyu Taurat oleh Allah SWT. Dia menjadi pemimpin yang kuat dan berani menghadapi Fir'aun yang zalim. Musa AS menunjukkan kepada umatnya cara berdakwah yang lembut namun tegas.

Allah mengangkat Musa AS menjadi pembicara bagi umatnya dan menjadikan nama keberadaannya mulia di bumi ini.""",
            color = Color(0xFF0D47A1) // Deep Blue
        ),
        Prophet(
            id = 3,
            name = "Prophet Isa AS",
            nameArabic = "عيسى عليه السلام",
            family = "Maryam binti 'Imran",
            description = "Nabi Isa AS adalah roh Allah dan kalam-Nya. Ia dilahirkan tanpa bapak dan diangkat ke sisi kanan Allah SWT. Ia dikenal sebagai Rohul Qudus dan Nabi penutup para nabi setelahnya.",
            story = """Prophet Isa AS lahir sebagai anugerah luar biasa bagi umat manusia. Dia dilahirkan dari perawan suci Maryam tanpa bapak, sebagaimana diberitakan dalam Al-Quran.

Isa AS dikaruniai kemampuan untuk membuat mukjizat seperti menciptaan burung dari tanah liat, menyembuhkan orang buta, orang kusta, dan orang mati. Dia juga mengajarkan Al-Injil kepada umat manusia.

Allah mengangkat Isa AS ke langit tanpa mengalami kematian, dan dia akan kembali ke bumi di masa Akhir yang telah dijanjikan oleh Allah SWT.""",
            color = Color(0xFFC62828) // Red
        ),
        Prophet(
            id = 4,
            name = "Prophet Muhammad SAW",
            nameArabic = "محمد صلى الله عليه وسلم",
            family = "Abdullah bin Abdul Muttalib",
            description = "Rasulullah Muhammad SAW adalah penutup para nabi dan rasul. Baginda diangkat untuk menyempurnakan agama Islam kepada seluruh umat manusia di seluruh dunia dan masa.",
            story = """Prophet Muhammad SAW dilahirkan di Makkah sekitar tahun 570 M. Beliau dikenal sebagai Al-Amin (yang terpercaya) sebelum diangkat menjadi rasul.

Pada usia 40 tahun, beliau menerima wahyu pertama dari Allah melalui malaikat Jibril AS di Gua Hira. Perkembangan dakwah beliau dari Makkah ke Madinah mengubah sejarah umat manusia secara drastis.

Nabi Muhammad SAW mengajarkan tentang keadilan, kasih sayang, persatuan, dan kejujuran. Beliau adalah teladan terbaik bagi seluruh umat manusia dalam bersikap, berbicara, dan bertindak.""",
            color = Color(0xFFFFD700) // Gold
        ),
        Prophet(
            id = 5,
            name = "Prophet Nuh AS",
            nameArabic = "نوح عليه السلام",
            family = "Lamik bin Mathusal",
            description = "Nabi Nuh AS adalah nabi pertama yang diutus untuk memperingatkan kaumnya mengenai hari kebangkitan, hari pembalasan, dan ajakan untuk beribadah kepada Allah SWT.",
            story = """Prophet Nuh AS mendapat tugas untuk menyampaikan risalah kepada bangsa Ad yang ingkar dan durhaka. Namun, Nuh AS dihujani fitnah dan dicela oleh kaumnya selama 950 tahun.

Nuh AS berdoa kepada Allah untuk membinasakan kaumnya yang ingkar. Allah mengizinkan Nuh AS membangun bahtera (Kaf Nuh) dan mengeluarkan para mukmin beserta hewan-hewan penghuni bahtera tersebut dari banjir yang sangat besar.

Allah mewujudkan doa Nuh AS dan menenggelamkan seluruh kaum kafir, namun menyelamatkan Nuh AS beserta pengikut-pengikutnya.""",
            color = Color(0xFF00695C) // Teal
        ),
        Prophet(
            id = 6,
            name = "Prophet Yusuf AS",
            nameArabic = "يوسف عليه السلام",
            family = "Ya'qub bin Ibrahim",
            description = "Nabi Yusuf AS adalah seorang nabi yang memiliki keindahan yang luar biasa dan kemampuan mengenali mimpi. Kisahnya diangkat Allah ke dalam Al-Quran dan dikatakan menjadi ayat-ayat yang mukjizat.",
            story = """Prophet Yusuf AS adalah putra ke-11 dari Nabi Ya'qub AS. Kisah Yusuf AS yang indah menunjukkan keteguhan hati, keberanian, dan kejujuran dalam menghadapi cobaan.

Ketika Yusuf AS dikhianati oleh saudara-saudaranya dan dijual sebagai budak, dia tetap menjaga kejujuran dan amanah. Di Mesir, Yusuf AS kemudian menjadi pejabat tinggi yang bijaksana.

Akhirnya, kesabaran Yusuf AS terbayar hasilnya. Allah mengembalikannya ke surga dan menjadikan kakak-kakaknya serta ayahnya masuk Islam melalui bimbingan Yusuf AS.""",
            color = Color(0xFF5E35B1) // Purple
        ),
        Prophet(
            id = 7,
            name = "Prophet Dawud AS",
            nameArabic = "داود عليه السلام",
            family = "Barur bin Ishaq",
            description = "Nabi Dawud AS dikenal sebagai Raja yang adil, pemegang huruf Taw, dan pengrajin. Allah memberinya kemampuan untuk mendengar seruan tawanan burung.",
            story = """Prophet Dawud AS adalah seorang raja yang adil dan bijaksana. Allah mewujudkan doanya untuk menjadi penghulu tawanan yang adil, dan keadilannya disampaikan kepada hewan-hewan dan tawanan.

Dawud AS dikenal karena keterampilannya dalam pengrajin besi. Beliau diberi kemampuan untuk menggabungkan matahari dan bulan dengan mudah.

Allah mewahirkinya kitab Zabur dan membuat beliau menjadi raja yang dijaga dan dimuliakan. Dawud AS juga dikenal sebagai nabi yang banyak beribadah, sering berpuasa sehingga sebagian tubuhnya lemah tapi hatinya yang kuat.""",
            color = Color(0xFF3E2723) // Brown
        ),
        Prophet(
            id = 8,
            name = "Prophet Sulaiman AS",
            nameArabic = "سليمان عليه السلام",
            family = "Dawud bin Ibrahim",
            description = "Nabi Sulaiman AS adalah putra Nabi Dawud AS, yang memiliki banyak harta dan kekayaan. Allah mengizinkannya untuk berbicara dengan burung, binatang, dan jin.",
            story = """Prophet Sulaiman AS mewarisi kekuasaan dari ayahnya, Nabi Dawud AS. Allah mengizinkan Sulaiman AS berbicara dengan burung-burung dan bahkan dengan seekor semut.

Dalam pemerintahannya, Sulaiman AS memiliki pasukan yang terdiri dari manusia, jin, dan burung. Ia menguasai angin yang dapat diatur dan didikte oleh malaikat Jibril.

Sulaiman AS adalah nabi yang bijaksana, memiliki kekuatan magis yang besar, dan membangun Masjid Al-Aqsa yang kemudian menjadi salah satu tempat suci umat Islam. Beliau juga diberi kemampuan untuk membangun istana yang sangat indah.""",
            color = Color(0xFF455A64) // Blue Grey
        ),
        Prophet(
            id = 9,
            name = "Prophet Shu'aib AS",
            nameArabic = "شعيب عليه السلام",
            family = "Mikhil bin Ayub",
            description = "Nabi Shu'aib AS adalah nabi yang dikenal sebagai Nabi Pembicara (Nabi Lisan). Ia diberi kharisma untuk dapat berbicara dengan bahasa yang fasih dan memukau.",
            story = """Prophet Shu'aib AS diberi tugas untuk memperingatkan suku Madyan agar berhenti dari praktik penipuan dalam timbangan dan pengukur, serta memaksa orang-orang untuk mengadakan pembagian yang adil.

Kekuatan utama Shu'aib AS adalah kemampuannya untuk bicara yang sangat fasih. Dia mengajak penduduk Madyan untuk memberikan hak-hak yang seharusnya kepada orang lain.

Namun, suku Madyan menolak ajakan Shu'aib AS dan mengancam akan mengusirnya. Akhirnya, Allah menghukum mereka dengan gempa yang menenggelamkan seluruh penduduk Madyan yang ingkar.""",
            color = Color(0xFF2E7D32) // Green
        ),
        Prophet(
            id = 10,
            name = "Prophet Harun AS",
            nameArabic = "هارون عليه السلام",
            family = "Imran bin 'Aadal",
            description = "Nabi Harun AS adalah saudara dari Nabi Musa AS dan sekaligus penolong Musa AS. Ia dikenal sebagai Nabi Lidah dan penolong terbaik dalam berdakwah.",
            story = """Prophet Harun AS adalah saudara dari Nabi Musa AS dan juga diangkat sebagai nabi. Allah menganugerahkan Harun AS dengan kharisma yang luar biasa dan kemampuan untuk berbicara yang fasih.

Harun AS menjadi penolong yang baik bagi Musa AS dalam berdakwah dan menyampaikan risalah kepada Firaun. Ia adalah orang yang sabar dan tetap setia kepada Allah walau ditantang oleh Firaun.

Ketika Musa AS pergi ke Gunung Sinai untuk bertemu Allah, Harun AS memimpin Bani Israel, namun akhirnya mereka tergiur oleh berhala Lautan (Saqifah). Harun AS kemudian mempertahankan iman mereka sampai Musa AS kembali.""",
            color = Color(0xFF01579B) // Light Blue
        )
    )
}
