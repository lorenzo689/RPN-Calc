package rpn

class RPNCalculator:
  private val numbers = new RPNStack
  private val registry = new OperatorRegistry

  def enter(operand: Double): Unit = {
    numbers.push(operand)
  }

  def perform(operatorCharacter: String): Double = {
    registry.getOperator(operatorCharacter).performOperation(numbers);
  }
