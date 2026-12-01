import scala.io.Source
import scala.collection.mutable.HashMap

def Day1(): Unit = {
  val source = Source.fromFile("inputs/day1.txt")

  // Construct a bag of occurences
  val bag = HashMap[String, Int]()

  source
    .getLines()
    .foreach(line => {
      if (!line.isEmpty)
        bag.updateWith(line) {
          case Some(value) => Some(value + 1)
          case None        => Some(1)
        }
    })

  val productOfMostFrequent =
    bag.toList
      .sortBy(_._2)(using Ordering.Int.reverse)
      .take(3)
      .map { case (key, _) => key.toInt }
      .product

  val productOfLeastFrequent = 
    bag.toList
      .sortBy(_._2)
      .take(3)
      .map { case (key, _) => key.toInt }
      .product

  println(productOfMostFrequent)
  println(productOfLeastFrequent)
}

@main def day1() = {
  Day1()
}
