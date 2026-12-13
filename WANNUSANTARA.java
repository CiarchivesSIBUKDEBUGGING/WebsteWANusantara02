// WAN Nusantara versi konsol: Java 25, compact source file (tanpa class dan tanpa "public static")
// Jalankan dengan: java WanNusantara.java
import java.util.*;                                                    // memakai List, ArrayList, Random, Collections, Arrays

record Soal(String tanya, String[] opsi, String info) {}               // data satu soal; opsi[0] selalu jawaban benar

final Random acak = new Random();                                      // pengacak untuk urutan soal, opsi, dan kartu

// ===================== DATA =====================
final String[][] WAN = {                                               // analogi jaringan komputer dengan Indonesia
        {"LAN", "Suku dan komunitas", "Tiap daerah punya bahasa, adat, dan cara hidup sendiri."},          // padanan LAN
        {"Router", "Bahasa Indonesia", "Penghubung percakapan antardaerah tanpa mengganti bahasa ibu."},   // padanan router
        {"Protokol", "Pancasila dan toleransi", "Aturan bersama agar semua saling mengerti dan menghormati."}, // padanan protokol
        {"Backbone", "Sejarah bersama", "Sumpah Pemuda 1928 menjadi jalur utama yang menyatukan bangsa."}  // padanan backbone
};                                                                     // akhir data WAN

final String[][] SUKU = {                                              // data suku: nama, asal, keterangan
        {"Jawa", "Pulau Jawa", "Suku terbesar; dikenal lewat wayang, gamelan, dan batik."},                // suku Jawa
        {"Sunda", "Jawa Barat", "Rumah bagi angklung, alat musik bambu yang diakui UNESCO 2010."},        // suku Sunda
        {"Minangkabau", "Sumatera Barat", "Matrilineal; rumah gadang beratap seperti tanduk kerbau."},     // suku Minang
        {"Batak", "Sumatera Utara", "Punya kain ulos untuk momen penting dan aksara sendiri."},            // suku Batak
        {"Bugis", "Sulawesi Selatan", "Pelaut ulung pembuat kapal pinisi; mewarisi aksara lontara."},      // suku Bugis
        {"Dayak", "Kalimantan", "Banyak subsuku; terkenal dengan rumah betang yang panjang."},             // suku Dayak
        {"Bali", "Pulau Bali", "Sistem irigasi subak diakui UNESCO pada 2012."},                           // suku Bali
        {"Papua", "Papua", "Ratusan kelompok berbahasa berbeda; noken diakui UNESCO 2012."}                // suku Papua
};                                                                     // akhir data suku

final String[][] BUDAYA = {                                            // data budaya: nama, status, keterangan
        {"Batik", "UNESCO 2009", "Melukis kain dengan lilin; tiap motif punya makna."},                    // batik
        {"Wayang", "UNESCO 2003", "Pertunjukan bayangan dan boneka dengan cerita epos."},                  // wayang
        {"Keris", "UNESCO 2005", "Senjata sekaligus pusaka berbilah berlekuk."},                           // keris
        {"Angklung", "UNESCO 2010", "Satu angklung satu nada, harus dimainkan bersama."},                  // angklung
        {"Subak", "UNESCO 2012", "Pembagian air sawah di Bali lewat musyawarah."},                         // subak
        {"Noken", "UNESCO 2012", "Tas anyam Papua untuk membawa hasil kebun."},                            // noken
        {"Pinisi", "UNESCO 2017", "Kapal layar Bugis dan Makassar."},                                      // pinisi
        {"Gamelan", "UNESCO 2021", "Ansambel musik Jawa dan Bali yang dimainkan bersama."}                 // gamelan
};                                                                     // akhir data budaya

final String[][] AGAMA = {                                             // data agama: nama, hari raya, keterangan
        {"Islam", "Idulfitri, Iduladha", "Pemeluk terbanyak; tradisi mudik menyatukan keluarga."},         // Islam
        {"Kristen Protestan", "Natal, Paskah", "Jemaat banyak di Sumut, NTT, Maluku, Sulut, dan Papua."},  // Protestan
        {"Katolik", "Natal, Paskah", "Jemaat besar di Flores dan sebagian Jawa serta Kalimantan."},        // Katolik
        {"Hindu", "Nyepi, Galungan", "Saat Nyepi, Bali sunyi sehari penuh, bandara pun berhenti."},        // Hindu
        {"Buddha", "Waisak", "Waisak di Borobudur menarik umat dari berbagai daerah."},                    // Buddha
        {"Konghucu", "Imlek", "Imlek jadi libur nasional sejak 2003."},                                    // Konghucu
        {"Penghayat kepercayaan", "Tradisi leluhur", "Sejak putusan MK 2017, bisa dicantumkan di KTP."}    // penghayat
};                                                                     // akhir data agama

final String[] FAKTA = {                                               // kumpulan fakta untuk menu fakta acak
        "Indonesia punya lebih dari 700 bahasa daerah.",                                                   // fakta bahasa
        "Sabang sampai Merauke terbentang lebih dari 5.000 km dan tiga zona waktu.",                       // fakta jarak
        "Bahasa persatuan 1928 berakar Melayu, bukan bahasa suku terbesar.",                               // fakta Sumpah Pemuda
        "Bhinneka Tunggal Ika ada pada pita lambang Garuda Pancasila.",                                    // fakta semboyan
        "Satu angklung hanya satu nada; lagu utuh butuh banyak pemain.",                                   // fakta angklung
        "Indonesia memiliki lebih dari 1.300 suku bangsa."                                                 // fakta suku
};                                                                     // akhir data fakta

final Soal[] BUDAYA_QUIZ = {                                           // bank soal Kuis Budaya
        soal("Alat musik bambu Jawa Barat yang diakui UNESCO?", "Angklung diakui UNESCO 2010.", "Angklung", "Sasando", "Kolintang", "Tifa"),            // soal 1
        soal("Rumah adat Minangkabau?", "Atapnya bergonjong.", "Rumah Gadang", "Joglo", "Honai", "Tongkonan"),                                         // soal 2
        soal("Kapal layar tradisional Bugis dan Makassar?", "Pinisi diakui UNESCO 2017.", "Pinisi", "Jukung", "Lancang Kuning", "Sampan"),             // soal 3
        soal("Tas rajut serat kulit kayu khas Papua?", "Noken diakui UNESCO 2012.", "Noken", "Ulos", "Songket", "Tapis"),                              // soal 4
        soal("Hari raya Hindu saat Bali sunyi total?", "Bandara pun berhenti sehari.", "Nyepi", "Galungan", "Kuningan", "Saraswati"),                  // soal 5
        soal("Kain tenun tradisional suku Batak?", "Ulos dibagikan di upacara adat.", "Ulos", "Tenun Ikat Sumba", "Sasirangan", "Lurik"),              // soal 6
        soal("Sistem pengairan sawah tradisional Bali?", "Subak dikelola lewat musyawarah.", "Subak", "Dam", "Waduk", "Bendungan"),                   // soal 7
        soal("Semboyan Bhinneka Tunggal Ika diambil dari kitab?", "Kakawin Sutasoma karya Mpu Tantular.", "Sutasoma", "Negarakertagama", "Ramayana", "Pararaton") // soal 8
};                                                                     // akhir bank soal budaya

final Soal[] SAPAAN_QUIZ = {                                           // bank soal Tebak Sapaan
        soal("“Horas!” berasal dari suku?", "Salam Batak, artinya sehat dan sejahtera.", "Batak", "Nias", "Minang", "Jawa"),                           // soal 1
        soal("“Ya’ahowu!” berasal dari suku?", "Salam khas Nias.", "Nias", "Batak", "Bugis", "Dayak"),                                                // soal 2
        soal("“Om Swastiastu” berasal dari?", "Salam umat Hindu di Bali.", "Bali", "Sunda", "Betawi", "Bugis"),                                       // soal 3
        soal("“Wilujeng enjing” berasal dari suku?", "Artinya selamat pagi dalam bahasa Sunda.", "Sunda", "Jawa", "Bali", "Karo"),                    // soal 4
        soal("“Sugeng enjing” berasal dari suku?", "Artinya selamat pagi dalam bahasa Jawa halus.", "Jawa", "Sunda", "Minang", "Nias"),                // soal 5
        soal("“Mejuah-juah!” berasal dari suku?", "Salam suku Karo, artinya sejahtera.", "Karo", "Jawa", "Bali", "Bugis")                              // soal 6
};                                                                     // akhir bank soal sapaan

final String[][] DAERAH = {                                           // data Tebak Daerah: nama, alias jawaban, tiga petunjuk (sulit ke mudah)
        {"Sumatera Barat", "sumbar,minangkabau,minang", "Menganut garis keturunan ibu (matrilineal).", "Rumah adatnya bergonjong seperti tanduk kerbau.", "Rendangnya mendunia dan ibu kotanya Padang."},        // Sumatera Barat
        {"Jawa Barat", "jabar,sunda", "Alat musik bambu yang tiap bilahnya hanya satu nada.", "Alat musik itu diakui UNESCO pada 2010.", "Bahasa daerahnya Sunda dan ibu kotanya Bandung."},                    // Jawa Barat
        {"Sulawesi Selatan", "sulsel,bugis,makassar", "Aksara tradisionalnya bernama lontara.", "Pembuat kapal layar pinisi yang terkenal.", "Ibu kota provinsinya Makassar."},                                 // Sulawesi Selatan
        {"Papua", "tanah papua", "Tas rajut serat kulit kayu bernama noken berasal dari sini.", "Rumah adat bundar beratap jerami bernama honai.", "Terletak di ujung timur Indonesia dengan Pegunungan Jayawijaya."}, // Papua
        {"Sumatera Utara", "sumut,batak", "Punya kain tenun ulos untuk momen penting.", "Memiliki Danau Toba, danau vulkanik terbesar di dunia.", "Ibu kota provinsinya Medan."},                          // Sumatera Utara
        {"Jawa Tengah", "jateng", "Rumah adatnya berbentuk joglo.", "Rumah bagi Candi Borobudur.", "Ibu kota provinsinya Semarang."}                                                                          // Jawa Tengah
};                                                                     // akhir data Tebak Daerah

// ===================== PROGRAM UTAMA =====================
void main() {                                                          // titik masuk program (Java 25: tanpa String[] args)
  animasiSalam();                                                    // putar animasi teks pembuka
  boolean jalan = true;                                              // penanda program masih berjalan
  while (jalan) {                                                    // ulangi menu sampai pengguna keluar
    IO.println("\n1. Indonesia sebagai WAN   2. Suku   3. Budaya   4. Agama");   // tampilkan menu bagian pertama
    IO.println("5. Fakta acak   6. Kuis Budaya   7. Tebak Sapaan   8. Tebak Daerah   0. Keluar");     // menu bagian kedua
    int pilih = tanyaAngka("Pilih menu: ", 0, 8);                  // baca pilihan yang valid (0 sampai 8)
    switch (pilih) {                                               // jalankan fitur sesuai pilihan
      case 1 -> tampil("INDONESIA SEBAGAI WAN", WAN);            // tampilkan analogi WAN
      case 2 -> tampil("SUKU", SUKU);                            // tampilkan daftar suku
      case 3 -> tampil("BUDAYA", BUDAYA);                        // tampilkan daftar budaya
      case 4 -> tampil("AGAMA", AGAMA);                          // tampilkan daftar agama
      case 5 -> IO.println("\nTahukah kamu? " + FAKTA[acak.nextInt(FAKTA.length)]); // cetak satu fakta acak
      case 6 -> kuis("KUIS BUDAYA", BUDAYA_QUIZ);                // mulai kuis budaya
      case 7 -> kuis("TEBAK SAPAAN", SAPAAN_QUIZ);               // mulai tebak sapaan
      case 8 -> tebakDaerah();                                  // mulai game tebak daerah
      default -> jalan = false;                                  // pilihan 0: hentikan perulangan
    }                                                              // akhir switch
  }                                                                  // akhir while
  IO.println("Terima kasih! Beragam, tapi tetap satu jua.");         // pesan penutup
}                                                                      // akhir main

// ===================== FUNGSI BANTU =====================
Soal soal(String tanya, String info, String... opsi) {                 // pembuat soal singkat; opsi pertama = jawaban benar
  return new Soal(tanya, opsi, info);                                // bungkus data menjadi satu objek Soal
}                                                                      // akhir soal

int tanyaAngka(String pesan, int min, int maks) {                      // minta angka dalam rentang min sampai maks
  while (true) {                                                     // ulangi sampai input valid
    String teks = IO.readln(pesan).trim();                         // baca input pengguna lalu buang spasi tepi
    try {                                                          // coba ubah teks menjadi angka
      int n = Integer.parseInt(teks);                            // konversi teks ke int
      if (n >= min && n <= maks) return n;                       // angka dalam rentang: kembalikan
    } catch (NumberFormatException e) { }                          // bukan angka: abaikan, minta ulang
    IO.println("Masukkan angka " + min + " sampai " + maks + ".");  // beri petunjuk input yang benar
  }                                                                  // akhir while
}                                                                      // akhir tanyaAngka

void tampil(String judul, String[][] data) {                           // cetak daftar data tiga kolom
  IO.println("\n== " + judul + " ==");                               // cetak judul bagian
  for (String[] d : data) {                                          // telusuri tiap baris data
    IO.println("- " + d[0] + " (" + d[1] + "): " + d[2]);          // cetak nama, keterangan singkat, dan isi
  }                                                                  // akhir for
}                                                                      // akhir tampil

void animasiSalam() {                                                  // animasi teks: pulau menyatu lalu bersalaman
  String[] tahap = {                                                 // daftar bingkai animasi
          "~ Sumatera        ~ Jawa        ~ Kalimantan        ~ Sulawesi        ~ Papua",   // bingkai 1: terpisah
          "   ~ Sumatera    ~ Jawa    ~ Kalimantan    ~ Sulawesi    ~ Papua",              // bingkai 2: mendekat
          "      Sumatera - Jawa - Kalimantan - Sulawesi - Papua",                         // bingkai 3: hampir menyatu
          "               I N D O N E S I A",                                              // bingkai 4: menyatu
          "                🤝  Bhinneka Tunggal Ika"                                        // bingkai 5: bersalaman
  };                                                                 // akhir daftar bingkai
  for (String bingkai : tahap) {                                     // tampilkan bingkai satu per satu
    IO.println(bingkai);                                           // cetak bingkai saat ini
    try {                                                          // jeda perlu penanganan interupsi
      Thread.sleep(600);                                         // tunggu 0,6 detik antarbingkai
    } catch (InterruptedException e) {                             // jika jeda terganggu
      Thread.currentThread().interrupt();                        // pulihkan status interupsi thread
    }                                                              // akhir try
  }                                                                  // akhir for
}                                                                      // akhir animasiSalam

void kuis(String judul, Soal[] bank) {                                 // mesin kuis pilihan ganda untuk bank soal apa pun
  List<Soal> daftar = new ArrayList<>(Arrays.asList(bank));          // salin bank soal ke list yang bisa diacak
  Collections.shuffle(daftar, acak);                                 // acak urutan soal
  int skor = 0;                                                      // skor awal nol
  IO.println("\n== " + judul + " ==");                               // cetak judul kuis
  for (int i = 0; i < daftar.size(); i++) {                          // telusuri tiap soal
    Soal s = daftar.get(i);                                        // ambil soal ke-i
    List<String> opsi = new ArrayList<>(Arrays.asList(s.opsi()));  // salin opsi jawaban ke list
    Collections.shuffle(opsi, acak);                               // acak urutan opsi
    IO.println("\n(" + (i + 1) + "/" + daftar.size() + ") " + s.tanya()); // cetak nomor dan pertanyaan
    for (int j = 0; j < opsi.size(); j++) {                        // telusuri tiap opsi
      IO.println("  " + (j + 1) + ". " + opsi.get(j));           // cetak opsi bernomor
    }                                                              // akhir for opsi
    int jawab = tanyaAngka("Jawabanmu (1-4): ", 1, 4);             // baca pilihan pemain
    boolean benar = opsi.get(jawab - 1).equals(s.opsi()[0]);       // bandingkan dengan jawaban benar (opsi asli ke-0)
    if (benar) skor++;                                             // tambah skor bila benar
    IO.println((benar ? "Benar. " : "Belum tepat. ") + s.info());  // cetak hasil dan penjelasan
  }                                                                  // akhir for soal
  IO.println("\nSkor: " + skor + " dari " + daftar.size());          // cetak skor akhir
}                                                                      // akhir kuis

void tebakDaerah() {                                                   // game menebak daerah dari ciri khasnya
  List<String[]> daftar = new ArrayList<>(Arrays.asList(DAERAH));    // salin data daerah ke list yang bisa diacak
  Collections.shuffle(daftar, acak);                                 // acak urutan daerah
  int skor = 0;                                                      // skor awal nol
  IO.println("\n== TEBAK DAERAH ==");                                // cetak judul game
  IO.println("Tebak daerahnya dari ciri khas. Tebak di petunjuk 1 dapat 3 poin, petunjuk 2 dapat 2 poin, petunjuk 3 dapat 1 poin."); // jelaskan aturan poin
  for (String[] d : daftar) {                                        // telusuri tiap daerah
    IO.println("\n--- Daerah misterius ---");                     // penanda awal ronde
    boolean benar = false;                                         // penanda apakah sudah tertebak
    for (int poin = 3; poin >= 1 && !benar; poin--) {              // poin turun 3,2,1 seiring petunjuk bertambah
      IO.println("Petunjuk " + (4 - poin) + ": " + d[5 - poin]); // cetak petunjuk ke-1 sampai ke-3 (kolom 2 sampai 4)
      String jawab = IO.readln("Tebakanmu ('lanjut' untuk petunjuk berikutnya): ").trim(); // baca tebakan pemain
      if (cocokDaerah(jawab, d)) {                               // jika tebakan sesuai nama atau alias
        benar = true;                                          // tandai sudah tertebak
        skor += poin;                                          // tambahkan poin sesuai nomor petunjuk
        IO.println("Benar! +" + poin + " poin. Jawabannya " + d[0] + "."); // beri tahu hasil
      } else if (poin > 1) {                                     // jika salah dan petunjuk masih ada
        IO.println("Oke, ini petunjuk berikutnya.");          // lanjut ke petunjuk selanjutnya
      }                                                          // akhir if-else
    }                                                              // akhir for petunjuk
    if (!benar) IO.println("Jawabannya: " + d[0] + ".");           // buka jawaban bila petunjuk habis
  }                                                                  // akhir for daerah
  IO.println("\nSkor akhir: " + skor + " dari " + (daftar.size() * 3)); // cetak skor dari skor maksimal
}                                                                      // akhir tebakDaerah

boolean cocokDaerah(String jawab, String[] d) {                        // cek apakah tebakan cocok dengan nama atau alias daerah
  String tebakan = jawab.trim().toLowerCase();                       // samakan huruf kecil agar tidak sensitif kapital
  String[] nama = (d[0] + "," + d[1]).toLowerCase().split(",");      // gabungkan nama utama dan alias lalu pisah per koma
  for (String n : nama) {                                            // telusuri tiap nama yang diterima
    if (tebakan.equals(n.trim())) return true;                     // sama persis: tebakan benar
  }                                                                  // akhir for
  return false;                                                      // tidak ada yang cocok
}                                                                      // akhir cocokDaerah8