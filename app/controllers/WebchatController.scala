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

import config.AppConfig
import controllers.routes
import play.api.mvc.{Action, AnyContent, MessagesControllerComponents}
import uk.gov.hmrc.play.bootstrap.frontend.controller.FrontendController
import views.html.webchat.*
import views.html.webchat.dav4.DAv4NationalClearanceHubView
import views.html.webchat.dav4.DAv4AdditionalNeedsHelpView
import views.html.webchat.dav4.DAv4PAYESAResolutionsView
import views.html.webchat.dav4.DAv4BereavementView
import views.html.webchat.dav4.DAv4WMRNIRepaymentView
import views.html.webchat.dav4.DAv4WMRNICreditView
import views.html.webchat.dav4.DAv4WMRADLSARepaymentView
import views.html.webchat.dav4.DAv4WMRNIA1CertView
import views.html.webchat.dav4.DAv4WmrNiAbroadEuView
import views.html.webchat.dav4.DAv4WMRNIAbroadNonEUView

import javax.inject.{Inject, Singleton}
import scala.concurrent.Future

@Singleton
class WebchatController @Inject()(appConfig: AppConfig,
                                  mcc: MessagesControllerComponents,
                                  dav4NationalClearanceHubView: DAv4NationalClearanceHubView,
                                  dav4wmrNiAbroadEuView: DAv4WmrNiAbroadEuView,
                                  dav4WMRNIAbroadNonEUView: DAv4WMRNIAbroadNonEUView,
                                  dav4AdditionalNeedsHelpView: DAv4AdditionalNeedsHelpView,
                                  dav4PAYESAResolutionsView: DAv4PAYESAResolutionsView,
                                  dav4BereavementView: DAv4BereavementView,
                                  dav4WMRNIRepaymentView: DAv4WMRNIRepaymentView,
                                  dav4WMRNICreditView: DAv4WMRNICreditView,
                                  dav4WMRADLSARepaymentView: DAv4WMRADLSARepaymentView,
                                  dav4WMRNIA1CertView: DAv4WMRNIA1CertView,
                                  serviceUnavailableView: ServiceUnavailableView) extends FrontendController(mcc) {

  implicit val config: AppConfig = appConfig

  def serviceUnavailableRedirect: Action[AnyContent] = Action.async {
    Future.successful(Redirect(routes.WebchatController.serviceUnavailable))
  }

  def wmrNiAbroadEu: Action[AnyContent] = Action.async { implicit request =>
    if (config.showDAv4WMRNIAbroadEU) {
      Future.successful(Ok(dav4wmrNiAbroadEuView()))
    } else {
      Future.successful(NotFound)
    }
  }

  def wmrNiAbroadNonEu: Action[AnyContent] = Action.async { implicit request =>
    if (config.showDAv4WMRNIAbroadNonEU){
      Future.successful(Ok(dav4WMRNIAbroadNonEUView()))
    } else {
      Future.successful(NotFound)
    }
  }

  def nationalClearanceHub: Action[AnyContent] = Action.async { implicit request =>
    if (config.showDAv4NCH){
      Future.successful(Ok(dav4NationalClearanceHubView()))
    } else {
      Future.successful(NotFound)
    }
  }

  def additionalNeedsHelp: Action[AnyContent] = Action.async { implicit request =>
    if (config.showDAv4ANH){
      Future.successful(Ok(dav4AdditionalNeedsHelpView()))
    } else {
      Future.successful(NotFound)
    }
  }

  def payeandSelfAssessmentResolutions: Action[AnyContent] = Action.async { implicit request =>
    if (config.showDAv4PAYESAR){
      Future.successful(Ok(dav4PAYESAResolutionsView()))
    } else {
      Future.successful(NotFound)
    }
  }

  def bereavement: Action[AnyContent] = Action.async { implicit request =>
    if (config.showDAv4Bereavement) {
      Future.successful(Ok(dav4BereavementView()))
    } else {
      Future.successful(NotFound)
    }
  }

  def wmrNiRepayment: Action[AnyContent] = Action.async { implicit request =>
    if (config.showDAv4WMRNIRepayment) {
      Future.successful(Ok(dav4WMRNIRepaymentView()))
    } else {
      Future.successful(NotFound)
    }
  }

  def wmrNiCredit: Action[AnyContent] = Action.async { implicit request =>
    if (config.showDAv4WMRNICredit) {
      Future.successful(Ok(dav4WMRNICreditView()))
    } else {
      Future.successful(NotFound)
    }
  }

  def wmrNiA1Cert: Action[AnyContent] = Action.async { implicit request =>
    if (config.showDAv4WMRNIA1Cert) {
      Future.successful(Ok(dav4WMRNIA1CertView()))
    } else {
      Future.successful(NotFound)
    }
  }

  def wmrAdlSaRepayment: Action[AnyContent] = Action.async { implicit request =>
    if (config.showDAv4WMRADLSARepayment) {
      Future.successful(Ok(dav4WMRADLSARepaymentView()))
    } else {
      Future.successful(NotFound)
    }
  }

  def serviceUnavailable: Action[AnyContent] = Action.async { implicit request =>
    Future.successful(Ok(serviceUnavailableView()))
  }
}
