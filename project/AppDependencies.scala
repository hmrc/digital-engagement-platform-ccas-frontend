import sbt.Keys.libraryDependencies
import sbt._

object AppDependencies {

  private val bootstrapVersion = "10.10.0"
  

  val compile = Seq(
    "uk.gov.hmrc"             %% "bootstrap-frontend-play-30" % bootstrapVersion,
    "uk.gov.hmrc"             %% "play-frontend-hmrc-play-30" % "13.19.0",
    "uk.gov.hmrc" %% "digital-engagement-platform-chat-30" % "1.11.0-SNAPSHOT"
  )

  val test = Seq(

    "uk.gov.hmrc"             %% "bootstrap-test-play-30"     % bootstrapVersion            % Test,
    "org.scalatest" %% "scalatest" % "3.2.12" % "test",
    "org.scalacheck" %% "scalacheck" % "1.16.0" % "test",
    "org.jsoup"               %  "jsoup"                      % "1.21.2"            % Test,
    "org.mockito" % "mockito-core" % "2.28.2" % "test",
    "org.scalatestplus.play" %% "scalatestplus-play" % "6.0.0" % "test",
    "com.vladsch.flexmark" % "flexmark-all" % "0.62.2" % "test",
    "org.scalatestplus" %% "mockito-4-6" % "3.2.14.0" % "test"
    

  )

  val it = Seq.empty

  val all: Seq[ModuleID] = compile ++ test
}
