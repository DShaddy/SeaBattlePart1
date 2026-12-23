fun createEmptyField(size: Int = 10): Array<CharArray> {
    return Array(size) { CharArray(size) { '.' } }
}

fun formatCell(cell: Char, showShips: Boolean): String {
    val visibleChar = if (!showShips && cell == '#') '.' else cell
    return when (visibleChar) {
        'X' -> "\u001B[31mX\u001B[0m"
        'O' -> "\u001B[34mO\u001B[0m"
        '#' -> "\u001B[32m#\u001B[0m"
        else -> "$visibleChar"
    }
}

fun printField(
    field: Array<CharArray>,
    title: String,
    showShips: Boolean = true,
    debug: Boolean = false
) {
    val size = field.size

    if (debug) {
        println("=== $title (debug) ===")
        val border = "   " + "+---".repeat(size) + "+"
        print("    ")
        for (c in field.indices) {
            print(if (c < 10) " $c  " else " $c ")
        }
        println()
        println(border)
        for (r in field.indices) {
            print(if (r < 10) " $r |" else "$r |")
            for (c in field[r].indices) {
                print(" ${formatCell(field[r][c], showShips)} |")
            }
            println()
            println(border)
        }
    } else {
        println("=== $title ===")
        print("   ")
        for (c in field.indices) {
            print("$c ")
        }
        println()
        for (r in field.indices) {
            print(if (r < 10) "$r  " else "$r ")
            for (c in field[r].indices) {
                print("${formatCell(field[r][c], showShips)} ")
            }
            println()
        }
    }
    println()
}

fun printBothFields(
    playerField: Array<CharArray>,
    enemyField: Array<CharArray>,
    showEnemyShips: Boolean = false
) {
    if (playerField.size != enemyField.size) {
        println("Ошибка: поля должны быть одного размера!")
        return
    }

    val size = playerField.size
    val gap = "     "
    val fieldWidth = 3 + size * 2

    val leftTitle = "=== Ваше поле ===".padEnd(fieldWidth)
    val rightTitle = "=== Поле противника ==="
    println("$leftTitle$gap$rightTitle")

    print("   ")
    for (c in 0 until size) print("$c ")
    if (size > 10) {
        print(" ".repeat(size - 10))
    }
    print(gap)
    print("   ")
    for (c in 0 until size) print("$c ")
    println()

    for (r in 0 until size) {
        print(if (r < 10) "$r  " else "$r ")
        for (c in 0 until size) {
            print("${formatCell(playerField[r][c], true)} ")
        }

        print(gap)

        print(if (r < 10) "$r  " else "$r ")
        for (c in 0 until size) {
            print("${formatCell(enemyField[r][c], showEnemyShips)} ")
        }
        println()
    }
    println()
}

fun printFields(
    fields: Array<Array<CharArray>>,
    titles: Array<String>,
    showShips: BooleanArray
) {
    if (fields.isEmpty()) return

    if (fields.size != titles.size || fields.size != showShips.size) {
        println("Ошибка: количество полей, заголовков и флагов должно совпадать!")
        return
    }

    val maxHeight = fields.maxOf { it.size }
    val gap = "     "

    for (i in fields.indices) {
        val width = 3 + fields[i].size * 2
        val header = "=== ${titles[i]} ===".padEnd(width)
        print(header)
        if (i < fields.lastIndex) print(gap)
    }
    println()

    for (i in fields.indices) {
        print("   ")
        for (c in fields[i].indices) {
            print("$c ")
        }
        if (i < fields.lastIndex) print(gap)
    }
    println()

    for (r in 0 until maxHeight) {
        for (i in fields.indices) {
            val field = fields[i]
            val size = field.size
            if (r < size) {
                print(if (r < 10) "$r  " else "$r ")
                for (c in 0 until size) {
                    print("${formatCell(field[r][c], showShips[i])} ")
                }
            } else {
                val emptyRowWidth = 3 + size * 2 + if (size > 10) (size - 10) else 0
                print(" ".repeat(emptyRowWidth))
            }
            if (i < fields.lastIndex) print(gap)
        }
        println()
    }
    println()
}

fun main() {
    val playerField = createEmptyField()
    playerField[3][2] = '#'
    playerField[3][3] = '#'
    playerField[3][4] = '#'
    playerField[3][5] = '#'

    val enemyField = createEmptyField()
    enemyField[5][7] = '#'
    enemyField[6][7] = '#'
    enemyField[7][7] = '#'
    enemyField[5][5] = 'X'
    enemyField[5][6] = 'O'

    printField(playerField, "Ваше поле")
    printField(enemyField, "Поле противника", showShips = false)

    val smallField = createEmptyField(8)
    printField(smallField, "Маленькое поле 8x8")

    val bigField = createEmptyField(12)
    printField(bigField, "Большое поле 12x12")

    printBothFields(playerField, enemyField)

    printField(playerField, "Ваше поле", debug = true)

    val thirdField = createEmptyField(8)
    thirdField[1][1] = '#'
    thirdField[2][2] = 'X'

    val fields = arrayOf(playerField, enemyField, thirdField)
    val titles = arrayOf("Ваше поле", "Противник", "Третье")
    val show = booleanArrayOf(true, false, false)

    printFields(fields, titles, show)
}
