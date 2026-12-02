import scala.io.Source

def getInputString(day: Int, test: Boolean = false): String = {
  val source = Source.fromFile(s"inputs/day$day${if (test) "-test" else ""}.txt")

  source.mkString.trim()
}

def getInputLines(day: Int, test: Boolean = false): Iterator[String] = {
  val source = Source.fromFile(s"inputs/day$day${if (test) "-test" else ""}.txt")

  source.getLines().map(_.trim())
}
