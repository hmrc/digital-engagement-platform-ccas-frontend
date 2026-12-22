/*
 * Copyright 2023 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package pages.helpers

import play.twirl.api.HtmlFormat

trait ChatViewBehaviours extends ViewSpecBase {


  def generalContent(view: () => HtmlFormat.Appendable,
                     messageHeading: String,
                     hasGetHelpWithPageText: Boolean = true,
                    ): Unit = {
    "the view" must {

      "display the correct page title" in {
        val doc = asDocument(view())
        assertPageTitleEqualsMessage(doc, messageHeading)
      }

    }
  }

  def normalPage(view: () => HtmlFormat.Appendable,
                 messageKeyPrefix: String,
                 messageHeading: String,
                 urlLinkText: String,
                 returnUrlLink: String,
                 openingTimes: Option[Seq[String]],
                 chatIdsOption: Option[Seq[String]] = Some(Seq("HMRC_Fixed_1")),
                 otherOptionalElements: Option[Seq[String]]): Unit = {

    "behave like a normal page" when {
      "rendered" must {

        behave like generalContent(view, messageHeading)

        "display the correct browser title" in {
          val doc = asDocument(view())
          assertEqualsMessage(doc, "title", messageKeyPrefix)
        }

        "display the correct link text" in {
          val doc = asDocument(view())
          assertContainsText(doc, urlLinkText)
        }

        "confirm the correct return link back to the correct gov.uk page" in {
          val doc = asDocument(view())
          val a = doc.getElementById("return-link")
          if (a != null) {
            val href = a.attr("href")
            href mustBe returnUrlLink
          }
        }

        "display the opening times text" in {
          val doc = asDocument(view())
          for (key <- openingTimes) assertContainsText(doc, messages(key))
        }

        "insert the Nuance container tag(s)" in {
          val doc = asDocument(view())
          chatIdsOption.map(chatIds =>
            for (chatId <- chatIds) doc.getElementById(chatId) must not be null
          )
        }

        "have the other optional element" in {
          if (otherOptionalElements.isDefined) {
            val doc = asDocument(view())
            for (element <- otherOptionalElements.get) {
              doc.getElementsByClass(element) must not be empty
            }
          }
        }

        "insert the Nuance required tag" in {
          val doc = asDocument(view())
          doc.getElementById("webchat-tag") must not be null
        }

        "insert the Nuance chat container tag" in {
          val doc = asDocument(view())
          doc.getElementById("tc-nuance-chat-container") must not be null
        }

      }
    }
  }

  def generalContentCUI(view: () => HtmlFormat.Appendable,
                     messageHeading: String,
                     sidebarText: String
                    ): Unit = {
    "the view" must {
      behave like generalContent(view, messageHeading)

      "display the sidebar text" in {
        val doc = asDocument(view())
        doc.getElementById("sidebar-header")
        assertContainsText(doc, sidebarText)
      }
    }
  }
  def normalCuiPage(view: () => HtmlFormat.Appendable,
                    title: String,
                    messageHeading: String,
                    chatIds: Seq[String] = Seq("nuanMessagingFrame")): Unit = {

    "behave like a normal CUI page" when {
      "rendered" must {

        behave like generalContent(view, messageHeading)

        "display the correct browser title" in {
          val doc = asDocument(view())
          assertEqualsMessage(doc, "title", title)
        }

        "insert the Nuance container tag(s)" in {
          val doc = asDocument(view())
          for (chatId <- chatIds) doc.getElementById(chatId) must not be null
        }

        "insert the Nuance required tag" in {
          val doc = asDocument(view())
          doc.getElementById("webchat-tag") must not be null
        }
      }
    }
  }


}
