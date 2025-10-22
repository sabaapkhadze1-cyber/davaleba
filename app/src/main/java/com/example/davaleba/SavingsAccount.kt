package com.example.davaleba

class SavingsAccount(accountNumber: String, ownerName: String) : Account(accountNumber, ownerName) {
    override fun withdraw(amount: Double) {
        if (amount > 500) {
            println("Withdrawal amount exceeds the transaction limit of 500.")
        } else {
            super.withdraw(amount)
        }
    }
}
