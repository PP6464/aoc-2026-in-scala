import scala.collection.mutable.ArrayBuffer

def Day3() = {
  val input = getInputLines(3)
  val vertices = ArrayBuffer[(Int, Int)]()

  // Populate the vertices
  input.zipWithIndex
    .foreach((line, row) => {
      line.zipWithIndex
        .foreach((c, col) => {
          if (c == '#') {
            vertices += ((row, col))
          }
        })
    })

  var squares = 0

  for ((tlr, tlc) <- vertices) {
    for (
      (brr, brc) <- vertices
        .filter((r, c) => r > tlr && c > tlc && r - tlr == c - tlc)
    ) {
      if (vertices.contains((tlr, brc)) && vertices.contains((brr, tlc))) {
        squares += 1
      }
    }
  }

  println(squares)

  squares = 0

  for ((v1r, v1c) <- vertices) {
    for ((v2r, v2c) <- vertices.filter((r, c) => r != v1r || c != v1c)) {
      val (dr, dc) = (v2r - v1r, v2c - v1c)
      val v3 = (v1r + dc, v1c - dr)
      val v4 = (v2r + dc, v2c - dr)

      if (vertices.contains(v3) && vertices.contains(v4)) {
        squares += 1
      }
    }
  }

  // Divide by 4 to account for overcounting
  squares >>= 2

  println(squares)
}

@main def day3() = Day3()
