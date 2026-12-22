organization := "com.github.losizm"
name         := "grapple"
version      := "20.0.0-SNAPSHOT"
description  := "The JSON library for Scala"
homepage     := Some(uri("https://github.com/losizm/grapple"))
licenses     := List("Apache License, Version 2" -> uri("http://www.apache.org/licenses/LICENSE-2.0.txt"))

versionScheme := Some("early-semver")

scalaVersion := "3.3.9"
scalacOptions := Seq("-deprecation", "-feature", "-new-syntax", "-Werror", "-Yno-experimental")

Compile / doc / scalacOptions := Seq(
  "-project", name.value.capitalize,
  "-project-version", version.value,
  "-project-logo", "images/logo.svg"
)

libraryDependencies += "org.scalatest" %% "scalatest" % "3.2.20" % "test"

developers := List(
  Developer(
    id    = "losizm",
    name  = "Carlos Conyers",
    email = "carlos.conyers@hotmail.com",
    url   = uri("https://github.com/losizm")
  )
)

scmInfo := Some(
  ScmInfo(
    uri("https://github.com/losizm/grapple"),
    "scm:git@github.com:losizm/grapple.git"
  )
)

publishMavenStyle := true

pomIncludeRepository := { _ => false }

publishTo := {
  val nexus = "https://oss.sonatype.org"

  isSnapshot.value match {
    case true  => Some("snaphsots" at s"$nexus/content/repositories/snapshots")
    case false => Some("releases"  at s"$nexus/service/local/staging/deploy/maven2")
  }
}
