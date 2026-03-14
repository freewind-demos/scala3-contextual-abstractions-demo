// Scala 3 上下文抽象示例
@main
def main(): Unit =
  // 1. Given 实例 - 类型类实现
  trait Semigroup[T]:
    def combine(x: T, y: T): T

  given IntSemigroup: Semigroup[Int] with
    def combine(x: Int, y: Int): Int = x + y

  given StringSemigroup: Semigroup[String] with
    def combine(x: String, y: String): String = x + y

  // 使用 given 实例
  def combineAll[T](xs: List[T])(using sg: Semigroup[T]): T =
    xs.reduce(sg.combine)

  println(s"combineAll(List(1,2,3)): ${combineAll(List(1, 2, 3))}")
  println(s"combineAll(List(\"a\",\"b\",\"c\")): ${combineAll(List("a", "b", "c"))}")

  // 2. Using - 隐式参数
  def greet(name: String)(using greeting: String): String =
    s"$greeting, $name!"

  given String = "Hello"
  println(greet("Alice"))

  // 3. 上下文函数
  def addOne(using n: Int): Int = n + 1

  given Int = 10
  println(s"addOne: ${addOne}")

  // 4. 多个上下文参数
  def combineWithMessage[T](a: T, b: T)(using
    sg: Semigroup[T],
    msg: String
  ): String =
    s"$msg: ${sg.combine(a, b)}"

  given String = "Result"
  println(combineWithMessage(1, 2))

  // 5. Summon - 获取 given 实例
  val intSemigroup = summon[Semigroup[Int]]
  println(s"intSemigroup.combine(3,4): ${intSemigroup.combine(3, 4)}")

// 扩展方法作为上下文抽象
@main
def extensionMethods(): Unit =
  // 扩展方法使用 given 传递隐式状态
  trait Logging:
    def log(msg: String): Unit

  given Logging with
    def log(msg: String): Unit = println(s"[LOG] $msg")

  // 使用 extension 定义带上下文的方法
  extension (str: String)
    def logWithPrefix(using logging: Logging): Unit =
      logging.log(str)

  given Logging = new Logging:
    def log(msg: String): Unit = println(s"[INFO] $msg")

  "Hello World".logWithPrefix
