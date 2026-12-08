/*
 * Copyright 2024 HM Revenue & Customs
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

package uk.gov.hmrc.ui.ihtp.pages

import org.openqa.selenium.By

object ReportSubmittedPage extends BasePage {
  override val pageUrl: String                                       = s"$baseUrl/ihtp-report-submitted"
  override val pageUrlForSubmittedReportsViaPaymentReference: String =
    s"$baseUrl/ihtp-report-submitted/view/119000004320/A123456%2F25A629671/001"
  override val pageTitle: String                                     = "Report submitted - Report inheritance tax on a pension - GOV.UK"
  val pageHeading: String                                            = "Report submitted"
  val overviewPageLink: By                                           = By.id("progress-link")

  def verifyPageHeading(): Boolean =
    getPageSource.contains(pageHeading)

  def clickOnOverviewPageLink(): Unit =
    click(overviewPageLink)

}
