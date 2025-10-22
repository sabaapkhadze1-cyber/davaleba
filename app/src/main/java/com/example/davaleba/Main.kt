package com.example.davaleba

fun main() {

    val acc1 = SavingsAccount("S101", "გიორგი გ.")
    val acc2 = VIPAccount("V202", "მარიამი ა.")


    println("--- Testing Savings Account ---")
    acc1.deposit(1000.0)
    println("Attempting to withdraw 300.0 :")
    acc1.withdraw(300.0)
    println("Attempting to withdraw 600.0 :")
    acc1.withdraw(600.0)
    acc1.printInfo()
    println()


    println("--- Testing VIP Account ---")
    acc2.deposit(1000.0)
    println("Attempting to withdraw 50.0 :")
    acc2.withdraw(50.0)
    acc2.printInfo()
    println("\n" + "=".repeat(30) + "\n")


    println("--- Demonstrating Polymorphism (Bonus) ---")
    val accounts: List<Account> = listOf(acc1, acc2)

    for (account in accounts) {
        println("Depositing 50.0 to account: ${account.accountNumber}")
        account.deposit(50.0) //
        account.printInfo()
        println()
    }
}
