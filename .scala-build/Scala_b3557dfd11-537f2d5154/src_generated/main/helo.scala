

final class helo$_ {
def args = helo_sc.args$
def scriptPath = """helo.sc"""
/*<script>*/
object Hello {
  def main(args: Array[String]): Unit =
    println("Hello from Scala")
}
/*</script>*/ /*<generated>*//*</generated>*/
}

object helo_sc {
  private var args$opt0 = Option.empty[Array[String]]
  def args$set(args: Array[String]): Unit = {
    args$opt0 = Some(args)
  }
  def args$opt: Option[Array[String]] = args$opt0
  def args$: Array[String] = args$opt.getOrElse {
    sys.error("No arguments passed to this script")
  }

  lazy val script = new helo$_

  def main(args: Array[String]): Unit = {
    args$set(args)
    script.Hello.main(args) // hashCode to clear scalac warning about pure expression in statement position
  }
}

export helo_sc.script as `helo`

