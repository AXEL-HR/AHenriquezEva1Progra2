package cl.axhenrod.ahenriquezeva1.Modelo

class ItemMenu(
    val nombre: String,
    val precio: Int
) {
    constructor(nombre: String, precio: String) : this(
        nombre,
        precio.replace(".", "").replace("$", "").replace(",", "").toIntOrNull() ?: 0
    )
    fun precioformateado(): String {
        return cantidadFormateada(precio.toDouble())
    }
    private fun cantidadFormateada(cantidadDinero: Double): String {
        val formateado = java.text.NumberFormat.getNumberInstance(java.util.Locale("es", "CL"))
        formateado.maximumFractionDigits = 0
        return "$${formateado.format(cantidadDinero)}"
    }
}