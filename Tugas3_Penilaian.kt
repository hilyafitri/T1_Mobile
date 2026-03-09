// =======================================
// Tugas 3 - Sistem Penilaian
// Nama : HILYA FITRI
// NIM  : F1D02310009
// =======================================

fun main() {

    println("===== SISTEM PENILAIAN =====")

    // Input nama mahasiswa
    print("Masukkan Nama Mahasiswa: ")
    val nama = readLine() ?: ""

    // Input nilai
    print("Masukkan Nilai UTS (0-100): ")
    val uts = readLine()!!.toDouble()

    print("Masukkan Nilai UAS (0-100): ")
    val uas = readLine()!!.toDouble()

    print("Masukkan Nilai Tugas (0-100): ")
    val tugas = readLine()!!.toDouble()

    // Validasi nilai
    if (uts !in 0.0..100.0 || uas !in 0.0..100.0 || tugas !in 0.0..100.0) {
        println("Nilai harus berada di antara 0 - 100")
        return
    }

    // Hitung nilai akhir
    val nilaiAkhir = (uts * 0.3) + (uas * 0.4) + (tugas * 0.3)

    // Konversi grade menggunakan when dan range
    val grade = when (nilaiAkhir.toInt()) {
        in 85..100 -> "A"
        in 70..84 -> "B"
        in 60..69 -> "C"
        in 50..59 -> "D"
        else -> "E"
    }

    // Keterangan nilai
    val keterangan = when (grade) {
        "A" -> "Sangat Baik"
        "B" -> "Baik"
        "C" -> "Cukup"
        "D" -> "Kurang"
        else -> "Sangat Kurang"
    }

    // Status kelulusan
    val status = if (nilaiAkhir >= 60) "LULUS" else "TIDAK LULUS"

    println()
    println("===== HASIL PENILAIAN =====")

    println("Nama        : $nama")
    println("Nilai UTS   : $uts (Bobot 30%)")
    println("Nilai UAS   : $uas (Bobot 40%)")
    println("Nilai Tugas : $tugas (Bobot 30%)")
    println("-----------------------------")

    println("Nilai Akhir : $nilaiAkhir")
    println("Grade       : $grade")
    println("Keterangan  : $keterangan")
    println("Status      : $status")

    if (status == "LULUS") {
        println("Selamat! Anda dinyatakan LULUS.")
    } else {
        println("Maaf, Anda belum lulus.")
    }
}