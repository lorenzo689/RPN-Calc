package rpn

import scala.collection.mutable.Stack

class RPNStack:
  private val stack = Stack.empty[Double]

  def push(number: Double): Unit =
    stack.push(number)

  def pop(): Double =
    stack.pop()

  def isEmpty: Boolean =
    stack.isEmpty

  def size: Int =
    stack.size

  def top: Double =
    stack.top
