package cl.axhenrod.ahenriquezeva1.Modelo

class ItemMesa(
    val itemMenu: ItemMenu,
    var cantidad: Int
) {
    fun calcularSubtotal(): Int {
        return itemMenu.precio * cantidad
    }
    fun subtotalFormateado(): String {
        return cantidadFormateada(calcularSubtotal().toDouble())
    }
    private fun cantidadFormateada(cantidadDinero: Double): String {
        val formateado = java.text.NumberFormat.getNumberInstance(java.util.Locale("es", "CL"))
        formateado.maximumFractionDigits = 0
        return "$${formateado.format(cantidadDinero)}"
    }
}