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

object PRTypePage extends BasePage {
  override val pageUrl: String   = s"$baseUrl/pr-individual-or-organisation"
  override val pageTitle: String =
    "Is the personal representative (PR) an individual or a member of an organisation? - Report Inheritance Tax on a pension - GOV.UK"
  val pageHeadingForPR: String   = "Is the personal representative (PR) an individual or a member of an organisation?"
  val pageHeadingForPPR: String  =
    "Is the prospective personal representative (PPR) an individual or a member of an organisation?"

  def verifyPageHeadingForPR(): Boolean =
    getPageSource.contains(pageHeadingForPR)

  def verifyPageHeadingForPPR(): Boolean =
    getPageSource.contains(pageHeadingForPPR)

  def clickRadioButton(text: String): Unit =
    text match {
      case "Individual"   => click(By.id("value_0"))
      case "Organisation" => click(By.id("value_1"))
    }
    clickSaveAndContinueButton()
}
