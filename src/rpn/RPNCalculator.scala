class RPNCalculator:
  private val numbers = new RPNStack
  private val registry = new OperatorRegistry

  def enter(operand: Int): Unit =
    numbers.push(operand)

  def perform(operatorCharacter: String): Int =
    registry.getOperator(operatorCharacter).performOperation(numbers)

/*
package rpn

class RpnCalculator:
  private val numbers = new RpnStack
  private val registry = new OperatorRegistry

  def enter(operand: Int): Unit =
    numbers.push(operand)

  def perform(operatorCharacter: String): Int =
    registry.getOperator(operatorCharacter).performOperation(numbers)
 */
