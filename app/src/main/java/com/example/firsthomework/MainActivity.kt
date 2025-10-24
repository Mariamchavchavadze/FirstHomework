package com.example.firsthomework

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val acc1 = SavingsAccount("S101", "გიორგი გ.")
        val acc2 = VIPAccount("V202", "მარიამ ა.")

        acc1.deposit(1000.0)
        acc1.withdraw(300.0)
        acc1.withdraw(600.0)

        acc2.deposit(1000.0)
        acc2.withdraw(50.0)
        acc2.printInfo()

        val accounts: List<Account> = listOf(acc1, acc2)
        for (account in accounts) {
            account.deposit(50.0)
            account.printInfo()
        }
    }
}
