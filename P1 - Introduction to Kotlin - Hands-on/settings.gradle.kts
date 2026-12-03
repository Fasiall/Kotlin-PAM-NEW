rootProject.name = "p1-introduction-to-kotlin"

listOf("handson1", "handson2", "handson3").forEach { nama ->
    include("$nama-latihan")
    if (file("$nama-solusi").exists()) {
        include("$nama-solusi")
    }
}
