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

package uk.gov.hmrc.ui.ihtp.specs

import uk.gov.hmrc.ui.ihtp.pages.*

class PSAIHTPOverviewAndPaidReport extends BaseSpec {

  Feature("Overview and Paid reports page for a PSA") {

    Scenario("1. PSA User Can go to the View Paid Reports page from the Overview Page") {

      Given("the user is logged in as an organisation user")
      AuthLoginPage.loginAsPsaOrgUserForSubmission()

      And("User is navigated to the Report Inheritance Tax on a pension (Overview) Page")
      AuthLoginPage.navigateTo(OverviewPage.pageUrl)
      OverviewPage.verifyPageDetails() shouldBe true
      OverviewPage.verifyPageHeading() shouldBe true

      Then("User clicks on View paid reports link and navigates to the View Paid Reports Page")
      OverviewPage.clickViewPaidReportsLink()
      PaidReportsPage.verifyPageDetails() shouldBe true
      PaidReportsPage.verifyPageHeading() shouldBe true

      Then(
        "User clicks on the Return to active reports link and navigates back to the Report Inheritance Tax on a pension (Overview) Page"
      )
      PaidReportsPage.clickReturnToActiveReportsLink()
      OverviewPage.verifyPageDetails() shouldBe true
      OverviewPage.verifyPageHeading() shouldBe true

    }

    Scenario("2. PSA User Can go to the View Paid Reports page from the Overview Page and View report details") {

      Given("the user is logged in as an organisation user")
      AuthLoginPage.loginAsPsaOrgUserForSubmission()

      And("User is navigated to the Report Inheritance Tax on a pension (Overview) Page")
      AuthLoginPage.navigateTo(OverviewPage.pageUrl)
      OverviewPage.verifyPageDetails() shouldBe true
      OverviewPage.verifyPageHeading() shouldBe true

      Then("User clicks on View paid reports link and navigates to the View Paid Reports Page")
      OverviewPage.clickViewPaidReportsLink()
      PaidReportsPage.verifyPageDetails() shouldBe true
      PaidReportsPage.verifyPageHeading() shouldBe true

      Then("User clicks on report with name Mr Paid Middlename Surname")
      PaidReportsPage.clickLinkByIdAndTextForMrPaidMiddlenameSurname()
      ViewReportDetailsForPaidReport.verifyPageDetails() shouldBe true
      ViewReportDetailsForPaidReport.verifyPageHeading() shouldBe true

      Then(
        "User clicks on the Return to active reports link and navigates back to the Report Inheritance Tax on a pension (Overview) Page"
      )
      ViewReportDetailsForPaidReport.clickReturnToOverviewReportsLink()
      OverviewPage.verifyPageDetails() shouldBe true
      OverviewPage.verifyPageHeading() shouldBe true

    }

    Scenario(
      "3. PSA User Can go to the View a submitted Reports page from the Overview Page and make change to one of the fields then afterwards access submitted report using the payment reference link"
    ) {

      Given("the user is logged in as an organisation user")
      AuthLoginPage.loginAsPsaOrgUserForSubmission()

      And("User is navigated to the Report Inheritance Tax on a pension (Overview) Page")
      OverviewPage.verifyPageDetails() shouldBe true
      OverviewPage.verifyPageHeading() shouldBe true

      Then("User clicks on the Dr View Or Change report link and navigates to the Check Report Details Page")
      OverviewPage.clickLinkByIdAndTextForDrViewOrChange()
      ViewChangeSubmittedReportPage.verifyPageDetails() shouldBe true
      ViewChangeSubmittedReportPage.verifyPageHeading() shouldBe true

      And("User should be able to click on Change Country of PR")
      ViewChangeSubmittedReportPage.clickChangeCountryOfPrLink()

      Then("User is navigated to the Select Country Page")
      CountryPickerPage.verifyPage()
      CountryPickerPage.enterCountry("Spain")

      Then("User is navigated to Enter Address Page")
      LookUpPostcodePage.verifyPage()
      LookUpPostcodePage.enterAddressLine1("SOME HIGH STREET ABROAD 1")
      LookUpPostcodePage.enterAddressLine2("SOME HIGH STREET ABROAD 2")
      LookUpPostcodePage.enterAddressLine3("SOME HIGH STREET ABROAD 3")
      LookUpPostcodePage.enterAddressLine4("Town")
      LookUpPostcodePage.enterPostcode("TE5710")

      Then("User is navigated to Review and confirm Page")
      ReviewAndConfirmPage.verifyPageHeading() shouldBe true
      ReviewAndConfirmPage.verifyPage()
      ReviewAndConfirmPage.confirmAddressButton()

      Then(
        "User is navigated back to the Check Report Details Page and verifies if the changed details for Country of PR and Address of PR are correct"
      )
      ViewChangeSubmittedReportPage.verifyCountryOfSpain("Spain")
      ViewChangeSubmittedReportPage.verifyAddressOfPpr(
        "SOME HIGH STREET ABROAD 1\nSOME HIGH STREET ABROAD 2\nSOME HIGH STREET ABROAD 3\nTown\nTE5710"
      )

      And("User then clicks on Save and continue button")
      ViewChangeSubmittedReportPage.clickSaveAndContinueButton()

      Then("User should be able to Navigate to Psa-Declaration Page")
      PSADeclarationPage.verifyPageDetails() shouldBe true
      PSADeclarationPage.verifyPageHeading() shouldBe true

      And("User should be click on Agree and Submit Button on Psa-Declaration Page")
      PSADeclarationPage.AgreeAndSubmitButton()

      Then("User should be able to Navigates to Submission Page")
      ReportSubmittedPage.verifyPageDetails() shouldBe true
      ReportSubmittedPage.verifyPageHeading() shouldBe true

      Then("User can click on the overview page link to be redirected to the overview Page")
      ReportSubmittedPage.clickOnOverviewPageLink()
      OverviewPage.verifyPageDetails() shouldBe true
      OverviewPage.verifyPageHeading() shouldBe true

      Then("User clicks on the Dr View Or Change payment reference link and navigates to the Report Submitted Page")
      OverviewPage.clickLinkByIdAndTextForDrViewOrChangePaymentReference()
      ReportSubmittedPage.verifyPageDetailsForSubmittedReportsViaPaymentReference() shouldBe true
      ReportSubmittedPage.verifyPageHeading()                                       shouldBe true

      And("the GOV.UK footer links should be present")
      ReportSubmittedPage.verifyFooterLinksArePresent() shouldBe true

      And("the Sign out link should be displayed")
      AuthLoginPage.verifySignOutLinkText() shouldBe true

    }

    Scenario(
      "5. PSA User successfully resumes a report after leaving it at Review And Confirm Page"
    ) {

      Given("the user is logged in as an organisation user")
      AuthLoginPage.loginAsOrgUserWithPsaEnrolment()

      When("the user navigates to the What You will need page")
      AuthLoginPage.navigateTo(WhatYouWillNeedPage.pageUrl)

      And("the What You will need page details are correct")
      WhatYouWillNeedPage.verifyPageDetails() shouldBe true
      WhatYouWillNeedPage.verifyPageHeading() shouldBe true
      WhatYouWillNeedPage.clickSaveAndContinueButton()

      Then("the user is navigated to the Enter the Inheritance Tax reference number Page")
      EnterTheInheritanceTaxReferenceNumberPage.verifyPageDetails() shouldBe true
      EnterTheInheritanceTaxReferenceNumberPage.verifyPageHeading() shouldBe true

      And("User enters the Tax reference number and continues to next Page")
      EnterTheInheritanceTaxReferenceNumberPage.enterReferenceNumber("A123456/25A")

      // Deceased name page
      Then("User is navigated to the Deceased Name Page")
      DeceasedNamePage.verifyPageDetails() shouldBe true
      DeceasedNamePage.verifyPageHeading() shouldBe true

      And("User is able to enter Details of the Deceased and continues to next Page")
      DeceasedNamePage.enterDeceasedDetails(
        "Dr",
        "DeceasedFirstName",
        "UniqueDeceasedMiddleName",
        "DeceasedSurnameName"
      )

      Then("User is navigated to the National Insurance Number Page")
      NationalInsuranceNumberPage.verifyPageDetails() shouldBe true
      NationalInsuranceNumberPage.verifyPageHeading() shouldBe true

      And("User selects No for Does DeceasedFirstName DeceasedSurnameName have a National Insurance number?")
      NationalInsuranceNumberPage.clickRadioButton("No")

      Then(
        "User will navigates to Enter reason for no NI number Page and Enters Reason for no National Insurance Number and continues to next Page"
      )
      NoNationalInsuranceNumberReasonPage.enterReason("the deceased was not a UK citizen")

      Then("User is navigated to the Enter the birth and death dates of the user Page")
      EnterBirthDeathPage.verifyPageDetails() shouldBe true
      EnterBirthDeathPage.verifyPageHeading() shouldBe true

      And("User enters Date of Birth and Date of Death then continues to the next page")
      EnterBirthDeathPage.enterBirthDate("01", "01", "1990")
      EnterBirthDeathPage.enterDeathDate("11", "12", "2025")

      When(
        "User is Navigated to Who represents estate Page, select a prospective Personal Representative(PPR) and Continue to next Page"
      )
      WhoRepresentsEstatePage.clickRadioButton("a personal representative (PR)")

      Then(
        "User is navigated to the Is the personal representative (PR) an individual or a member of an organisation? Page"
      )
      PRTypePage.verifyPageDetails() shouldBe true

      And("User selects Individual for PR Type and then continues to next Page")
      PRTypePage.clickRadioButton("Individual")

      Then("User is navigated to the PR Name Page")
      PRNamePage.verifyPageDetails() shouldBe true
      PRNamePage.verifyPageHeading() shouldBe true

      And("User is able to enter Details of the PR and continues to next Page")
      PRNamePage.enterPRDetails(
        "Mr",
        "PRFirstName",
        "PRMiddleName",
        "PRSurnameName"
      )

      Then("User is navigated to the Select Country Page")
      CountryPickerPage.verifyPage()
      CountryPickerPage.enterCountry("United Kingdom")

      Then("User is navigated to Look Up Address Page")
      LookUpPostcodePage.verifyPage()
      LookUpPostcodePage.enterPostcode("ZZ01 1ZZ")

      And("User is navigated to Choose Address Page")
      ChooseAddressPage.verifyPage()
      ChooseAddressPage.clickRadioButton("1")

      Then("User is navigated to Review and confirm Page where the information is saved and continues to next page")
      ReviewAndConfirmPage.verifyPageHeading() shouldBe true
      ReviewAndConfirmPage.verifyPage()
      ReviewAndConfirmPage.confirmAddressButton()

      Then("User user navigates away to the Overview Page and then back to the saved report")
      ReviewAndConfirmPage.navigateTo(OverviewPage.pageUrl)
      OverviewPage.verifyPageDetails() shouldBe true
      OverviewPage.verifyPageHeading() shouldBe true
      OverviewPage.clickLinkByIdAndTextForDeceasedFirstName()

      Then("User is navigated to the Continue Check report details Page")
      ContinueAddingDetailsPage.verifyPageDetails() shouldBe true
      ContinueAddingDetailsPage.verifyPageHeading() shouldBe true

      When("User should see the saved PR Country and Address and continues the next page")
      ContinueAddingDetailsPage.verifyAddressOfPr("1 Test Street\nTesttown\nZZ01 1ZZ")
      ContinueAddingDetailsPage.verifyCountryOfUnitedKingdom("United Kingdom")
      ContinueAddingDetailsPage.clickSaveAndContinueButton()

      Then("User is navigated to Did PRFirstName PRSurnameName submit the payment notice? Page")
      SubmitPaymentNoticePage.verifyPageDetails() shouldBe true
      SubmitPaymentNoticePage.clickRadioButton("Yes")

      Then(
        "User is navigated to When did the scheme receive the payment notice? Page and enter date of receiving Payment notice and continues to the next page"
      )
      SchemeReceivePaymentNoticePage.verifyPageDetails() shouldBe true
      SchemeReceivePaymentNoticePage.dateOfReceivingPaymentNotice("01", "01", "2026")

      Then(
        "User is navigated to the Are the beneficiaries known Page and clicks on Yes Radio button and continues to next page"
      )
      AreBeneficiariesKnownPage.verifyPageDetails() shouldBe true
      AreBeneficiariesKnownPage.clickRadioButton("Yes")

      Then("User is navigated to the Select the type of beneficiary to add Page")
      SelectTypeOfBeneficiaryToAdd.verifyPageDetails() shouldBe true

      And("User Clicks on An individual option and continues to the next Page")
      SelectTypeOfBeneficiaryToAdd.clickRadioButton("An individual")

      Then("User is navigated to the Enter the full name of the beneficiary Page")
      EnterNameOfBeneficiaryPage.verifyPageDetails() shouldBe true

      And("User is able to enter Details of the Beneficiary and continues to next Page")
      EnterNameOfBeneficiaryPage.enterBeneficiaryDetails(
        "Dr",
        "BeneficiaryFirstName",
        "BeneficiaryMiddleName",
        "BeneficiaryLastName"
      )

      Then("User will be on Does Beneficiary have a National Insurance Number Page")
      BeneficiaryNationalInsuranceNumberPage.verifyPageDetails() shouldBe true
      BeneficiaryNationalInsuranceNumberPage.clickRadioButton("Yes")

      Then("User will be on Enter the National Insurance number for BeneficiaryFirstName BeneficiaryLastName")
      EnterNationalInsuranceNumberForBeneficiariesPage.verifyPageDetails() shouldBe true
      EnterNationalInsuranceNumberForBeneficiariesPage.verifyPageHeading() shouldBe true

      Then("User enters National Insurance Number and continues to next Page")
      EnterNationalInsuranceNumberForBeneficiariesPage.enterNINO()

      Then("User is navigated to the Select Country Page")
      CountryPickerPage.verifyPage()
      CountryPickerPage.enterCountry("United Kingdom")

      Then("User is navigated to Look Up Address Page")
      LookUpPostcodePage.verifyPage()
      LookUpPostcodePage.enterPostcode("ZZ01 1ZZ")

      And("User is navigated to Choose Address Page")
      ChooseAddressPage.verifyPage()
      ChooseAddressPage.clickRadioButton("2")

      Then("User is navigated to Review and confirm Page")
      ReviewAndConfirmPage.verifyPageHeading() shouldBe true
      ReviewAndConfirmPage.verifyPage()
      ReviewAndConfirmPage.confirmAddressButton()

      Then(
        "User is navigated to the Enter the amount of Inheritance Tax payable for BeneficiaryFirstName BeneficiaryLastName Page"
      )
      EnterAmountTaxPayableForIndividualBeneficiary.verifyPageDetails() shouldBe true
      EnterAmountTaxPayableForIndividualBeneficiary.verifyPageHeading() shouldBe true

      And("User enters the amount of inheritance tax payable and continues to the next Page")
      EnterAmountTaxPayableForIndividualBeneficiary.enterAmountOfIHTPayable("2000")

      Then(
        "User is navigated to the Enter the amount of interest payable for BeneficiaryFirstName BeneficiaryLastName Page"
      )
      EnterAmountOfInterestPayableIndividualBeneficiary.verifyPageDetails() shouldBe true
      EnterAmountOfInterestPayableIndividualBeneficiary.verifyPageHeading() shouldBe true

      And("User enters the amount of inheritance tax payable and continues to the next Page")
      EnterAmountOfInterestPayableIndividualBeneficiary.enterAmountOfIHTInterestPayable("10")

      And("User will be on Add Beneficiary page and selects No for Do you need to add another beneficiary")
      AddBeneficiaryPage.verifyPageDetails() shouldBe true
      AddBeneficiaryPage.clickRadioButton("No")

      And("User will be on CYA page")
      CheckYourAnswersPage.verifyPageDetails() shouldBe true
      CheckYourAnswersPage.verifyPageHeading() shouldBe true

      Then("User clicks on Save and Continue button on the Check and submit the report page ")
      CheckYourAnswersPage.SaveAndContinueButton()

      And("User should be able to Navigates to Psa-Declaration Page")
      PSADeclarationPage.verifyPageDetails() shouldBe true
      PSADeclarationPage.verifyPageHeading() shouldBe true

      And("User should be click on Agree and Submit Button on Psa-Declaration Page")
      PSADeclarationPage.AgreeAndSubmitButton()

      And("User should be able to Navigates to Submission Page")
      ReportSubmittedPage.verifyPageDetails() shouldBe true
      ReportSubmittedPage.verifyPageHeading() shouldBe true

      And("the GOV.UK footer links should be present")
      ReportSubmittedPage.verifyFooterLinksArePresent() shouldBe true

      And("the Sign out link should be displayed")
      AuthLoginPage.verifySignOutLinkText() shouldBe true
    }

    Scenario(
      "4.PSA User can use the search bar to find a report by searching for the Inheritance Tax or Payment reference for both active and paid reports"
    ) {

      Given("the user is logged in as an organisation user")
      AuthLoginPage.loginAsPsaOrgUserForSubmission()

      And("User is navigated to the Report Inheritance Tax on a pension (Overview) Page")
      OverviewPage.verifyPageDetails() shouldBe true
      OverviewPage.verifyPageHeading() shouldBe true

      Then("User searches for the Dr View Or Change report using the Payment reference")
      OverviewPage.searchForReportByPaymentReferenceForActiveReport()
      OverviewPage.verifyReportForDrViewAndChange() shouldBe true
      OverviewPage.clickOnClearLinkForActiveReports()

      Then("User searches for the Dr View Or Change report using the Inheritance Tax ReferenceNumber")
      OverviewPage.searchForReportByInheritanceTaxReferenceNumberForActiveReport()
      OverviewPage.verifyReportForDrViewAndChange() shouldBe true
      OverviewPage.clickOnClearLinkForActiveReports()

      Then("User clicks on View paid reports link and navigates to the View Paid Reports Page")
      OverviewPage.clickViewPaidReportsLink()
      PaidReportsPage.verifyPageDetails() shouldBe true
      PaidReportsPage.verifyPageHeading() shouldBe true

      Then("User searches for the Paid Surname report using the Payment reference")
      OverviewPage.searchForReportByPaymentReferenceForPaidReport()
      OverviewPage.verifyPaidReportForPaidSurname() shouldBe true
      OverviewPage.clickOnClearLinkForPaidReports()

      Then("User searches for the Paid Surname report using the Inheritance Tax ReferenceNumber")
      OverviewPage.searchForReportByInheritanceTaxReferenceNumberForPaidReport()
      OverviewPage.verifyPaidReportForPaidSurname() shouldBe true
      OverviewPage.clickOnClearLinkForPaidReports()
    }
  }
}
