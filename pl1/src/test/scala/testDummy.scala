import org.scalatest.funsuite.AnyFunSuite

import scala.language.adhocExtensions

class testDummy extends AnyFunSuite:
  test("Dummy test"):
    val input = "7"
    val expected = 7
    assert(Dummy.stringToInt(input) === expected)

  test("sumDown test"):
    assert(Dummy.sumDown(5, 0) == 15)
    assert(Dummy.sumDown(0, 0) == 0)
    assert(Dummy.sumDown(1, 0) == 1)
    assert(Dummy.sumDown(-1, 0) == 0)

  test("nSymbol test"):
    assert(Dummy.nSymbol(5, '*', "") == "*****")
    assert(Dummy.nSymbol(0, '*', "") == "")
    assert(Dummy.nSymbol(1, '*', "") == "*")

  test("mult test"):
    assert(Dummy.mult(4, 3) == 12)
    assert(Dummy.mult(0, 0) == 0)
    assert(Dummy.mult(0, 1) == 0)
    assert(Dummy.mult(1, 0) == 0)
    assert(Dummy.mult(-3, -3) == 9)
    assert(Dummy.mult(-3, 4) == -12)
    assert(Dummy.mult(3, -4) == -12)

  test("gcd test"):
    assert(Dummy.gcd(48, 18) == 6)
    assert(Dummy.gcd(0, 5) == 5)
    assert(Dummy.gcd(5, 0) == 5)
    assert(Dummy.gcd(0, 0) == 0)
    assert(Dummy.gcd(54, 24) == 6)
    assert(Dummy.gcd(206, 40) == 2)

  test("pascal_triangle test"):
    val expected =
      """
        |       1
        |      1 1
        |     1 2 1
        |    1 3 3 1
        |   1 4 6 4 1
        |  1 5 10 10 5 1
        | 1 6 15 20 15 6 1
        |1 7 21 35 35 21 7 1""".stripMargin
    assert(Dummy.pascal_triangle(8) == expected)

  test("tail_rec_mul test"):
    assert(Dummy.tail_rec_mult(4, 3) == 12)
    assert(Dummy.tail_rec_mult(0, 0) == 0)
    assert(Dummy.tail_rec_mult(0, 1) == 0)
    assert(Dummy.tail_rec_mult(1, 0) == 0)
    assert(Dummy.tail_rec_mult(-3, -3) == 9)
    assert(Dummy.tail_rec_mult(-3, 4) == -12)
    assert(Dummy.tail_rec_mult(3, -4) == -12)
