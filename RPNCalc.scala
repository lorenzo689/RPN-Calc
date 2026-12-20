import scala.io.StdIn
import scala.collection.mutable.Stack

@main def RPNCalc(args: String*): Unit =
  println("Enter your wanted expression")
  val expression = StdIn.readLine()
  println(expression)

  val tokens = expression.trim.split("\\s+")
  tokens.foreach(println)

  val stack = Stack.empty[Double]

  for (token <- tokens) do
    token.toDoubleOption match
      case Some(number) =>
        stack.push(number)

      case None =>
        token match
          case "+" | "-" | "*" | "/" if stack.size < 2 =>
            throw new IllegalArgumentException("not enough operands")

          case "+" =>
            val b = stack.pop()
            val a = stack.pop()
            stack.push(a + b)

          case "-" =>
            val b = stack.pop()
            val a = stack.pop()
            stack.push(a - b)

          case "*" =>
            val b = stack.pop()
            val a = stack.pop()
            stack.push(a * b)

          case "/" =>
            val b = stack.pop()
            val a = stack.pop()

            if b != 0 then stack.push(a / b)
            else println("Division by zero is not possible")

          case _ =>
            println("Ungültiges Token")

  if stack.size == 1 then println(s"Result: ${stack.top}")
  else println("Invalid expression")
