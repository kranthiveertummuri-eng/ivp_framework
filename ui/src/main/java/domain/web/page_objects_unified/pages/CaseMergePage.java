
package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import data.SystemProperties;
import data.picklists.Section;
import domain.web.pageobjects.pages.IntakeItem.IIntakeItemScreen;
import org.openqa.selenium.Keys;
import org.testng.Assert;
import utils.JavaScriptFunction;
import utils.LocalizationUtils;
import utils.TimeUtils;

import java.time.Duration;
import java.util.List;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static utils.JavaScriptFunction.jsClick;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class CaseMergePage implements ICaseMergePage {

    SelenideElement parent = $("div.slds-modal__content.slds-p-around_medium");
    SelenideElement assessementMergeParent = parent.$$("h1").findBy(text("Product Event Assessment")).parent().parent().parent().parent();
    SelenideElement createFollowUpButton = $x("//lightning-button/button[@name='" + LocalizationUtils.translate("Create Follow up") + "']");
    //$$("button").findBy(text("Create Follow up"));
    SelenideElement cancelButton_Merge = $x("//button[text()='Cancel']");
    //parent.$$("button").findBy(text("Cancel"));
    SelenideElement cancelComparisonPopUpOk = $x("//button[text()='OK']");
    SelenideElement cancelComparisonPopUpCancel = $x("//div[@class='slds-modal__container']//header//following-sibling::footer//button[contains(text(),'Cancel')]");
    SelenideElement cancelComparisonPopUpMsg = $x("//p[contains(text(),'The relationship and merge data selected will be lost. Please click Ok if you want to return to Duplicate search screen.')]");
    SelenideElement duplicateSearchScreen = $x("//span[contains(text(),'Potential Duplicates')]");
    SelenideElement followUpPopUpCancel = $x("//div[@class='slds-modal__container']//header//following-sibling::footer//button[contains(text(),'Cancel')]");
    SelenideElement followUpPopUpMsg = $x("//p[contains(text(),'Please note that this change will perform data merge with existing case')]");
    SelenideElement followUpPopUpOk = $x("//button[text()='" + LocalizationUtils.translate("OK") + "']");
    SelenideElement sectionTogglePopUpMsg = $x("//p[contains(text(),'Please note that this change will also be applied to all child elements under this section')]");
    SelenideElement cancelSectionTogglePopUpMsg = $x("//div[@class='slds-modal__container']//header//following-sibling::footer//button[contains(text(),'Cancel')]");
    SelenideElement okSectionTogglePopUpMsg = $x("//button[text()='" + LocalizationUtils.translate("OK") + "']");
    SelenideElement allTabsPopup = $x("//p[contains(text(),'" + LocalizationUtils.translate("You have not visited all the Sections. Please review all the Section before creating Follow Up.") + "')]");
    SelenideElement caseWillBeMergedWarning = $x("//p[contains(text(),'" + LocalizationUtils.translate("Please note that this change will perform data merge with existing case") + "')]");
    // Assessment
    SelenideElement assessementParent = parent.$$("h1").findBy(text("Product Event Assessment")).parent().parent().parent().parent();
    SelenideElement studyMergeParent = parent.$$("h1").findBy(text("Study")).parent().parent().parent().parent();
    SelenideElement productMergeParent = parent.$$("h1").findBy(text("Product")).parent().parent().parent().parent();
    SelenideElement patientMergeParent = parent.$$("h1").findBy(text("Patient")).parent().parent().parent().parent();
    SelenideElement literatureMergeParent = parent.$$("h1").findBy(text("Literature")).parent().parent().parent().parent();
    SelenideElement eventMergeParent = parent.$$("h1").findBy(text("Event")).parent().parent().parent().parent();
    SelenideElement narrativeMergeParent = parent.$$("h1").findBy(text("Narrative")).parent().parent().parent().parent();
    SelenideElement reporterMergeParent = parent.$$("h1").findBy(text("Reporter")).parent().parent().parent().parent();
    SelenideElement mergeSectionToggleInActiveForProduct = productMergeParent.$x(".//c-cam_product-section[1]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_off']");
    SelenideElement mergeSectionToggleInActiveForReporter = reporterMergeParent.$x(".//c-cam_object-properties[1]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_off']");
    SelenideElement productSectionToggle = $x(".//span[text()='Product']/ancestor::li//span[contains(@id,'toggle-description')]");
    SelenideElement mergeSectionToggleInActiveForLiterature = literatureMergeParent.$x(".//c-cam_object-properties[1]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_off']");
    SelenideElement mergeSectionToggleInActiveForPatient = patientMergeParent.$x(".//c-cam_patient-section[1]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_off']");
    SelenideElement mergeSectionToggleInActiveForEvent = eventMergeParent.$x(".//c-cam_object-properties[1]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_off']");
    SelenideElement mergeSectionToggleInActiveForStudy = studyMergeParent.$x(".//c-cam_object-properties[1]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_off']");
    SelenideElement mergeSectionToggleInActiveForPDAssessment = assessementParent.$x(".//c-cam_product-section[1]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_off']");
    SelenideElement mergeSectionToggleInActiveForNarrative = narrativeMergeParent.$x(".//c-cam_narrative-section[1]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_off']");
    SelenideElement mergeSectionToggleActiveForNarrative = narrativeMergeParent.$x(".//c-cam_narrative-section[1]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_on']");
    SelenideElement mergeSectionToggleActiveForReporter = reporterMergeParent.$x(".//c-cam_object-properties[1]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_on']");
    SelenideElement mergeSectionToggleActiveForEvent = eventMergeParent.$x(".//c-cam_object-properties[1]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_on']");
    SelenideElement caseStatusInMergeScreen = $x(" //div[starts-with(@class,'slds-border_right')]//label[@class='slds-form-element__label header-font-minor-margin']");
    SelenideElement pdAssessmentEventAssessed = assessementParent.$x(".//label[text()='Event Assessed']");
    SelenideElement pdAssessmentDrugTimeIntervalStartDateAndLastDate = assessementParent.$x(".//label[text()='Time Interval Between Suspect Drug Administration Start Date and Event Start Date']");
    SelenideElement pdAssessmentDrugTimeIntervalStartDateAndLastDateUnit = assessementParent.$x(".//label[text()='Time Interval Between Suspect Drug Administration Start Date and Event Start Date [Unit]']");
    SelenideElement pdAssessmentDoseTimeIntervalStartDateAndLastDate = assessementParent.$x(".//label[text()='Time Interval Between Last Dose and Event Start Date']");
    SelenideElement pdAssessmentDoseTimeIntervalStartDateAndLastDateUnit = assessementParent.$x(".//label[text()='Time Interval Between Last Dose and Event Start Date [Unit]']");
    SelenideElement pdAssessmentDidEventRecur = assessementParent.$x(".//label[text()='Did Event Recur on Re-administration?']");
    SelenideElement pdAssessmentProductAssessed = assessementParent.$x(".//label[text()='Product Assessed']");
    SelenideElement pdAssessmentReporterSourceCausalityAssessment = assessementParent.$x(".//label[text()='Source of Causality Assessment (Reporter)']");
    SelenideElement pdAssessmentCausalityAssessmentMethod = assessementParent.$x(".//label[text()='Causality Assessment Method']");
    SelenideElement pdAssessmentReporterResultOfAssessment = assessementParent.$x(".//label[text()='Result of Assessment (Reporter)']");
    SelenideElement pdAssessmentCompanySourceCausalityAssessment = assessementParent.$x(".//label[text()='Source of Causality Assessment (Company)']");
    SelenideElement pdAssessmentCompanyResultOfAssessment = assessementParent.$x(".//label[text()='Result of Assessment (Company)']");
    SelenideElement pdAssessmentEventAsReportedLocalLanguage = assessementParent.$x(".//label[text()='Event as Reported (Local Language)']");

    //Patient subsection Medical History
    SelenideElement patientParent = parent.$$("h1").findBy(text("Patient")).parent().parent().parent().parent();
    SelenideElement patientMedicalHistoryConditionType = parent.$x(".//label[text()='Patient Medical History']");
    SelenideElement patientMedicalHistoryStartDate = parent.$x(".//label[text()='Patient Medical History Condition Start Date']");
    SelenideElement patientMedicalHistoryEndDate = parent.$x(".//label[text()='Patient Medical History Condition End Date']");
    SelenideElement patientMedialHistoryConditionAsReported = parent.$x(".//label[text()='Patient Medical History Coded Condition']");
    SelenideElement patientMedicalHistoryComments = parent.$x(".//label[text()='Additional Relevant Information for Patient Medical History Condition']");
    SelenideElement patientMedicalHistoryFamilyHistory = parent.$x(".//label[text()='Family History']");
    SelenideElement patientMedicalHistoryContinuing = parent.$x(".//label[text()='Continuing']");
    SelenideElement patientMedicalHistoryMedDRAVersion = parent.$x(".//label[text()='MedDRA Version for Patient Medical History']");
    SelenideElement clickOnCloseButton = parent.$x(".//button[text()='Close']");

    // Patient
    SelenideElement patientSectionInactiveToggle = $x("(//c-cam_patient-section[1]//span[contains(@id, 'toggle')])[1]/span[@class='slds-checkbox_off']");
    SelenideElement patientSubSectionInactiveToggle = $x("//label[contains(text(),'Patient Relevant Tests and Procedures')]//parent::div//following-sibling::div[2]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_off']");
    SelenideElement patientLabTestToggle = $x("//label[contains(text(),'Patient Relevant Tests and Procedures')]//parent::div//following-sibling::div[2]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_off']");
    SelenideElement patientLabTestDateActiveToggle = $x("//label[contains(text(),'Lab Test Date')]//parent::div//following-sibling::div[4]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_on']");
    SelenideElement patientLabTestEvaluationActiveToggle = $x("//label[contains(text(),'Lab Test Evaluation')]//parent::div//following-sibling::div[4]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_on']");
    SelenideElement patientLabTestResultNotesActiveToggle = $x("//label[contains(text(),'Lab Test Result Notes')]//parent::div//following-sibling::div[4]//span[contains(@id,'toggle')]/span[@class='slds-checkbox_on']");
    SelenideElement patientLabTestDateInActiveToggle = $x("//label[contains(text(),'Lab Test Date')]//parent::div//following-sibling::div[4]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_off']");
    SelenideElement patientParentSubSectionToggle = $x("//div[text()='Patient Relevant Tests and Procedures']//parent::div//parent::div//following-sibling::div//span[contains(@id,'toggle')]//parent::label//input[contains(@name,'patientLabResult')]");

    // Narrative
    SelenideElement narrativeParent = parent.$$("h1").findBy(text("Narrative")).parent().parent().parent().parent();

    // Reporter
    SelenideElement reporterFirstNameActiveToggle = $x("//label[contains(text(),'Reporter First Name')]//parent::div//following-sibling::div[4]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_on']");
    SelenideElement reporterMiddleNameActiveToggle = $x("//label[contains(text(),'Reporter Middle Name')]//parent::div//following-sibling::div[4]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_on']");
    SelenideElement reporterLastNameActiveToggle = $x("//label[contains(text(),'Reporter Last Name')]//parent::div//following-sibling::div[4]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_on']");
    SelenideElement reporterFirstNameInactiveToggle = $x("//label[contains(text(),'Reporter First Name')]//parent::div//following-sibling::div[4]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_off']");
    SelenideElement reporterMiddleNameInactiveToggle = $x("//label[contains(text(),'Reporter Middle Name')]//parent::div//following-sibling::div[4]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_off']");
    SelenideElement caseMergeTitle = $x("//lightning-layout//h1[text()='" + LocalizationUtils.translate("Case Merge") + "']");
    SelenideElement eventDiagnosis = $x("(//ul//child::span[text()='Event']//ancestor::ul//child::span[contains(text(),'Diagnosis / Symptom')]//following::div)[1][contains(@class,greyBackground)]");
    SelenideElement eventStartDate = $x("(//ul//child::span[text()='Event']//ancestor::ul//child::span[contains(text(),'Start Date')]//following::div)[1][contains(@class,greyBackground)]");
    SelenideElement eventEndDate = $x("(//ul//child::span[text()='Event']//ancestor::ul//child::span[contains(text(),'End Date')]//following::div)[1][contains(@class,greyBackground)]");
    SelenideElement eventDuration = $x("(//ul//child::span[text()='Event']//ancestor::ul//child::span[contains(text(),'Duration')]//following::div)[1][contains(@class,greyBackground)]");
    SelenideElement eventMedraLLTCodeMatch = $x("(//ul//child::span[text()='Event']//ancestor::ul//child::span[contains(text(),'Event - MedDRA LLT')]//following::div)[1][contains(@class,greyBackground)]");
    IIntakeItemScreen intakeItemScreen;

    //Added by Banupriya
    SelenideElement caseMergePrimaryReporterToggle;
    // SelenideElement caseMergePrimaryReporterToggle =$x("//span[text()='Primary Reporter']/../../../following-sibling::div//span[contains(@id,'toggle-description')]");
    SelenideElement caseMergeProtectConfidentialityToggle = $x("//span[text()='Protect Confidentiality']/../../../following-sibling::div//span[contains(@id,'toggle-description')]");

    SelenideElement caseMergeLackOfEfficacyToggle = $x("//span[text()='Lack of Efficacy']/../../../following-sibling::div//span[contains(@id,'toggle-description')]");

    SelenideElement caseInfectionToggle = $x("//span[text()='Infection']/../../../following-sibling::div//span[contains(@id,'toggle-description')]");

    SelenideElement ePALackOfEfficacyCheckbox = $x("//input[@name='" + SystemProperties.CORE_PACKAGE + "__Lack_of_Efficacy__c']");

    SelenideElement ePAInfectionCheckbox = $x("//input[@name='" + SystemProperties.CORE_PACKAGE + "__Infection__c']");

    SelenideElement primaryReporterCheckbox = $x("//input[@name='" + SystemProperties.CORE_PACKAGE + "__Primary_Reporter__c']");

    SelenideElement protectConfidentialityCheckbox = $x("//input[@name='" + SystemProperties.CORE_PACKAGE + "__Protect_Confidentiality__c']");

    SelenideElement expandReporter = $x("//a[contains(text(),'Reporter #1')]");

    SelenideElement expandEPA = $x("//a[contains(text(),'Event - Product Assessment #1')]");

    SelenideElement expandPatient = $x("//a[contains(text(),'Patient #1')]");
    SelenideElement caseMergeDeviceEvaluatedByManufacturerToggle = $x("//span[text()='Device Evaluated by Manufacturer?']/../../../following-sibling::div//span[contains(@id,'toggle-description')]");

    SelenideElement caseMergeLabeledForSingleUseToggle = $x("//span[text()='Labeled for Single Use?']/../../../following-sibling::div//span[contains(@id,'toggle-description')]");

    SelenideElement caseMergeCorrectedDataToggle = $x("//span[text()='Corrected Data']/../../../following-sibling::div//span[contains(@id,'toggle-description')]");

    SelenideElement caseMergeAdditionalManufacturerNarrativeToggle = $x("//span[text()='Additional Manufacturer Narrative']/../../../following-sibling::div//span[contains(@id,'toggle-description')]");
    SelenideElement expandProductOne = $x("//a[contains(text(),'Product #1')]");
    SelenideElement expandProductTwo = $x("//a[contains(text(),'Product #2')]");
    SelenideElement caseMergeGestationPeriodToggle = $x("//span[text()='Gestation Period at Exposure']/../../../following-sibling::div//span[contains(@id,'toggle-description')]");
    SelenideElement clickSaveButtonEditProduct = $x("//button[text()='Save']");
    SelenideElement clickCancelButton = $x("//button[@title='Cancel']");
    SelenideElement checkDeviceEvaluatedByManufacturer = $x("//input[@name='" + SystemProperties.CORE_PACKAGE + "__Device_Evaluated_By_Manufacturer__c']");
    SelenideElement checkLabeledForSingleUse = $x("//input[@name='" + SystemProperties.CORE_PACKAGE + "__Device_Labelled_For_Single_Use__c']");
    SelenideElement checkAdditionalManufacturerNarrative = $x("//input[@name='" + SystemProperties.CORE_PACKAGE + "__Device_Was_Data_Corrected__c']");
    SelenideElement checkCorrectedData = $x("//input[@name='" + SystemProperties.CORE_PACKAGE + "__Device_Manufacturer_Narrative_Exists__c']");
    SelenideElement checkGestationPeriod = $x("//input[@name='" + SystemProperties.CORE_PACKAGE + "__Gestation_Period_At_Exposure__c']");
    SelenideElement checkGestationPeriodUnit = $x("//input[@name='" + SystemProperties.CORE_PACKAGE + "__Gestation_Period_at_Exposure_Unit__c']");

    @Override
    public ICaseMergePage verifyCaseMergeTitle() {
        caseMergeTitle.shouldBe(visible, Duration.ofSeconds(20));
        String Title = caseMergeTitle.getText();
        Assert.assertEquals(LocalizationUtils.translate("Case Merge"), Title);
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyPatientMergeToggleButtonShouldDisplay(int row) {
        parent.$x("(.//c-cam_patient-section[" + row + "]//span[contains(@id, 'toggle')])[1]").shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyEventMergeToggleButtonShouldDisplay(int row) {
        parent.$x("(.//c-cam_object-properties[" + row + "]//span[contains(@id, 'toggle')])[1]").shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyMergeWithCaseLabel(String section) {
        SelenideElement mergewithcase_label = $x("//ul//child::span[text()='" + section + "']//ancestor::section[1]//child::span[text()='Merge with case']");
        mergewithcase_label.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage clickOnCancelButtonMerge() {
        cancelButton_Merge.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled).execute(jsClick());
        waitForSpinnerToDisappear();
        return UnifiedPageFactory.getCaseMergePage();
    }


    public ICaseMergePage verifyReporterSectionMergeToggleButtonShouldBeInActive(int row) {
        reporterMergeParent.$x(".//c-cam_object-properties[" + row + "]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_off']").shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled);

        return UnifiedPageFactory.getCaseMergePage();
    }


    @Override
    public ICaseMergePage clickOkButtonInCancelComparison() {
        cancelComparisonPopUpOk.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled).execute(jsClick());
        waitForSpinnerToDisappear();
        return UnifiedPageFactory.getCaseMergePage();
    }

    public ICaseMergePage verifyLiteratureSectionMergeToggleButtonShouldBeInActive(int row) {
        literatureMergeParent.$x(".//c-cam_object-properties[" + row + "]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_off']").shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled);

        return UnifiedPageFactory.getCaseMergePage();
    }


    @Override
    public ICaseMergePage clickCancelButtonInCancelComparison() {
        cancelComparisonPopUpCancel.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled).execute(jsClick());
        waitForSpinnerToDisappear();
        return UnifiedPageFactory.getCaseMergePage();
    }

    public ICaseMergePage verifyStudySectionMergeToggleButtonShouldBeInActive(int row) {
        studyMergeParent.$x(".//c-cam_object-properties[" + row + "]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_off']").shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled);

        return UnifiedPageFactory.getCaseMergePage();
    }


    @Override
    public ICaseMergePage verifyCancelComparisonMessage() {
        cancelComparisonPopUpMsg.shouldBe(visible, Duration.ofSeconds(10)).isDisplayed();
        return UnifiedPageFactory.getCaseMergePage();
    }

    public ICaseMergePage verifyPatientSectionMergeToggleButtonShouldBeInActive(int row) {
        patientMergeParent.$x(".//c-cam_patient-section[" + row + "]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_off']").shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled);

        return UnifiedPageFactory.getCaseMergePage();
    }


    @Override
    public ICaseMergePage verifyDuplicateSearchScreen() {
        duplicateSearchScreen.shouldBe(visible, Duration.ofSeconds(10)).isDisplayed();
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage clickOnCreateFollowUp() {
        createFollowUpButton.shouldBe(visible, Duration.ofSeconds(20)).scrollIntoView(true);
        createFollowUpButton.execute(jsClick());
        waitForSpinnerToDisappear();
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage clickOnCreateFollowUpAndAcceptPopUp() {
        createFollowUpButton.shouldBe(visible, Duration.ofSeconds(20)).scrollIntoView(true);
        createFollowUpButton.execute(jsClick());
        waitForSpinnerToDisappear();
        clickOnFollowUpPopUpOk();
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage clickOnFollowUpPopUpCancel() {
        followUpPopUpCancel.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled).execute(jsClick());
        waitForSpinnerToDisappear();
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyFollowUpWarningMessage() {
        followUpPopUpMsg.shouldBe(visible, Duration.ofSeconds(10)).isDisplayed();
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage clickOnFollowUpPopUpOk() {
        followUpPopUpOk.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        followUpPopUpOk.shouldNotBe(visible, Duration.ofSeconds(20));
        Selenide.sleep(60000);
        Selenide.refresh();
        waitForSpinnerToDisappear();
        $x(".//button[@data-iconlabel=\"Follow Up Received\"]").shouldNotBe(visible, Duration.ofSeconds(40));
        Selenide.sleep(20000);
        actions().keyDown(Keys.CONTROL).sendKeys("e").keyUp(Keys.CONTROL).build().perform();
        Selenide.sleep(20000);
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifySectionToggleWarningMessage() {
        sectionTogglePopUpMsg.shouldBe(visible, Duration.ofSeconds(10)).isDisplayed();
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyNotVisitedAllTheSectionsWarningAndClickOk() {
        allTabsPopup.shouldBe(visible, Duration.ofSeconds(10)).isDisplayed();
        Selenide.sleep(500);
        okSectionTogglePopUpMsg.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled).execute(jsClick());
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyNotVisitedAllTheSectionsWarning() {
        allTabsPopup.shouldBe(visible, TimeUtils.TIMEOUT_XL);
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyCaseWillBeMergedWarning() {
        caseWillBeMergedWarning.shouldBe(visible, TimeUtils.TIMEOUT_XL);
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage clickOnReporterSectionToggle() {
        mergeSectionToggleInActiveForReporter.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled).execute(jsClick());
        waitForSpinnerToDisappear();
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage clickOnProductSectionToggle() {
        productSectionToggle.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled, Duration.ofSeconds(20)).execute(jsClick());
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage clickCancelButtonInSectionToggleWarningMessage() {
        cancelSectionTogglePopUpMsg.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled).execute(jsClick());
        waitForSpinnerToDisappear();
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage clickOkButtonInSectionToggleWarningMessage() {
        okSectionTogglePopUpMsg.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled).execute(jsClick());
        waitForSpinnerToDisappear();
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyReporterSectionToggleIsInActive() {
        mergeSectionToggleInActiveForReporter.shouldBe(visible, Duration.ofSeconds(10)).isDisplayed();
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyReporterSectionToggleIsActive() {
        mergeSectionToggleActiveForReporter.shouldBe(visible, Duration.ofSeconds(10)).isDisplayed();
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyEventSectionToggleIsActive() {
        mergeSectionToggleActiveForEvent.shouldBe(visible, Duration.ofSeconds(10)).isDisplayed();
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyCaseStatusInMergeScreen(String caseStatus) {
        caseStatusInMergeScreen.shouldBe(visible, Duration.ofSeconds(5)).isDisplayed();
        waitForSpinnerToDisappear();
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage expandRelatednessDrugEvent(String rowNum) {
        assessementParent.shouldBe(visible, Duration.ofSeconds(50));
        assessementParent.shouldBe(visible, Duration.ofSeconds(50));
        JavaScriptFunction.scrollIntoView(assessementParent.$x("(.//c-cam_object-properties//div[text()='Relatedness of Drug to Event'])[" + rowNum + "])//lightning-primitive-icon"));
        assessementParent.$x("(.//c-cam_object-properties//div[text()='Relatedness of Drug to Event'])[" + rowNum + "])//lightning-primitive-icon")
                .shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyPDAssessmentEventAssessedShouldDisplayed() {
        pdAssessmentEventAssessed.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyPDAssessmentTimeIntervalBetweenSuspectDrugAdministrationStartDateAndEventStartDateShouldDisplayed() {
        pdAssessmentDrugTimeIntervalStartDateAndLastDate.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyPDAssessmentTimeIntervalBetweenSuspectDrugAdministrationStartDateAndEventStartDateUnitShouldDisplayed() {
        pdAssessmentDrugTimeIntervalStartDateAndLastDateUnit.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyPDAssessmentTimeIntervalBetweenLastDoseAndEventStartDateShouldDisplayed() {
        pdAssessmentDoseTimeIntervalStartDateAndLastDate.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyPDAssessmentTimeIntervalBetweenLastDoseAndEventStartDateUnitShouldDisplayed() {
        pdAssessmentDoseTimeIntervalStartDateAndLastDateUnit.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyPDAssessmentDidEventRecurOnReAdministrationShouldDisplayed() {
        pdAssessmentDidEventRecur.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyPDAssessmentProductAssessedShouldDisplayed() {
        pdAssessmentProductAssessed.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyPDAssessmentReporterSourceOfCausalityShouldDisplayed() {
        pdAssessmentReporterSourceCausalityAssessment.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyPDAssessmentCausalityAssessmentMethodShouldDisplayed() {
        pdAssessmentCausalityAssessmentMethod.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyPDAssessmentReporterResultOfAssessmentShouldDisplayed() {
        pdAssessmentReporterResultOfAssessment.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyPDAssessmentCompanySourceOfCausalityShouldDisplayed() {
        pdAssessmentCompanySourceCausalityAssessment.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyPDAssessmentCompanyResultOfAssessmentShouldDisplayed() {
        pdAssessmentCompanyResultOfAssessment.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyPDAssessmentEventOfReportedLocalLangaugeShouldDisplayed() {
        pdAssessmentEventAsReportedLocalLanguage.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyProductEventAssessementHeading(String rowNum) {
        SelenideElement producteventAssessmentHeading = assessementParent.$x("(.//c-cam_object-properties//div[text()='Relatedness of Drug to Event'])[" + rowNum + "]");
        producteventAssessmentHeading.shouldBe(visible, Duration.ofSeconds(10)).shouldBe(visible);
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage expandPatientInformation(int row) {
        parent.$x(".//c-cam_patient-section[" + row + "]//div[text()='Patient Information']//lightning-primitive-icon").shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage clickPatientInformationSectionInactiveverifyPatientMergeToggleButtonAtFieldLevelForActiveToggle() {
        return null;
    }

    @Override
    public ICaseMergePage clickPatientInformationSectionInactiveToggle() {
        patientSectionInactiveToggle.shouldBe(visible, Duration.ofSeconds(10)).execute(jsClick());
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyPatientMedicalHistorySubsection(String rowNum) {
        SelenideElement patientSubsectionName = patientParent.$x("(.//c-cam_patient-section[1]//label[text()='Patient Medical Information'])[" + rowNum + "]");
        patientSubsectionName.shouldBe(visible, Duration.ofSeconds(10)).shouldBe(visible);
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage expandPatientMedicalHistoryInformation(int row) {
        parent.$x(".//c-cam_patient-section[" + row + "]//div[text()='Patient Medical History Information']//lightning-primitive-icon").shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyPatientMedicalConditionTypeShouldDisplay() {
        patientMedicalHistoryConditionType.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyPatientMedicalStartDateShouldDisplay() {
        patientMedicalHistoryStartDate.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyPatientMedicalEndDateShouldDisplay() {
        patientMedicalHistoryEndDate.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyPatientMedicalConditionAsReportedShouldDisplay() {
        patientMedicalHistoryConditionType.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyPatientMedicalCommentsShouldDisplay() {
        patientMedicalHistoryComments.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyPatientMedicalFamilyHistoryShouldDisplay() {
        patientMedicalHistoryFamilyHistory.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyPatientMedicalContinuingShouldDisplay() {
        patientMedicalHistoryContinuing.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyPatientMedicalHistoryMedDRAVersionShouldDisplay() {
        patientMedicalHistoryMedDRAVersion.shouldBe(visible, Duration.ofSeconds(20)).should(visible);
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage expandNarrativeSection(int row) {
        parent.shouldBe(visible, Duration.ofSeconds(50));
        JavaScriptFunction.scrollIntoView(parent.$x(".//c-cam_narrative-section[" + row + "]//div[text()='Narrative Case Summary and Further Information']//lightning-primitive-icon"));
        parent.$x(".//c-cam_narrative-section[" + row + "]//div[text()='Narrative Case Summary and Further Information']//lightning-primitive-icon")
                .shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyNarrativeSenderDiagnosisInformation(String rowNum) {
        SelenideElement narrativeSubsectionName = narrativeParent.$x("(.//c-cam_narrative-section[1]//label[text()='Sender Diagnosis Information'])[" + rowNum + "]");
        narrativeSubsectionName.shouldBe(visible, Duration.ofSeconds(10)).shouldBe(visible);
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyToggleForNarrativeSubSectionIsDisabled(int row) {
        ElementsCollection count
                = narrativeParent.$$x("(//c-cam_narrative-section//span[contains(@id,'toggle')])[" + row + "]/span[@class='slds-checkbox_on']");

        for (int i = 2; i <= count.size(); i++) {
            System.out.println(i);
            $x("((//c-cam_narrative-section//span[contains(@id,'toggle')])[" + row + "]/span[@class='slds-checkbox_on'][" + i + "]")
                    .shouldBe(visible, Duration.ofSeconds(10)).shouldBe(disabled);
        }
        return UnifiedPageFactory.getCaseMergePage();

    }

    @Override
    public ICaseMergePage verifyParentToggleForNarrativeSubSection(int row) {
        ElementsCollection count
                = narrativeParent.$$x("(//c-cam_narrative-section//span[contains(@id,'toggle')])[" + row + "]/span[@class='slds-checkbox_on']");

        for (int i = 2; i <= count.size(); i++) {
            System.out.println(i);
            $x("((//c-cam_narrative-section//span[contains(@id,'toggle')])[" + row + "]/span[@class='slds-checkbox_on'][" + i + "]")
                    .shouldBe(visible, Duration.ofSeconds(10)).shouldBe(visible);
        }
        return UnifiedPageFactory.getCaseMergePage();

    }

    @Override
    public ICaseMergePage verifyToggleForNarrativeSubSectionIsActive(int row) {
        ElementsCollection count
                = narrativeParent.$$x("(//c-cam_narrative-section//span[contains(@id,'toggle')])[" + row + "]/span[@class='slds-checkbox_on']");

        for (int i = 2; i <= count.size(); i++) {
            System.out.println(i);
            $x("((//c-cam_narrative-section//span[contains(@id,'toggle')])[" + row + "]/span[@class='slds-checkbox_on'][" + i + "]")
                    .shouldBe(visible, Duration.ofSeconds(10)).shouldBe(visible);
        }
        return UnifiedPageFactory.getCaseMergePage();

    }


    @Override
    public ICaseMergePage clickNarrativeSectionInactiveToggle(int row) {
        SelenideElement narrativeSectionInactiveToggle = narrativeParent.$x("(//c-cam_narrative-section//span[contains(@id,'toggle')])[" + row + "]/span[@class='slds-checkbox_off']");
        narrativeSectionInactiveToggle.shouldBe(visible, Duration.ofSeconds(10)).shouldBe(visible).execute(jsClick());
        return UnifiedPageFactory.getCaseMergePage();
    }


    @Override
    public ICaseMergePage verifyToggleForPatientSubSectionIsDisabled(int row) {
        ElementsCollection count
                = reporterMergeParent.$$x("(.//c-cam_object-properties[" + row + "]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_on'])");

        for (int i = 2; i <= count.size(); i++) {
            System.out.println(i);
            $x("(.//c-cam_object-properties[" + row + "]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_on'])[" + i + "]").shouldBe(visible, Duration.ofSeconds(10)).shouldBe(disabled);
        }
        return UnifiedPageFactory.getCaseMergePage();

    }

    @Override
    public ICaseMergePage verifyPatientSubSectionToggleIsInActive() {
        patientSubSectionInactiveToggle.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled);
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage clickPatientSubSectionToggle() {
        patientLabTestToggle.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled).execute(jsClick());
        waitForSpinnerToDisappear();
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage clickPatientParentSubSectionToggle() {
        patientParentSubSectionToggle.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled).execute(jsClick());
        waitForSpinnerToDisappear();
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyToggleForReporterFirstNameIsEnabled() {
        reporterFirstNameActiveToggle.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled);
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyToggleForReporterMiddleNameIsEnabled() {
        reporterMiddleNameActiveToggle.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled);
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyToggleForReporterLastNameIsEnabled() {
        reporterLastNameActiveToggle.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled);
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage clickToggleInReporterFirstName() {
        reporterFirstNameInactiveToggle.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled).execute(jsClick());
        waitForSpinnerToDisappear();
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage clickToggleInReporterMiddleName() {
        reporterMiddleNameActiveToggle.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled).execute(jsClick());
        waitForSpinnerToDisappear();
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyToggleForLabTestDateIsEnabled() {
        patientLabTestDateActiveToggle.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled);
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyToggleForLabTestEvaluationIsEnabled() {
        patientLabTestEvaluationActiveToggle.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled);
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyToggleForLabTestResultNotesIsEnabled() {
        patientLabTestResultNotesActiveToggle.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled);
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage clickToggleInLabTestDateToActive() {
        patientLabTestDateInActiveToggle.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled).execute(jsClick());
        waitForSpinnerToDisappear();
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage clickToggleInLabTestDateToInActive() {
        patientLabTestDateActiveToggle.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled).execute(jsClick());
        waitForSpinnerToDisappear();
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyToggleForLabTestDateIsDisabled() {
        patientLabTestDateInActiveToggle.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(disabled);
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage expandReporterSection(int row) {
        parent.shouldBe(visible, Duration.ofSeconds(50));
        parent.shouldBe(visible, Duration.ofSeconds(50));
        JavaScriptFunction.scrollIntoView(parent.$x(".//c-cam_object-properties[" + row + "]//div[text()='Primary Source of Information']//lightning-primitive-icon"));
        parent.$x(".//c-cam_object-properties[" + row + "]//div[text()='Primary Source of Information']//lightning-primitive-icon")
                .shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage expandLiteratureSection(int row) {
        parent.shouldBe(visible, Duration.ofSeconds(50));
        JavaScriptFunction.scrollIntoView(parent.$x(".//c-cam_object-properties[" + row + "]//div[text()='Literature Reference Information']//lightning-primitive-icon"));
        parent.$x(".//c-cam_object-properties[" + row + "]//div[text()='Literature Reference Information']//lightning-primitive-icon")
                .shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyReporterSectionMergeToggleButtonShouldNotPresent(int row) {
        reporterMergeParent.$x("(.//c-cam_object-properties[" + row + "]//span[contains(@id, 'toggle')])")

                .shouldNot(visible);
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyLiteratureSectionMergeToggleButtonShouldNotPresent(int row) {
        literatureMergeParent.$x("(.//c-cam_object-properties[" + row + "]//span[contains(@id, 'toggle')])")

                .shouldNot(visible);
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyReporterSectionMergeToggleButtonAtFieldLevelIsActiveAndDisabled(int row) {
        ElementsCollection count
                = reporterMergeParent.$$x("(.//c-cam_object-properties[" + row + "]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_on'])");

        for (int i = 2; i <= count.size(); i++) {
            System.out.println(i);
            $x("(.//c-cam_object-properties[" + row + "]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_on'])[" + i + "]").shouldBe(visible, Duration.ofSeconds(10)).shouldBe(disabled);
        }
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyLiteratureSectionMergeToggleButtonAtFieldLevelIsActiveAndDisabled(int row) {
        ElementsCollection count
                = literatureMergeParent.$$x("(.//c-cam_object-properties[" + row + "]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_on'])");

        for (int i = 2; i <= count.size(); i++) {
            System.out.println(i);
            $x("(.//c-cam_object-properties[" + row + "]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_on'])[" + i + "]").shouldBe(visible, Duration.ofSeconds(10)).shouldBe(disabled);
        }
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyEventSectionMergeToggleButtonShouldBeInActive(int row) {
        eventMergeParent.$x(".//c-cam_object-properties[" + row + "]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_off']").shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled);
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyProductSectionMergeToggleButtonShouldBeInActive(int row) {
        productMergeParent.$x(".//c-cam_product-section[" + row + "]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_off']").shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled);
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyProductEventAssessmentSectionMergeToggleButtonShouldBeInActive(int row) {
        assessementMergeParent.$x(".//c-cam_product-section[" + row + "]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_off']").shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled);
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage expandEventSection(int row) {
        SelenideElement eventSection = $x("//span[text()='Event']//ancestor::div[2]/lightning-accordion-section//lightning-vertical-navigation-item/a[text()='Event #" + row + "']");
        eventSection.shouldBe(visible, Duration.ofSeconds(50));
        JavaScriptFunction.scrollIntoView(eventSection);
        eventSection.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage expandProductSection(int row) {
        parent.shouldBe(visible, Duration.ofSeconds(50));
        JavaScriptFunction.scrollIntoView(parent.$x(".//c-cam_product-section[" + row + "]//div[text()='Drug Information']//lightning-primitive-icon"));
        parent.$x(".//c-cam_product-section[" + row + "]//div[text()='Drug Information']//lightning-primitive-icon")
                .shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage expandProductEventAssessmentSection(int row) {
        parent.shouldBe(visible, Duration.ofSeconds(50));
        JavaScriptFunction.scrollIntoView(parent.$x(".//c-cam_case-comparison-section[" + row + "]//div[text()='Product Event Assessment']//lightning-primitive-icon"));
        parent.$x(".//c-cam_case-comparison-section[" + row + "]//div[text()='Product Event Assessment']//lightning-primitive-icon")
                .shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyMoveEventMergeToggleButtonToActiveAndCheckToggleAtFieldLevel(int row) {
        eventMergeParent.$x("(.//c-cam_object-properties[" + row + "]//span[contains(@id, 'toggle')])").shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        okSectionTogglePopUpMsg.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled).execute(jsClick());
        waitForSpinnerToDisappear();

        ElementsCollection count
                = eventMergeParent.$$x("(.//c-cam_object-properties[" + row + "]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_on'])");
        for (int i = 2; i <= count.size(); i++) {

            $x("(.//c-cam_object-properties[" + row + "]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_on'])[" + i + "]").shouldBe(visible, Duration.ofSeconds(10));
        }
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyMoveEventMergeToggleButtonToInActiveAndCheckToggleAtFieldLevel(int row) {
        eventMergeParent.$x("(.//c-cam_object-properties[" + row + "]//span[contains(@id, 'toggle')])").shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        okSectionTogglePopUpMsg.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled).execute(jsClick());
        waitForSpinnerToDisappear();

        ElementsCollection count
                = eventMergeParent.$$x("(.//c-cam_object-properties[" + row + "]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_off'])");
        for (int i = 2; i <= count.size(); i++) {

            $x("(.//c-cam_object-properties[" + row + "]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_off'])[" + i + "]").shouldBe(visible, Duration.ofSeconds(10));
        }
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyEventMergeToggleButtonAtFieldLevelForInActive(int row) {
        ElementsCollection count
                = eventMergeParent.$$x("(.//c-cam_object-properties[" + row + "]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_off'])");

        for (int i = 2; i <= count.size(); i++) {
            System.out.println(i);
            $x("(.//c-cam_object-properties[" + row + "]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_off'])[" + i + "]").shouldBe(visible, Duration.ofSeconds(10));
        }
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyProductMergeToggleButtonAtFieldLevelForInActive(int row) {
        ElementsCollection count
                = productMergeParent.$$x("(.//c-cam_product-section[" + row + "]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_off'])");

        for (int i = 2; i <= count.size(); i++) {
            System.out.println(i);
            $x("(.//c-cam_product-section[" + row + "]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_off'])[" + i + "]").shouldBe(visible, Duration.ofSeconds(10));
        }
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyProductEventAssessmentMergeToggleButtonAtFieldLevelForInActive(int row) {
        ElementsCollection count
                = assessementMergeParent.$$x("(.//c-cam_product-section[" + row + "]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_off'])");

        for (int i = 2; i <= count.size(); i++) {
            System.out.println(i);
            $x("(.//c-cam_product-section[" + row + "]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_off'])[" + i + "]").shouldBe(visible, Duration.ofSeconds(10));
        }
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage expandStudySection(int row) {
        studyMergeParent.shouldBe(visible, Duration.ofSeconds(50));
        JavaScriptFunction.scrollIntoView(studyMergeParent.$x(".//c-cam_object-properties[" + row + "]//div[text()='Study Identification']//lightning-primitive-icon"));
        studyMergeParent.$x(".//c-cam_object-properties[" + row + "]//div[text()='Study Identification']//lightning-primitive-icon")
                .shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyPatientMergeToggleButtonAtFieldLevelForActive(int row) {
        ElementsCollection count
                = patientMergeParent.$$x("(.//c-cam_patient-properties[" + row + "]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_on'])");

        for (int i = 2; i <= count.size(); i++) {
            System.out.println(i);
            $x("(.//c-cam_patient-properties[" + row + "]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_on'])[" + i + "]").shouldBe(visible, Duration.ofSeconds(10));
        }
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyStudyMergeToggleButtonAtFieldLevelForActive(int row) {
        ElementsCollection count
                = studyMergeParent.$$x("(.//c-cam_object-properties[" + row + "]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_on'])");

        for (int i = 2; i <= count.size(); i++) {
            System.out.println(i);
            $x("(.//c-cam_object-properties[" + row + "]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_on'])[" + i + "]").shouldBe(visible, Duration.ofSeconds(10));
        }
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyNarrativeMergeToggleButtonAtFieldLevelForActive(int row) {
        ElementsCollection count
                = narrativeMergeParent.$$x("(.//c-cam_narrative-properties[" + row + "]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_on'])");

        for (int i = 2; i <= count.size(); i++) {
            System.out.println(i);
            $x("(.//c-cam_narrative-properties[" + row + "]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_on '])[" + i + "]").shouldBe(visible, Duration.ofSeconds(10));
        }
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyMovePatientMergeToggleButtonToInActiveAndCheckToggleAtFieldLevel(int row) {
        patientMergeParent.$x("(.//c-cam_patient-properties[" + row + "]//span[contains(@id, 'toggle')])").shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        okSectionTogglePopUpMsg.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled).execute(jsClick());
        waitForSpinnerToDisappear();

        ElementsCollection count
                = patientMergeParent.$$x("(.//c-cam_patient-properties[" + row + "]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_off'])");
        for (int i = 2; i <= count.size(); i++) {

            $x("(.//c-cam_patient-properties[" + row + "]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_off'])[" + i + "]").shouldBe(visible, Duration.ofSeconds(10));
        }
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyMovePatientMergeToggleButtonToActiveAndCheckToggleAtFieldLevel(int row) {
        patientMergeParent.$x("(.//c-cam_patient-properties[" + row + "]//span[contains(@id, 'toggle')])").shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        okSectionTogglePopUpMsg.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled).execute(jsClick());
        waitForSpinnerToDisappear();

        ElementsCollection count
                = patientMergeParent.$$x("(.//c-cam_patient-properties[" + row + "]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_on'])");
        for (int i = 2; i <= count.size(); i++) {

            $x("(.//c-cam_patient-properties[" + row + "]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_on'])[" + i + "]").shouldBe(visible, Duration.ofSeconds(10));
        }
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyMovePatientMergeToggleButtonToInActiveOfAnyField(int row) {

        $x("(.//c-cam_patient-properties[" + row + "]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_on'])[3]").shouldBe(visible, Duration.ofSeconds(10)).shouldBe(enabled).execute(jsClick());
        $x("(.//c-cam_patient-properties[" + row + "]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_off'])[3]").shouldBe(visible, Duration.ofSeconds(10)).shouldBe(enabled);
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyPatientSectionMergeToggleButtonShouldBeActive(int row) {
        patientMergeParent.$x("(.//c-cam_patient-properties[" + row + "]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_on'])")

                .shouldBe(visible, Duration.ofSeconds(20));

        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyStudySectionMergeToggleButtonShouldBeActive(int row) {
        studyMergeParent.$x("(.//c-cam_object-properties[" + row + "]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_on'])").shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyNarrativeSectionMergeToggleButtonShouldBeActive(int row) {
        narrativeMergeParent.$x("(.//c-cam_narrative-properties[" + row + "]//span[contains(@id, 'toggle')]/span[@class='slds-checkbox_on'])").shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage expandPatientSection(int row) {
        parent.shouldBe(visible, Duration.ofSeconds(50));
        JavaScriptFunction.scrollIntoView(parent.$x(".//c-cam_patient-section[" + row + "]//div[text()='Patient Information']//lightning-primitive-icon"));
        parent.$x(".//c-cam_patient-section[" + row + "]//div[text()='Patient Information']//lightning-primitive-icon")
                .shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage clickPatientSubsectionHeaderMergeToggleButtonOnOff(int row) {
        patientMergeParent.$x(".//c-cam_patient-section[" + row + "]//div[contains(text(),'Patient Relevant Tests and Procedures')]/../div[3]//span[contains(@id,'toggle')]").shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyPatientSubsectionMergeToggleButtonAtFieldLevelForActive(int row, String toggle) {
        ElementsCollection count
                = patientMergeParent.$$x("(.//c-cam_patient-section[" + row + "]//div[contains(text(),'Patient Relevant Tests and Procedures')]/../../..//c-cam_two-level-parsing//div/c-cam_final-level-parsing");

        for (int i = 1; i <= count.size(); i++) {
            System.out.println(i);
            if (toggle.equals("ON"))
                $x("(.//c-cam_patient-section[" + row + "]//div[contains(text(),'Patient Relevant Tests and Procedures')]/../../..//c-cam_two-level-parsing//div/c-cam_final-level-parsing[" + i + "]//span[@class='slds-checkbox_on'])[" + i + "]").shouldBe(visible, Duration.ofSeconds(10));
            else
                $x("(.//c-cam_patient-section[" + row + "]//div[contains(text(),'Patient Relevant Tests and Procedures')]/../../..//c-cam_two-level-parsing//div/c-cam_final-level-parsing[" + i + "]//span[@class='slds-checkbox_off'])[" + i + "]").shouldBe(visible, Duration.ofSeconds(10));

        }
        return UnifiedPageFactory.getCaseMergePage();
    }


    @Override
    public ICaseMergePage verifyPatientSectionFieldForGreen(int row, String FieldLabel) {

        patientMergeParent.$x(".//c-cam_patient-section[" + row + "]//div[@class='containerOneLevel']//label[text()='" + FieldLabel + "']/../../div[contains(@class,'level-color-code-new')]/../div//span[@class='slds-checkbox_on']").shouldBe(visible, Duration.ofSeconds(10)).isDisplayed();
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyPatientSectionFieldForGrey(int row, String FieldLabel) {

        patientMergeParent.$x(".//c-cam_patient-section[" + row + "]//div[@class='containerOneLevel']//label[text()='" + FieldLabel + "']/../../div[contains(@class,'one-level-color-code-match')]/../div//span[@class='slds-checkbox_on']").shouldBe(visible, Duration.ofSeconds(10)).isDisplayed();
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyPatientSubSectionFieldForGreen(int row, int subsectionRow, String FieldLabel) {

        patientMergeParent.$x(".//c-cam_patient-section[" + row + "]//div[contains(text(),'Patient Relevant Tests and Procedures')]/../../../..//c-cam_two-level-parsing[" + subsectionRow + "]//label[text()='" + FieldLabel + "']/../../div[contains(@class,'level-color-code-new')]/../div//span[@class='slds-checkbox_on']").shouldBe(visible, Duration.ofSeconds(10)).isDisplayed();
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyPatientSubSectionFieldForGrey(int row, int subsectionRow, String FieldLabel) {

        patientMergeParent.$x(".//c-cam_patient-section[" + row + "]//div[contains(text(),'Patient Relevant Tests and Procedures')]/../../../..//c-cam_two-level-parsing[" + subsectionRow + "]//label[text()='" + FieldLabel + "']/../../div[contains(@class,'one-level-color-code-match')]/../div//span[@class='slds-checkbox_on']").shouldBe(visible, Duration.ofSeconds(10)).isDisplayed();
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyPatientSubsectionHeaderMergeToggleButtonForActive(int row) {
        patientMergeParent.$x(".//c-cam_patient-section[" + row + "]//div[contains(text(),'Patient Relevant Tests and Procedures')]/../div[3]//span[@class='slds-checkbox_on']").shouldBe(visible, Duration.ofSeconds(10)).isDisplayed();
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyPatientSubsectionHeaderMergeToggleButtonForInActive(int row) {
        patientMergeParent.$x(".//c-cam_patient-section[" + row + "]//div[contains(text(),'Patient Relevant Tests and Procedures')]/../div[3]//span[@class='slds-checkbox_off']").shouldBe(visible, Duration.ofSeconds(10)).isDisplayed();
        return UnifiedPageFactory.getCaseMergePage();
    }

    //Added by Banupriya
    @Override
    public ICaseMergePage verifyCaseMergePrimaryReporterToggle() {
        caseMergePrimaryReporterToggle = $x("//span[text()='Primary Reporter']/../../../following-sibling::div//span[contains(@id,'toggle-description')]");
        caseMergePrimaryReporterToggle.shouldBe(visible, Duration.ofSeconds(10));
        if (caseMergePrimaryReporterToggle.isDisplayed()) {
            caseMergePrimaryReporterToggle.execute(jsClick());
        }
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyCaseMergeProtectConfidentialityToggle() {
        caseMergeProtectConfidentialityToggle.shouldBe(visible, Duration.ofSeconds(10)).execute(jsClick());
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyCaseMergeLackOfEfficacyToggle() {
        caseMergeLackOfEfficacyToggle.shouldBe(visible, Duration.ofSeconds(10)).scrollIntoView(true).execute(jsClick());
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyCaseInfectionToggle() {
        caseInfectionToggle.shouldBe(visible, Duration.ofSeconds(10)).scrollIntoView(true).execute(jsClick());
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyEPACheckbox() {
        ePALackOfEfficacyCheckbox.shouldBe(hidden, Duration.ofSeconds(10)).scrollIntoView(true).shouldNot(selected);
        ePAInfectionCheckbox.shouldBe(hidden, Duration.ofSeconds(10)).scrollIntoView(true).shouldNot(selected);
        return UnifiedPageFactory.getCaseMergePage();
    }

    public ICaseMergePage verifyReporterCheckbox() {
        primaryReporterCheckbox.shouldBe(hidden, Duration.ofSeconds(10)).scrollIntoView(true).shouldNot(selected);
        protectConfidentialityCheckbox.shouldBe(hidden, Duration.ofSeconds(10)).scrollIntoView(true).shouldNot(selected);
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyReporterSubsection() {
        expandReporter.shouldBe(visible, Duration.ofSeconds(5)).execute(jsClick());
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyEPASubsection() {
        expandEPA.shouldBe(visible, Duration.ofSeconds(5)).execute(jsClick());
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyClickOnSection(String sectionName) {
        $x("//a[contains(text(),'" + sectionName + "')]").shouldBe(visible, TimeUtils.TIMEOUT_L)
                .execute(jsClick());
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyCaseMergeDeviceEvaluatedByManufacturerToggle() {
        caseMergeDeviceEvaluatedByManufacturerToggle.shouldBe(visible, Duration.ofSeconds(10)).execute(jsClick());
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyCaseMergeLabeledForSingleUseToggle() {
        caseMergeLabeledForSingleUseToggle.shouldBe(visible, Duration.ofSeconds(10)).execute(jsClick());
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyCaseMergeCorrectedDataToggle() {
        caseMergeCorrectedDataToggle.shouldBe(visible, Duration.ofSeconds(10)).execute(jsClick());
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyCaseMergeAdditionalManufacturerNarrativeToggle() {
        caseMergeAdditionalManufacturerNarrativeToggle.shouldBe(visible, Duration.ofSeconds(10)).execute(jsClick());
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyExpandProductOne() {
        expandProductOne.shouldBe(visible, Duration.ofSeconds(5)).execute(jsClick());
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyExpandProductTwo() {
        expandProductTwo.shouldBe(visible, Duration.ofSeconds(5)).execute(jsClick());
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyGestationPeriod() {
        caseMergeGestationPeriodToggle.shouldBe(visible, Duration.ofSeconds(10)).scrollIntoView(true).execute(jsClick());
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyProductCheckBox() {
//        checkDeviceEvaluatedByManufacturer.shouldBe(hidden, Duration.ofSeconds(10)).scrollIntoView(true).shouldNotBe(selected);
//        checkLabeledForSingleUse.shouldBe(hidden, Duration.ofSeconds(10)).scrollIntoView(true).shouldNotBe(selected);
        checkAdditionalManufacturerNarrative.shouldBe(hidden, Duration.ofSeconds(10)).scrollIntoView(true).shouldNotBe(selected);
        checkCorrectedData.shouldBe(hidden, Duration.ofSeconds(10)).scrollIntoView(true).shouldNotBe(selected);
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyProductCheckBoxTwo() {
        checkGestationPeriod.shouldBe(empty);
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifySaveButtonEditProduct() {
        clickSaveButtonEditProduct.shouldBe(visible, Duration.ofSeconds(80)).shouldBe(enabled, Duration.ofSeconds(80)).execute(jsClick());
        clickSaveButtonEditProduct.shouldBe(disappear, Duration.ofSeconds(80));
        waitForSpinnerToDisappear();
        return UnifiedPageFactory.getCaseMergePage();
    }

    public ICaseMergePage verifyCancelButton() {
        clickCancelButton.shouldBe(visible, Duration.ofSeconds(10)).execute(jsClick());
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyEventDiagnosisShouldMatch() {
        eventDiagnosis.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyEventStartDateShouldMatch() {
        eventStartDate.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyEventEndDateShouldMatch() {
        eventEndDate.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyEventDurationShouldMatch() {
        eventDuration.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyMedtaLLTCodeShouldMatch() {
        eventMedraLLTCodeMatch.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseMergePage();
    }

    public ICaseMergePage verifyPatientSection(int row) {
        ICaseComparisonPage caseComparison = null;
        Selenide.sleep(10000);
        SelenideElement patient = $x("//span[text()='Patient']//ancestor::div[2]/lightning-accordion-section//lightning-vertical-navigation-item/a[text()='Patient #" + row + "']");
        patient.shouldBe(visible, Duration.ofSeconds(90));
        JavaScriptFunction.scrollIntoView(patient);
        patient.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage clickOnBellNotification() {
        SelenideElement bellNotification = $x("//div[@class='unsNotificationsCounter']/button");
        bellNotification.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        waitForSpinnerToDisappear();
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage validateCaseMergeBellNotificationIsRecieved(String CaseNumber, String intakeItmeNumber) {
        ElementsCollection count = $$x("//span[@class='notification-text uiOutputText']");
        System.out.println(count.size());
        boolean flag = false;
        for (int i = 0; i < count.size(); i++) {
            if (count.get(i).getText().contains("The follow-up has been successfully merged into " + CaseNumber + " from " + intakeItmeNumber)) {
                flag = true;
            }
        }
        Assert.assertTrue(flag);
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage validateCaseUpdateBellNotificationIsNotRecieved(String CaseNumber) {
        ElementsCollection count = $$x("//span[@class='notification-text uiOutputText']");
        System.out.println(count.size());
        boolean flag = false;
        for (int i = 0; i < count.size(); i++) {
            if (count.get(i).getText().contains("COI of " + CaseNumber + " has been updated, Case has been resubmitted")) {
                flag = true;
            }
        }
        Assert.assertFalse(flag);
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifySectionToggleIsDisabled(String sectionName) {
        $x("//div[@class='case-compare-background'][.//text()='" + LocalizationUtils.translate(sectionName) + "']//ul[@class='slds-accordion']/li//lightning-input")
                .scrollIntoView(true)
                .shouldBe(visible)
                .shouldNotBe(checked);
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifySectionToggleIsEnabled(String sectionName) {
        $x("//div[@class='case-compare-background'][.//text()='" + LocalizationUtils.translate(sectionName) + "']//ul[@class='slds-accordion']/li//lightning-input[@checked]")
                .scrollIntoView(true)
                .shouldBe(visible);
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyToggleIsEnabledForFields(Section section, String recordName, List<String> fields) {
        ICaseComparisonPage caseComparisonPage = new CaseComparisonPage();
        caseComparisonPage.expandSection(LocalizationUtils.translate(section.getValue()))
                .clickOnRecordWithName(recordName);
        for (String field : fields) {
            $x("//section[@class='slds-accordion__section'][.//span[contains(text(),'" + field + "')]]//lightning-input[@checked]")
                    .scrollIntoView(true)
                    .shouldBe(visible);
        }
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyToggleIsDisabledAndCheckedForFields(Section section, String recordName, List<String> fields) {
        ICaseComparisonPage caseComparisonPage = new CaseComparisonPage();
        caseComparisonPage.expandSection(LocalizationUtils.translate(section.getValue()))
                .clickOnRecordWithName(recordName);
        for (String field : fields) {
            $x("//section[@class='slds-accordion__section'][.//span[contains(text(),'" + field + "')]]//lightning-input[@checked and @disabled]")
                    .scrollIntoView(true)
                    .shouldBe(visible);
        }
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyToggleIsDisabledForFields(Section section, String recordName, List<String> fields) {
        ICaseComparisonPage caseComparisonPage = new CaseComparisonPage();
        caseComparisonPage.expandSection(LocalizationUtils.translate(section.getValue()))
                .clickOnRecordWithName(recordName);
        for (String field : fields) {
            $x("//section[@class='slds-accordion__section'][.//span[contains(text(),'" + field + "')]]//lightning-input")
                    .scrollIntoView(true)
                    .shouldBe(visible)
                    .shouldNotBe(checked);
        }
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyTwoLinedToggleIsDisabledForField(Section section, String recordName, String labelPartOne, String labelPartTwo) {
        ICaseComparisonPage caseComparisonPage = new CaseComparisonPage();
        caseComparisonPage.expandSection(LocalizationUtils.translate(section.getValue()))
                .clickOnRecordWithName(recordName);
        $x("//section[@class='slds-accordion__section'][.//span[contains(text(),'" + labelPartOne + "')and contains(text(),'" + labelPartTwo + "')]]//lightning-input")
                .scrollIntoView(true)
                .shouldBe(visible)
                .shouldNotBe(checked);
        return UnifiedPageFactory.getCaseMergePage();
    }

    @Override
    public ICaseMergePage verifyTwoLinedToggleIsEnabledForField(Section section, String recordName, String labelPartOne, String labelPartTwo) {
        ICaseComparisonPage caseComparisonPage = new CaseComparisonPage();
        caseComparisonPage.expandSection(LocalizationUtils.translate(section.getValue()))
                .clickOnRecordWithName(recordName);
        $x("//section[@class='slds-accordion__section'][.//span[contains(text(),'" + labelPartOne + "')and contains(text(),'" + labelPartTwo + "')]]//lightning-input[@checked]")
                .scrollIntoView(true)
                .shouldBe(visible);
        return UnifiedPageFactory.getCaseMergePage();
    }
}
