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

package uk.gov.hmrc.ui.ihtp.pages

import org.openqa.selenium.{By, WebDriver}
import org.openqa.selenium.support.ui.{ExpectedConditions, FluentWait, Wait}
import org.scalatest.matchers.should.Matchers
import uk.gov.hmrc.selenium.component.PageObject
import uk.gov.hmrc.selenium.webdriver.Driver
import uk.gov.hmrc.ui.ihtp.conf.TestConfiguration
import uk.gov.hmrc.ui.ihtp.pages.OverviewPage.getPageSource

import java.time.Duration
import scala.util.Try

trait BasePage extends Matchers with PageObject {

  val pageUrl: String                                       = ""
  val pageTitle: String                                     = ""
  val newUrl: String                                        = ""
  val pageUrlForSubmittedReportsViaPaymentReference: String = ""
  val baseUrl: String                                       = TestConfiguration.url("inheritance-tax-on-pensions")
  val countryOfPRValueUnitedKingdom: By                     =
    By.xpath("//dd[@class='govuk-summary-list__value' and normalize-space(text())='United Kingdom']")
  val countryOfPRValueSpain: By                             =
    By.xpath("//dd[@class='govuk-summary-list__value' and normalize-space(text())='Spain']")
  val addressOfPr: By                                       = By.xpath("//dt[normalize-space(text())='Address of PR']/following-sibling::dd")
  val addressOfPpr: By                                      = By.xpath("//dt[normalize-space(text())='Address of PPR']/following-sibling::dd")
  val addressOfOrganisation: By                             =
    By.xpath("//dt[normalize-space(text())='Address of organisation']/following-sibling::dd")

  protected def fluentWait: Wait[WebDriver] = new FluentWait[WebDriver](Driver.instance)
    .withTimeout(Duration.ofSeconds(20))
    .pollingEvery(Duration.ofMillis(500))

  def verifyPageLoaded(url: String = this.pageUrl): Unit = fluentWait.until(ExpectedConditions.urlToBe(url))

  def verifyPageLoadedContains(urlFragment: String): Unit =
    fluentWait.until(ExpectedConditions.urlContains(urlFragment))

  def verifyPageDetails(): Boolean =
    fluentWait.until((driver: WebDriver) => getCurrentUrl == pageUrl)

  def verifyPageDetailsForSubmittedReportsViaPaymentReference(): Boolean =
    fluentWait.until((driver: WebDriver) => getCurrentUrl == pageUrlForSubmittedReportsViaPaymentReference)

  def navigateTo(url: String): Unit = {
    Driver.instance.get(url)
    verifyPageLoaded(url)
  }

  def isElementPresent(by: By): Boolean =
    Try(Driver.instance.findElement(by)).isSuccess

  def verifyFooterLinksArePresent(): Boolean =
    isElementPresent(By.linkText("Cookies")) &&
      isElementPresent(By.linkText("Accessibility statement")) &&
      isElementPresent(By.linkText("Privacy policy")) &&
      isElementPresent(By.linkText("Terms and conditions")) &&
      isElementPresent(By.linkText("Help using GOV.UK")) &&
      isElementPresent(By.linkText("Contact")) &&
      isElementPresent(By.linkText("Rhestr o Wasanaethau Cymraeg"))

  def verifyLanguageToggle(): Boolean =
    getPageSource.contains("Cymraeg")

  def verifySignOutLinkText(): Boolean =
    isElementPresent(By.linkText("Sign out"))

  def goTo(page: BasePage): Unit = navigateTo(page.pageUrl)

  /** Can be expanded to include more if necessary * */
  def inputId(id: String, value: String): Unit = input(By.id(id), value)

  def inputDates(id: String, value: String): Unit = input(By.cssSelector(id), value)

  def inputXpath(xpath: String, value: String): Unit = input(By.xpath(xpath), value)

  def inputCss(css: String, value: String): Unit = input(By.cssSelector(css), value)

  def clearDataForReturns(): Unit =
    Driver.instance.get(TestConfiguration.url("inheritance-tax-on-pensions") + "/test-only/clear-all")

  def checkURL(): Unit =
    if (pageUrl.contains("...")) {
      fluentWait.until(ExpectedConditions.urlMatches(pageUrl.replace("...", "[^/]+")))
    } else {
      fluentWait.until(ExpectedConditions.urlToBe(pageUrl))
    }

  def verifyReportById(reportId: String): Boolean =
    isElementPresent(By.id(reportId))

  def verifyCountryOfUnitedKingdom(expectedCountryOfPr: String): Unit = {
    val actualCountryOfPr = getText(countryOfPRValueUnitedKingdom)
    actualCountryOfPr shouldBe expectedCountryOfPr
  }

  def verifyCountryOfSpain(expectedCountryOfPr: String): Unit = {
    val actualCountryOfPr = getText(countryOfPRValueSpain)
    actualCountryOfPr shouldBe expectedCountryOfPr
  }

  def verifyAddressOfPr(expectedAddressOfPr: String): Unit = {
    val actualAddressOfPr = getText(addressOfPr)
    actualAddressOfPr shouldBe expectedAddressOfPr
  }

  def verifyAddressOfPpr(expectedAddressOfPr: String): Unit = {
    val actualAddressOfPr = getText(addressOfPpr)
    actualAddressOfPr shouldBe expectedAddressOfPr
  }

  def verifyAddressOfOrganisation(expectedAddressOfPr: String): Unit = {
    val actualAddressOfPr = getText(addressOfOrganisation)
    actualAddressOfPr shouldBe expectedAddressOfPr
  }

  def clickSaveAndContinueButton(): Unit =
    click(By.cssSelector(".govuk-button"))

  def clickSaveAsDraft(): Unit =
    click(By.id("saved-as-draft-link"))

  def clickSubmitButton(): Unit =
    click(By.id("continue"))

  def clickConfirmAddressButton(): Unit =
    click(By.id("continue"))

  def clickViewPaidReportsLink(): Unit =
    click(By.id("view-reconciled-reports"))

  def clickReturnToActiveReportsLink(): Unit =
    click(By.id("return-to-active-reports"))

  def clickChangeCountryOfPrLink(): Unit =
    click(By.cssSelector("a[href*='change-pr-address']"))

  def clickSearchButton(): Unit =
    click(By.cssSelector("button[type='submit'].govuk-button"))

  def enterText(id: String, textToEnter: String): Unit =
    sendKeys(By.id(id), textToEnter)

  /** Input methods * */
  private def input(by: By, value: String): Unit = {
    fluentWait.until(ExpectedConditions.presenceOfElementLocated(by))
    Driver.instance.findElement(by).clear()
    Driver.instance.findElement(by).sendKeys(value)

  }

}
