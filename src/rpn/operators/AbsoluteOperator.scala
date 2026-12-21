package rpn.operators

import rpn.RPNStack

class AbsoluteOperator extends Operator {

  def performOperation(numbers: RPNStack): Double =
    val result: Double = getAbsolute(numbers.pop())
    numbers.push(result)
    result

  def handlesOperatorCharacter(operatorCharacter: String): Boolean =
    return (operatorCharacter.contentEquals("||"));

  private def getAbsolute(n: Double): Double =
    if (n > 0)
      n;
    else if (n < 0)
      n * -1;
    else
      0
}
