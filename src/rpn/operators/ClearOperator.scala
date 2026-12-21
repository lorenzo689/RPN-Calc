package rpn.operators

import rpn.RPNStack

class ClearOperator extends Operator:
  def performOperation(numbers: RPNStack): Double = {
    while (!numbers.isEmpty()) numbers.pop()
    0;
  }

  def handlesOperatorCharacter(operatorCharacter: String): Boolean =
    operatorCharacter.equals("C");
