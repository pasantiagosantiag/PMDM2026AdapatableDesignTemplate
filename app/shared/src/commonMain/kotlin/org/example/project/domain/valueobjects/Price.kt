package org.example.project.domain.valueobjects
class Price(val amount: Double) {
    init {
        require(amount.isFinite() && amount >= 0.0) {
            "El precio debe ser un número mayor o igual a 0."
        }
    }
}