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

package controllers

import controllers.CiapiController.routes as ciapiRoutes
import org.jsoup.Jsoup
import org.jsoup.nodes.Document
import org.scalatest.matchers.must.Matchers
import org.scalatest.wordspec.AnyWordSpecLike
import play.api.test.FakeRequest
import play.api.test.Helpers.*
import views.html.pages.helpers.AppBuilderSpecBase

class WebchatControllerSpec
  extends AppBuilderSpecBase
    with Matchers
    with AnyWordSpecLike {

  private val controller = app.injector.instanceOf[WebchatController]

  def asDocument(html: String): Document = Jsoup.parse(html)

  "service unavailable redirect" must {
    "show the service unavailable page" in {
      val result = controller.serviceUnavailableRedirect(fakeRequest)

      status(result) mustBe SEE_OTHER
      redirectLocation(result) mustBe Some(routes.WebchatController.serviceUnavailable.url)
    }
  }

  "fixed URLs" must {

    "National Clearance Hub DAv4 live webchat page if feature switch is true" in {
      val application = builder.configure("features.digitalAssistants.showDAv4NCH" -> "true").build()

      running(application) {
        val request = FakeRequest(GET, routes.WebchatController.nationalClearanceHub.url)
        val result = route(application, request).get
        val doc = asDocument(contentAsString(result))
        status(result) mustBe OK
        doc.select("h1").text() mustBe "National Clearance Hub webchat"
        assert(doc.getElementById("HMRC_CIAPI_Fixed_1") != null)
        assert(doc.getElementById("HMRC_Fixed_1") == null)
      }
    }

    "WMR NI Abroad EU DAv4 live webchat page if feature switch is true" in {
      val application = builder.configure("features.digitalAssistants.showDAv4WMRNIAbroadEU" -> "true").build()

      running(application) {
        val request = FakeRequest(GET, routes.WebchatController.wmrNiAbroadEu.url)
        val result = route(application, request).get
        val doc = asDocument(contentAsString(result))
        status(result) mustBe OK
        doc.select("h1").text() mustBe "EU application to pay National Insurance whilst abroad webchat"
        assert(doc.getElementById("HMRC_CIAPI_Fixed_1") != null)
        assert(doc.getElementById("HMRC_Fixed_1") == null)
      }
    }

    "WMR NI Abroad EU DAv4 live webchat page is not displayed if feature switch is false" in {
      val application = builder.configure("features.digitalAssistants.showDAv4WMRNIAbroadEU" -> "false").build()

      running(application) {
        val request = FakeRequest(GET, routes.WebchatController.wmrNiAbroadEu.url)
        val result = route(application, request).get
        val doc = asDocument(contentAsString(result))
        status(result) mustBe NOT_FOUND
      }
    }

    "WMR NI Abroad Non EU DAv4 live webchat page if feature switch is true" in {
      val application = builder.configure("features.digitalAssistants.showDAv4WMRNIAbroadNonEU" -> "true").build()

      running(application) {
        val request = FakeRequest(GET, routes.WebchatController.wmrNiAbroadNonEu.url)
        val result = route(application, request).get
        val doc = asDocument(contentAsString(result))
        status(result) mustBe OK
        doc.select("h1").text() mustBe "Non-EU application to pay National Insurance whilst abroad webchat"
        assert(doc.getElementById("HMRC_CIAPI_Fixed_1") != null)
        assert(doc.getElementById("HMRC_Fixed_1") == null)
      }
    }

    "WMR NI Abroad Non EU DAv4 live webchat page is not displayed if feature switch is false" in {
      val application = builder.configure("features.digitalAssistants.showDAv4WMRNIAbroadNonEU" -> "false").build()

      running(application) {
        val request = FakeRequest(GET, routes.WebchatController.wmrNiAbroadNonEu.url)
        val result = route(application, request).get
        val doc = asDocument(contentAsString(result))
        status(result) mustBe NOT_FOUND
      }
    }

    "Additional Needs Help DAv4 live webchat page if feature switch is true" in {
      val application = builder.configure("features.digitalAssistants.showDAv4ANH" -> "true").build()

      running(application) {
        val request = FakeRequest(GET, routes.WebchatController.additionalNeedsHelp.url)
        val result = route(application, request).get
        val doc = asDocument(contentAsString(result))
        status(result) mustBe OK
        doc.select("h1").text() mustBe "HMRC’s Extra Support team webchat"
        assert(doc.getElementById("HMRC_Fixed_1") == null)
        assert(doc.getElementById("HMRC_CIAPI_Fixed_1") != null)
      }
    }

    "PAYE and Self Assessment resolutions DAv4 live webchat page if feature switch is true" in {
      val application = builder.configure("features.digitalAssistants.showDAv4PAYESAR" -> "true").build()

      running(application) {
        val request = FakeRequest(GET, routes.WebchatController.payeandSelfAssessmentResolutions.url)
        val result = route(application, request).get
        val doc = asDocument(contentAsString(result))
        status(result) mustBe OK
        doc.select("h1").text() mustBe "PAYE and Self Assessment resolutions webchat"
        assert(doc.getElementById("HMRC_CIAPI_Fixed_1") != null)
      }
    }

    "PAYE and Self Assessment resolutions DAv4 live webchat page is not displayed if feature switch is false" in {
      val application = builder.configure("features.digitalAssistants.showDAv4PAYESAR" -> "false").build()

      running(application) {
        val request = FakeRequest(GET, routes.WebchatController.payeandSelfAssessmentResolutions.url)
        val result = route(application, request).get
        val doc = asDocument(contentAsString(result))
        status(result) mustBe NOT_FOUND
      }
    }

    "Bereavement DAv4 live webchat page if feature switch is true" in {
      val application = builder.configure("features.digitalAssistants.showDAv4Bereavement" -> "true").build()

      running(application) {
        val request = FakeRequest(GET, routes.WebchatController.bereavement.url)
        val result = route(application, request).get
        val doc = asDocument(contentAsString(result))
        status(result) mustBe OK
        doc.select("h1").text() mustBe "Bereavement and deceased estate live chat"
        assert(doc.getElementById("HMRC_CIAPI_Fixed_1") != null)
      }
    }

    "Bereavement DAv4 live webchat page is not displayed if feature switch is false" in {
      val application = builder.configure("features.digitalAssistants.showDAv4Bereavement" -> "false").build()

      running(application) {
        val request = FakeRequest(GET, routes.WebchatController.bereavement.url)
        val result = route(application, request).get
        val doc = asDocument(contentAsString(result))
        status(result) mustBe NOT_FOUND
      }
    }


    "WMR National Insurance Repayment DAv4 live webchat page if feature switch is true" in {
      val application = builder.configure("features.digitalAssistants.showDAv4WMRNIRepayment" -> "true").build()

      running(application) {
        val request = FakeRequest(GET, routes.WebchatController.wmrNiRepayment.url)
        val result = route(application, request).get
        val doc = asDocument(contentAsString(result))
        status(result) mustBe OK
        doc.select("h1").text() mustBe "National Insurance repayment webchat"
        assert(doc.getElementById("HMRC_CIAPI_Fixed_1") != null)
      }
    }

    "WMR National Insurance Repayment DAv4 live webchat page is not displayed if feature switch is false" in {
      val application = builder.configure("features.digitalAssistants.showDAv4WMRNIRepayment" -> "false").build()

      running(application) {
        val request = FakeRequest(GET, routes.WebchatController.wmrNiRepayment.url)
        val result = route(application, request).get
        val doc = asDocument(contentAsString(result))
        status(result) mustBe NOT_FOUND
      }
    }

    "WMR National Insurance Credit DAv4 live webchat page if feature switch is true" in {
      val application = builder.configure("features.digitalAssistants.showDAv4WMRNICredit" -> "true").build()

      running(application) {
        val request = FakeRequest(GET, routes.WebchatController.wmrNiCredit.url)
        val result = route(application, request).get
        val doc = asDocument(contentAsString(result))
        status(result) mustBe OK
        doc.select("h1").text() mustBe "National Insurance credit application webchat"
        assert(doc.getElementById("HMRC_CIAPI_Fixed_1") != null)
      }
    }

    "WMR National Insurance Credit DAv4 live webchat page is not displayed if feature switch is false" in {
      val application = builder.configure("features.digitalAssistants.showDAv4WMRNICredit" -> "false").build()

      running(application) {
        val request = FakeRequest(GET, routes.WebchatController.wmrNiCredit.url)
        val result = route(application, request).get
        val doc = asDocument(contentAsString(result))
        status(result) mustBe NOT_FOUND
      }
    }

    "WMR National Insurance A1/S1 certificate webchat DAv4 live webchat page if feature switch is true" in {
      val application = builder.configure("features.digitalAssistants.showDAv4WMRNIA1Cert" -> "true").build()

      running(application) {
        val request = FakeRequest(GET, routes.WebchatController.wmrNiA1Cert.url)
        val result = route(application, request).get
        val doc = asDocument(contentAsString(result))
        status(result) mustBe OK
        doc.select("h1").text() mustBe "National Insurance A1/S1 certificate webchat"
        assert(doc.getElementById("HMRC_CIAPI_Fixed_1") != null)
      }
    }

    "WMR National Insurance A1/S1 certificate webchat DAv4 live webchat page is not displayed if feature switch is false" in {
      val application = builder.configure("features.digitalAssistants.showDAv4WMRNIA1Cert" -> "false").build()

      running(application) {
        val request = FakeRequest(GET, routes.WebchatController.wmrNiA1Cert.url)
        val result = route(application, request).get
        val doc = asDocument(contentAsString(result))
        status(result) mustBe NOT_FOUND
      }
    }

    "WMR Agent Dedicated Line Self Assessment repayment DAv4 live webchat page if feature switch is true" in {
      val application = builder.configure("features.digitalAssistants.showDAv4WMRADLSARepayment" -> "true").build()

      running(application) {
        val request = FakeRequest(GET, routes.WebchatController.wmrAdlSaRepayment.url)
        val result = route(application, request).get
        val doc = asDocument(contentAsString(result))
        status(result) mustBe OK
        doc.select("h1").text() mustBe "Agent Dedicated Line Self Assessment repayment webchat"
        assert(doc.getElementById("HMRC_CIAPI_Fixed_1") != null)
      }
    }

    "WMR Agent Dedicated Line Self Assessment repayment DAv4 live webchat page is not displayed if feature switch is false" in {
      val application = builder.configure("features.digitalAssistants.showDAv4WMRADLSARepayment" -> "false").build()

      running(application) {
        val request = FakeRequest(GET, routes.WebchatController.wmrAdlSaRepayment.url)
        val result = route(application, request).get
        val doc = asDocument(contentAsString(result))
        status(result) mustBe NOT_FOUND
      }
    }

    "Service unavailable page" in {
      val result = controller.serviceUnavailable(fakeRequest)
      val doc = asDocument(contentAsString(result))

      status(result) mustBe OK
      doc.select("h1").text() mustBe "Sorry, this webchat is unavailable"
    }
  }
}
