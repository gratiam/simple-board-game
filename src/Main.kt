


class Board {
    var board: Array<Array<Char>> = Array(5) { Array(5) { ' ' } }
    fun populate() {
        val firstRow = 0;
        val lastRow = board.size - 1;
        // fully blank
        for (i in 0..<5) {
            for (j in 0..<5) {
                board[i][j] = ' '
            }
        }
        // add x's
        for (i in 0..<5) {
            board[firstRow][i] = 'x'
        }
        // add o's
        for (i in 0..<5) {
            board[lastRow][i] = 'o'
        }
    }
    fun isGameOver() : Boolean {
        var x = 0;
        var o = 0;
        for (i in board.indices) {
            for (j in board[0].indices) {
                if (board[i][j] == 'o') {
                    o++
                } else if (board[i][j] == 'x') {
                    x++
                }
            }
        }
        // if only X or if only O
        if ((x > 0 && o == 0) || (o>0 && x == 0)) {
            return true
        }
        return false
    }
    fun display() {
        println("    A  B  C  D  E")
        println("  +———————————————+")
//        for (i in board.indices) {
//            if ((i)%5 == 0 && i != 0) {
//                print("|\n${(i/5)+1} |")
//            }
//            print(" ${board[i]} ")
//
//        }

        for (i in board.indices) {
            print("${i+1} |")
            for (j in board[i].indices) {
                print(" ${board[i][j]} ")
            }
            print("|\n")
        }
        println("  +———————————————+")
    }
    fun move(from: String, to: String) {
        // ensure valid
        if (from.length != 2 || to.length != 2) return
        // convert to indexes
        val convert:Array<Char> = arrayOf('A', 'B', 'C', 'D', 'E')
        val fromRow:Int = Integer.parseInt(from[1].toString().uppercase())-1
        val fromCol:Int = convert.indexOf(from[0])
        val toRow:Int = Integer.parseInt(to[1].toString().uppercase())-1
        val toCol:Int = convert.indexOf(to[0])

        // move
        val pieceFrom = board[fromRow][fromCol] // get From
        board[fromRow][fromCol] = ' ' // clear From
        board[toRow][toCol] = pieceFrom // overwrite To

    }
}


fun main() {
    //    game loop
    val board = Board()
    board.populate()
    while (!board.isGameOver()) {
        board.display()
        println("Type a move (format: 'from to'; example: 'B1 C2'")
        // get move input
        val input = readln()

        // parse move
        val toFrom = input.split(" ")
        // pass input into board move
        board.move(toFrom[0], toFrom[1])
    }
    println("The game has ended!")


}