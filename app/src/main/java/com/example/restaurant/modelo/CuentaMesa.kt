package com.example.restaurant.modelo

class CuentaMesa(val mesa: Int, val aceptaPropina: Boolean = true) {
    // atributo privado (MutableList) para guardar los items.
    private val _items: MutableList<com.example.restaurant.modelo.ItemMesa> = mutableListOf()

    // agrega un ItemMesa pasándole ItemMenu y cantidad
    fun agregarItem(itemMenu: com.example.restaurant.modelo.ItemMenu, cantidad: Int) {
        agregarItem(com.example.restaurant.modelo.ItemMesa(cantidad, itemMenu))
    }

    // sobrecarga del método agregarItem.
    fun agregarItem(itemMesa: com.example.restaurant.modelo.ItemMesa) {
        _items.add(itemMesa)
    }

    // recorre _items y suma el subtotal de cada elemento.
    fun calcularTotalSinPropina(): Int {
        return _items.sumOf { it.calcularSubtotal() }
    }

    // si aceptaPropina es true, toma calcularTotalSinPropina() y le aplica el 10% en entero; si no, 0.
    fun calcularPropina(): Int {
        if (aceptaPropina) {
            return calcularTotalSinPropina() / 10
        } else {
            return 0
        }
    }

    // suma los dos métodos anteriores.
    fun calcularTotalConPropina(): Int {
        return calcularTotalSinPropina() + calcularPropina()
    }
}