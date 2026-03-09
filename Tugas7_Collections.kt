// =======================================
// Tugas 7 - Collections Mahasiswa
// Nama : HILYA FITRI
// NIM  : F1D02310009
// =======================================

// Data class mahasiswa
data class NilaiMahasiswa(
    val nim: String,
    val nama: String,
    val mataKuliah: String,
    val nilai: Int
)

// Fungsi menentukan grade
fun getGrade(nilai: Int): String {
    return when (nilai) {
        in 85..100 -> "A"
        in 70..84 -> "B"
        in 60..69 -> "C"
        in 50..59 -> "D"
        else -> "E"
    }
}

fun main() {

    val mahasiswa = listOf(

        NilaiMahasiswa("2024001", "Budi Santoso", "Pemrograman", 85),
        NilaiMahasiswa("2024002", "Ani Wijaya", "Pemrograman", 92),
        NilaiMahasiswa("2024003", "Citra Dewi", "Pemrograman", 68),
        NilaiMahasiswa("2024004", "Dani Pratama", "Pemrograman", 45),
        NilaiMahasiswa("2024005", "Eka Putri", "Pemrograman", 77),
        NilaiMahasiswa("2024006", "Fajar Hidayat", "Pemrograman", 80),
        NilaiMahasiswa("2024007", "Gita Lestari", "Pemrograman", 59),
        NilaiMahasiswa("2024008", "Hadi Saputra", "Pemrograman", 73),
        NilaiMahasiswa("2024009", "Indah Sari", "Pemrograman", 66),
        NilaiMahasiswa("2024010", "Joko Prasetyo", "Pemrograman", 90)

    )

    println("===== DATA NILAI MAHASISWA =====")

    mahasiswa.forEachIndexed { index, m ->
        println("${index+1}. ${m.nim} - ${m.nama} - ${m.mataKuliah} - ${m.nilai}")
    }

    println()
    println("===== STATISTIK =====")

    println("Total Mahasiswa : ${mahasiswa.size}")

    val rataRata = mahasiswa.map { it.nilai }.average()
    println("Rata-rata Nilai : $rataRata")

    val tertinggi = mahasiswa.maxByOrNull { it.nilai }
    val terendah = mahasiswa.minByOrNull { it.nilai }

    println("Nilai Tertinggi : ${tertinggi?.nilai} (${tertinggi?.nama})")
    println("Nilai Terendah  : ${terendah?.nilai} (${terendah?.nama})")

    println()
    println("===== MAHASISWA LULUS =====")

    val lulus = mahasiswa.filter { it.nilai >= 70 }

    lulus.forEachIndexed { index, m ->
        println("${index+1}. ${m.nama} - ${m.nilai} (${getGrade(m.nilai)})")
    }

    println()
    println("===== MAHASISWA TIDAK LULUS =====")

    val tidakLulus = mahasiswa.filter { it.nilai < 70 }

    tidakLulus.forEach {
        println("${it.nama} - ${it.nilai}")
    }

    println()
    println("===== SORTING NILAI DESCENDING =====")

    val sortedDesc = mahasiswa.sortedByDescending { it.nilai }

    sortedDesc.forEach {
        println("${it.nama} - ${it.nilai}")
    }

    println()
    println("===== JUMLAH PER GRADE =====")

    val grouped = mahasiswa.groupBy { getGrade(it.nilai) }

    grouped.forEach { grade, data ->
        println("Grade $grade : ${data.size} mahasiswa")
    }

    println()
    println("===== PENCARIAN NAMA (mengandung 'a') =====")

    val cari = mahasiswa.filter { it.nama.contains("a", ignoreCase = true) }

    cari.forEach {
        println("${it.nama} - ${it.nilai}")
    }
}