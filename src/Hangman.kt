import kotlin.random.Random


val words = listOf("elbow", "however", "therefore", "concept", "previous", "potential", "cat", "dog", "house", "happy", "sad", "big")
var word = ""
var guesses = arrayListOf<Char>()
var remainingGuesses = 6
var mistakes = 0
var gameOver = false
fun main(args: Array<String>) {
 setUpGame()
}

fun setUpGame() {
    val wordIndex: Int = Random.nextInt(words.size)
    word = words[wordIndex].uppercase()
    for (i in word.indices) {
        guesses.add('_')
    }
    print(word)
    do {
        printGameStatus()
        println("Please enter a letter")
        val input = readLine() ?: ""
        if (input.isEmpty()) {
            println("Not a valid input. Please try again")
        } else {
            val letter = input[0].uppercaseChar()
            if (word.contains(letter)) {
                for (i in word.indices) {
                    if (word[i] == letter)
                        guesses[i] = letter
                }
                if (!guesses.contains('_'))
                    gameOver = true
            } else {
                println("Not part of the word")
                remainingGuesses--
                mistakes++
                if (mistakes == 6) {
                    gameOver = true
                }
            }

        }
    } while (!gameOver)
    if (mistakes == 6) {
        printGameStatus()
        println("Sorry you have lost the game")
    } else {
        println("You have won ")
    }

}

fun printGameStatus() {
    when (mistakes) {
        0 -> printZeroMistakes()
        1 -> printOneMistakes()
        2 -> printTwoMistakes()
        3 -> printThreeMistakes()
        4 -> printFourMistakes()
        5 -> printFiveMistakes()
        6 -> printSixMistakes()
    }

    print("Word: ")
    for (element in guesses) {
        print(element)
    }
    println("\n You have $remainingGuesses guesses left")

}

fun printZeroMistakes() {
    println("  |------|-")
    println("  |      |")
    println("  |       ")
    println("  |       ")
    println("  |       ")
    println("  |       ")
    println(" /|\\      ")
    println(" /|\\      ")
}

fun printOneMistakes() {
    println("  |------|-")
    println("  |      |")
    println("  |      0 ")
    println("  |       ")
    println("  |       ")
    println("  |       ")
    println(" /|\\      ")
    println(" /|\\      ")
}

fun printTwoMistakes() {
    println("  |------|-")
    println("  |      |")
    println("  |      0 ")
    println("  |      |")
    println("  |      |")
    println("  |       ")
    println(" /|\\      ")
    println(" /|\\      ")
}

fun printThreeMistakes() {
    println("  |------|-")
    println("  |      |")
    println("  |      0 ")
    println("  |     /|")
    println("  |      |")
    println("  |       ")
    println(" /|\\      ")
    println(" /|\\      ")
}

fun printFourMistakes() {
    println("  |------|-")
    println("  |      |")
    println("  |      0 ")
    println("  |     /|\\")
    println("  |      |")
    println("  |       ")
    println(" /|\\      ")
    println(" /|\\      ")
}

fun printFiveMistakes() {
    println("  |------|-")
    println("  |      |")
    println("  |      0 ")
    println("  |     /|\\")
    println("  |      |")
    println("  |     / ")
    println(" /|\\      ")
    println(" /|\\      ")
}

fun printSixMistakes() {
    println("  |------|-")
    println("  |      |")
    println("  |      0 ")
    println("  |     /|\\")
    println("  |      |")
    println("  |     / \\")
    println(" /|\\      ")
    println(" /|\\      ")
}