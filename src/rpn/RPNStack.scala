package rpn

import scala.collection.mutable.Stack

class RPNStack:
  private val numbers = new Stack[Double]

  def push(x: Double) = numbers.push(x)
  def pop() = if (numbers.isEmpty) 0 else numbers.pop()
  def isEmpty() = numbers.isEmpty
