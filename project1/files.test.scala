//> using dep org.scalameta::munit:1.0.2

class TestSuite extends munit.FunSuite {
  test("hello") {
    val expected = Set("files.scala", "files.test.scala")
    val obtained = filesByExtension("scala").map(_.last).toSet
    assertEquals(obtained, expected)
  }
}