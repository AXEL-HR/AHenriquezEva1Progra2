package cl.axhenrod.ahenriquezeva1.Modelo

class CuentaMesa(
    private val mesa: Int
) {
    private val _items: MutableList<ItemMesa> = mutableListOf()
    var propina: Boolean = true

    fun agregarItem(itemMenu: ItemMenu, cantidad: Int) {
        _items.add(ItemMesa(itemMenu, cantidad))
    }
    fun agregarItem(itemMesa: ItemMesa) {
        _items.add(itemMesa)
    }
    fun calcularTotalSinPropina(): Int {
        return _items.sumOf { it.calcularSubtotal() }
    }
    fun calcularPropina(): Int {
        return if (propina) {
            (calcularTotalSinPropina() * 0.10).toInt()
        }else {0}
    }
    fun calcularTotalConPropina(): Int {
        return calcularTotalSinPropina() + calcularPropina()
    }
    fun hacerPedido(): List<ItemMesa> = _items.toList()
    fun actualizarPedido(nombre: String, cantidad: Int) {
        val item = _items.find { it.itemMenu.nombre == nombre }
        item?.cantidad = cantidad
    }
    fun hacerPedido(nombre: String): ItemMesa? {
        return _items.find { it.itemMenu.nombre == nombre }
    }
    fun cantidadFormateada(cantidadDinero: Int): String {
        val formateado = java.text.NumberFormat.getNumberInstance(java.util.Locale("es", "CL"))
        formateado.maximumFractionDigits = 0
        return "$${formateado.format(cantidadDinero.toDouble())}"
    }
}