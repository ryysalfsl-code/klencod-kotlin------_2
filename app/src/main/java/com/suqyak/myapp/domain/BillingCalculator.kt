package com.emple.myapp.domain

import com.emple.myapp.StoreCommissionMode
import com.emple.myapp.StoreCommissionShare
import com.emple.myapp.StoreInvoiceCalcResult
import com.emple.myapp.StoreZoneConfig
import kotlin.math.max
import kotlin.math.roundToLong

object BillingCalculator {
    private fun roundMoney(value: Double): Double =
        (value * 100.0).roundToLong() / 100.0

    fun calculate(
        zone: StoreZoneConfig,
        prevReading: Double,
        currReading: Double
    ): StoreInvoiceCalcResult {
        require(currReading >= prevReading) { "القراءة الحالية أقل من السابقة" }

        val liters = max(0.0, currReading - prevReading)
        val totalAmount = roundMoney(liters * zone.pricePerLiter)

        val shares = zone.rules.map { rule ->
            val rawAmount = when (rule.mode) {
                StoreCommissionMode.PER_LITER -> liters * rule.value
                StoreCommissionMode.FIXED -> rule.value
            }
            StoreCommissionShare(
                employeeId = rule.employeeId,
                employeeName = rule.employeeName,
                employeePhone = rule.employeePhone,
                jobRole = rule.jobRole,
                amount = roundMoney(rawAmount)
            )
        }

        val totalCommissions = roundMoney(shares.sumOf { it.amount })
        return StoreInvoiceCalcResult(
            liters = liters,
            totalAmount = totalAmount,
            shares = shares,
            totalCommissions = totalCommissions
        )
    }
}
