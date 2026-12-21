package rpn.operators

import rpn.RPNStack

trait Operator {
  def performOperation(numbers: RPNStack): Double
  def handlesOperatorCharacter(operatorCharacter: String): Boolean
}
