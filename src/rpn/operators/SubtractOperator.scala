import java.util.function.BinaryOperator

class SubtractOperator extends BinaryOperator {
  def doOperations(lhs: Int, rhs: Int): Int = lhs - rhs;

  def handlesOperatorCharacter(operatorCharacter: String): Boolean =
    operatorCharacter.contentEquals("-");
}
