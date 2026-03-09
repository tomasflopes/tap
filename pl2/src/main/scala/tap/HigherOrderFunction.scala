package tap

import scala.annotation.tailrec

object HigherOrderFunction:
  def isEven(x: Int): Boolean = x % 2 == 0

  def isOdd(x: Int): Boolean = x % 2 != 0

  def square(x: Int): Int = x * x

  def cube(x: Int): Int = x * x * x

  def isPrime(x: Int): Boolean =
    @tailrec
    def check(y: Int): Boolean =
      if (y > Math.sqrt(x)) true
      else if (x % y == 0) false
      else check(y + 1)

    x > 1 && check(2)

  def hof(f: Int => Boolean, m: Int => Int, xs: List[Int]): List[Int] = xs.filter(f).map(m)
