package rpn.operators

class SubtractOperator extends BinaryOperator {
  def doOperation(lhs: Double, rhs: Double): Double = lhs - rhs;

  def handlesOperatorCharacter(operatorCharacter: String): Boolean =
    operatorCharacter.contentEquals("-");
}
