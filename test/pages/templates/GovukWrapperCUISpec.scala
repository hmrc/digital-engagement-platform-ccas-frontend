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

package pages.templates

import org.scalatest.matchers.must.Matchers
import org.scalatest.wordspec.AnyWordSpecLike
import play.api.mvc.{AnyContentAsEmpty, Cookie}
import play.api.test.FakeRequest
import play.twirl.api.HtmlFormat
import views.html.CIAPIViews.AskHMRCOnlineCIAPIView
import views.html.pages.helpers.ChatViewBehaviours

class GovukWrapperCUISpec extends ChatViewBehaviours with Matchers with AnyWordSpecLike {

  implicit override val fakeRequest: FakeRequest[AnyContentAsEmpty.type] = FakeRequest("GET", "/").withCookies(Cookie("mdtp", "12345"))

  val view: AskHMRCOnlineCIAPIView = app.injector.instanceOf[AskHMRCOnlineCIAPIView]

  def createView: () => HtmlFormat.Appendable = () => view()(fakeRequest, messages)

  "GovukWrapperCUI" must {
    behave like generalContentCUI(
      createView,
      "Ask HMRC online",
      "Ask HMRC online"
    )
  }
}