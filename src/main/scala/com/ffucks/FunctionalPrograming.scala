package com.ffucks

object FunctionalPrograming extends App {

    class Person(name: String) {
      def apply(age: Int) = println(s"I have aged $age years")
    }

    val bob = new Person("Bob")
    bob.apply(43)
    bob(43) //INVOKING bob as function === bob.apply(43)

    /*
      Scala runs on the JVM
      Functional programming:
      - compose functions
      - pass functions as args
      - return functions as results

      JVM does not have functional programming features
      so scala have something called FunctionX classes

     */
    val simpleIncrementer = new Function1[Int, Int] {
      override def apply(arg: Int): Int = arg + 1
    }


}
