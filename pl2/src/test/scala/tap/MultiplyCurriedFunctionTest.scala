package tap

import scala.language.adhocExtensions
import org.scalatest.funsuite.AnyFunSuite
import MultiplyCurriedFunction.*

class MultiplyCurriedFunctionTest extends AnyFunSuite:
  test("multiplyBy2"):
    val multiplyBy2 = multiply(2)
    val l = (1 to 5).map(multiplyBy2)

    assert(l === List(2, 4, 6, 8, 10))

  test("multiplyBy3"):
    val multiplyBy3 = multiply(3)
    val l = (1 to 5).map(multiplyBy3)

    assert(l === List(3, 6, 9, 12, 15))
