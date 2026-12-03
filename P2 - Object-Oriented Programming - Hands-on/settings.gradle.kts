rootProject.name = "kotlin-dasar-p2-oop"

listOf("handson1", "handson2", "handson3").forEach { nama ->
    include("$nama-latihan")
    if (file("$nama-solusi").exists()) {
        include("$nama-solusi")
    }
}
