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

package pages.includes

import org.scalatest.matchers.must.Matchers
import org.scalatest.wordspec.AnyWordSpecLike
import play.twirl.api.HtmlFormat
import views.html.pages.helpers.ViewSpecBase
import views.html.CIAPIViews.TradeTariffCUIView

class tradeTariffSidebarSpec extends ViewSpecBase with Matchers with AnyWordSpecLike {

  private val viewWithTemplate = app.injector.instanceOf[TradeTariffCUIView]

  private def createView: () => HtmlFormat.Appendable = () => viewWithTemplate()(fakeRequest, messages)


  "behave like an include" when {
    "show the sidebar header" in {
      val doc = asDocument(createView())
      assertEqualsValue(doc, ".cui-subsection-title", "Webchat opening hours")
    }

    "show the sidebar paragraph 1" in {
      val doc = asDocument(createView())
      assertEqualsValue(doc, ".trade-tariff-open", "Monday to Friday, 9am to 4:30pm")
    }

     "show the sidebar paragraph 2" in {
      val doc = asDocument(createView())
      assertEqualsValue(doc, ".trade-tariff-closed", "Closed bank holidays.")
    }
  }
}