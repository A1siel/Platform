package kz.rymbek.platform.common.base.model.utils

import io.konform.validation.Constraint
import io.konform.validation.ValidationBuilder
import io.konform.validation.constraints.notBlank

fun ValidationBuilder<Long>.greaterThan(
    min: Long,
    message: String = "Значение должно быть больше $min",
): Constraint<Long> = constrain(message) { it > min }

fun ValidationBuilder<Double>.latitudeRange(): Constraint<Double> =
    constrain("Широта должна быть в диапазоне -90..90") { it in -90.0..90.0 }

fun ValidationBuilder<Double>.longitudeRange(): Constraint<Double> =
    constrain("Долгота должна быть в диапазоне -180..180") { it in -180.0..180.0 }

private fun String.toFiniteDoubleOrNull(): Double? =
    trim().replace(',', '.').toDoubleOrNull()?.takeIf { it.isFinite() }

// Числа, введённые строкой. Каждое правило отвечает за свой случай
// (пусто / не число / не больше нуля), поэтому на поле одна ошибка.
fun ValidationBuilder<String>.finiteDecimal(
    message: String = "Введите корректное число",
): Constraint<String> = constrain(message) { it.isBlank() || it.toFiniteDoubleOrNull() != null }

fun ValidationBuilder<String>.positiveNumber(
    message: String = "Число должно быть больше нуля",
): Constraint<String> = constrain(message) {
    val number = it.toFiniteDoubleOrNull()
    number == null || number > 0.0 // пусто и «не число» проверяют другие правила
}

fun ValidationBuilder<String>.requiredPositiveDecimal(blankMessage: String) {
    notBlank() hint blankMessage
    finiteDecimal()
    positiveNumber()
}