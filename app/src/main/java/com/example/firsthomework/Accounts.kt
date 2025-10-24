package com.example.firsthomework

open class Account(
    val accountNumber: String,
    val ownerName: String
) {
    private var balance: Double = 0.0

    fun getBalance(): Double {
        return balance
    }

    protected fun setBalance(newBalance: Double) {  // VIPacc- რომ წვდომა ჰქონდეს ბალანსზე.
        balance = newBalance
    }

    fun deposit(amount: Double) {
        if (amount > 0) {
            balance += amount
            println("Deposit of $amount completed. New balance: $balance")
        } else {
            println("Invalid deposit amount.")
        }
    }

    open fun withdraw(amount: Double) {
        if (amount > 0 && balance >= amount) {
            balance -= amount
            println("Withdrawal of $amount completed. remaining balance: $balance")
        } else {
            println("Withdrawal failed. not enough funds.")
        }
    }

    fun printInfo() {
        println("account Info:")
        println("Account Number: $accountNumber")
        println("Owner Name: $ownerName")
        println("Current Balance: $balance")
    }
}


class SavingsAccount(accountNumber: String, ownerName: String) : Account(accountNumber, ownerName) {
    override fun withdraw(amount: Double) {
        if (amount > 500) {
            println("Withdrawal limit reached.")
        } else {
            super.withdraw(amount)
        }
    }
}

class VIPAccount(
    accountNumber: String,
    ownerName: String,
    val transactionFee: Double = 2.0
) : Account(accountNumber, ownerName) {

    override fun withdraw(amount: Double) {
        val totalAmount = amount + transactionFee
        if (getBalance() >= totalAmount) {
            setBalance(getBalance() - totalAmount)      // <- actually update it
            println("Withdrawal of $amount completed.")
            println("Remaining balance after fee: $${getBalance()}")
        } else {
            println("Withdrawal failed. not enough funds for $amount + $transactionFee.")
        }
    }
}







