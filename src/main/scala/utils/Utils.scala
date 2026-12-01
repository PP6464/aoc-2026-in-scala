import scala.io.Source

def getInputString(day: Int): String = {
  val source = Source.fromFile(s"inputs/day$day.txt")

  source.mkString
}

def getInputLines(day: Int): Iterator[String] = {
  val source = Source.fromFile(s"inputs/day$day.txt")

  source.getLines()
}
