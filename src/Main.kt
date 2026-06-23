package machinekotlin

fun printState(water: Int, milk: Int, coffee: Int, cups: Int, money: Int) {
    println("The coffee machine has:")
    println("$water ml of water")
    println("$milk ml of milk")
    println("$coffee g of coffee beans")
    println("$cups disposable cups")
    println("$$money of money")
}

fun buy(choice: Int, water: Int, milk: Int, coffee: Int, cups: Int, money: Int): List<Int> {
    var w = water
    var m = milk
    var c = coffee
    var cup = cups
    var cash = money
    when (choice) {
        1 -> {
            //Espresso
            w -= 250
            c -= 16
            cash += 4
            cup--
        }
        2 -> {
            //Latte
            w -= 350
            m -= 75
            c -= 20
            cash += 7
            cup--
        }
        3 -> {
            //cappuccino
            w -= 200
            m -= 100
            c -= 12
            cash += 6
            cup--
        }
    }
    return listOf(w,m,c,cup,cash )
}

fun fill(water: Int, milk: Int, coffee: Int, cups: Int): List<Int> {
    println("Write how many ml of water you want to add:")
    val addWater = readln().toInt()
    println("Write how many ml of milk you want to add:")
    val addMilk = readln().toInt()
    println("Write how many grams of coffee beans you want to add:")
    val addCoffee = readln().toInt()
    println("Write how many disposable cups you want to add:")
    val addCups = readln().toInt()
    return listOf(water + addWater, milk + addMilk, coffee + addCoffee, cups + addCups)
}

fun take(money: Int): Int {
    println("I gave you $$money")
    return 0
}

fun main(){
    var water = 400
    var milk = 540
    var coffee = 120
    var cups = 9
    var money = 550

    printState(water, milk, coffee, cups, money)
    println()
    println("Write action (buy, fill, take):")
    when(readln()){
        "buy" -> {
            println("What do you want to buy? 1 - espresso, 2 - latte, 3 - cappuccino:")
            val choice = readln().toInt()
            val result = buy(choice, water, milk, coffee, cups, money)
            water = result[0]
            milk = result[1]
            coffee = result[2]
            cups = result[3]
            money = result[4]
        }
        "fill" -> {
            val result = fill(water, milk, coffee, cups)
            water = result[0]
            milk = result[1]
            coffee = result[2]
            cups = result[3]
        }
        "take" -> {
            money = take(money)
        }
    }
    println()
    printState(water, milk,coffee, cups, money)
}