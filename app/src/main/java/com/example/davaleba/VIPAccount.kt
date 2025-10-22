package com.example.davaleba

class VIPAccount(accountNumber: String, ownerName: String) : Account(accountNumber, ownerName) {
    private val transactionFee: Double = 2.0

    override fun withdraw(amount: Double) {
        val totalAmount = amount + transactionFee
        if (getBalance() >= totalAmount) {
            super.withdraw(totalAmount)
        } else {
            println("თანხის გატანისა და ტრანზაქციის საკომისიოს დასარიცხად საკმარისი თანხა არ არის.")
        }
    }
}
