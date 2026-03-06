import scala.annotation.tailrec

object Dummy:
  def stringToInt(s: String): Int = s.toInt

  def sumDown(x: Int, sum: Int): Int =
    if (x <= 0) sum
    else sumDown(x - 1, sum + x)

  def nSymbol(i: Int, c: Char, s: String): String =
    if (i <= 0) s
    else nSymbol(i - 1, c, s + c)

  def mult(x: Long, y: Long): Long =
    if (x == 0 || y == 0) 0
    else if (x < 0 && y < 0) mult(-x, -y)
    else if (x < 0) -mult(-x, y)
    else if (y < 0) -mult(x, -y)
    else x + mult(x, y - 1)

  def gcd(x: Long, y: Long): Long =
    if (y == 0) x
    else gcd(y, x % y)

  def pascal_triangle(n: Int): String =
    val stri =
      for {
        row <- 1 to n
      } yield pascal_row(row, n)
    "\n" + stri.mkString("\n")

  def pascal_row(row: Int, maxCols: Int): String =
    val srow =
      for {
        col <- 1 to row
        v = pascal(row, col)
      } yield s"$v "
    " " * (maxCols - row) + srow.mkString.trim

  def pascal(row: Int, col: Int): Int =
    if (col == 1 || col == row) 1
    else pascal(row - 1, col - 1) + pascal(row - 1, col)

  def tail_rec_mult(x: Long, y: Long): Long =
    @tailrec
    def tail_rec_mult(x: Long, y: Long, acc: Long): Long =
      if (x == 0 || y == 0) acc
      else tail_rec_mult(x, y - 1, acc + x)

    val sign = if ((x < 0) ^ (y < 0)) -1 else 1
    sign * tail_rec_mult(math.abs(x), math.abs(y), 0)

