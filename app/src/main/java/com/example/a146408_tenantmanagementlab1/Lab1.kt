package com.example.a146408_tenantmanagementlab1

fun main() {
    //println allows for the words in the brackets and double quotations to be printed out as is
    println("Welcome to Tenant Management System - Group X")
    //val is used for the tenant's name and it is unchangeable once assigned
    val tenantName = "Kenslie Oguta"
    //var is used for the tenant's rent balance and is changeable as it can be reassigned later in the code
    var rentBalance = 15000
    //when we try to reassign tenantName it returns error val cannot be reassigned
    //tenantName="Shaniqua Oguta"
    //while for the rent balance it gets reassigned with no error and takes the latest value put in the code
     rentBalance=12000
    //we use the println to prove what is returned by the system
    println("\nTask 2:")
    //we use the println to prove what is returned by the system
    println("\n Name: $tenantName,  Balance: ${rentBalance}")
    //int stores whole numbers
    val numberOfTenants: Int = 12
    //double stores numbers with decimal points
    val rentPerMonth: Double = 23000.70
    //boolean stores true or false values
    val isRentPaid: Boolean = false
    //string stores sequence of characters
    val blockName: String = "Chunguza Apartments"
    //char stores a single character
    val blockCode: Char = 'A'
    println("\nTask 3:")
    println("Tenants (Int): $numberOfTenants")
    println("Rent (Double): $rentPerMonth")
    println("Paid (Boolean): $isRentPaid")
    println("Block Name (String): $blockName")
    println("Block Code (Char): $blockCode")

    val contractSigned=true
    val monthlyRent = 15000
    //annual rent is calculated by multiplying the annual rent by number of months in a year
    val annualRent = monthlyRent * 12
    println("\nTask 4:")
    println("Annual rent: $annualRent")
    //Comparison operator which checks if rent balance is greater than 0
    val rentBalancepositive = rentBalance > 0.0
    println("Is Rent Balance > 0: $rentBalancepositive")

    // Checks if the tenant has paid rent and signed the contract
    //The && operator only returns true if both are true
    val checkPaidAndSigned = isRentPaid && contractSigned
    println("Paid AND Signed (&&): $checkPaidAndSigned")

    // Checks if the tenant has paid rent or signed the contract
    //The || operator returns true if either variable is true
    val checkPaidOrSigned = isRentPaid || contractSigned
    println("Paid OR Signed (||): $checkPaidOrSigned")
    println("\nTask 5:")
    //if else statement checks if rent balance is equal to 0 if it is rent is fully paid otherwise there is some missing payment

    if (rentBalance == 0) {
        println("Rent fully paid")
    } else {
        println("Payment pending")
    }

    // Checks the apartment block code against specific cases
    when (blockCode) {
        'A' -> println("Block A")
        'B' -> println("Block B")
        else -> println("Unknown Block")
    }

    // for loop
    val tenants = listOf("John Chuma", "Elizabeth Kagure", "Peter Omondi")
    for (name in tenants) {
        println(name)
    }

    // while loop
    var balance = 3000
    while (balance > 0) {
        println("Remaining: $balance")
        balance -= 1000
    }

    // do-while loop
    do {
        println("At least one reminder sent")
    } while (balance > 0)

    println("\nTask 6:")
    val tenantList = mutableListOf("John Chuma", "Elizabeth Kagure")
    tenantList.add("Peter Omondi")
    tenantList.remove("Elizabeth Kagure")
    println(tenantList)

    val rbalances = arrayOf(1200, 0, 4500)
    // Printing an Array directly usually prints its memory location
    println("array printed directly:$rbalances")
    println(rbalances.contentToString())

    println("\nTask 7:")

    // The '?' allows the String variable to hold a null value
    var tenantEmail: String? = "diana@example.com"

    // ?. - Only runs the code inside the 'let' block IF the email is NOT null
    // This prevents a program crash (NullPointerException).
    tenantEmail?.let { email ->
        println("Tenant email (Safe Call): $email")
    }

    // Now set the email to null to test the fallback mechanism
    tenantEmail = null

    // Elvis Operator (?:) - Provides a default value ("No email provided") if the
    // variable on the left (tenantEmail) is null.
    val displayEmail = tenantEmail ?: "No email provided"
    println("Tenant email (Elvis Operator): $displayEmail")
    // Null safety is important in tenant management systems because many fields, like secondary contact information (email), are optional. Null safety features prevent the application from crashing when trying to access these missing values
}

