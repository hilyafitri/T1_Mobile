// ========================================
// Sistem Toko Online
// Nama : HILYA FITRI
// NIM  : F1D02310009
// ========================================

// Data class produk
data class Produk(
    val id: Int,
    val nama: String,
    val harga: Double,
    var stok: Int
)

// Item keranjang
data class CartItem(
    val produk: Produk,
    var jumlah: Int
)

// Sealed class status order
sealed class OrderStatus {
    object Pending : OrderStatus()
    object Processing : OrderStatus()
    object Delivered : OrderStatus()
}

// Sealed class metode pembayaran
sealed class PaymentMethod {
    object Cash : PaymentMethod()
    object Transfer : PaymentMethod()
    object EWallet : PaymentMethod()
}

// Keranjang belanja
class ShoppingCart {

    private val items = mutableListOf<CartItem>()

    fun tambahProduk(produk: Produk, jumlah: Int) {

        val existing = items.find { it.produk.id == produk.id }

        if (existing != null) {
            existing.jumlah += jumlah
        } else {
            items.add(CartItem(produk, jumlah))
        }

        println("${produk.nama} berhasil ditambahkan ke keranjang")
    }

    fun tampilkanKeranjang() {

        println("\n===== KERANJANG BELANJA =====")

        if (items.isEmpty()) {
            println("Keranjang masih kosong")
            return
        }

        items.forEach {
            println("${it.produk.nama} x${it.jumlah} = ${it.produk.harga * it.jumlah}")
        }
    }

    fun totalHarga(): Double {
        return items.sumOf { it.produk.harga * it.jumlah }
    }

    fun getItems(): List<CartItem> {
        return items
    }
}

// Program utama
fun main() {

    val daftarProduk = listOf(
        Produk(1, "Laptop", 8000000.0, 5),
        Produk(2, "Mouse", 150000.0, 10),
        Produk(3, "Keyboard", 300000.0, 7)
    )

    val cart = ShoppingCart()

    var jalan = true

    while (jalan) {

        println("\n===== TOKO ONLINE =====")
        println("1. Lihat Produk")
        println("2. Tambah ke Keranjang")
        println("3. Lihat Keranjang")
        println("4. Checkout")
        println("5. Keluar")

        print("Pilih menu: ")
        val pilihan = readLine()!!.toInt()

        when (pilihan) {

            1 -> {
                println("\n===== DAFTAR PRODUK =====")

                daftarProduk.forEach {
                    println("${it.id}. ${it.nama} - Rp${it.harga} (stok ${it.stok})")
                }
            }

            2 -> {

                println("\nMasukkan ID produk: ")
                val id = readLine()!!.toInt()

                val produk = daftarProduk.find { it.id == id }

                if (produk != null) {

                    print("Jumlah beli: ")
                    val jumlah = readLine()!!.toInt()

                    if (jumlah <= produk.stok) {
                        cart.tambahProduk(produk, jumlah)
                        produk.stok -= jumlah
                    } else {
                        println("Stok tidak cukup")
                    }

                } else {
                    println("Produk tidak ditemukan")
                }
            }

            3 -> {
                cart.tampilkanKeranjang()
            }

            4 -> {

                val total = cart.totalHarga()

                println("\nTotal Belanja: Rp$total")

                println("Pilih metode pembayaran:")
                println("1. Cash")
                println("2. Transfer")
                println("3. EWallet")

                val bayar = readLine()!!.toInt()

                val metode = when (bayar) {
                    1 -> PaymentMethod.Cash
                    2 -> PaymentMethod.Transfer
                    else -> PaymentMethod.EWallet
                }

                // Lambda diskon 10%
                val diskon: (Double) -> Double = { harga ->
                    harga * 0.9
                }

                val totalAkhir = diskon(total)

                println("\n===== CHECKOUT =====")
                println("Metode Pembayaran: $metode")
                println("Total setelah diskon: Rp$totalAkhir")
                println("Status Pesanan: Pending")
            }

            5 -> {
                jalan = false
                println("Terima kasih telah menggunakan toko online")
            }

            else -> println("Menu tidak tersedia")
        }
    }
}