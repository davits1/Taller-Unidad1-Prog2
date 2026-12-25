package com.example.restaurant.modelo

class ItemMesa(val cantidad: Int, val itemMenu: com.example.restaurant.modelo.ItemMenu) {
    // Limpia string de itemMenu.precio para eliminar todo lo que no sea número (puntos, signo $, etc.), lo convierte a entero y multiplica por cantidad.
    fun calcularSubtotal(): Int {
        val precioLimpio = itemMenu.precio.filter { it.isDigit() }
        return (precioLimpio.toIntOrNull() ?: 0) * cantidad
    }
}