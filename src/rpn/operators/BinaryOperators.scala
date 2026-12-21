abstract class BinaryOperator extends Operator:

  def doOperation(lhs: Int, rhs: Int): Int;

  def performOperation(numbers: RPNStack): Int =
    val rhs = numbers.pop
    val lhs = numbers.pop
    val result = doOperation(lhs, rhs)
    numbers.push(result)
    return result
