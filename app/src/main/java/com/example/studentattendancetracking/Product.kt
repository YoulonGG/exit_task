package com.example.studentattendancetracking

data class Product(val name: String, val price: String) {
    override fun toString(): String {
        return name
    }
}
