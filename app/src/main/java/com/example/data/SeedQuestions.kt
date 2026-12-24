package com.example.data

object SeedQuestions {
    val defaultQuestions: List<FlashcardQuestion> = listOf(
        // ==================== POSISI & RUANG (7 soal) ====================
        FlashcardQuestion(
            theme = QuestionTheme.POSISI,
            level = DifficultyLevel.MUDAH,
            question = "Dengarkan ya. Kucing tidur di bawah meja, sedangkan bola ada di atas kursi. Di mana posisi kucing itu?",
            promptEmoji = "🐱",
            options = listOf(
                FlashcardOption("Di bawah meja", "🛋️"),
                FlashcardOption("Di atas kursi", "🪑"),
                FlashcardOption("Di luar rumah", "🏡"),
                FlashcardOption("Di dalam kotak", "📦")
            ),
            correctIndex = 0,
            hint = "Ingat, kucing suka tempat yang teduh."
        ),
        FlashcardQuestion(
            theme = QuestionTheme.POSISI,
            level = DifficultyLevel.MUDAH,
            question = "Ayah berdiri di depan pintu, lalu Budi berdiri di belakang ayah. Siapa yang ada di belakang?",
            promptEmoji = "🚪",
            options = listOf(
                FlashcardOption("Ayah", "👨"),
                FlashcardOption("Budi", "👦"),
                FlashcardOption("Ibu", "👩")
            ),
            correctIndex = 1,
            hint = "Dengarkan siapa yang disebut paling belakang."
        ),
        FlashcardQuestion(
            theme = QuestionTheme.POSISI,
            level = DifficultyLevel.MUDAH,
            question = "Simpan sendok di sebelah kiri piring, dan garpu di sebelah kanan piring. Di mana sendok harus diletakkan?",
            promptEmoji = "🍽️",
            options = listOf(
                FlashcardOption("Di kanan piring", "➡️"),
                FlashcardOption("Di bawah piring", "⬇️"),
                FlashcardOption("Di kiri piring", "⬅️")
            ),
            correctIndex = 2,
            hint = "Tangan kiri untuk sendok."
        ),
        FlashcardQuestion(
            theme = QuestionTheme.POSISI,
            level = DifficultyLevel.MUDAH,
            question = "Ada apel merah di dalam keranjang dan pisang kuning di luar keranjang. Buah apa yang ada di dalam keranjang?",
            promptEmoji = "🧺",
            options = listOf(
                FlashcardOption("Pisang kuning", "🍌"),
                FlashcardOption("Apel merah", "🍎"),
                FlashcardOption("Jeruk manis", "🍊")
            ),
            correctIndex = 1,
            hint = "Buah berwarna merah."
        ),
        FlashcardQuestion(
            theme = QuestionTheme.POSISI,
            level = DifficultyLevel.SEDANG,
            question = "Di rak buku, buku biru ada di antara buku hijau dan buku kuning. Buku merah ditaruh paling atas. Buku apa yang diapit dua buku?",
            promptEmoji = "📚",
            options = listOf(
                FlashcardOption("Buku merah", "📕"),
                FlashcardOption("Buku hijau", "📗"),
                FlashcardOption("Buku biru", "📘"),
                FlashcardOption("Buku kuning", "📒")
            ),
            correctIndex = 2,
            hint = "Cari buku yang ada di tengah-tengah."
        ),
        FlashcardQuestion(
            theme = QuestionTheme.POSISI,
            level = DifficultyLevel.SEDANG,
            question = "Burung terbang tinggi di atas pohon mangga. Kelinci melompat di depan pagar, dan katak duduk di samping kolam. Di mana posisi kelinci?",
            promptEmoji = "🐰",
            options = listOf(
                FlashcardOption("Di atas pohon", "🌳"),
                FlashcardOption("Di samping kolam", "🐸"),
                FlashcardOption("Di dalam gua", "🪨"),
                FlashcardOption("Di depan pagar", "🚧")
            ),
            correctIndex = 3,
            hint = "Perhatikan tempat kelinci melompat."
        ),
        FlashcardQuestion(
            theme = QuestionTheme.POSISI,
            level = DifficultyLevel.SEDANG,
            question = "Tas sekolah diletakkan di sebelah kanan lemari. Sepatu ditaruh di bawah tas. Jadi, di mana posisi sepatu?",
            promptEmoji = "👟",
            options = listOf(
                FlashcardOption("Di bawah tas", "🎒"),
                FlashcardOption("Di atas lemari", "🗄️"),
                FlashcardOption("Di kiri lemari", "⬅️"),
                FlashcardOption("Di luar pagar", "🏠")
            ),
            correctIndex = 0,
            hint = "Sepatu mengikuti posisi tas."
        ),

        // ==================== MEMORY & URUTAN (7 soal) ====================
        FlashcardQuestion(
            theme = QuestionTheme.MEMORY,
            level = DifficultyLevel.MUDAH,
            question = "Sebelum tidur malam, Nina selalu menggosok gigi dulu lalu berdoa. Apa yang dilakukan Nina sebelum berdoa?",
            promptEmoji = "🌙",
            options = listOf(
                FlashcardOption("Main bola", "⚽"),
                FlashcardOption("Gosok gigi", "🪥"),
                FlashcardOption("Sarapan pagi", "🥣")
            ),
            correctIndex = 1,
            hint = "Kegiatannya dilakukan di kamar mandi."
        ),
        FlashcardQuestion(
            theme = QuestionTheme.MEMORY,
            level = DifficultyLevel.MUDAH,
            question = "Bima baru pulang bermain. Ia mencuci tangan, lalu makan nasi goreng. Apa yang dilakukan Bima sesudah mencuci tangan?",
            promptEmoji = "🧼",
            options = listOf(
                FlashcardOption("Tidur siang", "😴"),
                FlashcardOption("Mandi pagi", "🚿"),
                FlashcardOption("Makan nasi goreng", "🍳")
            ),
            correctIndex = 2,
            hint = "Setelah tangan bersih, waktunya makan!"
        ),
        FlashcardQuestion(
            theme = QuestionTheme.MEMORY,
            level = DifficultyLevel.MUDAH,
            question = "Pagi ini Rara bangun tidur, merapikan selimut, lalu memakai seragam sekolah. Apa kegiatan pertama yang dilakukan Rara?",
            promptEmoji = "☀️",
            options = listOf(
                FlashcardOption("Bangun tidur", "⏰"),
                FlashcardOption("Memakai seragam", "👕"),
                FlashcardOption("Berangkat sekolah", "🚌")
            ),
            correctIndex = 0,
            hint = "Yang paling awal di pagi hari."
        ),
        FlashcardQuestion(
            theme = QuestionTheme.MEMORY,
            level = DifficultyLevel.MUDAH,
            question = "Untuk memakai sepatu, kita memakai kaus kaki dulu baru memakai sepatu. Apa yang dipakai terakhir?",
            promptEmoji = "🧦",
            options = listOf(
                FlashcardOption("Kaus kaki", "🧦"),
                FlashcardOption("Topi", "🧢"),
                FlashcardOption("Sepatu", "👟")
            ),
            correctIndex = 2,
            hint = "Yang membungkus kaus kaki."
        ),
        FlashcardQuestion(
            theme = QuestionTheme.MEMORY,
            level = DifficultyLevel.SEDANG,
            question = "Ibu membeli tiga benda di pasar: pertama wortel, kedua susu, dan ketiga roti. Benda apa yang dibeli ibu nomor dua?",
            promptEmoji = "🛒",
            options = listOf(
                FlashcardOption("Wortel", "🥕"),
                FlashcardOption("Susu", "🥛"),
                FlashcardOption("Roti", "🍞"),
                FlashcardOption("Apel", "🍎")
            ),
            correctIndex = 1,
            hint = "Dengarkan benda yang disebut di tengah."
        ),
        FlashcardQuestion(
            theme = QuestionTheme.MEMORY,
            level = DifficultyLevel.SEDANG,
            question = "Dito menanam biji bunga matahari. Pertama ia menggali tanah, kedua menaruh biji, ketiga menyiram air. Apa langkah sebelum menyiram air?",
            promptEmoji = "🌻",
            options = listOf(
                FlashcardOption("Memetik bunga", "💐"),
                FlashcardOption("Menggali tanah", "🪴"),
                FlashcardOption("Menaruh biji", "🌱"),
                FlashcardOption("Menyapu daun", "🍂")
            ),
            correctIndex = 2,
            hint = "Ingat langkah nomor dua!"
        ),
        FlashcardQuestion(
            theme = QuestionTheme.MEMORY,
            level = DifficultyLevel.SEDANG,
            question = "Siti pergi ke perpustakaan, lalu ke taman bermain, dan terakhir pulang membeli es krim. Ke mana Siti pergi sesudah perpustakaan?",
            promptEmoji = "🍦",
            options = listOf(
                FlashcardOption("Toko es krim", "🍨"),
                FlashcardOption("Taman bermain", "🛝"),
                FlashcardOption("Pasar buah", "🏪"),
                FlashcardOption("Sekolah", "🏫")
            ),
            correctIndex = 1,
            hint = "Tempat kedua yang dikunjungi Siti."
        ),

        // ==================== DETAIL CERITA PENDEK (7 soal) ====================
        FlashcardQuestion(
            theme = QuestionTheme.CERITA,
            level = DifficultyLevel.MUDAH,
            question = "Di pagi yang cerah, Dani membawa payung biru ke rumah nenek. Apa warna payung Dani?",
            promptEmoji = "☂️",
            options = listOf(
                FlashcardOption("Biru", "🔵"),
                FlashcardOption("Merah", "🔴"),
                FlashcardOption("Kuning", "🟡")
            ),
            correctIndex = 0,
            hint = "Sama seperti warna langit cerah."
        ),
        FlashcardQuestion(
            theme = QuestionTheme.CERITA,
            level = DifficultyLevel.MUDAH,
            question = "Lala dan adiknya pergi ke kebun binatang naik bus. Mereka senang melihat gajah besar. Hewan apa yang mereka lihat?",
            promptEmoji = "🦁",
            options = listOf(
                FlashcardOption("Jerapah", "🦒"),
                FlashcardOption("Harimau", "🐯"),
                FlashcardOption("Gajah besar", "🐘")
            ),
            correctIndex = 2,
            hint = "Hewan besar yang punya belalai panjang."
        ),
        FlashcardQuestion(
            theme = QuestionTheme.CERITA,
            level = DifficultyLevel.MUDAH,
            question = "Tono kehilangan pensilnya di taman, lalu temannya bernama Sinta menemukannya di dekat bangku. Siapa yang menemukan pensil Tono?",
            promptEmoji = "✏️",
            options = listOf(
                FlashcardOption("Tono", "👦"),
                FlashcardOption("Sinta", "👧"),
                FlashcardOption("Pak Guru", "👨‍🏫")
            ),
            correctIndex = 1,
            hint = "Dengarkan nama teman perempuan Tono."
        ),
        FlashcardQuestion(
            theme = QuestionTheme.CERITA,
            level = DifficultyLevel.MUDAH,
            question = "Nenek membuat kue bolu pisang di dapur bersama cucunya, Edo. Di mana nenek membuat kue?",
            promptEmoji = "🍰",
            options = listOf(
                FlashcardOption("Di halaman", "🌳"),
                FlashcardOption("Di kamar", "🛏️"),
                FlashcardOption("Di dapur", "🍳")
            ),
            correctIndex = 2,
            hint = "Tempat memasak dan membuat kue."
        ),
        FlashcardQuestion(
            theme = QuestionTheme.CERITA,
            level = DifficultyLevel.SEDANG,
            question = "Kemarin sore, Riko naik sepeda merah menuju toko buku untuk membeli buku gambar dan krayon. Benda apa saja yang ingin dibeli Riko?",
            promptEmoji = "🎨",
            options = listOf(
                FlashcardOption("Buku gambar & krayon", "🖍️"),
                FlashcardOption("Sepeda & helm", "🚲"),
                FlashcardOption("Bola & topi", "🧢"),
                FlashcardOption("Pensil & tas", "🎒")
            ),
            correctIndex = 0,
            hint = "Dua benda untuk menggambar."
        ),
        FlashcardQuestion(
            theme = QuestionTheme.CERITA,
            level = DifficultyLevel.SEDANG,
            question = "Di pantai, Maya membangun istana pasir dengan kerang putih, sementara ayahnya berenang. Apa yang Maya pakai untuk menghias istana pasirnya?",
            promptEmoji = "🏖️",
            options = listOf(
                FlashcardOption("Daun hijau", "🍃"),
                FlashcardOption("Bunga mawar", "🌹"),
                FlashcardOption("Kerang putih", "🐚"),
                FlashcardOption("Batu hitam", "🪨")
            ),
            correctIndex = 2,
            hint = "Benda kecil cantik dari pantai."
        ),
        FlashcardQuestion(
            theme = QuestionTheme.CERITA,
            level = DifficultyLevel.SEDANG,
            question = "Seekor kelinci bernama Kiki melompat mencari wortel di kebun Paman Joko pada hari Minggu. Kapan Kiki pergi ke kebun?",
            promptEmoji = "📅",
            options = listOf(
                FlashcardOption("Hari Senin", "1️⃣"),
                FlashcardOption("Hari Jumat", "5️⃣"),
                FlashcardOption("Hari Sabtu", "6️⃣"),
                FlashcardOption("Hari Minggu", "🌟")
            ),
            correctIndex = 3,
            hint = "Hari libur di akhir pekan."
        ),

        // ==================== LOGIKA & INSTRUKSI 2 LANGKAH (7 soal) ====================
        FlashcardQuestion(
            theme = QuestionTheme.LOGIKA,
            level = DifficultyLevel.MUDAH,
            question = "Jika di luar sedang turun hujan deras, benda apa yang sebaiknya kamu bawa agar tidak basah?",
            promptEmoji = "🌧️",
            options = listOf(
                FlashcardOption("Kacamata hitam", "🕶️"),
                FlashcardOption("Payung", "☂️"),
                FlashcardOption("Kipas angin", "🌀")
            ),
            correctIndex = 1,
            hint = "Benda pelindung dari air hujan."
        ),
        FlashcardQuestion(
            theme = QuestionTheme.LOGIKA,
            level = DifficultyLevel.MUDAH,
            question = "Dengarkan dua instruksi ini: pertama tepuk tangan dua kali, lalu sentuh hidungmu. Mana urutan yang benar?",
            promptEmoji = "👏",
            options = listOf(
                FlashcardOption("Tepuk tangan lalu sentuh hidung", "👃"),
                FlashcardOption("Lompat lalu tidur", "🛌"),
                FlashcardOption("Sentuh kaki lalu makan", "🦶")
            ),
            correctIndex = 0,
            hint = "Ingat langkah pertama dan kedua."
        ),
        FlashcardQuestion(
            theme = QuestionTheme.LOGIKA,
            level = DifficultyLevel.MUDAH,
            question = "Ada tiga buah manis: jeruk, mangga, dan anggur. Satu benda yang bukan buah adalah sepeda. Mana yang bukan buah?",
            promptEmoji = "🍇",
            options = listOf(
                FlashcardOption("Jeruk", "🍊"),
                FlashcardOption("Mangga", "🥭"),
                FlashcardOption("Sepeda", "🚲")
            ),
            correctIndex = 2,
            hint = "Benda yang tidak bisa dimakan."
        ),
        FlashcardQuestion(
            theme = QuestionTheme.LOGIKA,
            level = DifficultyLevel.MUDAH,
            question = "Instruksi: ambil buku lalu taruh di atas meja belajar. Benda apa yang harus kamu ambil?",
            promptEmoji = "📖",
            options = listOf(
                FlashcardOption("Buku", "📘"),
                FlashcardOption("Bantal", "🛏️"),
                FlashcardOption("Sendok", "🥄")
            ),
            correctIndex = 0,
            hint = "Benda yang biasa ada di meja belajar."
        ),
        FlashcardQuestion(
            theme = QuestionTheme.LOGIKA,
            level = DifficultyLevel.SEDANG,
            question = "Ibu berpesan: kalau susu sudah dingin masukkan ke kulkas, tapi kalau lampu menyala matikan dulu. Sekarang lampu ruang tamu masih menyala. Apa yang harus kamu lakukan?",
            promptEmoji = "💡",
            options = listOf(
                FlashcardOption("Minum susu panas", "☕"),
                FlashcardOption("Matikan lampu", "🔌"),
                FlashcardOption("Buka jendela", "🪟"),
                FlashcardOption("Siram tanaman", "🌿")
            ),
            correctIndex = 1,
            hint = "Perhatikan pesan ibu tentang lampu."
        ),
        FlashcardQuestion(
            theme = QuestionTheme.LOGIKA,
            level = DifficultyLevel.SEDANG,
            question = "Instruksi dua langkah: hitung dulu ada berapa dua ditambah satu, lalu pilih benda sesuai jumlah itu. Berapa jumlah yang benar?",
            promptEmoji = "🔢",
            options = listOf(
                FlashcardOption("Dua (2)", "2️⃣"),
                FlashcardOption("Empat (4)", "4️⃣"),
                FlashcardOption("Tiga (3)", "3️⃣"),
                FlashcardOption("Lima (5)", "5️⃣")
            ),
            correctIndex = 2,
            hint = "Angkat dua jari, tambah satu jari lagi."
        ),
        FlashcardQuestion(
            theme = QuestionTheme.LOGIKA,
            level = DifficultyLevel.SEDANG,
            question = "Hari ini Adi punya dua tugas: merapikan mainan dulu, lalu baru boleh menggambar. Sekarang Adi belum merapikan mainan. Apa yang harus Adi lakukan dulu?",
            promptEmoji = "🧸",
            options = listOf(
                FlashcardOption("Langsung menggambar", "🖍️"),
                FlashcardOption("Menonton TV", "📺"),
                FlashcardOption("Tidur siang", "😴"),
                FlashcardOption("Merapikan mainan", "📦")
            ),
            correctIndex = 3,
            hint = "Tugas pertama harus selesai lebih dulu."
        )
    )
}
