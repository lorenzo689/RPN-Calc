package rpn.operators

import rpn.RPNStack

abstract class BinaryOperator extends Operator:

  def doOperation(lhs: Double, rhs: Double): Double;

  def performOperation(numbers: RPNStack): Double =
    val rhs = numbers.pop()
    val lhs = numbers.pop()
    val result = doOperation(lhs, rhs)
    numbers.push(result)
    return result
