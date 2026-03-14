# Scala3 上下文抽象示例

## 简介

展示 Scala 3 的上下文抽象特性，包括 Given、Using、上下文函数等。

## 基本原理

上下文抽象是 Scala 的核心特性，允许传递隐式依赖，实现类型类模式、依赖注入等。

## 启动和使用

```bash
scala-cli run .
```

## 教程

### Given 实例

```scala
given Semigroup[Int] with
  def combine(x: Int, y: Int): Int = x + y
```

### Using 参数

```scala
def combineAll[T](xs: List[T])(using sg: Semigroup[T]): T
```

### 上下文函数

```scala
def addOne(using n: Int): Int = n + 1

addOne  // 编译器自动传递 given Int
```

### Summon

```scala
val semigroup = summon[Semigroup[Int]]
```
获取给定类型的 given 实例。

## 关键代码详解

```scala
def combineAll[T](xs: List[T])(using sg: Semigroup[T]): T =
  xs.reduce(sg.combine)
```
使用 using 接收类型类实例。

```scala
def addOne(using n: Int): Int = n + 1
given Int = 10
addOne  // 自动获取 given Int
```
上下文函数的简洁语法。
