ThisBuild / version := "0.1.0-SNAPSHOT"

ThisBuild / scalaVersion := "3.3.6"

ThisBuild / version := "1.0.0"

val pekkoVersion = "1.2.1"
val pekkoHttpVersion = "1.2.0"
val zioVersion = "2.1.21"
val zioJsonVersion = "0.7.44"
val pekkoHttpZioJsonVersion = "3.3.0"

libraryDependencies ++= Seq(
  "org.apache.pekko" %% "pekko-actor-typed" % pekkoVersion,
  "org.apache.pekko" %% "pekko-stream-typed" % pekkoVersion,
  "org.apache.pekko" %% "pekko-http" % pekkoHttpVersion,
  "dev.zio" %% "zio" % zioVersion,
  "dev.zio" %% "zio-json" % zioJsonVersion
)