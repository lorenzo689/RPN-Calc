package rpn.operators

import rpn.RPNStack

trait Operator {
  def performOperation(numbers: RPNStack): Int
  def handlesOperatorCharacter(operatorCharacter: String): Boolean
}
