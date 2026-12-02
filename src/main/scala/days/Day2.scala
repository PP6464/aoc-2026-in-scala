import scala.collection.mutable.HashMap

def part1(program: String) = {
  val waypoints = "roygbv"

  var totalDist = 0
  var curPos = 0

  for (char <- program) {
    val newPos = waypoints.indexOf(char)
    var dist = newPos - curPos

    if (dist <= 0) {
      dist += waypoints.length()
    }

    totalDist += dist
    curPos = newPos
  }

  println(totalDist)

}

def Day2() = {
  val input = getInputString(2)

  part1(input)

  // Create a bag of how often each character shows up
  val bag = HashMap[Char, Int]()

  input.foreach(char => {
    bag.updateWith(char) {
      case Some(c) => Some(c + 1)
      case None    => Some(1)
    }
  })

  // The best path will be of the form r -> v -> b -> g -> y -> o
  val bestProgram = StringBuilder()
  val bestOrder = "rvbgyo"

  bestOrder.foreach(colour => {
    (0 until bag.getOrElse(colour, 0)).foreach(_ => bestProgram.append(colour))
  })

  part1(bestProgram.mkString)

}

@main def day2() = Day2()
