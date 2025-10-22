package com.example.davaleba

open class Account(val accountNumber: String, val ownerName: String) {
    private var balance: Double = 0.0

    fun getBalance(): Double {
        return balance
    }

    fun deposit(amount: Double) {
        if (amount > 0) {
            balance += amount
            println("Deposit of $amount successful.")
        }
    }

    open fun withdraw(amount: Double) {
        if (amount > 0 && balance >= amount) {
            balance -= amount
            println("Withdrawal of $amount successful.")
        } else {
            println("Insufficient funds.")
        }
    }

    fun printInfo() {
        println("Account Number: $accountNumber")
        println("Owner Name: $ownerName")
        println("Balance: ${getBalance()}")
    }
}
