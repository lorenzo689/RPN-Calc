package rpn.operators

import rpn.RPNStack

class AverageOperator extends Operator:
  def performOperation(numbers: RPNStack): Double = {

    val average = cumlativeCalculateAverage(0, 0, numbers)

    numbers.push(average)
    return average;
  }

  private def cumlativeCalculateAverage(
      runningTotal: Double,
      runningCount: Double,
      numbers: RPNStack
  ): Double = {
    if (numbers.isEmpty())
      calculateAverage(runningTotal, runningCount)
    else
      cumlativeCalculateAverage(
        runningTotal + numbers.pop(),
        runningCount + 1,
        numbers
      )
  }

  private def calculateAverage(total: Double, count: Double): Double = {
    if (count == 0) 0
    else total / count
  }

  def handlesOperatorCharacter(operatorCharacter: String): Boolean =
    operatorCharacter.contentEquals("Average") || operatorCharacter
      .contentEquals("AVE")
