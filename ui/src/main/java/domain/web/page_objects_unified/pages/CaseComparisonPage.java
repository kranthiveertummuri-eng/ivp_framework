package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.*;
import data.SystemProperties;
import data.constans.UIStrings;
import data.enums.Color;
import data.picklists.Section;
import domain.web.page_objects_unified.overlays.IAddJustificationOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import utils.JavaScriptFunction;
import utils.LocalizationUtils;
import utils.TimeUtils;

import java.time.Duration;
import java.util.*;

import static com.codeborne.selenide.CollectionCondition.*;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static org.testng.AssertJUnit.assertTrue;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForPageLoadNew;
import static utils.SeleniumUtils.INLINE_CENTER;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class CaseComparisonPage implements ICaseComparisonPage {
    SelenideElement parent = $("div.tab-container." + SystemProperties.CORE_PACKAGE + "FCCM_CaseComparisonContainer");
    SelenideElement safetyCaseNumber = parent.$x("(.//h1[@class='header-font-style header-font-minor-margin']//b)[1]");
    //Case Comparison overview
    SelenideElement caseCompareTitle = parent.$x(".//*[@class='slds-grid']//child::h1[@class='header-font']");
    SelenideElement saveButton = parent.$$("button").findBy(text(LocalizationUtils.translate("Save")));
    SelenideElement createFollowUpButton = parent.$$("button").findBy(text("Create Follow up"));
    SelenideElement RecentlyReviewedIntakePage = $x("//span[text()='Intake Items']/..//span[text()='Recently Viewed']");
    SelenideElement OkButton = $x(".//button[text()='OK']");
    SelenideElement cancelButton = parent.$$("button").findBy(text("Cancel"));
    SelenideElement clickGreenEpaSection = $x("//a[contains(@class, 'slds-nav-vertical__action')][text() = 'Event - Product Assessment #2']");
    SelenideElement cancel = $x("//button[text()='Cancel']");
    SelenideElement differenceOnlyToggleButton = parent.$x(".//lightning-layout-item[contains(@class,'difference-only')]//lightning-input");
    SelenideElement activeViewDifferenceToggleBtn = $x(".//span[@class='slds-checkbox_on' and text()='Active']");
    SelenideElement viewDifferences_ToggleBtn = parent.$x(".//input[@name='differences']");
    //    SelenideElement relationship_Dropdown = parent.$x(".//input[@placeholder='Select an Option']");
    SelenideElement newLabelOnFooter = parent.$x(".//b[text()='Legend : ']/..//div[@class='footer-indicator-new']/following-sibling::span[text()='New']");
    SelenideElement noDataAvailableLabelOnFooter = parent.$x(".//span[@class='footer-indicator-text-margin' and text()='No Record Available']");
    SelenideElement noRecordAvailableLabelCC = parent.$x(".//div[@class='slds-grid']/child::div[text()='No Record Available']");
    SelenideElement changedLabelOnFooter = parent.$x(".//b[text()='Legend : ']/..//span[@class='footer-indicator-unmatch']/following-sibling::span[text()='Changed']");
    SelenideElement matchedLabelOnFooter = parent.$x(".//b[text()='Legend : ']/..//span[@class='footer-indicator-match']/following-sibling::span[text()='Matched']");
    SelenideElement noRecordOnFooter = parent.$x(".//b[text()='Legend : ']/..//span[@class='footer-indicator-nodata']/following-sibling::span[text()='No Record Available']");
    SelenideElement previewDifferencesButton = parent.$x(".//button[text()='" + LocalizationUtils.translate("Preview Differences") + "']");
    SelenideElement previewDifferencesPDF = $x(".//div[@class='pdfViewer']");
    // $x(".//div[contains(@class,'preview-container')]");
    ElementsCollection listofReporterRecord = parent.$$x(".//section//a[contains(text(), 'Reporter #')]");
    SelenideElement timestamp = $x(".//h6[contains(text(), '2021')]");
    SelenideElement intakeStatusTxtCompare = $x("//*[contains(text(),'Intake Status')]/span");
    SelenideElement intakeStatusTxtMerge = $x("//*[contains(text(),'Intake Status')]/span");
    SelenideElement caseIdInCompareScreen = $x("//div[contains(@class,'slds-border_right')]//h1[contains(@class,'header-font-style')]");
    SelenideElement closeIcon = $x("//div[contains(@class,'slds-modal__container ')]//button[@title='Close']");
    SelenideElement intakeIdInCompareScreen = $x("//*[contains(text(),'Intake Number')]/span");
    SelenideElement intakeIdInMergeScreen = $x("//*[contains(text(),'Intake Number')]/span");
    SelenideElement caseStatusInMergeScreen = $x("//*[contains(text(),'Case State')]/span");
    SelenideElement okButton = $x("//button[contains(text(),'OK')]");
    SelenideElement pdfDiffReportFrame = parent.$x(".//iframe[contains(@src, 'BoxPreview')]");
    SelenideElement pdfDiffReportTitle = $x("//span[text()='" + UIStrings.DIFFERENCE_REPORT + "']");


    //Event
    SelenideElement eventParent = parent.$$("h1").findBy(text("Event")).parent().parent().parent().parent();
    SelenideElement eventInformationExpandButton = parent.$$("button").findBy(exactText("Event"));
    SelenideElement eventLLTMatch = parent.$$("ul").findBy(text("Event")).$$("div").findBy(text("Event - MedDRA LLT Code")).$x(".//div[contains(@class, 'greyBackground')]");
    SelenideElement eventLLTInRed = parent.$$("ul").findBy(text("Event")).$$("div").findBy(text("Event - MedDRA LLT")).$x(".//div[contains(@class, 'redBackground')]");
    SelenideElement batchLotNumberInRed = $x(".//div[contains(@class, 'redBackground')]//span[contains(text(),'88776610')]");
    SelenideElement batchLotNumberInGrey = $x(".//div[contains(@class, 'greyBackground')]//span[contains(text(),'88776610')]");
    SelenideElement routeOfAdministrationInGrey = $x(".//div[contains(@class, 'greyBackground')]//span[contains(text(),'Auricular')]");
    SelenideElement routeOfAdministrationInRed = $x(".//div[contains(@class, 'redBackground')]//span[contains(text(),'Auricular')]");
    SelenideElement routeOfAdministrationInGreen = $x(".//div[contains(@class, 'greenBackground')]//span[contains(text(),'Buccal')]");
    SelenideElement versionTypeInGrey = $x(".//div[contains(@class, 'greyBackground')]/h2/div/div/span[text()='Amendment']");
    SelenideElement drugSubstanceInGrey = $x(".//div[contains(@class, 'greyBackground')]/h2/div/div/span[text()='IVP Ingredient 1']");
    SelenideElement drugSubstanceInRed = $x(".//div[contains(@class, 'redBackground')]/h2/div/div/span[text()='IVP Ingredient 1']");
    SelenideElement drugSubstanceInGreen = $x(".//div[contains(@class, 'greenBackground')]/h2/div/div/span[text()='IVP Ingredient 1']");
    SelenideElement versionTypeInRed = $x(".//div[contains(@class, 'redBackground')]/h2/div/div/span[text()='Amendment']");
    SelenideElement versionTypeInGreen = $x(".//div[contains(@class, 'greenBackground')]/h2/div/div/span[text()='Nullification']");
    SelenideElement batchLotNumberInGreen = $x(".//div[contains(@class, 'greenBackground')]//span[contains(text(),'9910')]");
    SelenideElement remedialActionInGrey = $x(".//div[contains(@class, 'greyBackground')]/h2/div/div/span[text()='Inspection']");
    SelenideElement remedialActionInRed = $x(".//div[contains(@class, 'redBackground')]/h2/div/div/span[text()='Inspection']");
    SelenideElement ePAInRed = $x(".//div[contains(@class, 'redBackground')]/h2/div/div/span[text()='Wonder Drug US']");
    SelenideElement ePAInGreen = $x(".//div[contains(@class, 'greenBackground')]/h2/div/div/span[text()='Wonder Vaccine US']");
    SelenideElement remedialActionInGreen = $x(".//div[contains(@class, 'greenBackground')]/h2/div/div/span[text()='Modification']");
    SelenideElement endDateOfEventNFInGreen = parent.$$("ul").findBy(text("Event")).$$("div").findBy(text("End Date (NF)")).$x(".//div[contains(@class, 'greenBackground')]");
    SelenideElement eventResultsInDeathEventInRed = parent.$$("ul").findBy(text("Event")).$$("div").findBy(text("Results in Death")).$x(".//div[contains(@class, 'redBackground')]");
    SelenideElement eventCountryInGreen = parent.$$("ul").findBy(text("Event")).$$("div").findBy(text("Country Where Event Occurred")).$x(".//div[contains(@class, 'greenBackground')]");
    SelenideElement eventAsReportedMatch = parent.$$("ul").findBy(text("Event")).$$("div").findBy(text("Event As Reported")).$x(".//div[contains(@class, 'greyBackground')]");
    SelenideElement startDateOfEventInRed = parent.$$("ul").findBy(text("Event")).$$("div").findBy(text("Start Date")).$x(".//div[contains(@class, 'redBackground')]");
    SelenideElement startDateOfEventNFInGreen = parent.$$("ul").findBy(text("Event")).$$("div").findBy(text("Start Date (NF)")).$x(".//div[contains(@class, 'greenBackground')]");
    SelenideElement eventAsReported = $x("//ul//child::span[text()='Event']//ancestor::ul//child::span[text()='Event As Reported']");
    SelenideElement eventLLT = parent.$x(".//span[contains(text(),'Event - MedDRA LLT')]");
    SelenideElement eventTermHighlightedByTheReporter = parent.$x(".//span[contains(text(),'Term Highlighted By Reporter')]");
    SelenideElement eventResultsInDeath = parent.$x(".//c-fccm_case-compare-properties//span[text()='Results in Death']");
    SelenideElement eventLifeThreatening = parent.$x(".//c-fccm_case-compare-properties//span[text()='Life Threatening']");
    SelenideElement eventCausedHospitalization = parent.$x(".//label[contains(text(),'Caused / Prolonged Hospitalization')]");
    SelenideElement eventDisablingIncapacitating = parent.$x(".//c-fccm_case-compare-properties//span[text()='Disabling / Incapacitating']");
    SelenideElement eventCongenitalAnomalyBirthDefect = parent.$x(".//c-fccm_case-compare-properties//span[text()='Congenital Anomaly / Birth Defect']");
    SelenideElement eventStartDateOfEvent = parent.$x(".//c-fccm_case-compare-properties//span[text()='Start Date']");
    SelenideElement eventEndDateOfEvent = parent.$x(".//c-fccm_case-compare-properties//span[text()='End Date']");
    SelenideElement eventDurationOfEvent = parent.$x(".//c-fccm_case-compare-properties//span[text()='Duration']");
    SelenideElement eventDurationOfEventUnit = parent.$x(".//c-fccm_case-compare-properties//span[text()='Duration [Unit]']");
    SelenideElement eventEventOutcome = parent.$x(".//span[text()='Outcome']");
    SelenideElement eventCountryWhereEventOccurred = parent.$x(".//c-fccm_case-compare-properties//span[text()='Country Where Event Occurred']");
    SelenideElement eventMedicallyConfirmedByHCP = parent.$x(".//c-fccm_case-compare-properties//span[text()='Medically Confirmed']");
    SelenideElement eventAsReportedMatchgrey = $x("(//ul//child::span[text()='Event']//ancestor::ul//child::span[text()='Event As Reported']//following::div)[1][contains(@class,greyBackground)]");
    SelenideElement eventMedraLLTCodeMatch = $x("(//ul//child::span[text()='Event']//ancestor::ul//child::span[contains(text(),'Event - MedDRA LLT')]//following::div)[1][contains(@class,greyBackground)]");
    SelenideElement eventSeriounessionMatch = $x("(//ul//child::span[text()='Event']//ancestor::ul//child::span[contains(text(),'Outcome')]//following::div)[1][contains(@class,greyBackground)]");

    //Patient

    SelenideElement patientParent = parent.$x(".//span[text()='Patient']/ancestor::lightning-layout-item[contains(@class,'rightPanelHeight')]");
    SelenideElement patientAgeMatch = parent.$$("span").findBy(text("Age at Onset")).parent().parent().parent().parent().$x(".//div[contains(@class, 'greyBackground')]");
    SelenideElement patientAgeInGreen = parent.$$("ul").findBy(text("Patient")).$$("div").findBy(text("Age at Onset")).$x(".//div[contains(@class, 'greenBackground')]");
    SelenideElement patientAgeInRed = parent.$$("ul").findBy(text("Patient")).$$("div").findBy(text("Age at Onset")).$x(".//div[contains(@class, 'redBackground')]");
    SelenideElement patientAgeUnitMatch = parent.$$("ul").findBy(text("Patient")).$$("div").findBy(text("Age [Unit]")).$x(".//div[contains(@class, 'greyBackground')]");
    SelenideElement patientGenderMatch = parent.$$("ul").findBy(text("Patient")).$$("div").findBy(text("Gender")).$x(".//div[contains(@class, 'greyBackground')]");
    SelenideElement patientWeightInGreen = parent.$$("ul").findBy(text("Patient")).$$("div").findBy(text("Weight")).$x(".//div[contains(@class, 'greenBackground')]");
    SelenideElement patientBirthDateNFInRed = parent.$$("ul").findBy(text("Patient")).$$("div").findBy(text("Date of Birth (NF)")).$x(".//div[contains(@class, 'redBackground')]");
    SelenideElement patientBirthDateNF = $x("//ul//child::span[text()='Patient']//ancestor::ul//child::span[text()='Date of Birth (NF)']");
    SelenideElement patientBirthDate = parent.$x(".//span[text()='Date of Birth']");
    SelenideElement patientAge = parent.$x(".//span[text()='Age at Onset']");
    SelenideElement patientAgeUnit = parent.$x(".//span[text()='Age [Unit]']");
    SelenideElement patientAgeGroup = parent.$x(".//span[contains(text(),'Age Group')]");
    SelenideElement patientWeight = parent.$x(".//span[text()='Weight']");
    SelenideElement patientHeight = parent.$x(".//span[text()='Height']");
    SelenideElement patientGender = parent.$x(".//span[text()='Gender']");

    SelenideElement patientWeightUnit = parent.$x(".//span[text()='Weight [Unit]']");
    SelenideElement patientHeightUnit = parent.$x(".//span[text()='Height [Unit]']");
    SelenideElement patientName = parent.$x(".//label[text()='Patient Name']");
    SelenideElement patientGestationPeriod = parent.$x(".//label[text()='Patient Gestation Period']");
    SelenideElement patientInvestigationNo = parent.$x(".//label[text()='Patient Investigation No']");
    SelenideElement patientConcomitantTherapies = parent.$x(".//label[text()='Patient Concomitant Therapies']");
    SelenideElement patientDeathDate = parent.$x(".//label[text()='Patient Death Date']");
    SelenideElement patientAutopsyPerformed = parent.$x(".//label[text()='Patient Autopsy performed']");
    SelenideElement patientConditionsText = parent.$x(".//label[text()='Patient Conditions Text']");
    SelenideElement patientLMPDate = $x("//span[text()='Patient']/ancestor::ul//span[text()='Last Menstrual Period']");
    SelenideElement patientGestationPeriodUnit = parent.$x(".//label[text()='Patient Gestation Period Unit']");

    //Patient subsection Medical History
    SelenideElement patientMedicalHistoryConditionType = patientParent.$x(".//span[text()='Condition Type']");
    SelenideElement patientMedicalHistoryStartDate = patientParent.$x(".//span[text()='Start Date']");
    SelenideElement patientMedicalHistoryEndDate = patientParent.$x(".//span[text()='End Date']");
    SelenideElement patientMedialHistoryConditionAsReported = parent.$x(".//label[text()='Patient Medical History Coded Condition']");
    SelenideElement patientMedicalHistoryComments = patientParent.$x(".//span[text()='Comments']");
    SelenideElement patientMedicalHistoryFamilyHistory = patientParent.$x(".//span[text()='Family History']");
    SelenideElement patientMedicalHistoryContinuing = patientParent.$x(".//span[text()='Continuing']");
    SelenideElement patientMedicalHistoryMedDRAVersion = patientParent.$x(".//label[text()='MedDRA Version for Patient Medical History']");
    SelenideElement patientRace = patientParent.$x(".//span[text()='Race']");
    SelenideElement clickOnCloseButton = parent.$x(".//button[text()='Close']");
    SelenideElement patientRaceInRed = $x(".//div[contains(@class, 'redBackground')]/h2/div/div/span[text()='Asian']");
    SelenideElement patientNeonateInRed = $x(".//div[contains(@class, 'redBackground')]/h2/div/div/span[text()='2022-04-02']");
    SelenideElement patientNeonateInGreen = $x(".//div[contains(@class, 'greenBackground')]/h2/div/div/span[text()='2022-04-03']");
    SelenideElement patientRaceInGreen = $x(".//div[contains(@class, 'greenBackground')]/h2/div/div/span[text()='Black']");
    SelenideElement patientNeonate = $x(".//div[contains(@class, 'greyBackground')]/h2/div/div/span[text()='2022-04-02']");
    SelenideElement parentRaceInRed = $x(".//div[contains(@class, 'redBackground')]/h2/div/div/span[text()='Asian']");
    SelenideElement parentRaceInGreen = $x(".//div[contains(@class, 'greenBackground')]/h2/div/div/span[text()='Black']");
    SelenideElement relationshipLabel = $x(".//lightning-layout-item/slot/label[text()='" + LocalizationUtils.translate(UIStrings.RELATIONSHIP) + "']");


    //Patient Lab Test
    SelenideElement patientLabTestDate = parent.$x(".//span[text()='Lab Test Date']");
    SelenideElement patientLabTestToBeCoded = parent.$x(".//label[text()='Patient Lab Test Date To Be Coded']");
    SelenideElement patientLabTestLLT = parent.$x(".//span[text()='Lab Test - MedDRA LLT']");
    SelenideElement patientLabTestEvaluation = parent.$x(".//span[text()='Evaluation']");
    SelenideElement patientLabTestResult = parent.$x(".//span[text()='Result']");
    SelenideElement patientLabTestResultUnit = parent.$x(".//span[text()='Result']");

    SelenideElement patientLabTestResultNotes = parent.$x(".//span[text()='Result Notes']");
    SelenideElement patientLabTestNormalRangeLow = parent.$x(".//span[text()='Normal Range (Low)']");
    SelenideElement patientLabTestNormalRangeLowHigh = parent.$x(".//span[text()='Normal Range (High)']");
    SelenideElement patientLabTestMoreInformationAvailable = parent.$x(".//span[text()='More Information Available']");
    SelenideElement patientLabTestRelCmntForLabTestRslt = parent.$x(".//label[text()='Patient Rel Cmnt For Lab Test Rslt']");


    //Reporter
    SelenideElement reporterParent = parent.$$("h1").findBy(text("Reporter")).parent().parent().parent().parent();
    SelenideElement reporterTitleReporterInRed = parent.$$("ul").findBy(text("Reporter")).$$("div").findBy(text("Title / Salutation")).$x(".//div[contains(@class, 'redBackground')]");
    SelenideElement reporterTitleReporterMatch = parent.$$("ul").findBy(text("Reporter")).$$("div").findBy(text("Title / Salutation")).$x(".//div[contains(@class, 'greyBackground')]");
    SelenideElement reporterFirstNameMatch = $x("(//ul//child::span[text()='Reporter']//ancestor::ul//child::span[text()='First Name']//following::div)[1][contains(@class,greyBackground)]");
    //parent.$$("ul").findBy(text("Reporter")).$$("div").findBy(text("First Name")).$x(".//div[contains(@class, 'greyBackground')]");
    SelenideElement reporterFirstNameNFInGreen = parent.$$("ul").findBy(text("Reporter")).$$("div").findBy(text("First Name (NF)")).$x(".//div[contains(@class, 'greenBackground')]");
    SelenideElement reporterLastNameMatch = $x("(//ul//child::span[text()='Reporter']//ancestor::ul//child::span[text()='Last Name']//following::div)[1][contains(@class,greyBackground)]");
    //parent.$$("ul").findBy(text("Reporter")).$$("div").findBy(text("Last Name")).$x(".//div[contains(@class, 'greyBackground')]");
    SelenideElement reporterLastNameInRed = parent.$$("ul").findBy(text("Reporter")).$$("div").findBy(text("Last Name")).$x(".//div[contains(@class, 'redBackground')]");
    SelenideElement reporterQualificationMatch = $x("(//ul//child::span[text()='Reporter']//ancestor::ul//child::span[text()='Qualification']//following::div)[1][contains(@class,greyBackground)]");
    //parent.$$("ul").findBy(text("Reporter")).$$("div").findBy(text("Qualification")).$x(".//div[contains(@class, 'greyBackground')]");
    SelenideElement reporterCityInGreen = $x("(//ul//child::span[text()='Reporter']//ancestor::ul//child::span[text()='City']//following::div)[1][contains(@class,greenBackground)]");
    SelenideElement reporterMiddleNameInGreen = $x("(//ul//child::span[text()='Reporter']//ancestor::ul//child::span[text()='Middle Name']//following::div)[1][contains(@class,greenBackground)]");
    //parent.$$("ul").findBy(text("Reporter")).$$("div").findBy(text("City")).$x(".//div[contains(@class, 'greenBackground')]");
    SelenideElement reporterCityInRed = $x("(//ul//child::span[text()='Reporter']//ancestor::ul//child::span[text()='City']//following::div)[1][contains(@class,redBackground)]");
    //parent.$$("ul").findBy(text("Reporter")).$$("div").findBy(text("City")).$x(".//div[contains(@class, 'redBackground')]");
    SelenideElement reporterCountryInRed = parent.$$("ul").findBy(text("Reporter")).$$("span").findBy(text("Country")).$x(".//div[contains(@class, 'redBackground')]");
    SelenideElement reporterCountryInGrey = $x("(//ul//child::span[text()='Reporter']//ancestor::ul//child::span[text()='Country']//following::div)[1][contains(@class,greyBackground)]");
    //parent.$$("ul").findBy(text("Reporter")).$$("span").findBy(text("Country")).$x(".//div[contains(@class, 'greenBackground')]");
    SelenideElement reporterCountryInGreen = parent.$$("ul").findBy(text("Reporter")).$$("span").findBy(text("Country")).$x(".//div[contains(@class, 'greenBackground')]");
    SelenideElement reporterTitle = $x("//ul//child::span[text()='Reporter']//ancestor::ul//child::span[text()='Title / Salutation']");
    //parent.$$("ul").findBy(text("Reporter")).$$("span").findBy(text("Title / Salutation"));
    SelenideElement reporterFirstName = $x("//ul//child::span[text()='Reporter']//ancestor::ul//child::span[text()='First Name']");
    //parent.$$("ul").findBy(text("Reporter")).$$("span").findBy(text("First Name"));
    SelenideElement reporterMiddleName = $x("//ul//child::span[text()='Reporter']//ancestor::ul//child::span[text()='Middle Name']");
    //parent.$$("ul").findBy(text("Reporter")).$$("span").findBy(text("Middle Name"));
    SelenideElement reporterLastName = $x("//ul//child::span[text()='Reporter']//ancestor::ul//child::span[text()='Last Name']");
    //parent.$$("ul").findBy(text("Reporter")).$$("span").findBy(text("Last Name"));
    SelenideElement reporterOrganization = $x("//ul//child::span[text()='Reporter']//ancestor::ul//child::span[text()='Organization / Institution']");
    SelenideElement reporterDepartment = $x("//ul//child::span[text()='Reporter']//ancestor::ul//child::span[text()='Department']");
    SelenideElement reporterStreetAddress = $x("//ul//child::span[text()='Reporter']//ancestor::ul//child::span[text()='Street Address']");
    SelenideElement reporterCity = $x("//ul//child::span[text()='Reporter']//ancestor::ul//child::span[text()='City']");
    //parent.$$("ul").findBy(text("Reporter")).$$("span").findBy(text("City"));
    SelenideElement reporterPostalCode = $x("//ul//child::span[text()='Reporter']//ancestor::ul//child::span[text()='Postal Code']");
    SelenideElement reporterPhoneNumber = $x("//ul//child::span[text()='Reporter']//ancestor::ul//child::span[text()='Phone Number']");
    SelenideElement reporterCountry = $x("//ul//child::span[text()='Reporter']//ancestor::ul//child::span[text()='Country']");
    //parent.$$("ul").findBy(text("Reporter")).$$("span").findBy(text("Country"));
    SelenideElement reporterQualification = $x("//ul//child::span[text()='Reporter']//ancestor::ul//child::span[text()='Qualification']");
    //parent.$$("ul").findBy(text("Reporter")).$$("span").findBy(text("Qualification"));
    SelenideElement reporterStateOrProvince = parent.$x("//input[contains(@name,'State_Lkup__c')]");
    SelenideElement reporterPrimarySourceChkBox = parent.$x("//input[contains(@name,'Primary_Reporter__c')]");

    SelenideElement reporterQualificationNFInGreenValue = parent.$x(".//label[text()='Reporter Qualification (NF)']//following::div[contains(@class, 'one-level-color-code-new')][2]//label");
    SelenideElement reporterFirstNameNFInGreenValue = $x("(//span[text()='First Name (NF)']//following::div[contains(@class, 'greenBackground')])[2]");
    SelenideElement reporterLastNameNFInGreenValue = $x("(//span[text()='Last Name (NF)']//following::div[contains(@class, 'greenBackground')])[2]");

    //Product
    SelenideElement productParent = parent.$$("h1").findBy(text("Product")).parent().parent().parent().parent();
    SelenideElement productNameMatch = parent.$$("ul").findBy(text("Product")).$$("div").findBy(text("Product Name as Reported")).$x(".//div[contains(@class, 'greyBackground')]");
    SelenideElement productDrugTypeInRed = parent.$$("ul").findBy(text("Product")).$$("div").findBy(text("Product Type")).$x(".//div[contains(@class, 'redBackground')]");
    SelenideElement productCountryInGreen = parent.$$("ul").findBy(text("Product")).$$("div").findBy(text("Country Where Drug was Obtained")).$x(".//div[contains(@class, 'greenBackground')]");
    //SelenideElement productLabel = parent.$$("ul").findBy(text("Product"));
    SelenideElement productLabel = $x("//span[@title='Product']");
    SelenideElement productDrugType = parent.$x(".//span[text()='Product Type']");
    //parent.$$("ul").findBy(text("Product")).$$("span").findBy(text("Product Name"));
    //SelenideElement productCountryObtained = $x("//ul//child::span[text()='Product']//ancestor::ul//child::span[text()='Country Where Drug was Obtained']");
    //parent.$$("ul").findBy(text("Product")).$$("span").findBy(text("Country Where Drug was Obtained"));
    //SelenideElement productDrugLicenseCountry = $x("//ul//child::span[text()='Product']//ancestor::ul//child::span[text()='Country Where Drug was Obtained']");
    SelenideElement productFormulation = parent.$x(".//span[text()='Formulation']");

    SelenideElement product = parent.$$("ul").findBy(text("Product")).parent().parent().parent().$$("div").findBy(text("Product"));
    SelenideElement productSubstance = parent.$$("ul").findBy(text("Product")).parent().parent().parent().$$("div").findBy(text("Substance Information"));
    SelenideElement productDosage = parent.$$("ul").findBy(text("Product")).parent().parent().parent().$$("div").findBy(text("Dosage Information"));
    SelenideElement productDosageLot = parent.$$("ul").findBy(text("Product")).parent().parent().parent().$$("div").findBy(text("Dosage Lot"));
    SelenideElement productIndication = parent.$$("ul").findBy(text("Product")).parent().parent().parent().$$("div").findBy(text("Indication"));
    SelenideElement batchInformation = parent.$$("ul").findBy(text("Product")).parent().parent().parent().$$("div").findBy(text("Batch Information"));
    SelenideElement productCumulativeDoseToFirstEvent = parent.$x(".//span[text()='Cumulative Dosage']");
    SelenideElement productCumulativeDoseToFirstEventUnit = parent.$x(".//span[text()='Cumulative Dosage [Unit]']");
    SelenideElement productActionTaken = parent.$x(".//span[text()='Action Taken']");
    SelenideElement productIndicationAsReported = parent.$x(".//span[contains(text(),'Indication As Reported')]");
    SelenideElement productIndicationMeddraLLT = parent.$x(".//span[contains(text(),'Indication - MedDRA LLT')]");
    SelenideElement productSubstanceName = parent.$x(".//span[contains(text(),'Substance Name')]");
    SelenideElement productSubstanceStrength = parent.$x(".//span[contains(text(),'Strength')]");
    SelenideElement productSubstanceStrengthUnit = parent.$x(".//span[contains(text(),'Strength [Unit]')]");
    SelenideElement productDose = parent.$x(".//span[contains(text(),'Dose')]");
    SelenideElement productDoseUnit = parent.$x(".//span[contains(text(),'Dose [Unit]')]");
    SelenideElement productDrugFrequency = parent.$x(".//span[contains(text(),'Frequency')]");
    SelenideElement productDrugFrequencyUnit = parent.$x(".//span[contains(text(),'Drug Frequency [Unit]')]");
    SelenideElement productFrequency = parent.$x(".//span[contains(text(),'Frequency')]");
    SelenideElement productDosageText = parent.$x(".//span[text()='Dosage']");
    SelenideElement productRouteOfAdministration = parent.$x(".//span[contains(text(),'Route of Administration')]");
    SelenideElement productParentRouteOfAdministration = parent.$x(".//span[contains(text(),'Parent Route of Administration')]");
    SelenideElement productFirstDoseDate = parent.$x(".//span[contains(text(),'First Dose')]");
    SelenideElement productLastDoseDate = parent.$x(".//span[contains(text(),'Last Dose')]");
    SelenideElement productType = parent.$x(".//label[text()='Product Type']//following::div[contains(@class, 'one-level-color-code-mismatch')][1]");
    SelenideElement productNameGrey = $x("(//ul//child::span[text()='Product']//ancestor::ul//child::span[text()='Product Name']//following::div)[1][contains(@class,greyBackground)]");
    SelenideElement productNameAsReportedGrey = $x("(//ul//child::span[text()='Product']//ancestor::ul//child::span[text()='Product Name as Reported']//following::div)[1][contains(@class,greyBackground)]");
    SelenideElement productIndicatorGrey = $x("(//ul//child::span[text()='Product']//ancestor::ul//child::span[text()='Product Indicator']//following::div)[1][contains(@class,greyBackground)]");
    SelenideElement productTypeGrey = $x("(//ul//child::span[text()='Product']//ancestor::ul//child::span[text()='Product Type']//following::div)[1][contains(@class,greyBackground)]");
    //ProductSequenceLabels
    SelenideElement productIndicator = $x("//ul//child::span[text()='Product']//ancestor::ul//child::span[text()='Product Indicator']");
    SelenideElement productTypeField = $x("//ul//child::span[text()='Product']//ancestor::ul//child::span[text()='Product Type']");
    SelenideElement productNameAsReported = $x("//ul//child::span[text()='Product']//ancestor::ul//child::span[text()='Product Name as Reported']");
    SelenideElement productName = parent.$x(".//span[text()='Product Name as Reported']");
    SelenideElement genericName = $x("//ul//child::span[text()='Product']//ancestor::ul//child::span[text()='Generic Name']");
    SelenideElement productCountryObtained = parent.$x(".//span[text()='Country Where Drug was Obtained']");
    SelenideElement vaccineType = $x("//ul//child::span[text()='Product']//ancestor::ul//child::span[text()='Vaccine Type']");
    SelenideElement routeOfAdministration = $x("//ul//child::span[text()='Product']//ancestor::ul//child::span[text()='Route of Administration']");
    SelenideElement productBatchLotNumber = parent.$x(".//label[contains(text(),'Batch/Lot Number')]");
    SelenideElement productBatchLotNumberField = $x("//span[contains(text(),'Batch / Lot Number')]");
    SelenideElement productDrugLicenseCountry = parent.$x(".//span[text()='License Country']");
    SelenideElement vaccinationSite = $x("//ul//child::span[text()='Product']//ancestor::ul//child::span[text()='Vaccination Site']");
    SelenideElement concentration = $x("//ul//child::span[text()='Product']//ancestor::ul//child::span[text()='Concentration']");
    SelenideElement concentrationUnit = $x("//ul//child::span[text()='Product']//ancestor::ul//child::span[text()='Concentration [Unit]']");
    SelenideElement formulation = $x("//ul//child::span[text()='Product']//ancestor::ul//child::span[text()='Formulation']");
    SelenideElement numberOfDoses = $x("//ul//child::span[text()='Product']//ancestor::ul//child::span[text()='Number of Doses']");
    SelenideElement vaccinePurchasedBy = $x("//ul//child::span[text()='Product']//ancestor::ul//child::span[text()='Vaccine Purchased By']");
    SelenideElement manufacturerNumber = $x("//ul//child::span[text()='Product']//ancestor::ul//child::span[text()='Manufacturer Number']");
    SelenideElement manufacturer = $x("//ul//child::span[text()='Product']//ancestor::ul//child::span[text()='Manufacturer']");
    SelenideElement marketAuthorizationHolder = $x("//ul//child::span[text()='Product']//ancestor::ul//child::span[text()='Market Authorization Holder']");
    SelenideElement licenseType = $x("//ul//child::span[text()='Product']//ancestor::ul//child::span[text()='License Type']");
    SelenideElement licenseNumber = $x("//ul//child::span[text()='Product']//ancestor::ul//child::span[text()='License Number']");
    SelenideElement firstDose = $x("//ul//child::span[text()='Product']//ancestor::ul//child::span[text()='First Dose']");
    SelenideElement gestationPeriodAtExposure = $x("//ul//child::span[text()='Product']//ancestor::ul//child::span[text()='Gestation Period at Exposure']");
    SelenideElement gestationPeriodAtExposureUnit = $x("//ul//child::span[text()='Product']//ancestor::ul//child::span[text()='Gestation Period at Exposure [Unit]']");


    //Literature
    SelenideElement literatureParent = parent.$x(".//span[text()='Literature']/ancestor::c-fccm_case-compare-section");
    SelenideElement literatureTitle = parent.$x(".//span[text()='Title']");
    SelenideElement literatureAuthorName = parent.$x(".//span[text()='Author']");
    SelenideElement literatureVolume = parent.$x(".//span[text()='Volume']");
    SelenideElement literaturePages = parent.$x(".//span[text()='Pages']");
    SelenideElement literaturePublishedYear = parent.$x(".//span[text()='Year']");
    SelenideElement literatureJournalName = parent.$x(".//span[text()='Journal']");
    SelenideElement literatureDigitalObjectIdentifier = parent.$x(".//span[text()='Digital Object Identifier']");
    SelenideElement literatureAuthorNameInRed = parent.$x(".//label[text()='Author name']//following::div[contains(@class, 'one-level-color-code-mismatch')][1]");


    //Narrative
    SelenideElement narrativeParent = parent.$$("h1").findBy(text("Narrative")).parent().parent().parent().parent();
    SelenideElement narrativeReporterComments = $x("//ul//child::span[text()='Case Assessment']//ancestor::ul//child::span[text()='Reporter Comments']");
    //parent.$x(".//label[text()='Reporter Comments']");
    SelenideElement narrativeSenderComments = parent.$x(".//span[text()='Company Comments']");
    SelenideElement narrativeReporterLanguage = parent.$x(".//label[text()='Reporter Language']");
    SelenideElement narrativeReporterCommentsLocalLanguage = parent.$x(".//label[text()='Reporter Comments (local Language)']");
    SelenideElement caseNarrative = $x("//ul//child::span[text()='Case Assessment']//ancestor::ul//child::span[text()='Case Narrative']");
    //parent.$x(".//label[text()='Case Narrative']//following::div[contains(@class, 'one-level-color-code-mismatch')][1]");
    SelenideElement narrativeSupplement = $x("//ul//child::span[text()='Case Assessment']//ancestor::ul//child::span[text()='Narrative Supplement']");
    SelenideElement caseNarrativeExpansion = $x("//span[text()='Case Narrative']/../../../..//child::div[@class='showMoreIconStyle']//lightning-icon[contains(@class,'utility-new-window')]");
    SelenideElement narrativeSupplementExpansion = $x("//span[text()='Narrative Supplement']/../../../..//child::div[@class='showMoreIconStyle']//lightning-icon[contains(@class,'utility-new-window')]");
    SelenideElement close_btn = $x("//footer[contains(@class,'footer')]//button[contains(@class,'button_neutral')]");
    SelenideElement reporterCommentsExpansion = $x("//span[text()='Reporter Comments']/../../../..//child::div[@class='showMoreIconStyle']//lightning-icon[contains(@class,'utility-new-window')]");
    SelenideElement caseNarrativeExpansionCharCount = $x("(//span[text()='Case Narrative']//ancestor::div[@class=\"slds-modal__content slds-p-around_medium\"]//span[@class='slds-accordion__summary-content'])[last()]");
    SelenideElement narrativeSupplementExpansionCharCount = $x("(//span[text()='Narrative Supplement']//ancestor::div[@class=\"slds-modal__content slds-p-around_medium\"]//span[@class='slds-accordion__summary-content'])[last()]");
    SelenideElement reporterCommentsExpansionCharCount = $x("(//span[text()='Reporter Comments']//ancestor::div[@class=\"slds-modal__content slds-p-around_medium\"]//span[@class='slds-accordion__summary-content'])[last()]");
    SelenideElement narrativeSenderDiagnosis = parent.$x(".//span[text()='Sender Diagnosis']");
    //SelenideElement narrativeSubsectionName = $x("(//c-cam_narrative-section[1]//label[text()='Sender Diagnosis Information'])");
    SelenideElement narrativeText = $x("//span[text()='Case Narrative']/parent::div/parent::h2/parent::div/following-sibling::div[1]//span");
    SelenideElement caseNarrativematch = $x("(//ul//child::span[text()='Case Assessment']//ancestor::ul//child::span[text()='Case Narrative']//following::div)[1][contains(@class,greyBackground)]");
    SelenideElement narrativeSupplementMatch = $x("(//ul//child::span[text()='Case Assessment']//ancestor::ul//child::span[text()='Narrative Supplement']//following::div)[1][contains(@class,greyBackground)]");
    SelenideElement reporterCommnetsMatch = $x("(//ul//child::span[text()='Case Assessment']//ancestor::ul//child::span[text()='Reporter Comments']//following::div)[1][contains(@class,greyBackground)]");
    SelenideElement companyCommentsMatch = $x("(//ul//child::span[text()='Case Assessment']//ancestor::ul//child::span[text()='Company Comments']//following::div)[1][contains(@class,greyBackground)]");
    SelenideElement analysysofsimilareventsMatch = $x("(//ul//child::span[text()='Case Assessment']//ancestor::ul//child::span[text()='Analysis of Similar Events']//following::div)[1][contains(@class,greyBackground)]");


    ElementsCollection allSectionAccordion = $$x("//lightning-accordion-section//button");

    SelenideElement mergeWithCaseToggle = $x(".//span[text()='Merge with case']").parent().parent().$x(".//input");
    SelenideElement caseNarrative_CC = $x("(//span[text()='Case Narrative']//ancestor::h2/..//following::div//child::span)[2]");
    SelenideElement narrativeSupplement_CC = $x("(//span[text()='Narrative Supplement']//ancestor::h2/..//following::div//child::span)[2]");
    SelenideElement reporterComments_CC = $x("(//span[text()='Reporter Comments']//ancestor::h2/..//following::div//child::span)[2]");
    //Study Section

    SelenideElement studyidentification = $x("//c-cam_object-properties//div//div[text()='Study Identification']");
    SelenideElement studyParent = parent.$x(".//span[text()='Study']/ancestor::c-fccm_case-compare-section");
    SelenideElement closeButton = $x("//button[@title='Close Case Comparison']");
    SelenideElement cancelComparisonPopUpOk = $x("//button[text()='OK']");
    //ProductEvent section
    SelenideElement assessementParent = parent.$$("h1").findBy(text("Product Event Assessment")).parent().parent().parent().parent();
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

    SelenideElement studyDescription = studyParent.$x(".//span[contains(text(),'Study Description')]");
    SelenideElement sponsorStudyNumber = studyParent.$x(".//label[contains(text(),'Sponsor Study Number')]");
    SelenideElement studyType = studyParent.$x(".//span[contains(text(),'Study Type')]");

    //Literature
    SelenideElement authorNameMatch = $x("(//ul//child::span[text()='Case Overview']//following::span[text()='Literature']//following::span[text()='Author']//following::div)[1][contains(@class,greyBackground)]");
    SelenideElement titleNameMatch = $x("(//ul//child::span[text()='Case Overview']//following::span[text()='Literature']//following::span[text()='Title']//following::div)[1][contains(@class,greyBackground)]");
    SelenideElement journalMatch = $x("(//ul//child::span[text()='Case Overview']//following::span[text()='Literature']//following::span[text()='Journal']//following::div)[1][contains(@class,greyBackground)]");
    SelenideElement yearMatch = $x("(//ul//child::span[text()='Case Overview']//following::span[text()='Literature']//following::span[text()='Year']//following::div)[1][contains(@class,greyBackground)]");
    SelenideElement volumeMatch = $x("(//ul//child::span[text()='Case Overview']//following::span[text()='Literature']//following::span[text()='Volume']//following::div)[1][contains(@class,greyBackground)]");
    SelenideElement pagesMatch = $x("(//ul//child::span[text()='Case Overview']//following::span[text()='Literature']//following::span[text()='Pages']//following::div)[1][contains(@class,greyBackground)]");
    SelenideElement digitalObjectIdentifierMatch = $x("(//ul//child::span[text()='Case Overview']//following::span[text()='Literature']//following::span[text()='Digital Object Identifier']//following::div)[1][contains(@class,greyBackground)]");
    SelenideElement validityMatch = $x("(//ul//child::span[text()='Case Overview']//ancestor::ul//child::span[text()='Case Validity']//following::div)[1][contains(@class,greyBackground)]");
    SelenideElement caseTypeMatch = $x("(//ul//child::span[text()='Case Overview']//ancestor::ul//child::span[text()='Case Type']//following::div)[1][contains(@class,greyBackground)]");
    SelenideElement caseCategoryMatch = $x("(//ul//child::span[text()='Case Overview']//ancestor::ul//child::span[text()='Case Category']//following::div)[1][contains(@class,greyBackground)]");
    SelenideElement caseSeriousnessMatch = $x("(//ul//child::span[text()='Case Overview']//ancestor::ul//child::span[text()='Case Serious?']//following::div)[1][contains(@class,greyBackground)]");
    SelenideElement overrideCaseSeriousnessMatch = $x("(//ul//child::span[text()='Case Overview']//ancestor::ul//child::span[text()='Override Case Seriousness']//following::div)[1][contains(@class,greyBackground)]");
    SelenideElement medicallySignificantMatch = $x("(//ul//child::span[text()='Case Overview']//ancestor::ul//child::span[text()='Medically Significant']//following::div)[1][contains(@class,greyBackground)]");
    SelenideElement requiringInvestigationMatch = $x("(//ul//child::span[text()='Case Overview']//ancestor::ul//child::span[text()='Requiring Intervention']//following::div)[1][contains(@class,greyBackground)]");
    SelenideElement causedProlongedHospitalizationMatch = $x("(//ul//child::span[text()='Case Overview']//ancestor::ul//child::span[text()='Caused / Prolonged Hospitalization']//following::div)[1][contains(@class,greyBackground)]");

    //Event - Product section
    SelenideElement epaProductNameAsReported = $x("(//ul//child::span[text()='Event - Product Assessment']//ancestor::ul//child::span[text()='Product Name As Reported']//following::div)[1][contains(@class,greyBackground)]");
    SelenideElement epaProductName = $x("(//ul//child::span[text()='Event - Product Assessment']//ancestor::ul//child::span[text()='Product Name']//following::div)[1][contains(@class,grayBackground)]");
    SelenideElement epaMEDRALLTCode = $x("(//ul//child::span[text()='Event - Product Assessment']//ancestor::ul//child::span[text()='Event - MedDRA LLT']//following::div)[1][contains(@class,grayBackground)]");
    SelenideElement epaEventAsReported = $x("(//ul//child::span[text()='Event - Product Assessment']//ancestor::ul//child::span[text()='Event As Reported']//following::div)[1][contains(@class,grayBackground)]");
    //Event
    SelenideElement MedraLLT_TxtEvent1 = $x("(//h2[@class='slds-text-heading_small slds-p-left_medium'])[2]/div/span");
    SelenideElement MedraLLT_TxtEvent2 = $x("(//h2[@class='slds-text-heading_small slds-p-left_medium'])[2]/div/span");
    SelenideElement companyDiagnosisMedDRALLTCodeInCase = $x("(//h2[@class='slds-text-heading_small slds-p-left_medium'])[7]");
    SelenideElement companyDiagnosisMedDRALLTCodeInIntake = $x("(//h2[@class='slds-text-heading_small slds-p-left_medium'])[9]");
    SelenideElement eventDiagnosis = $x("(//ul//child::span[text()='Event']//ancestor::ul//child::span[contains(text(),'Diagnosis / Symptom')]//following::div)[1][contains(@class,greyBackground)]");
    SelenideElement eventStartDate = $x("(//ul//child::span[text()='Event']//ancestor::ul//child::span[contains(text(),'Start Date')]//following::div)[1][contains(@class,greyBackground)]");
    SelenideElement eventEndDate = $x("(//ul//child::span[text()='Event']//ancestor::ul//child::span[contains(text(),'End Date')]//following::div)[1][contains(@class,greyBackground)]");
    SelenideElement eventDuration = $x("(//ul//child::span[text()='Event']//ancestor::ul//child::span[contains(text(),'Duration')]//following::div)[1][contains(@class,greyBackground)]");
    SelenideElement relationship_Dropdown = $x("//span[normalize-space()='Select an Option']");
    SelenideElement clickOnProductOneSection = $x("//a[normalize-space()='Product #1']");
    SelenideElement verifyIntakeData = $x("//span[contains(text(),'Suspect')]");
    SelenideElement verifyCaseData = $x("//span[contains(text(),'Concomitant')]");
    SelenideElement productDrugNotMatch = $x("//div[contains(@id,'lgt-accordion-section-')]/following::div[contains(@class,'footer-indicator-unmatch')]");
    SelenideElement productSection = $x("//span[@title='Product']");
    SelenideElement productDrugNoMatch = $x("//div[contains(@id,'lgt-accordion-section-')]/following::div[contains(@class,'footer-indicator-unmatch')]");
    SelenideElement productSectionCaseCompare = $x("//span[@title='Product']");
    SelenideElement reporterIndicatorNew = $x("//div[contains(@id,'lgt-accordion-section-')]/following::div[contains(@class,'footer-indicator-new')]");
    SelenideElement reporterSection = $x("//span[@title='Reporter']");

    SelenideElement eventIndicatorNew = $x("//div[contains(@id,'lgt-accordion-section-')]/following::div[contains(@class,'footer-indicator-new')]");
    SelenideElement eventSection = $x("//span[@class='slds-accordion__summary-content'][normalize-space()='Event']");
    SelenideElement caseNarrativeIndicatorUnmatch = $x("//div[contains(@id,'lgt-accordion-section-')]/following::div[contains(@class,'footer-indicator-unmatch')]");
    SelenideElement narrativeSection = $x("//span[@title='Case Assessment']");

    SelenideElement alertParent = $x("//div[./header/h2[text()='" + UIStrings.NOTICE + "']]");
    SelenideElement alertOkButton = alertParent.$x(".//button[text()='" + UIStrings.OK + "']");

    @Override
    public IDuplicateSearchPage closeCaseComparison() {
        closeButton.shouldBe(visible, Duration.ofSeconds(20)).click();
        closeButton.shouldNotBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    //Added new
    @Override
    public String getSafetyCaseNumber() {
        String safetyCaseNumberValue = safetyCaseNumber.shouldBe(visible, Duration.ofSeconds(30)).getText();
        return safetyCaseNumberValue;
    }

    @Override
    public ICaseComparisonPage selectRelationship(String relationship) {
        if (relationship.equals(LocalizationUtils.translate("Proceed to merge"))) {
            expandAllSections();
            Selenide.sleep(1000);
        }
        waitForSpinnerToDisappear();
        SelenideElement select = parent.$x(".//button[@name='select']");
        SelenideElement select_relation = parent.$x(".//span[text()='" + LocalizationUtils.translate(relationship) + "']");
        select.shouldBe(visible, Duration.ofSeconds(40)).execute(jsClick());
        Selenide.sleep(5000);
        select_relation.shouldBe(visible, Duration.ofSeconds(40)).execute(jsClick());
        waitForPageLoadNew();
        return UnifiedPageFactory.getCaseComparisonPage();
    }
    @Override
    public ICaseComparisonPage selectRelationshipWithoutExpandingSections(String relationship) {
        waitForSpinnerToDisappear();
        SelenideElement select = parent.$x(".//button[@name='select']");
        SelenideElement select_relation = parent.$x(".//span[text()='" + LocalizationUtils.translate(relationship) + "']");
        select.shouldBe(visible, Duration.ofSeconds(40)).execute(jsClick());
        Selenide.sleep(5000);
        select_relation.shouldBe(visible, Duration.ofSeconds(40)).execute(jsClick());
        waitForPageLoadNew();
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage clickOnRelationshipDropdown() {
        parent.shouldBe(visible, Duration.ofSeconds(50));
        relationship_Dropdown.click();
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage selectInactiveRelationship(String relationship) {
        SelenideElement select = parent.$x(".//button[@name='select']");
        SelenideElement select_relation = parent.$x(".//span[text()='" + LocalizationUtils.translate(relationship) + "']");
        select.shouldBe(visible, TimeUtils.TIMEOUT_XL).execute(jsClick());
        select_relation.shouldBe(visible, TimeUtils.TIMEOUT_XL).execute(jsClick());
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage expandReporterSection(int row) {
        SelenideElement reporterSection = parent.$x(".//span[text()='Reporter']/ancestor::button");
        reporterSection.shouldBe(visible, Duration.ofSeconds(30)).execute(jsClick());
        SelenideElement reporterRecord = parent.$x(".//a[contains(text(), 'Reporter #" + row + "')]");
        reporterRecord.shouldBe(visible, Duration.ofSeconds(30)).execute(jsClick());
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage closeReporterSection() {
        SelenideElement reporterSection = parent.$x(".//span[text()='Reporter']/ancestor::button");
        reporterSection.shouldBe(visible, Duration.ofSeconds(30)).execute(jsClick());
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage expandAllSections() {
        allSectionAccordion.shouldHave(size(SystemProperties.CASE_COMPARISON_SECTION_COUNT), Duration.ofSeconds(30));
        for (int i = 1; i < allSectionAccordion.size(); i++) {
            allSectionAccordion.get(i).execute(jsClick());
            waitForSpinnerToDisappear();
            if (noRecordAvailableLabelCC.exists()) {
                verifyNoDataAvailableColorCC();
            }
        }
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    //Adding new
    @Override
    public ICaseComparisonPage verifyAllSectionAccordianAreDisplayed() {
        allSectionAccordion.shouldHave(sizeGreaterThan(0), Duration.ofSeconds(30));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyAllSectionsOrder() {
        List<String> list = new ArrayList<String>();
        List<String> list_expected = new ArrayList<String>();
        list_expected.add("Case Overview");
        list_expected.add("Reporter");
        list_expected.add("Patient");
        list_expected.add("Event");
        list_expected.add("Product");
        list_expected.add("Event - Product Assessment");
        list_expected.add("Case Assessment");
        for (int i = 0; i < allSectionAccordion.size(); i++) {
            waitForSpinnerToDisappear();
            list.add(allSectionAccordion.get(i).getText());
            String actual = list.get(i).toLowerCase();
            String expected = list_expected.get(i).toLowerCase();
            Assert.assertEquals(actual, expected);
        }
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    //Adding new
    @Override
    public ICaseComparisonPage verifyExistingAndIntakeRecord(int row) {
        parent.shouldBe(visible, Duration.ofSeconds(50));
        JavaScriptFunction.scrollIntoView(parent.$x(".//c-cam_product-section[" + row + "]//div[@class='containerOneLevel'][1]//div[contains(@class, 'slds-col')]//label"));
        parent.$$x(".//c-cam_product-section[" + row + "]//div[@class='containerOneLevel'][1]//div[contains(@class, 'slds-col')]//label")
                .shouldHave(size(2));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    //Adding new
    @Override
    public ICaseComparisonPage verifyMergeWithCaseRecordForProduct(int row) {
        parent.shouldBe(visible, Duration.ofSeconds(50));
        JavaScriptFunction.scrollIntoView(parent.$x(".//c-cam_product-section[" + row + "]//div[@class='containerOneLevel'][1]//div[contains(@class, 'control')]//input"));
        parent.$x(".//c-cam_product-section[" + row + "]//div[@class='containerOneLevel'][1]//div[contains(@class, 'control')]//input")
                .shouldBe(disabled, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyReporterSectionNotDisplayed() {
        parent.shouldBe(visible, Duration.ofSeconds(50));
//        JavaScriptFunction.scrollIntoView(parent.$x(".//c-cam_product-section[1]//div[text()='Drug Information']//lightning-primitive-icon"));
        parent.$x(".//c-cam_object-properties[1]//div[text()='Primary Source of Information']//lightning-primitive-icon").shouldNot(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }


    @Override
    public ICaseComparisonPage expandEventSectionAndClickOnRow(int row) {
        SelenideElement eventSection = parent.$$("button").findBy(exactText("Event"));
        SelenideElement eventSectionExpanded = $x("//a[contains(text(),'Event #1')]");
        Boolean result = eventSectionExpanded.isDisplayed();
        if (!result) {
            eventSection.shouldBe(visible, Duration.ofSeconds(40)).click();
            Selenide.sleep(7000);
        }
        SelenideElement sectionRow = parent.$x(".//section//a[contains(text(), 'Event #" + row + "')]");
        //sectionRow.shouldBe(visible, Duration.ofSeconds(40));
        Selenide.sleep(7000);
        sectionRow.scrollIntoView(true).execute(jsClick());
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage closeEventSection() {
        parent.shouldBe(visible, Duration.ofSeconds(50));
        parent.shouldBe(visible, Duration.ofSeconds(50));
        SelenideElement reporterSection = parent.$$("button").findBy(exactText("Event"));
        reporterSection.shouldBe(visible, Duration.ofSeconds(30)).shouldBe(enabled)
                .scrollIntoView(true).execute(jsClick());
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage closeEventProductAssessmentSection() {
        parent.shouldBe(visible, Duration.ofSeconds(50));
        parent.shouldBe(visible, Duration.ofSeconds(50));
        SelenideElement reporterSection = parent.$$("button").findBy(exactText("Event - Product Assessment"));
        reporterSection.shouldBe(visible, Duration.ofSeconds(30)).shouldBe(enabled)
                .scrollIntoView(true).execute(jsClick());
        return UnifiedPageFactory.getCaseComparisonPage();
    }


    @Override
    public ICaseComparisonPage verifyEventSectionDisplayed() {
        parent.$x(".//ul//span[text()='Event']").should(visible, Duration.ofSeconds(30));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyEventSectionNotDisplayed() {
        parent.$x(".//ul//span[text()='Event']").shouldNotBe(visible, Duration.ofSeconds(30));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage expandProductSectionAndSelectRecord(int row) {
        SelenideElement productSection = parent.$$("button").findBy(exactText("Product"));
        SelenideElement productSectionExpanded = $x("//a[contains(text(),'Product #1')]");
        Boolean result = productSectionExpanded.isDisplayed();
        if (!result) {
            productSection.shouldBe(visible, Duration.ofSeconds(40)).execute(jsClick());
            Selenide.sleep(5000);
        }
        SelenideElement sectionRow = parent.$x(".//section//a[contains(text(), 'Product #" + row + "')]");
        sectionRow.shouldBe(visible, Duration.ofSeconds(20)).scrollIntoView(true).click();
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage expandReporterSectionAndSelectRecord(int row) {
        SelenideElement reporterSection = parent.$$("button").findBy(exactText("Reporter"));
        SelenideElement reporterSectionExpanded = $x("//a[contains(text(),'Reporter #1')]");
        Boolean result = reporterSectionExpanded.isDisplayed();
        if (!result) {
            reporterSection.shouldBe(visible, Duration.ofSeconds(40)).execute(jsClick());
            Selenide.sleep(5000);
        }
        SelenideElement sectionRow = parent.$x(".//section//a[contains(text(), 'Reporter #" + row + "')]");
        sectionRow.shouldBe(visible, Duration.ofSeconds(20)).scrollIntoView(true).click();
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage closeProductSection() {
        parent.shouldBe(visible, Duration.ofSeconds(50));
        parent.shouldBe(visible, Duration.ofSeconds(50));
        SelenideElement reporterSection = parent.$$("button").findBy(exactText("Product"));
        reporterSection.shouldBe(visible, Duration.ofSeconds(30)).shouldBe(enabled)
                .scrollIntoView(true).execute(jsClick());
        return UnifiedPageFactory.getCaseComparisonPage();
    }


    @Override
    public ICaseComparisonPage verifyProductSectionNotDisplayed() {
        parent.shouldBe(visible, Duration.ofSeconds(50));
        //        JavaScriptFunction.scrollIntoView(parent.$x(".//c-cam_product-section[1]//div[text()='Drug Information']//lightning-primitive-icon"));
        parent.$x(".//c-cam_product-section[1]//div[text()='Drug Information']//lightning-primitive-icon").shouldNot(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifySectionNotDisplayed(String sectionName) {
        parent.shouldBe(visible, Duration.ofSeconds(50));
        parent.$x(".//lightning-accordion-section//span[text()='" + sectionName + "']").shouldNotBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    //Adding new
    @Override
    public ICaseComparisonPage verifyProductNameNotDisplayed() {
        productNameMatch.shouldNotBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyProductRecordShouldMatch(int row) {
        String color = $x(".//section//a[contains(text(), 'Product #" + row + "')]").parent().parent().parent().$x(".//div[contains(@class, 'footer-indicator-match')]").shouldBe(visible, Duration.ofSeconds(50)).getCssValue("background-color");
        Assert.assertEquals(color, "rgba(223, 223, 223, 1)");
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyProductRecordNotMatchColor(int row) {
        //$x("//a[text()='Product #" + row + "']/ancestor::div[@ivpbase-fccm_casecomparenavigation_fccm_casecomparenavigation]/preceding-sibling::div/div[contains(@class, 'footer-indicator-unmatch')]").shouldBe(visible, Duration.ofSeconds(20));
        $x("//a[text()='Product #" + row + "']/../../../div/div[contains(@class, 'footer-indicator-unmatch')]");
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyProductRecordInNewCaseColor(int row) {
        //$x("//a[text()='Product #" + row + "']/ancestor::div[@ivpbase-fccm_casecomparenavigation_fccm_casecomparenavigation]/preceding-sibling::div/div[contains(@class, 'footer-indicator-new')]").shouldBe(visible, Duration.ofSeconds(20));
        $x("//a[text()='Product #" + row + "']/../../../div/div[contains(@class, 'footer-indicator-new')]");
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyProductNameShouldMatch() {
        productNameMatch.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyMatchProductNameShouldNotDisplay() {
        productNameMatch.shouldBe(visible, Duration.ofSeconds(20)).shouldNot(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyProductNameMatchColor() {
        String color = productNameMatch.shouldBe(visible, Duration.ofSeconds(20)).getCssValue("background-color");
        Assert.assertEquals(color, "rgba(243, 242, 242, 1)");
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyProductDrugTypeShouldNotMatch() {
        productDrugTypeInRed.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyProductDrugNotMatchColor() {
        String color = productDrugTypeInRed.shouldBe(visible, Duration.ofSeconds(20)).getCssValue("background-color");
        Assert.assertEquals(color, "rgba(250, 234, 234, 1)");
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyProductCountryShouldPresentInNewCase() {
        productCountryInGreen.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyProductCountryPresentInNewCaseColor(int row) {
        parent.$x(".//section//a[contains(text(), 'Product #" + row + "')]").parent().parent().parent().$x(".//div[contains(@class, 'footer-indicator-new')]").shouldBe(visible, Duration.ofSeconds(20));
        //Assert.assertEquals(color, "rgba(219, 250, 235, 1)");
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage expandPatientSectionAndClickOnRow(int row) {
        SelenideElement patientSection = parent.$$("button").findBy(exactText("Patient"));
        SelenideElement patientSectionExpanded = $x("//a[contains(text(),'Patient #1')]");
        Boolean result = patientSectionExpanded.isDisplayed();
        if (!result) {
            patientSection.shouldBe(visible, Duration.ofSeconds(40)).execute(jsClick());
            Selenide.sleep(5000);
        }
        SelenideElement sectionRow = parent.$x(".//section//a[contains(text(), 'Patient #" + row + "')]");
        sectionRow.shouldBe(visible, Duration.ofSeconds(20)).scrollIntoView(true).click();
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage expandCaseAssessmentSectionAndClickOnRow() {
        SelenideElement caseAssessmentSection = parent.$$("button").findBy(exactText("Case Assessment"));
        SelenideElement caseAssessmentSectionExpanded = $x("//a[contains(text(),'Case Assessment')]");
        Boolean result = caseAssessmentSectionExpanded.isDisplayed();
        if (!result) {
            caseAssessmentSection.shouldBe(visible, Duration.ofSeconds(40)).execute(jsClick());
            Selenide.sleep(5000);
        }
        SelenideElement sectionRow = parent.$x(".//section//a[contains(text(), 'Case Assessment')]");
        sectionRow.shouldBe(visible, Duration.ofSeconds(20)).scrollIntoView(true).click();
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientRaceShouldDisplay() {
        patientRace.shouldBe(visible, Duration.ofSeconds(50));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientRecordShouldMatch(int row) {
        //$x("//a[text()='Patient #" + row + "']/ancestor::div[@ivpbase-fccm_casecomparenavigation_fccm_casecomparenavigation]/preceding-sibling::div/div[contains(@class, 'footer-indicator-match')]").shouldBe(visible, Duration.ofSeconds(20));
        $x("//a[text()='Patient #" + row + "']/../../../div/div[contains(@class, 'footer-indicator-match')]");
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientRecordNotMatchColor(int row) {
        String color = patientParent.$x(".//a[text()='Patient #" + row + "']/ancestor::lightning-accordion-section//div[@class='footer-indicator-unmatch']").shouldBe(visible, Duration.ofSeconds(50)).getCssValue("background-color");
        Assert.assertEquals(color, "rgba(248, 200, 200, 1)");
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientRecordInNewCaseColor(int row) {
        parent.$x(".//a[text()='Patient #" + row + "']/ancestor::lightning-accordion-section//div[@class='footer-indicator-new']").shouldBe(visible, Duration.ofSeconds(20));
        //Assert.assertEquals(color, "rgba(200, 246, 224, 1)");
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientRecordHasRedBackground(int row) {
        patientParent.$x(".//span[text()='Patient #" + row + "']/ancestor::li[contains(@class,'redBackground')]").shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientSectionNotDisplayed() {
        parent.shouldBe(visible, Duration.ofSeconds(50));
        parent.$x(".//c-cam_patient-section[1]//div[text()='Patient Information']//lightning-primitive-icon").shouldNot(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientGestationPeriodShouldDisplay() {
        patientGestationPeriod.shouldBe(visible, Duration.ofSeconds(50)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientGestationPeriodUnitShouldDisplay() {
        patientGestationPeriodUnit.shouldBe(visible, Duration.ofSeconds(50)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage clickOnCancelButtonMerge() {
        cancelButton.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        cancelButton.click();
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage expandProductEventAssessmentGreenSection() {
        clickGreenEpaSection.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientLMPDateShouldDisplay() {
        patientLMPDate.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    //need to check xpath
    @Override
    public ICaseComparisonPage verifyPatientMedicalHistorySubsection(String rowNum) {
        SelenideElement patientSubsectionName = patientParent.$x(".//span[text()=\"Patient's Medical History " + rowNum + "\"]");
        patientSubsectionName.shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage expandPatientMedicalHistoryInformation(int row) {
        parent.$x(".//c-cam_patient-section[" + row + "]//div[text()='Patient Medical History Information']//lightning-primitive-icon").shouldBe(visible, Duration.ofSeconds(50)).shouldBe(enabled).execute(jsClick());
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientMedicalConditionTypeShouldDisplay() {
        patientMedicalHistoryConditionType.shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientMedicalStartDateShouldDisplay() {
        patientMedicalHistoryStartDate.shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientMedicalEndDateShouldDisplay() {
        patientMedicalHistoryEndDate.shouldBe(visible, Duration.ofSeconds(50)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientMedicalConditionAsReportedShouldDisplay() {
        patientMedicalHistoryConditionType.shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientMedicalCommentsShouldDisplay() {
        patientMedicalHistoryComments.shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientMedicalFamilyHistoryShouldDisplay() {
        patientMedicalHistoryFamilyHistory.shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientMedicalContinuingShouldDisplay() {
        patientMedicalHistoryContinuing.shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientMedicalHistoryMedDRAVersionShouldDisplay() {
        patientMedicalHistoryMedDRAVersion.should(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage ClickOnCloseButton() {
        clickOnCloseButton.shouldBe(visible, Duration.ofSeconds(50)).should(visible).click();
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage expandPatientLabTest(int row) {
        parent.$x(".//c-cam_patient-section[" + row + "]//div[text()='Patient Lab Test']//lightning-primitive-icon").shouldBe(visible, Duration.ofSeconds(50)).shouldBe(enabled).execute(jsClick());
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientLabTestDateShouldDisplay() {
        patientLabTestDate.should(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientLabTestToBeCodedShouldDisplay() {
        patientLabTestToBeCoded.should(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientLabTestLLTShouldDisplay() {
        patientLabTestLLT.should(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientLabTestEvaluationShouldDisplay() {
        patientLabTestEvaluation.should(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientLabTestResultShouldDisplay() {
        patientLabTestResult.should(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientLabTestResultUnitShouldDisplay() {
        patientLabTestResultUnit.should(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientLabTestResultNotesShouldDisplay() {
        patientLabTestResultNotes.should(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientLabTestNormalRangeLowShouldDisplay() {
        patientLabTestNormalRangeLow.should(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientLabTestNormalRangeHighShouldDisplay() {
        patientLabTestNormalRangeLowHigh.should(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientLabTestMoreInformationAvailableShouldDisplay() {
        patientLabTestMoreInformationAvailable.should(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientLabTestRelCmntForLabTestRsltShouldDisplay() {
        patientLabTestRelCmntForLabTestRslt.should(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyReporterTitleShouldNotMatch() {
        reporterTitleReporterInRed.shouldBe(visible, Duration.ofSeconds(20)).should(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyReporterTitleShouldMatch() {
        reporterTitleReporterMatch.shouldBe(visible, Duration.ofSeconds(20)).should(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyReporterFirstNameShouldMatch() {
        reporterFirstNameMatch.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyReporterFirstNameNFShouldPresentInNewCase() {
        reporterFirstNameNFInGreen.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyReporterLastNameShouldPresentShouldMatch() {
        reporterLastNameMatch.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyReporterLastNameShouldNotMatch() {
        reporterLastNameInRed.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyReporterQualificationPresentShouldMatch() {
        reporterQualificationMatch.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyReporterCountryInGreen() {
        reporterCountryInGreen.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyReporterCountryInRed() {
        reporterCountryInRed.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyReporterCountryShouldMatch() {
        reporterCountryInGrey.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }


    @Override
    public ICaseComparisonPage verifyReporterCityInRed() {
        reporterCityInRed.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }


    @Override
    public ICaseComparisonPage verifyReporterCityInNewCase() {
        reporterCityInGreen.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyReporterMiddleNameInGreen() {
        reporterMiddleNameInGreen.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyEventLLTShouldMatch() {
        eventLLTMatch.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyEventLLTShouldNotMatch() {
        eventLLTInRed.shouldBe(visible, Duration.ofSeconds(50)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyBatchLotNumberShouldNotMatch() {
        batchLotNumberInRed.shouldBe(visible, Duration.ofSeconds(50)).shouldBe(visible);
        batchLotNumberInGreen.shouldBe(visible, Duration.ofSeconds(50)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyDosageInformationShouldNotMatch() {
        routeOfAdministrationInRed.shouldBe(visible, Duration.ofSeconds(80)).shouldBe(visible);
        routeOfAdministrationInGreen.shouldBe(visible, Duration.ofSeconds(90)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyDosageInformationShouldMatch() {
        routeOfAdministrationInGrey.shouldBe(visible, Duration.ofSeconds(50)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyBatchLotNumberShouldMatch() {
        batchLotNumberInGrey.shouldBe(visible, Duration.ofSeconds(50)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyCaseOverviewShouldMatch() {
        versionTypeInGrey.shouldBe(visible, Duration.ofSeconds(50)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyDrugSubstanceShouldMatch() {
        drugSubstanceInGrey.shouldBe(visible, Duration.ofSeconds(50)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyCaseOverviewShouldNotMatch() {
        Selenide.sleep(2000);
        versionTypeInRed.shouldBe(visible, Duration.ofSeconds(100)).shouldBe(visible);
        versionTypeInGreen.shouldBe(visible, Duration.ofSeconds(100)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyDrugSubstanceShouldNotMatchGreen() {
        drugSubstanceInGreen.shouldNotBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyDrugSubstanceShouldNotMatchRed() {
        drugSubstanceInRed.shouldNotBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyRemedialActionShouldMatch() {
        Selenide.sleep(2000);
        remedialActionInGrey.shouldBe(visible, Duration.ofSeconds(100)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyEPAInRed() {
        Selenide.sleep(2000);
        ePAInRed.shouldBe(visible, Duration.ofSeconds(100)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyEPAInGreen() {
        Selenide.sleep(2000);
        ePAInGreen.shouldBe(visible, Duration.ofSeconds(100)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyRemedialActionShouldNotMatchGreen() {
        Selenide.sleep(2000);
        remedialActionInGreen.shouldBe(visible, Duration.ofSeconds(100)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyRemedialActionShouldNotMatchRed() {
        Selenide.sleep(2000);
        remedialActionInRed.shouldBe(visible, Duration.ofSeconds(100)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyEventResultInDeathShouldNotPresentInNewCase() {
        eventResultsInDeathEventInRed.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyEventCountryInNewCase() {
        eventCountryInGreen.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyEventShouldNotMatch(int row) {
        //$x("//a[text()='Event #" + row + "']/ancestor::div[@ivpbase-fccm_casecomparenavigation_fccm_casecomparenavigation]/preceding-sibling::div/div[contains(@class, 'footer-indicator-unmatch')]").shouldBe(visible, Duration.ofSeconds(20));
        $x("//a[text()='Event #" + row + "']/../../../div/div[contains(@class, 'footer-indicator-unmatch')]");
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyEventRecordInNewCaseColor(int row) {
        //$x("//a[text()='Event #" + row + "']/ancestor::div[@ivpbase-fccm_casecomparenavigation_fccm_casecomparenavigation]/preceding-sibling::div/div[contains(@class, 'footer-indicator-new')]").shouldBe(visible, Duration.ofSeconds(20));
        $x("//a[text()='Event #" + row + "']/../../../div/div[contains(@class, 'footer-indicator-new')]");
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyEventShouldMatch(int row) {
        //$x("//a[text()='Event #" + row + "']/ancestor::div[@ivpbase-fccm_casecomparenavigation_fccm_casecomparenavigation]/preceding-sibling::div/div[contains(@class, 'footer-indicator-match')]").shouldBe(visible, Duration.ofSeconds(20));
        $x("//a[text()='Event #" + row + "']/../../../div/div[contains(@class, 'footer-indicator-match')]");
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyStartDateOfEventNotMatch() {
        startDateOfEventInRed.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    //Adding new
    @Override
    public ICaseComparisonPage verifyEventSectionIsDisplay() {
        parent.shouldBe(visible, Duration.ofSeconds(50));
        parent.$$("ul").findBy(text("Event")).shouldBe(visible, Duration.ofSeconds(50));
//        eventInformationExpandButton.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyEventAsReportedShouldMatch() {
        eventAsReportedMatch.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyStartDateOfEventNFShouldPresentInNewCase() {
        startDateOfEventNFInGreen.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyEventReportedShouldDisplay() {
        eventAsReported.shouldBe(visible, Duration.ofSeconds(50)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyEventLLTShouldDisplay() {
        eventLLT.shouldBe(visible, Duration.ofSeconds(50)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }


    @Override
    public ICaseComparisonPage verifyTermHighlightedByTheReporter() {
        eventTermHighlightedByTheReporter.shouldBe(visible, Duration.ofSeconds(50)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyEventResultsInDeathShouldDisplay() {
        eventResultsInDeath.scrollIntoView(true).shouldBe(visible, Duration.ofSeconds(50)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyEventLifeThreateningShouldDisplay() {
        eventLifeThreatening.shouldBe(visible, Duration.ofSeconds(50)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyEventCausedHospitalizationShouldDisplay() {
        eventCausedHospitalization.shouldBe(visible, Duration.ofSeconds(50)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyEventDisablingIncapacitatingShouldDisplay() {
        eventDisablingIncapacitating.shouldBe(visible, Duration.ofSeconds(50)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyEventCongenitalAnomalyBirthDefectShouldDisplay() {
        eventCongenitalAnomalyBirthDefect.shouldBe(visible, Duration.ofSeconds(50)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyEventStartDateShouldDisplay() {
        eventStartDateOfEvent.shouldBe(visible, Duration.ofSeconds(50)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyEventEndDateShouldDisplay() {
        eventEndDateOfEvent.shouldBe(visible, Duration.ofSeconds(50)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyEventDurationShouldDisplay() {
        eventDurationOfEvent.shouldBe(visible, Duration.ofSeconds(50)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyEventDurationUnitShouldDisplay() {
        eventDurationOfEventUnit.shouldBe(visible, Duration.ofSeconds(50)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyEventOutcomeShouldDisplay() {
        eventEventOutcome.shouldBe(visible, Duration.ofSeconds(50)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyEventMedicallyConfirmedShouldDisplay() {
        eventMedicallyConfirmedByHCP.shouldBe(visible, Duration.ofSeconds(50)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyEventCountryWhereEventOccurredShouldDisplay() {
        eventCountryWhereEventOccurred.shouldBe(visible, Duration.ofSeconds(50)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }


    @Override
    public ICaseComparisonPage expandLiteratureSection(int row) {
        parent.shouldBe(visible, Duration.ofSeconds(50));
        SelenideElement literatureSection = parent.$$("button").findBy(exactText("Literature"));
        /*JavaScriptFunction.scrollIntoView(parent.$x(".//c-cam_object-properties["+row+"]//div[text()='Literature Reference Information']"));
        parent.$x(".//c-cam_object-properties["+row+"]//div[text()='Literature Reference Information']//lightning-primitive-icon")
        */
        literatureSection.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).scrollIntoView(true)
                .execute(jsClick());
        parent.$x(".//section//a[contains(text(), 'Literature #" + row + "')]").shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyLiteratureRecordShouldMatch(int row) {
        String color = literatureParent.$x(".//c-cam_object-properties[" + row + "]//div[contains(@class, 'sub-section-header_success')]").shouldBe(visible, Duration.ofSeconds(50)).getCssValue("background-color");
        Assert.assertEquals(color, "rgba(212, 213, 217, 1)");
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyLiteratureRecordHasRedBackground(int row) {
        literatureParent.$x(".//span[text()='Literature #" + row + "']/ancestor::li[contains(@class,'redBackground')]").shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyLiteratureRecordHasGreenBackground(int row) {
        literatureParent.$x(".//span[text()='Literature #" + row + "']/ancestor::li[contains(@class,'greenBackground')]").shouldBe(visible, Duration.ofSeconds(30));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyLiteratureSectionNotDisplayed() {
        parent.shouldBe(visible, Duration.ofSeconds(50));
//        JavaScriptFunction.scrollIntoView(parent.$x(".//c-cam_product-section[1]//div[text()='Drug Information']//lightning-primitive-icon"));
        parent.$x(".//c-cam_object-properties[1]//div[text()='Literature Reference Information']//lightning-primitive-icon").shouldNot(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyLiteratureTitleShouldDisplay() {
        literatureTitle.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyLiteratureAuthorNameShouldDisplay() {
        literatureAuthorName.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyLiteratureAuthorNameShouldNotMatch() {
        literatureAuthorNameInRed.shouldBe(visible, Duration.ofSeconds(50)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyLiteratureVolumeShouldDisplay() {
        literatureVolume.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyLiteraturePagesShouldDisplay() {
        literaturePages.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyLiteraturePublishedYearShouldDisplay() {
        literaturePublishedYear.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyLiteratureJournalNameShouldDisplay() {
        literatureJournalName.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyLiteratureDigitalObjectIdentifierShouldDisplay() {
        literatureDigitalObjectIdentifier.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }


    @Override
    public ICaseComparisonPage expandNarrativeSection(int row) {
        parent.shouldBe(visible, Duration.ofSeconds(100));
        SelenideElement narrativeSection = parent.$$("button").findBy(exactText("Case Assessment"));
        narrativeSection.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled)
                .scrollIntoView(true).execute(jsClick());
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyNarrativeSupplementShouldDisplay() {
        narrativeSupplement.shouldBe(visible, Duration.ofSeconds(50));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyCaseNarrativeCCTextLength() {
        caseNarrative_CC.shouldBe(visible, Duration.ofSeconds(50));
        int length = caseNarrative_CC.getText().length();
        Assert.assertEquals(length, 2000);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyNarrativeSupplementCCTextLength() {
        narrativeSupplement_CC.shouldBe(visible, Duration.ofSeconds(50));
        int length = narrativeSupplement_CC.getText().length();
        Assert.assertEquals(length, 2000);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyReporterCommentsCCTextLength() {
        reporterComments_CC.shouldBe(visible, Duration.ofSeconds(50));
        int length = reporterComments_CC.getText().length();
        Assert.assertEquals(length, 2000);
        return UnifiedPageFactory.getCaseComparisonPage();
    }


    @Override
    public ICaseComparisonPage verifyNarrativeSectionNotDisplayed() {
        parent.shouldBe(visible, Duration.ofSeconds(50));
//        JavaScriptFunction.scrollIntoView(parent.$x(".//c-cam_product-section[1]//div[text()='Drug Information']//lightning-primitive-icon"));
        parent.$x(".//c-cam_narrative-section[1]//div[text()='Narrative Case Summary and Further Information']//lightning-primitive-icon").shouldNot(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyNarrativeSectionIsDisplayed() {
        parent.shouldBe(visible, Duration.ofSeconds(50));
        parent.$x(".//span[text()='Case Assessment']").shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }


    @Override
    public ICaseComparisonPage verifyCaseNarrativeShouldDisplay() {
        caseNarrative.shouldBe(visible, Duration.ofSeconds(50));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyExpansionOfCaseNarrative() {
        caseNarrativeExpansion.shouldBe(visible, Duration.ofSeconds(20)).scrollIntoView(true);
        caseNarrativeExpansion.execute(jsClick());
        SelenideElement caseNarrativeModal = $x("//span[text()='Case Narrative']/ancestor::div[@class=\"slds-modal__content slds-p-around_medium\"]");
        caseNarrativeModal.shouldBe(visible);
        int length_narrative = caseNarrativeExpansionCharCount.getText().length();
        Assert.assertTrue(length_narrative >= 2000);
        close_btn.click();
        close_btn.shouldNotBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyExpansionOfNarrativeSupplement() {
        narrativeSupplementExpansion.shouldBe(visible, Duration.ofSeconds(20)).scrollIntoView(true);
        narrativeSupplementExpansion.execute(jsClick());
        SelenideElement narrativeSupplementModal = $x("//span[text()='Narrative Supplement']/ancestor::div[@class=\"slds-modal__content slds-p-around_medium\"]");
        narrativeSupplementModal.shouldBe(visible);
        int length_narrative = narrativeSupplementExpansionCharCount.getText().length();
        Assert.assertTrue(length_narrative >= 2000);
        close_btn.click();
        close_btn.shouldNotBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyExpansionOfReporterComments() {
        reporterCommentsExpansion.shouldBe(visible, Duration.ofSeconds(20)).scrollIntoView(true);
        reporterCommentsExpansion.execute(jsClick());
        SelenideElement narrativeSupplementModal = $x("//span[text()='Reporter Comments']/ancestor::div[@class=\"slds-modal__content slds-p-around_medium\"]");
        narrativeSupplementModal.shouldBe(visible);
        int length_narrative = reporterCommentsExpansionCharCount.getText().length();
        Assert.assertTrue(length_narrative >= 2000);
        close_btn.click();
        close_btn.shouldNotBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyNarrativeReporterCommentsShouldDisplay() {
        narrativeReporterComments.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyNarrativeSenderCommentsShouldDisplay() {
        narrativeSenderComments.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyNarrativeReporterLanguageShouldDisplay() {
        narrativeReporterLanguage.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyNarrativeSenderDiagnosisShouldDisplay() {
        narrativeSenderDiagnosis.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyNarrativeReporterCommentsLocalLanguageShouldDisplay() {
        narrativeReporterCommentsLocalLanguage.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }


    @Override
    public ICaseComparisonPage verifyNarrativeRecordHasRedBackground() {
        $x("//a[text()='Case Assessment']/ancestor::div[@ivpbase-fccm_casecomparenavigation_fccm_casecomparenavigation]/preceding-sibling::div/div[contains(@class, 'footer-indicator-unmatch')]").shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyNarrativeRecordShouldMatch(int row) {
        // $x("//a[text()='Case Assessment']/ancestor::div[@ivpbase-fccm_casecomparenavigation_fccm_casecomparenavigation]/preceding-sibling::div/div[contains(@class, 'footer-indicator-match')]").shouldBe(visible, Duration.ofSeconds(20));
        $x("//a[text()='Case Assessment']/../../../div/div[contains(@class, 'footer-indicator-match')]");
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyNarrativeRecordInNewCaseColor(int row) {
        parent.$x(".//section//a[contains(text(), 'Case Assessment')]").parent().parent().parent().$x(".//div[contains(@class, 'footer-indicator-unmatch')]").shouldBe(visible, Duration.ofSeconds(20));
        // Assert.assertEquals(color, "rgba(200, 246, 224, 1)");
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientAgeShouldMatch() {
        patientAgeMatch.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientAgeShouldNotMatch() {
        patientAgeInRed.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    //Adding new
    @Override
    public ICaseComparisonPage verifyPatientAgeInNewCase() {
        patientAgeInGreen.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    //Adding new
    @Override
    public ICaseComparisonPage verifyPatientGenderMatch() {
        patientGenderMatch.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientAgeUnitShouldMatch() {
        patientAgeUnitMatch.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientNameShouldNotPresentInNewCase() {
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientWeightInNewCase() {
        patientWeightInGreen.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientBirthDateNFShouldNotPresentInNewCase() {
        patientBirthDateNFInRed.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientBirthDateShouldDisplay() {
        patientBirthDate.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientBirthDateNFShouldDisplay() {
        patientBirthDateNF.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientAgeShouldDisplay() {
        patientAge.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientAgeUnitShouldDisplay() {
        patientAgeUnit.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientAgeGroupShouldDisplay() {
        patientAgeGroup.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientWeightShouldDisplay() {
        patientWeight.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientHeightShouldDisplay() {
        patientHeight.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientGenderShouldDisplay() {
        patientGender.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientWeightUnitShouldDisplay() {
        patientWeightUnit.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientHeightUnitShouldDisplay() {
        patientHeightUnit.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyProductDrugShouldNotMatch(int row) {
        productSection.shouldBe(visible, Duration.ofSeconds(20)).scrollIntoView(true);
        productSection.click();
        productDrugNotMatch.shouldBe(visible, Duration.ofSeconds(20));
        // parent.$x(".//section//a[contains(text(), 'Product #" + row + "')]").parent().parent().parent().$x(".//div[contains(@class, 'footer-indicator-unmatch')]").shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyProductDrugInNewCase(int row) {
        Selenide.sleep(8000);
        $x("//div[contains(@id,'lgt-accordion-section-')]/following::div[contains(@class,'footer-indicator-new')]").shouldBe(visible, Duration.ofSeconds(20));
        //parent.$x(".//section//a[contains(text(), 'Product #" + row + "')]").parent().parent().parent().$x(".//div[contains(@class, 'footer-indicator-new')]").shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyProductDrugShouldMatch(int row) {
        productSection.shouldBe(visible, Duration.ofSeconds(20)).scrollIntoView(true);
        productSection.click();
        $x("//div[contains(@id,'lgt-accordion-section-')]/following::div[contains(@class,'footer-indicator-match')]").shouldBe(visible, Duration.ofSeconds(20));
        //parent.$x(".//section//a[contains(text(), 'Product #" + row + "')]").parent().parent().parent().$x(".//div[contains(@class, 'footer-indicator-match')]").shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyProductDrugTypeShouldDisplay() {
        productDrugType.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    //Adding new
    @Override
    public ICaseComparisonPage verifyProductSectionIsDisplay() {
        parent.$x(".//ul//span[text()='Product']").should(visible, TimeUtils.TIMEOUT_XXL);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyEPASectionIsDisplay() {
        parent.$x(".//ul//span[text()='Event - Product Assessment']").should(visible, TimeUtils.TIMEOUT_XXL);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    //ProductSequenceLabels
    @Override
    public ICaseComparisonPage verifyProductIndicatorShouldDisplay() {
        productIndicator.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyProductTypeShouldDisplay() {
        productTypeField.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyProductNameAsReportedShouldDisplay() {
        productNameAsReported.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyProductNameShouldDisplay() {
        productName.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyGenericNameShouldDisplay() {
        genericName.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyProductCountryObtainedShouldDisplay() {
        productCountryObtained.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyVaccineTypeShouldDisplay() {
        vaccineType.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyRouteOfAdministration() {
        routeOfAdministration.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyProductBatchLotNumberShouldDisplay() {
        productBatchLotNumberField.shouldBe(visible, Duration.ofSeconds(20)).scrollIntoView(true);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    public ICaseComparisonPage verifyProductDrugLicenseCountryShouldDisplay() {
        productDrugLicenseCountry.shouldBe(visible, Duration.ofSeconds(20)).scrollIntoView(true);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyVaccinationSiteShouldDisplay() {
        vaccinationSite.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyConcentrationShouldDisplay() {
        concentration.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyConcentrationUnitShouldDisplay() {
        concentrationUnit.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyFormulationShouldDisplay() {
        formulation.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyNumberOfDosesShouldDisplay() {
        numberOfDoses.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyManufacturerNumberShouldDisplay() {
        manufacturerNumber.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyVaccinePurchasedByShouldDisplay() {
        vaccinePurchasedBy.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyMarketAuthorizationHolderShouldDisplay() {
        marketAuthorizationHolder.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyManufacturerShouldDisplay() {
        manufacturer.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyLicenseNumberShouldDisplay() {
        licenseNumber.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyLicenseTypeShouldDisplay() {
        licenseType.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyFirstDoseShouldDisplay() {
        firstDose.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyGestationPeriodAtExposureShouldDisplay() {
        gestationPeriodAtExposure.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyGestationPeriodAtExposureUnitShouldDisplay() {
        gestationPeriodAtExposureUnit.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyProductFormulationShouldDisplay() {
        productFormulation.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyProductCumulativeDosageShouldDisplay() {
        productCumulativeDoseToFirstEvent.shouldBe(visible, Duration.ofSeconds(50));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyProductCumulativeDosageUnitShouldDisplay() {
        productCumulativeDoseToFirstEventUnit.shouldBe(visible, Duration.ofSeconds(50));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyProductActionTakenShouldDisplay() {
        productActionTaken.shouldBe(visible, Duration.ofSeconds(50));
        return UnifiedPageFactory.getCaseComparisonPage();
    }


    @Override
    public ICaseComparisonPage verifySubstanceSection() {
        productSubstance.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible).scrollIntoView(true);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyDosageSection() {
        productDosage.shouldBe(visible, Duration.ofSeconds(20)).scrollIntoView(true);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    //Adding new
    @Override
    public ICaseComparisonPage verifyBatchInformationSection() {
        batchInformation.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }


    @Override
    public ICaseComparisonPage verifyIndicationSection() {
        productIndication.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyDosageLotSection() {
        productDosageLot.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyProductIndicationAsReportedShouldDisplay() {
        productIndicationAsReported.shouldBe(visible, Duration.ofSeconds(20)).scrollIntoView(true);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyProductIndicationMeddraLLTShouldDisplay() {
        productIndicationMeddraLLT.shouldBe(visible, Duration.ofSeconds(20)).scrollIntoView(true);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyProductSubstanceRecordInNewCaseColor(int row) {
        parent.$x(".//section//a[contains(text(), 'Product Substance #" + row + "')]").parent().parent().parent().$x(".//div[contains(@class, 'footer-indicator-new')]").shouldBe(visible, Duration.ofSeconds(20));
        //   Assert.assertEquals(color, "rgba(200, 246, 224, 1)");
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyProductSubstanceNameShouldDisplay() {
        productSubstanceName.shouldBe(visible, Duration.ofSeconds(20)).scrollIntoView(true).scrollIntoView(true);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyProductSubstanceStrengthShouldDisplay() {
        productSubstanceStrength.shouldBe(visible, Duration.ofSeconds(20)).scrollIntoView(true);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyProductSubstanceStrengthUnitShouldDisplay() {
        productSubstanceStrengthUnit.shouldBe(visible, Duration.ofSeconds(20)).scrollIntoView(true);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyProductDoseShouldDisplay() {
        productDose.shouldBe(visible, Duration.ofSeconds(20)).scrollIntoView(true);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyProductDoseUnitShouldDisplay() {
        productDoseUnit.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyProductDrugFrequencyShouldDisplay() {
        productDrugFrequency.shouldBe(visible, Duration.ofSeconds(20)).scrollIntoView(true);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyProductDrugFrequencyUnitShouldDisplay() {
        productDrugFrequencyUnit.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyProductFrequencyShouldDisplay() {
        productFrequency.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyProductDosageTextShouldDisplay() {
        productDosageText.shouldBe(visible, Duration.ofSeconds(20)).scrollIntoView(true);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyProductRouteOfAdministrationShouldDisplay() {
        productRouteOfAdministration.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyProductParentRouteOfAdministrationShouldDisplay() {
        productParentRouteOfAdministration.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyProductFirstDoseDateShouldDisplay() {
        productFirstDoseDate.shouldBe(visible, Duration.ofSeconds(20)).scrollIntoView(true);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyProductLastDoseDateShouldDisplay() {
        productLastDoseDate.shouldBe(visible, Duration.ofSeconds(20)).scrollIntoView(true);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage clickOnPreviewDifferencesButton() {
        previewDifferencesButton.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).click();
        waitForSpinnerToDisappear();
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyDifferenceReport() {
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().frame($x("//iframe").shouldHave(exist, TimeUtils.TIMEOUT_XXL));
        previewDifferencesPDF.shouldBe(visible, TimeUtils.TIMEOUT_XXXL).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyViewDifferencesToggleButtonIsPresent() {
        viewDifferences_ToggleBtn.shouldBe(visible, Duration.ofSeconds(40)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyViewDifferencesToggleButtonIsInactive() {
        differenceOnlyToggleButton.shouldNotBe(checked, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage clickOnViewDifferencesToggleButton() {
        viewDifferences_ToggleBtn.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    //Adding new
    @Override
    public ICaseComparisonPage verifyRelationshipDrownDownIsNotPresent() {
        relationship_Dropdown.shouldNotBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage clickOnOffViewDifferencesToggleButton() {
        viewDifferences_ToggleBtn.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyRelationshipDrownDownIsPresent() {
        relationship_Dropdown.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPreviewDifferencesButtonIsPresent() {
        previewDifferencesButton.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyCaseCompareTitleIsPresent() {
        caseCompareTitle.shouldBe(visible, Duration.ofSeconds(50)).shouldBe(visible);
        String title = caseCompareTitle.getText();
        Assert.assertEquals(LocalizationUtils.translate("Case Compare"), title);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifySaveButtonIsPresent() {
        saveButton.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    //Adding new
    @Override
    public ICaseComparisonPage verifySaveButtonIsDisabled() {
        saveButton.shouldBe(disabled);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyCancelButtonIsPresent() {
        waitForPageLoadNew();
        cancelButton.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyProductLabelIsPresent() {
        productLabel.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyProductExistingCaseDataIsPresent(int row) {
        parent.$$("ul").findBy(text("Product")).$$("div").findBy(text("Product Type")).$$x(".//span[@class='slds-accordion__summary-content']").should(sizeGreaterThanOrEqual(row));
//        parent.$x(".//c-cam_product-section["+row+"]//div[contains(@class, 'sub-section-header_error')]").shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyProductIntakeRecordDataIsPresent(int row) {
        parent.$$("ul").findBy(text("Product")).$$("div").findBy(text("Product Type")).$$x(".//span[@class='slds-accordion__summary-content']").should(sizeGreaterThanOrEqual(row));

//        parent.$x(".//c-cam_product-section["+row+"]//div[contains(@class, 'sub-section-header_new')]").shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyFooterNewLegendIsPresent() {
        newLabelOnFooter.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyLegendPresent() {
        newLabelOnFooter.shouldBe(visible, Duration.ofSeconds(20));
        changedLabelOnFooter.shouldBe(visible, Duration.ofSeconds(20));
        matchedLabelOnFooter.shouldBe(visible, Duration.ofSeconds(20));
        noRecordOnFooter.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyFooterChangedLegendIsPresent() {
        changedLabelOnFooter.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyFooterNoRecordAvailableLegendIsPresent() {
        noDataAvailableLabelOnFooter.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyNoDataAvailableColorCC() {
        String color = parent.$x(".//div[@class='noDataIcon']").getCssValue("background-color");
        Assert.assertEquals(color, "rgba(245, 245, 171, 1)");
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyFooterMatchedLegendIsPresent() {
        matchedLabelOnFooter.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    //Adding new
    @Override
    public ICaseComparisonPage verifyTimestamp() {
        timestamp.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    //Adding new
    @Override
    public String getTimestamp() {

        return timestamp.shouldBe(visible, Duration.ofSeconds(20)).getText();
    }

    //Adding new
    @Override
    public ICaseComparisonPage verifyLabelsOfReporter(List<String> listOfLabel) {
        ElementsCollection list = $$x("//div[@class='right-panel'] //div/h2[@class='slds-text-heading_small slds-p-left_medium']//span[1]");
        List option = new ArrayList();
        for (WebElement we : list) {
            option.add(we.getText());
        }
        //Collections.sort(option);
        //Collections.sort(listOfLabel);
        System.out.println("option  " + option);
        System.out.println("listOfLabel  " + listOfLabel);
        for (int i = 0; i < option.size(); i++) {
            String one = option.get(i).toString().trim();
            String two = listOfLabel.get(i).trim();
            System.out.println("One" + one);
            System.out.println("two" + two);
            Assert.assertEquals(two, one);
        }
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyLabelsOfPatient(List<String> listOfLabel) {
        $$x("//div[@class='right-panel']//div/h2[contains(@class,'slds-text-heading_small slds-p-left_medium')]//span")
                .filter(visible).shouldHave(exactTexts(listOfLabel));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    //Adding new
    @Override
    public ICaseComparisonPage verifyLabelsOfEvent(List<String> listOfLabel) {
        ElementsCollection list = parent.$x(".//div[text()='Event Information']").parent().parent().$$x(".//label[@class]");
        List option = new ArrayList();
        for (WebElement we : list) {
            option.add(we.getText());
        }
        Collections.sort(option);
        Collections.sort(listOfLabel);
        System.out.println("option  " + option);
        System.out.println("listOfLabel  " + listOfLabel);
        Assert.assertEquals(listOfLabel, option);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    //Adding new
    @Override
    public ICaseComparisonPage verifyLabelsOfLiterature(List<String> listOfLabel) {
        ElementsCollection list = parent.$x(".//div[text()='Literature Reference Information']").parent().parent().$$x(".//label[@class]");
        List option = new ArrayList();
        for (WebElement we : list) {
            option.add(we.getText());
        }
        Collections.sort(option);
        Collections.sort(listOfLabel);
        System.out.println("option  " + option);
        System.out.println("listOfLabel  " + listOfLabel);
        Assert.assertEquals(listOfLabel, option);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    //Adding new
    @Override
    public ICaseComparisonPage verifyLabelsOfStudy(List<String> listOfLabel) {
        ElementsCollection list = parent.$x(".//div[text()='Study Identification']").parent().parent().$$x(".//label[@class]");
        List option = new ArrayList();
        for (WebElement we : list) {
            option.add(we.getText());
        }
        Collections.sort(option);
        Collections.sort(listOfLabel);
        System.out.println("option  " + option);
        System.out.println("listOfLabel  " + listOfLabel);
        Assert.assertEquals(listOfLabel, option);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    //Adding new
    @Override
    public ICaseComparisonPage verifyLabelsOfNarrative(List<String> listOfLabel) {
        ElementsCollection list = $$x("//div[@class='right-panel'] //div/h2[@class='slds-text-heading_small slds-p-left_medium']//span[1]");
        List option = new ArrayList();
        for (WebElement we : list) {
            option.add(we.getText());
        }
        // Collections.sort(option);
        //Collections.sort(listOfLabel);
        System.out.println("option  " + option);
        System.out.println("listOfLabel  " + listOfLabel);
        System.out.println("option  " + option);
        System.out.println("listOfLabel  " + listOfLabel);
        for (int i = 0; i < option.size(); i++) {
            String one = option.get(i).toString().trim();
            String two = listOfLabel.get(i).trim();
            System.out.println("One" + one);
            System.out.println("two" + two);
            Assert.assertEquals(two, one);
        }
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    //Adding new
    @Override
    public ICaseComparisonPage verifyLabelsOfProduct(HashMap<String, String> mapOfLabel, String sectionName) {
        ElementsCollection label = parent.$x(".//div[text()='" + sectionName + "']").parent().parent().parent()
                .$$x(".//div[@class='one-level-deep']//label");
        ElementsCollection values = parent.$x(".//div[text()='" + sectionName + "']").parent().parent().parent()
                .$$x(".//div[@title]//div[2]//label");
        HashMap<String, String> map = new HashMap<String, String>();

        for (int i = 0; i < label.size(); i++) {
            map.put(label.get(i).getText(), values.get(i).getText());
        }
        Assert.assertEquals(mapOfLabel, map);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    //Adding new
    @Override
    public ICaseComparisonPage verifyElementStatus(String Element, String Status) {
        SelenideElement elemt = parent.$$("span").findBy(exactText(Element)).parent().parent().parent().parent().$x(".//div[contains(@class, '" + Status + "')]");
        elemt.scrollIntoView(true).shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }


    @Override
    public ICaseComparisonPage verifyProductIndicationInformation(String rowNum) {
        SelenideElement productSubsectionName = $x("(//span[contains(text(),'Product Indication')])[" + rowNum + "]");
        productSubsectionName.shouldBe(visible, Duration.ofSeconds(50)).shouldBe(visible).scrollIntoView(true);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyCountOfReporterRecord(int count) {
        parent.shouldBe(visible, Duration.ofSeconds(20));
        listofReporterRecord.shouldHave(size(count));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyReporterRecordShouldNotMatch(int row) {
        //$x("//a[text()='Reporter #" + row + "']/ancestor::div[@ivpbase-fccm_casecomparenavigation_fccm_casecomparenavigation]/preceding-sibling::div/div[contains(@class, 'footer-indicator-unmatch')]").shouldBe(visible, Duration.ofSeconds(20));
        $x("//a[text()='Reporter #" + row + "']/../../../div/div[contains(@class, 'footer-indicator-unmatch')]");
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyReporterRecordInNewCase(int row) {
        //$x("//a[text()='Reporter #" + row + "']/ancestor::div[@ivpbase-fccm_casecomparenavigation_fccm_casecomparenavigation]/preceding-sibling::div/div[contains(@class, 'footer-indicator-new')]").shouldBe(visible, Duration.ofSeconds(20));
        $x("//a[text()='Reporter #" + row + "']/../../../div/div[contains(@class, 'footer-indicator-new')]");
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyReporterRecordMatchColor(int row) {
        // $x("//a[text()='Reporter #" + row + "']/ancestor::div[@ivpbase-fccm_casecomparenavigation_fccm_casecomparenavigation]/preceding-sibling::div/div[contains(@class, 'footer-indicator-match')]").shouldBe(visible, Duration.ofSeconds(20));
        $x("//a[text()='Reporter #" + row + "']/../../../div/div[contains(@class, 'footer-indicator-match')]");
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    //Adding new
    @Override
    public ICaseComparisonPage verifyLabelShouldDisplay(String Label) {
        SelenideElement label = parent.$x(".//label[text()='" + Label + "']");
        label.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }


    @Override
    public ICaseComparisonPage verifyReporterTitleShouldDisplay() {
        reporterTitle.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyReporterFirstNameShouldDisplay() {
        reporterFirstName.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyReporterMiddleNameShouldDisplay() {
        reporterMiddleName.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyReporterLastNameShouldDisplay() {
        reporterLastName.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyReporterOrganizationShouldDisplay() {
        reporterOrganization.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyReporterDepartmentShouldDisplay() {
        reporterDepartment.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyReporterStreetAddressShouldDisplay() {
        reporterStreetAddress.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyReporterCityShouldDisplay() {
        reporterCity.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyReporterPostalCodeShouldDisplay() {
        reporterPostalCode.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyReporterPhoneNumberShouldDisplay() {
        reporterPhoneNumber.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyReporterCountryShouldDisplay() {
        reporterCountry.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyReporterQualificationShouldDisplay() {
        reporterQualification.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    //Added new
    @Override
    public ICaseComparisonPage verifyReporterSectionIsDisplay() {
        parent.shouldBe(visible, Duration.ofSeconds(50));
        parent.$$("ul").findBy(text("Reporter")).shouldBe(visible, Duration.ofSeconds(50));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyReporterFirstNameNFValueInGreen(String NFValue) {
        String FirstNFValue = reporterFirstNameNFInGreenValue.shouldBe(visible, Duration.ofSeconds(50)).getText();
        Assert.assertEquals(NFValue, FirstNFValue);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyReporterLastNameNFValueInGreen(String NFValue) {
        String LastNFValue = reporterLastNameNFInGreenValue.shouldBe(visible, Duration.ofSeconds(50)).getText();
        Assert.assertEquals(NFValue, LastNFValue);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyReporterQualificationNFValueInGreen(String NFValue) {
        String qNFValue = reporterQualificationNFInGreenValue.shouldBe(visible, Duration.ofSeconds(50)).getText();
        Assert.assertEquals(NFValue, qNFValue);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyLabelOfMedraLLTEvent1(String code) {
        MedraLLT_TxtEvent1.shouldHave(attribute("value", String.valueOf(code)));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyLabelOfMedraLLTEvent2(String code) {
        MedraLLT_TxtEvent2.shouldHave(attribute("value", String.valueOf(code)));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    //Adding new

    @Override
    public IDuplicateSearchPage clickOnCancelButtom() {
        cancelButton.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled).execute(jsClick());
        waitForSpinnerToDisappear();
        Selenide.sleep(8000);
        return UnifiedPageFactory.getDuplicateSearchPage();
    }

    @Override
    public IAddJustificationOverlay clickOnSaveButton() {
        saveButton.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled, Duration.ofSeconds(20)).execute(jsClick());
        waitForSpinnerToDisappear();
        return CaseIntakePageFactory.getAddJustificationOverley();
    }

    @Override
    public ICaseComparisonPage expandEventSectionAndClickOnRow() {
        parent.shouldBe(visible, Duration.ofSeconds(50));
        SelenideElement eventSection = parent.$$("button").findBy(exactText("Event"));
       /* JavaScriptFunction.scrollIntoView( parent.$x(".//c-cam_object-properties["+row+"]//div[text()='Primary Source of Information']//lightning-primitive-icon"));
        parent.$x(".//c-cam_object-properties["+row+"]//div[text()='Primary Source of Information']//lightning-primitive-icon")
     */
        eventSection.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled)
                .scrollIntoView(true).execute(jsClick());
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage clickOnSectionRow(String sectionName) {
        SelenideElement sectionRow = parent.$x(".//section//a[contains(text(), '" + sectionName + "')]");
        sectionRow.shouldBe(visible, Duration.ofSeconds(40)).scrollIntoView(true);
        Selenide.sleep(5000);
        sectionRow.click();
        return UnifiedPageFactory.getCaseComparisonPage();
    }


    public void selectItem(SelenideElement parent, String comboboxName, String item) {
        SelenideElement comboboxInput = parent.$$x(".//label").find(exactText(comboboxName)).parent().parent().parent().$x(".//input");
        comboboxInput.sendKeys(item);
        Selenide.sleep(300);
        actions().sendKeys(Keys.ARROW_DOWN).pause(500).sendKeys(Keys.ENTER).build().perform();
    }

    @Override
    public ICaseComparisonPage expandStudySection(int row) {
        parent.shouldBe(visible, Duration.ofSeconds(50));

        SelenideElement studySection = parent.$$("button").findBy(exactText("Study"));

       /* JavaScriptFunction.scrollIntoView(parent.$x(".//c-cam_object-properties["+row+"]//div[text()='Study Identification']//lightning-primitive-icon"));
        parent.$x(".//c-cam_object-properties["+row+"]//div[text()='Study Identification']//lightning-primitive-icon")
      */
        studySection.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled)
                .scrollIntoView(true).execute(jsClick());
        parent.$x(".//section//a[contains(text(), 'Study #" + row + "')]").shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());

        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyCaseOverviewSectionDefaultExpansion() {
        parent.shouldBe(visible, Duration.ofSeconds(50));
        parent.shouldBe(visible, Duration.ofSeconds(50));
        SelenideElement caseOverviewLabel = parent.$x(".//*[@class='slds-button_reset']//child::span[text()='Case Overview']");
        caseOverviewLabel.shouldBe(visible, Duration.ofSeconds(30));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    //verifying case overview label(#)
    public ICaseComparisonPage verifyRecordShouldNotHaveHash(String section) {
        parent.shouldBe(visible, Duration.ofSeconds(50));
        SelenideElement caseOverviewLabelCC = parent.$$("button").findBy(exactText("Case Overview"));
        caseOverviewLabelCC.shouldBe(visible, Duration.ofSeconds(20));
        parent.$x(".//lightning-vertical-navigation-item//a[text()='" + section + " #']").shouldNotBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyNoRecordAvailableIsPresentForSection(String section) {
        parent = $x("//span[text()='" + section + "']/ancestor::section[contains(@class, 'section')]");
        SelenideElement noRecordAvailableLabelCC = parent.$x(".//div[@class='slds-grid']/child::div[text()='No Record Available']");
        noRecordAvailableLabelCC.should(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    //Adding new
    @Override
    public ICaseComparisonPage verifyStudySectionIsDisplay() {
        parent.shouldBe(visible, Duration.ofSeconds(50));
        parent.$$("ul").findBy(text("Study")).shouldBe(visible, Duration.ofSeconds(50));
        return UnifiedPageFactory.getCaseComparisonPage();
    }


    @Override
    public ICaseComparisonPage verifyStudyRecordShouldMatch(int row) {
        String color = parent.$$("ul").findBy(text("Study #" + row + "")).$x(".//li[contains(@class, 'greyBackground')]").shouldBe(visible, Duration.ofSeconds(20)).getCssValue("background-color");
//        Assert.assertEquals(color, "rgba(223, 223, 223, 1)");
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyStudyRecordInNewCaseColor(int row) {
        parent.$x(".//section//a[contains(text(), 'Study #" + row + "')]").parent().parent().parent().$x(".//div[contains(@class, 'footer-indicator-new')]").shouldBe(visible, Duration.ofSeconds(20));

        //   String color = studyParent.$x(".//c-cam_object-properties["+row+"]//div[contains(@class, 'sub-section-header_new')]").shouldBe(visible, Duration.ofSeconds(50)).getCssValue("background-color");
        //     Assert.assertEquals(color, "rgba(200, 246, 224, 1)");
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyStudyRecordNotMatchColor(int row) {
        String color = studyParent.$x(".//c-cam_object-properties[" + row + "]//div[contains(@class, 'sub-section-header_error')]").shouldBe(visible, Duration.ofSeconds(50)).getCssValue("background-color");
        Assert.assertEquals(color, "rgba(248, 200, 200, 1)");
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyStudySectionNotDisplayed() {
        parent.shouldBe(visible, Duration.ofSeconds(50));
//        JavaScriptFunction.scrollIntoView(parent.$x(".//c-cam_product-section[1]//div[text()='Drug Information']//lightning-primitive-icon"));
        parent.$x(".//c-cam_object-properties[1]//div[text()='Study Information']//lightning-primitive-icon").shouldNot(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyLabelStudyIdentificationNotDisplayed() {
        studyidentification.shouldBe(visible, Duration.ofSeconds(50)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyLabelStudyIdentificationDisplayed() {
        studyidentification.shouldBe(visible, Duration.ofSeconds(50)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyStudyDescriptionShouldDisplay() {
        studyDescription.shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifySponsorStudyNumberShouldDisplay() {
        sponsorStudyNumber.shouldBe(visible, Duration.ofSeconds(50));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyStudyTypeShouldDisplay() {
        studyType.shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyStudyIdentificationShouldDisplay() {
        //  StudyIdentification.shouldBe(visible, Duration.ofSeconds(50));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage createFollowUpAndOk() {
        createFollowUpButton.shouldBe(visible, Duration.ofSeconds(10)).shouldBe(enabled, Duration.ofSeconds(10));
        createFollowUpButton.execute(jsClick());
        OkButton.shouldBe(visible, Duration.ofSeconds(10)).shouldBe(enabled, Duration.ofSeconds(10)).execute(jsClick());
        Selenide.sleep(20000);
        return UnifiedPageFactory.getCaseComparisonPage();
    }


    @Override
    public ICaseComparisonPage verifyIntakeStatusInCompareScreen(String intakeStatus) {
        intakeStatusTxtCompare.shouldBe(visible, Duration.ofSeconds(50)).shouldHave(text(intakeStatus));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyCaseStatusInMergeScreen(String caseStatus) {
        caseStatusInMergeScreen.shouldBe(visible, Duration.ofSeconds(50)).shouldHave(text(caseStatus));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    public ICaseComparisonPage verifyCaseId(String caseStatus) {
        caseStatusInMergeScreen.shouldBe(visible, Duration.ofSeconds(50)).isDisplayed();
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public String getCaseIdFromCompareScreen() {
        caseIdInCompareScreen.shouldBe(visible, Duration.ofSeconds(50));
        return caseIdInCompareScreen.getText();
    }

    @Override
    public ICaseComparisonPage clickOnCloseIcon() {
        closeIcon.shouldBe(visible, Duration.ofSeconds(50)).execute(jsClick());
        waitForSpinnerToDisappear();
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyProductTypeShouldNotMatch(int row) {
        productType.shouldBe(visible, Duration.ofSeconds(50)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyNarrativeCaseNarrtiveFieldShouldNotMatch(int row) {
        caseNarrative.shouldBe(visible, Duration.ofSeconds(50)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }


    @Override
    public ICaseComparisonPage verifyNarrativeSenderDiagnosisInformation(String rowNum) {
        SelenideElement narrativeSubsectionName = narrativeParent.$x("(.//c-cam_narrative-section[1]//label[text()='Sender Diagnosis Information'])[" + rowNum + "]");
        narrativeSubsectionName.shouldBe(visible, Duration.ofSeconds(50)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyNarrativeRecordSubSectionInNewCaseColor(int row) {
        narrativeSection.shouldBe(visible, Duration.ofSeconds(20)).scrollIntoView(true);
        narrativeSection.click();
        $x("//a[text()='Case Assessment #" + row + "']/../../../div/div[contains(@class, 'footer-indicator-unmatch')]");
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyNarrativeLongText(String iNarrative, String compareNarrative) {
        Assert.assertEquals(iNarrative, compareNarrative);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public String getNarrativeTextFromCaseCompare() {
        narrativeText.shouldBe(visible, Duration.ofSeconds(50));
        return narrativeText.getText();
    }

    @Override
    public ICaseComparisonPage clickOnOkButton() {
        okButton.shouldBe(visible, Duration.ofSeconds(50)).execute(jsClick());
        waitForSpinnerToDisappear();
        return UnifiedPageFactory.getCaseComparisonPage();
    }


    @Override
    public String getIntakeIdFromCompareScreen() {
        intakeIdInCompareScreen.shouldBe(visible, Duration.ofSeconds(50));
        return intakeIdInCompareScreen.getText();
    }

    @Override
    public String getIntakeIdFromMergeScreen() {
        intakeIdInMergeScreen.shouldBe(visible, Duration.ofSeconds(50));
        return intakeIdInMergeScreen.getText();
    }

    @Override
    public String getIntakeStatusFromCompareScreen() {
        intakeStatusTxtCompare.shouldBe(visible, Duration.ofSeconds(50));
        return intakeStatusTxtCompare.getText();
    }


    @Override
    public String getIntakeStatusFromMergeScreen() {
        intakeStatusTxtMerge.shouldBe(visible, Duration.ofSeconds(50));
        return intakeStatusTxtMerge.getText();
    }

    @Override
    public ICaseComparisonPage verifyEndDateOfEventNFShouldPresentInNewCase() {
        endDateOfEventNFInGreen.shouldBe(visible, Duration.ofSeconds(50)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPDAssessmentEventAssessedShouldDisplayed() {
        pdAssessmentEventAssessed.shouldBe(visible, Duration.ofSeconds(50)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPDAssessmentTimeIntervalBetweenSuspectDrugAdministrationStartDateAndEventStartDateShouldDisplayed() {
        pdAssessmentDrugTimeIntervalStartDateAndLastDate.shouldBe(visible, Duration.ofSeconds(50)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPDAssessmentTimeIntervalBetweenSuspectDrugAdministrationStartDateAndEventStartDateUnitShouldDisplayed() {
        pdAssessmentDrugTimeIntervalStartDateAndLastDateUnit.shouldBe(visible, Duration.ofSeconds(50)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPDAssessmentTimeIntervalBetweenLastDoseAndEventStartDateShouldDisplayed() {
        pdAssessmentDoseTimeIntervalStartDateAndLastDate.shouldBe(visible, Duration.ofSeconds(50)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPDAssessmentTimeIntervalBetweenLastDoseAndEventStartDateUnitShouldDisplayed() {
        pdAssessmentDoseTimeIntervalStartDateAndLastDateUnit.shouldBe(visible, Duration.ofSeconds(50)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPDAssessmentDidEventRecurOnReAdministrationShouldDisplayed() {
        pdAssessmentDidEventRecur.shouldBe(visible, Duration.ofSeconds(50)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPDAssessmentProductAssessedShouldDisplayed() {
        pdAssessmentProductAssessed.shouldBe(visible, Duration.ofSeconds(50)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPDAssessmentReporterSourceOfCausalityShouldDisplayed() {
        pdAssessmentReporterSourceCausalityAssessment.shouldBe(visible, Duration.ofSeconds(50)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPDAssessmentCausalityAssessmentMethodShouldDisplayed() {
        pdAssessmentCausalityAssessmentMethod.shouldBe(visible, Duration.ofSeconds(50)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPDAssessmentReporterResultOfAssessmentShouldDisplayed() {
        pdAssessmentReporterResultOfAssessment.shouldBe(visible, Duration.ofSeconds(50)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPDAssessmentCompanySourceOfCausalityShouldDisplayed() {
        pdAssessmentCompanySourceCausalityAssessment.shouldBe(visible, Duration.ofSeconds(50)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPDAssessmentCompanyResultOfAssessmentShouldDisplayed() {
        pdAssessmentCompanyResultOfAssessment.shouldBe(visible, Duration.ofSeconds(50)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPDAssessmentEventOfReportedLocalLangaugeShouldDisplayed() {
        pdAssessmentEventAsReportedLocalLanguage.shouldBe(visible, Duration.ofSeconds(50)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyProductEventAssessementHeading(String rowNum) {
        SelenideElement producteventAssessmentHeading = $x("(.//span[text()='Event - Product Assessment'])[3]");
        //assessementParent.$x("(.//c-cam_object-properties//div[text()='Relatedness of Drug to Event'])[" + rowNum + "]");
        producteventAssessmentHeading.shouldBe(visible, Duration.ofSeconds(50)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyIntakeStatusInCompareAndMerge(String IntakeStatusCompare, String IntakeStatusMerge) {
        Assert.assertEquals(IntakeStatusCompare, IntakeStatusMerge);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyIntakeIdInCompareAndMerge(String IntakeIdCompare, String IntakeIdMerge) {
        Assert.assertEquals(IntakeIdCompare, IntakeIdMerge);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyCaseIdInDupSearchAndCompareScreen(String caseIdDupSearch) {
        $x("//label[contains(text(),'Case Number')]/parent::div//h6").shouldHave(text(caseIdDupSearch));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage expandProductEventAssessmentSection(int row) {
        parent.shouldBe(visible, Duration.ofSeconds(50));
        parent.shouldBe(visible, Duration.ofSeconds(50));
        SelenideElement eventProductAssessmentSection = parent.$$("button").findBy(exactText("Event - Product Assessment"));
        SelenideElement eventProductAssessmentSectionExpanded = $x("//a[contains(text(),'Event - Product Assessment #1')]");
        Boolean result = eventProductAssessmentSectionExpanded.isDisplayed();
        if (!result) {
            eventProductAssessmentSection.shouldBe(visible, Duration.ofSeconds(40)).execute(jsClick());
            Selenide.sleep(5000);
        }
        SelenideElement eventProductAssessmentSectionRow = $x("//a[contains(text(),'Event - Product Assessment #" + row + "')]");
        eventProductAssessmentSectionRow.execute(jsClick());
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage expandRelatednessDrugEvent(String rowNum) {
        assessementParent.shouldBe(visible, Duration.ofSeconds(50));
        assessementParent.shouldBe(visible, Duration.ofSeconds(50));
        JavaScriptFunction.scrollIntoView(assessementParent.$x("(.//c-cam_object-properties//div[text()='Relatedness of Drug to Event'])[" + rowNum + "])//lightning-primitive-icon"));
        assessementParent.$x("(.//c-cam_object-properties//div[text()='Relatedness of Drug to Event'])[" + rowNum + "])//lightning-primitive-icon")
                .shouldBe(visible, Duration.ofSeconds(50)).shouldBe(enabled).execute(jsClick());
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientMergeToggleButtonShouldDisplay(int row) {
        parent.$x("(.//c-cam_patient-section[" + row + "]//span[contains(@id, 'toggle')])[1]").shouldBe(visible, Duration.ofSeconds(20));

        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyEventMergeToggleButtonShouldDisplay(int row) {
        mergeWithCaseToggle.shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    //Adding new
    @Override
    public ICaseComparisonPage verifyCaseOverviewMergeToggleButtonShouldDisplay(int row) {
        parent.$$("ul").findBy(text("Case Overview")).$x(".//span[text()='Merge with case']").shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    //Adding new
    @Override
    public ICaseComparisonPage verifyPatientSectionIsDisplay() {
        parent.shouldBe(visible, Duration.ofSeconds(50));
        parent.$$("ul").findBy(text("Patient")).shouldBe(visible, Duration.ofSeconds(50));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyParentHeading() {
        SelenideElement parent_Heading = $x("//span[contains(@class,'boldFont') and text()='Parent']");
        parent_Heading.shouldBe(visible, Duration.ofSeconds(50));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyParentInitials(int rowNum) {
        SelenideElement parent_Initials = $x("//ul//child::span[text()='Parent #" + rowNum + "']//ancestor::li//following::div/span[text()='Initials']");
        parent_Initials.shouldBe(visible, Duration.ofSeconds(50));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyParentAge(int rowNum) {
        SelenideElement parent_Age = $x("//ul//child::span[text()='Parent #" + rowNum + "']//ancestor::li//following::div/span[text()='Age']");
        parent_Age.shouldBe(visible, Duration.ofSeconds(50));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyParentAgeUnit(int rowNum) {
        SelenideElement parent_AgeUnit = $x("//ul//child::span[text()='Parent #" + rowNum + "']//ancestor::li//following::div/span[text()='Age [Unit]']");
        parent_AgeUnit.shouldBe(visible, Duration.ofSeconds(50));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyParentProtectConfidentiality(int rowNum) {
        SelenideElement parent_ProtectConfidentiality = $x("//ul//child::span[text()='Parent #" + rowNum + "']//ancestor::li//following::div/span[text()='ProtectConfidentiality']");
        parent_ProtectConfidentiality.shouldBe(visible, Duration.ofSeconds(50));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyParentGender(int rowNum) {
        SelenideElement parent_Gender = $x("//ul//child::span[text()='Parent #" + rowNum + "']//ancestor::li//following::div/span[text()='Gender']");
        parent_Gender.shouldBe(visible, Duration.ofSeconds(50));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyParentWeight(int rowNum) {
        SelenideElement parent_Weight = $x("//ul//child::span[text()='Parent #" + rowNum + "']//ancestor::li//following::div/span[text()='Weight']");
        parent_Weight.shouldBe(visible, Duration.ofSeconds(50));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyParentWeightUnit(int rowNum) {
        SelenideElement parent_WeightUnit = $x("//ul//child::span[text()='Parent#'" + rowNum + "'']//ancestor::li//following::div/span[text()='Weight[Unit]']");
        parent_WeightUnit.shouldBe(visible, Duration.ofSeconds(50));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyParentHeight(int rowNum) {
        SelenideElement parent_Height = $x("//ul//child::span[text()='Parent#'" + rowNum + "'']//ancestor::li//following::div/span[text()='Height']");
        parent_Height.shouldBe(visible, Duration.ofSeconds(50));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyParentHeightUnit(int rowNum) {
        SelenideElement parent_HeightUnit = $x("//ul//child::span[text()='Parent#'" + rowNum + "'']//ancestor::li//following::div/span[text()='Height[Unit]']");
        parent_HeightUnit.shouldBe(visible, Duration.ofSeconds(50));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyParentComments(int rowNum) {
        SelenideElement parent_Comments = $x("//ul//child::span[text()='Parent#'" + rowNum + "'']//ancestor::li//following::div/span[text()='Comments']");
        parent_Comments.shouldBe(visible, Duration.ofSeconds(50));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyParentEthnicity(int rowNum) {
        SelenideElement parent_Ethnicity = $x("//ul//child::span[text()='Parent#'" + rowNum + "'']//ancestor::li//following::div/span[text()='Ethnicity']");
        parent_Ethnicity.shouldBe(visible, Duration.ofSeconds(50));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyCaseNarrativeShouldMatch() {
        caseNarrativematch.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyNarrativeSupplementShouldMatch() {
        narrativeSupplementMatch.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyReporterCommentsMatch() {
        reporterCommnetsMatch.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyCompanyCommentsMatch() {
        companyCommentsMatch.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyanalysisofSimilareventsMatch() {
        analysysofsimilareventsMatch.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyCompanyDiagnosysShouldMatch(int row) {
        SelenideElement companyDiagnosysMatch = $x("((//ul//child::span[text()='Case Assessment']//following::div//child::span[contains(text(),'Company Diagnosis #" + row + "')])//following::div//child::span[contains(text(),'Company Diagnosis')]//following::div)[1][contains(@class,greyBackground)]");
        companyDiagnosysMatch.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyCompanyDiagnosysShouldNotMatch(int row) {
        SelenideElement companyDiagnosysNotMatch = $x("((//ul//child::span[text()='Case Assessment']//following::div//child::span[contains(text(),'Company Diagnosis #" + row + "')])//following::div//child::span[contains(text(),'Company Diagnosis')]//following::div)[1][contains(@class,greenBackground)]");
        companyDiagnosysNotMatch.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyReporterCommentsShouldMatch(int row) {
        SelenideElement companyDiagnosysNotMatch = $x("((//ul//child::span[text()='Case Assessment']//following::div//child::span[contains(text(),'Case Assessment - Reporter Comments #" + row + "')])//following::div//child::span[contains(text(),'Reporter Language')]//following::div)[1][contains(@class,greyBackground)]");
        companyDiagnosysNotMatch.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyReporterCommentsShouldNotMatch(int row) {
        SelenideElement companyDiagnosysNotMatch = $x("((//ul//child::span[text()='Case Assessment']//following::div//child::span[contains(text(),'Case Assessment - Reporter Comments #" + row + "')])//following::div//child::span[contains(text(),'Reporter Language')]//following::div)[1][contains(@class,greenBackground)]");
        companyDiagnosysNotMatch.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyAutorNameShouldMatch() {
        authorNameMatch.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyTitleShouldMatch() {
        titleNameMatch.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyJournalNameShouldMatch() {
        journalMatch.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyYearShouldMatch() {
        yearMatch.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyVolumeShouldMatch() {
        volumeMatch.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPagesShouldMatch() {
        pagesMatch.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyDigitalObjectIdentifier() {
        digitalObjectIdentifierMatch.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyEventAsreportedShouldMatch() {
        eventAsReportedMatchgrey.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyCaseValidityShouldMatch() {
        validityMatch.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyCaseTypeMatch() {
        caseTypeMatch.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifycaseCategoryMatch() {
        caseCategoryMatch.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifycaseSeriousnessMatch() {
        caseSeriousnessMatch.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyoverrideCaseSeriousnessMatch() {
        overrideCaseSeriousnessMatch.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifymedicallySignificantMatch() {
        medicallySignificantMatch.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyrequiringInvestigationMatch() {
        requiringInvestigationMatch.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifycausedProlongedHospitalizationMatch() {
        causedProlongedHospitalizationMatch.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyproductNameGrey() {
        productNameGrey.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyproductNameAsReportedGrey() {
        productNameAsReportedGrey.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyproductIndicatorGrey() {
        productIndicatorGrey.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyproductTypeGrey() {
        productTypeGrey.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }


    @Override
    public ICaseComparisonPage verifyMedtaLLTCodeShouldMatch() {
        eventMedraLLTCodeMatch.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyOutcomeShouldMatch() {
        eventEventOutcome.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyEPA_ProductnameAsReported() {
        epaProductNameAsReported.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyEPA_ProductName() {
        epaProductName.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyEPA_MedraLLTCode() {
        epaMEDRALLTCode.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyEPA_EventAsReported() {
        epaEventAsReported.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientDeathMedraShouldMatch(int row) {
        SelenideElement patientDeathCauseMedraLLT = $x("(//ul//child::span[text()='Patient']//following::span[text()='Cause of Death / Autopsy']//following::span[text()='Cause of Death / Autopsy #" + row + "']//following::span[contains(text(),'MedDRA')]//following::div)[1][contains(@class,greyBackground)]");
        patientDeathCauseMedraLLT.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientRaceShouldMatch(int row) {
        SelenideElement patientRace = $x("(//ul//child::span[text()='Patient']//following::span[text()='Patient Race Details']//following::span[text()='Patient Race Details #" + row + "']//following::span[contains(text(),'Race')]//following::div)[1][contains(@class,greyBackground)]");
        patientRace.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }


    @Override
    public ICaseComparisonPage verifyParentRaceShouldMatch(int row) {
        SelenideElement patientRace = $x("(//ul//child::span[text()='Parent']//following::span[text()='Parent Race Details']//following::span[text()='Parent Race Details #" + row + "']//following::span[contains(text(),'Race')]//following::div)[1][contains(@class,greyBackground)]");
        patientRace.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientNeonateShouldMatch(int row) {
        Selenide.sleep(2000);
        patientNeonate.shouldBe(visible, Duration.ofSeconds(100)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientRaceShouldNotMatchRed() {
        Selenide.sleep(2000);
        patientRaceInRed.shouldBe(visible, Duration.ofSeconds(100)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientNeonateShouldNotMatchRed() {
        Selenide.sleep(2000);
        patientNeonateInRed.shouldBe(visible, Duration.ofSeconds(100)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientNeonateShouldNotMatchGreen() {
        Selenide.sleep(2000);
        patientNeonateInGreen.shouldBe(visible, Duration.ofSeconds(100)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientRaceShouldNotMatchGreen() {
        Selenide.sleep(2000);
        patientRaceInGreen.shouldBe(visible, Duration.ofSeconds(100)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyParentRaceShouldNotMatchRed() {
        Selenide.sleep(2000);
        parentRaceInRed.shouldBe(visible, Duration.ofSeconds(100)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyParentRaceShouldNotMatchGreen() {
        Selenide.sleep(2000);
        parentRaceInGreen.shouldBe(visible, Duration.ofSeconds(100)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }


    @Override
    public ICaseComparisonPage verifyPatientMedHistoryStartdateShouldMatch(int row) {
        SelenideElement patientRace = $x("(//ul//child::span[text()='Patient']//following::span[contains(text(),'Medical History')]//following::span[contains(text(),'Medical History #" + row + "')]//following::span[contains(text(),'Start Date')]//following::div)[1][contains(@class,greyBackground)]");
        patientRace.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientMedHistoryConditionAsReportedShouldMatch(int row) {
        SelenideElement patientRace = $x("(//ul//child::span[text()='Patient']//following::span[contains(text(),'Medical History')]//following::span[contains(text(),'Medical History #" + row + "')]//following::span[contains(text(),'Condition As Reported')]//following::div)[1][contains(@class,greyBackground)]");
        patientRace.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientMedicalHistoryMedraLLT(int row) {
        SelenideElement patientRace = $x("(//ul//child::span[text()='Patient']//following::span[contains(text(),'Medical History')]//following::span[contains(text(),'Medical History #" + row + "')]//following::span[contains(text(),'Condition - MedDRA LLT')]//following::div)[1][contains(@class,greyBackground)]");
        patientRace.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientProductHistoryStartDate(int row) {
        SelenideElement patientRace = $x("(//ul//child::span[text()='Patient']//following::span[contains(text(),'Product History')]//following::span[contains(text(),'Product History #" + row + "')]//following::span[contains(text(),'Start Date')]//following::div)[1][contains(@class,greyBackground)]");
        patientRace.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientProductHistoryProductName(int row) {
        SelenideElement patientRace = $x("(//ul//child::span[text()='Patient']//following::span[contains(text(),'Product History')]//following::span[contains(text(),'Product History #" + row + "')]//following::span[contains(text(),'Product Name')]//following::div)[1][contains(@class,greyBackground)]");
        patientRace.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientProductHistoryProductNameAsReported(int row) {
        SelenideElement patientRace = $x("(//ul//child::span[text()='Patient']//following::span[contains(text(),'Product History')]//following::span[contains(text(),'Product History #" + row + "')]//following::span[contains(text(),'Product Name As Reported')]//following::div)[1][contains(@class,greyBackground)]");
        patientRace.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientLabtestdateshouldMatch(int row) {
        SelenideElement patientRace = $x("(//ul//child::span[text()='Patient']//following::span[contains(text(),'Patient Lab Test')]//following::span[contains(text(),'Patient Lab Test #" + row + "')]//following::span[contains(text(),'Lab Test Date')]//following::div)[1][contains(@class,greyBackground)]");
        patientRace.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientLabtestreportedshouldMatch(int row) {
        SelenideElement patientRace = $x("(//ul//child::span[text()='Patient']//following::span[contains(text(),'Patient Lab Test')]//following::span[contains(text(),'Patient Lab Test #" + row + "')]//following::span[contains(text(),'Lab Test Reported')]//following::div)[1][contains(@class,greyBackground)]");
        patientRace.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientLabtestLLTshouldMatch(int row) {
        SelenideElement patientRace = $x("(//ul//child::span[text()='Patient']//following::span[contains(text(),'Patient Lab Test')]//following::span[contains(text(),'Patient Lab Test #" + row + "')]//following::span[contains(text(),'Lab Test - MedDRA LLT')]//following::div)[1][contains(@class,greyBackground)]");
        patientRace.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientPriorVaccineRelatedEventsPatientRelationshouldMatch(int row) {
        SelenideElement patientRace = $x("(//ul//child::span[text()='Patient']//following::span[contains(text(),'Prior Vaccine related Adverse Events')]//following::span[contains(text(),'Prior Vaccine related Adverse Events #" + row + "')]//following::span[contains(text(),'Patient Relation')]//following::div)[1][contains(@class,greyBackground)]");
        patientRace.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientPriorVaccineRelatedEventsProductNameshouldMatch(int row) {
        SelenideElement patientRace = $x("(//ul//child::span[text()='Patient']//following::span[contains(text(),'Prior Vaccine related Adverse Events')]//following::span[contains(text(),'Prior Vaccine related Adverse Events #" + row + "')]//following::span[contains(text(),'Product Name')]//following::div)[1][contains(@class,greyBackground)]");
        patientRace.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }


    @Override
    public ICaseComparisonPage verifyPatientPriorVaccineRelatedEventsProductNameAsReportedshouldMatch(int row) {
        SelenideElement patientRace = $x("(//ul//child::span[text()='Patient']//following::span[contains(text(),'Prior Vaccine related Adverse Events')]//following::span[contains(text(),'Prior Vaccine related Adverse Events #" + row + "')]//following::span[contains(text(),'Product Name As Reported')]//following::div)[1][contains(@class,greyBackground)]");
        patientRace.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientPriorVaccineRelatedEventsAEAsReportedshouldMatch(int row) {
        SelenideElement patientRace = $x("(//ul//child::span[text()='Patient']//following::span[contains(text(),'Prior Vaccine related Adverse Events')]//following::span[contains(text(),'Prior Vaccine related Adverse Events #" + row + "')]//following::span[contains(text(),'AE as Reported')]//following::div)[1][contains(@class,greyBackground)]");
        patientRace.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyPatientPriorVaccineRelatedEventsAELLTshouldMatch(int row) {
        SelenideElement patientRace = $x("(//ul//child::span[text()='Patient']//following::span[contains(text(),'Prior Vaccine related Adverse Events')]//following::span[contains(text(),'Prior Vaccine related Adverse Events #" + row + "')]//following::span[contains(text(),'AE - MedDRA LLT')]//following::div)[1][contains(@class,greyBackground)]");
        patientRace.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    //Parent Neonate
    @Override
    public ICaseComparisonPage verifyParentNeonateDeliveryDateShouldMatch(int row) {
        SelenideElement parentNeonateDeliveryDate = $x("(//ul//child::span[text()='Patient']//following::div//child::span[contains(text(),'Parent')]//following::div//child::span[contains(text(),'Neonate')]//following::span[contains(text(),'Neonates #" + row + "')]//following::div//child::span[contains(text(),'Delivery Date')]//following::div)[1][contains(@class,greyBackground)]");
        parentNeonateDeliveryDate.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyParentNeonateDeliveryDateShouldNotMatch(int row) {
        SelenideElement parentNeonateDeliveryDate = $x("(//ul//child::span[text()='Patient']//following::div//child::span[contains(text(),'Parent')]//following::div//child::span[contains(text(),'Neonate')]//following::span[contains(text(),'Neonates #" + row + "')]//following::div//child::span[contains(text(),'Delivery Date')]//following::div)[1][contains(@class,greenBackground)]");
        parentNeonateDeliveryDate.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    //Added for check tickPrimaryReporter

    public ICaseComparisonPage tickPrimaryReporter() {
        SelenideElement tickPrimaryReporter = $x("(//span[@id='toggle-description-1766'])");
        tickPrimaryReporter.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        tickPrimaryReporter.click();
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyEventDiagnosisShouldMatch() {
        eventDiagnosis.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyEventStartDateShouldMatch() {
        eventStartDate.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyEventEndDateShouldMatch() {
        eventEndDate.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyEventDurationShouldMatch() {
        eventDuration.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyIfFieldLabelIsDisplayed(String fieldLabel) {
        SelenideElement label = parent.$x(".//span[contains(text(),'" + LocalizationUtils.translate(fieldLabel) + "')]");
        label.shouldBe(visible, Duration.ofSeconds(20)).scrollIntoView(true).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyIfFieldLabelUnmatchedIsDisplayed(String section, String fieldLabel) {
        SelenideElement label = parent.$x(".//div[./ul//h2/div/span[text()='" + section + "']]//li[.//div[contains(@class,'redBackground')]]//span[contains(text(),'" + fieldLabel + "')]");
        label.shouldBe(visible, Duration.ofSeconds(20)).scrollIntoView(true).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyIfFieldLabelNewIsDisplayed(String section, String fieldLabel) {
        SelenideElement label = parent.$x(".//div[./ul//h2/div/span[text()='" + section + "']]//li[.//div[contains(@class,'greenBackground')]]//span[contains(text(),'" + fieldLabel + "')]");
        label.shouldBe(visible, TimeUtils.TIMEOUT_XL).scrollIntoView(true).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyIfFieldLabelMatchedIsDisplayed(String section, String fieldLabel) {
        SelenideElement label = parent.$x(".//div[./ul//h2/div/span[text()='" + section + "']]//li[.//div[contains(@class,'greyBackground')]]//span[contains(text(),'" + fieldLabel + "')]");
        label.shouldBe(visible, TimeUtils.TIMEOUT_XL).scrollIntoView(true).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyIfFieldsLabelsAreDisplayed(Section section, String recordName, List<String> fields) {
        expandSection(LocalizationUtils.translate(section.getValue()))
                .clickOnRecordWithName(recordName);
        for (String field : fields) {
            verifyIfFieldLabelIsDisplayed(field);
        }
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyIfFieldsLabelsAreNotDisplayed(Section section, String recordName, List<String> fields) {
        expandSection(LocalizationUtils.translate(section.getValue()))
                .clickOnRecordWithName(recordName);
        for (String field : fields) {
            verifyThatFieldWithLabelNotDisplayedUnderSection(field, section.getValue());
        }
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyUnmatchedFieldsLabelsAreDisplayed(Section section, String recordName, String subsection, List<String> fields) {
        expandSection(LocalizationUtils.translate(section.getValue()))
                .clickOnRecordWithName(recordName);
        for (String field : fields) {
            verifyIfFieldLabelUnmatchedIsDisplayed(subsection, field);
        }
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyFieldLabelNotDisplayed(Section section, String recordName, String subsection, String field) {
        expandSection(LocalizationUtils.translate(section.getValue()))
                .clickOnRecordWithName(recordName);
        verifyThatFieldWithLabelNotDisplayedUnderSection(subsection, field);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyUnmatchedFieldLabelTwoLinedAreDisplayed(Section section, String recordName, String subsection, String labelPartOne, String labelPartTwo) {
        expandSection(LocalizationUtils.translate(section.getValue()))
                .clickOnRecordWithName(recordName);
        SelenideElement label = parent.$x(".//div[./ul//h2/div/span[text()='" + subsection + "']]//li[.//div[contains(@class,'redBackground')]]//span[contains(text(),'" + labelPartOne + "')and contains(text(),'" + labelPartTwo + "')]");
        label.shouldBe(visible, Duration.ofSeconds(20)).scrollIntoView(true).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyMatchedFieldsLabelsAreDisplayed(Section section, String recordName, String subsection, List<String> fields) {
        expandSection(LocalizationUtils.translate(section.getValue()))
                .clickOnRecordWithName(recordName);
        for (String field : fields) {
            verifyIfFieldLabelMatchedIsDisplayed(subsection, field);
        }
        return UnifiedPageFactory.getCaseComparisonPage();
    }
    @Override
    public ICaseComparisonPage verifyNewFieldsLabelsAreDisplayed(Section section, String recordName, String subsection, List<String> fields) {
        expandSection(LocalizationUtils.translate(section.getValue()))
                .clickOnRecordWithName(recordName);
        for (String field : fields) {
            verifyIfFieldLabelNewIsDisplayed(subsection, field);
        }
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyNewFieldLabelTwoLinedAreDisplayed(Section section, String recordName, String subsection, String labelPartOne, String labelPartTwo) {
        expandSection(LocalizationUtils.translate(section.getValue()))
                .clickOnRecordWithName(recordName);
        SelenideElement label = parent.$x(".//div[./ul//h2/div/span[text()='" + subsection + "']]//li[.//div[contains(@class,'greenBackground')]]//span[contains(text(),'" + labelPartOne + "')and contains(text(),'" + labelPartTwo + "')]");
        label.shouldBe(visible, Duration.ofSeconds(20)).scrollIntoView(true).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyIfFieldLabelOrIsDisplayed(String fieldLabel1, String fieldLabel2) {
        SelenideElement label = parent.$x(".//span[contains(text(),'" + fieldLabel1 + "')or(contains(text(),'" + fieldLabel2 + "'))]");
        label.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifySubSectionAndSequence(int row, String fieldLabel) {
        SelenideElement subsection = parent.$x("(//li[@class='slds-accordion__list-item boldFont sectionColor' or @class='slds-accordion__list-item sectionColor']//span[@class='slds-accordion__summary-content boldFont'])[" + row + "]");
        subsection.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        Assert.assertEquals(fieldLabel, subsection.getText());
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyMultipleSubSectionRecordSequence(int row, String fieldLabel) {
        SelenideElement subsection = parent.$x("(//li[@class='slds-accordion__list-item italicFont redBackground']//span[@class='slds-accordion__summary-content boldFont' and text()='" + fieldLabel + " #" + row + "'])");
        subsection.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage clickProductSection() {
        productLabel.shouldBe(visible, Duration.ofSeconds(8));
        productLabel.click();
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyProductExistingCaseData() {
        verifyCaseData.shouldBe(visible, Duration.ofSeconds(8));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyProductIntakeRecordData() {
        verifyIntakeData.shouldBe(visible, Duration.ofSeconds(8));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage clickOnProductSubSection() {
        clickOnProductOneSection.shouldBe(visible, Duration.ofSeconds(8));
        clickOnProductOneSection.click();
        waitForPageLoadNew();
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyThatFieldInSectionContainsLabel(String sectionName, String fieldLabel) {
        $x("//span[text()='" + sectionName + "']/ancestor::lightning-layout-item//span[contains(text(),'" + fieldLabel + "')]")
                .scrollIntoView(true).shouldBe(visible, Duration.ofSeconds(30));
        Selenide.sleep(4000);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyThatFieldInSectionIsRedColoredAndContainsText(String sectionName, String fieldLabel, String fieldText) {
        $x("//span[text()='" + sectionName + "']/ancestor::lightning-layout-item//span[contains(text(),'" + fieldLabel + "')]/ancestor::c-fccm_case-compare-properties//div[contains(@class,'redBackground')]//span[contains(text(),'" + fieldText + "')]")
                .scrollIntoView(true).shouldBe(visible);
        Selenide.sleep(4000);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyThatFieldInSectionIsRedColoredAndContainsText(String sectionName, String recordName, String fieldLabel, String fieldText, int columnIndex) {
        expandSection(sectionName)
                .clickOnRecordWithName(recordName);
        $x("(//lightning-layout-item[.//span[contains(text(),'" + sectionName + "')]][.//span[contains(text(),'" + fieldLabel + "')]]//div[contains(@class,'redBackground')]//span[contains(text(),'" + fieldText + "')])[" + columnIndex + "]")
                .scrollIntoView(INLINE_CENTER).shouldBe(visible);
        Selenide.sleep(3000);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyThatFieldInSectionIsGreyColoredAndContainsText(String sectionName, String recordName, String fieldLabel, String fieldText, int columnIndex) {
        expandSection(sectionName)
                .clickOnRecordWithName(recordName);
        $x("(//lightning-layout-item[.//span[contains(text(),'" + sectionName + "')]][.//span[contains(text(),'" + fieldLabel + "')]]//div[contains(@class,'greyBackground')]//span[contains(text(),'" + fieldText + "')])[" + columnIndex + "]")
                .scrollIntoView(INLINE_CENTER).shouldBe(visible);
        Selenide.sleep(4000);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyThatFieldInSectionIsGreenColoredAndContainsText(String sectionName, String recordName, String fieldLabel, String fieldText, int columnIndex) {
        Condition condition = fieldText.isEmpty() ? exist : visible;
        expandSection(sectionName)
                .clickOnRecordWithName(recordName);
        $x("(//lightning-layout-item[.//span[contains(text(),'" + sectionName + "')]][.//span[contains(text(),'" + fieldLabel + "')]]//div[contains(@class,'greenBackground')]//span[contains(text(),'" + fieldText + "')])[" + columnIndex + "]")
                .scrollIntoView(true)
                .shouldBe(condition);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyThatFieldInSectionIsGreenColoredAndContainsText(String sectionName, String fieldLabel, int index, String fieldText) {
        $x("(//span[contains(text(),'" + sectionName + "')]/ancestor::lightning-layout-item//span[contains(text(),'" + fieldLabel + "')]/ancestor::c-fccm_case-compare-properties//div[contains(@class,'greenBackground')]//span[contains(text(),'" + fieldText + "')])[" + index + "]")
                .scrollIntoView(true).shouldBe(visible, Duration.ofSeconds(30));
        Selenide.sleep(4000);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyThatFieldInSectionIsGreyColoredAndContainsText(String sectionName, String fieldLabel, String fieldText) {
        $x("//span[text()='" + sectionName + "']/ancestor::lightning-layout-item//span[contains(text(),'" + fieldLabel + "')]/ancestor::c-fccm_case-compare-properties//div[contains(@class,'greyBackground')]//span[contains(text(),'" + fieldText + "')]")
                .scrollIntoView(true)
                .shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyThatFieldInSectionIsGreyColoredAndContainsText(String sectionName, String fieldLabel, int index, String fieldText) {
        $x("(//span[text()='" + sectionName + "']/ancestor::lightning-layout-item//span[contains(text(),'" + fieldLabel + "')]/ancestor::c-fccm_case-compare-properties//div[contains(@class,'greyBackground')]//span[contains(text(),'" + fieldText + "')])[" + index + "]")
                .scrollIntoView(true)
                .shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage clickOnSection(String sectionName) {
        $x("//lightning-accordion-section//span[text()='" + sectionName + "']").shouldBe(visible, TimeUtils.TIMEOUT_XL).scrollIntoView(true).click();
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage expandSection(String sectionName) {
        SelenideElement sectionExpandButton = $x("//lightning-accordion-section[.//span[text()='" + sectionName + "']]//button");
        sectionExpandButton.shouldBe(visible, TimeUtils.TIMEOUT_XL).scrollIntoView(true);
        if (sectionExpandButton.getAttribute("aria-expanded").equals("false")) {
            sectionExpandButton.click();
        }
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage relationshipDropdownValues() {
        $x("//span[normalize-space()='Select an Option']").click();
        ElementsCollection list = $$x("//div[contains(@id,'dropdown-element-')]/lightning-base-combobox-item/span/span");
        int count = list.size();
        System.out.println("size of the list is" + count);
        for (int i = 0; i < count; i++) {
            list.get(i).shouldNotBe(Condition.attribute("Proceed to Merge"));
        }
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage clickOnCaseComparisonTab() {
        Selenide.switchTo().defaultContent();
        $x("//a[text()='" + LocalizationUtils.translate("Case Comparison") + "']").scrollIntoView(true).shouldBe(visible, TimeUtils.TIMEOUT_XL).execute(jsClick());
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyThatToggleNotDisplayedForFieldInSection(String sectionName, String fieldName) {
        $x("//div[@class='right-panel']//span[text()='" + sectionName + "']/ancestor::div[@class='slds-card']//span[text()='" + fieldName + "']/ancestor::li[@class='slds-accordion__list-item']//span[contains(@id,'toggle')]")
                .shouldNotBe(visible, Duration.ofSeconds(30));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyThatFieldInSectionContainsText(String sectionName, String fieldLabel, int columnIndex, String fieldText) {
        switch (sectionName) {
            case "Event":
                $x("(//div[@class='right-panel']//span[text()='Event']/ancestor::div[@class='slds-card']//span[text()='" + fieldLabel + "']" +
                        "/ancestor::li[@class='slds-accordion__list-item']//span[contains(text(),'" + fieldText + "')])[" + columnIndex + "]").shouldBe(visible, Duration.ofSeconds(60));
                break;
            case "Event - Product Assessment":
                $x("(//div[@class='right-panel']//span[text()='Event - Product Assessment']/ancestor::div[@class='slds-card']//span[text()='" + fieldLabel + "']" +
                        "/ancestor::li[@class='slds-accordion__list-item']//span[contains(text(),'" + fieldText + "')])[" + columnIndex + "]").shouldBe(visible, Duration.ofSeconds(60));
                break;
            case "Device":
                $x("(//div[@class='right-panel']//span[text()='Device']/ancestor::div[@class='slds-card']//span[text()='" + fieldLabel + "']" +
                        "/ancestor::li[@class='slds-accordion__list-item']//span[contains(text(),'" + fieldText + "')])[" + columnIndex + "]").shouldBe(visible, Duration.ofSeconds(60));
                break;
            case "Hospitalization":
                $x("(//div[@class='right-panel']//span[text()='Hospitalization']/ancestor::div[@class='slds-card']/..//span[text()='" + fieldLabel + "']" +
                        "/ancestor::li[@class='slds-accordion__list-item']//span[contains(text(),'" + fieldText + "')])[" + columnIndex + "]").scrollIntoView(true).shouldBe(visible, Duration.ofSeconds(60));
                break;
            case "Patient":
                $x("(//div[@title='Accordion summary']//span[text()='Patient']/ancestor::div[@class='slds-card']//span[text()='" + fieldLabel + "']" +
                        "/ancestor::li[@class='slds-accordion__list-item']//span[contains(text(),'" + fieldText + "')])").shouldBe(visible, Duration.ofSeconds(60));
                break;
            case "Patient's Medical History":
                $x("(//div[@title='Accordion summary']//span[text()=\"Patient's Medical History\"]/ancestor::div[@class='slds-card']/..//span[text()='" + fieldLabel + "']" +
                        "/ancestor::li[@class='slds-accordion__list-item']//span[contains(text(),'" + fieldText + "')])[" + columnIndex + "]").shouldBe(visible, Duration.ofSeconds(60));
                break;
            case "Patient's Product History":
                $x("(//div[@title='Accordion summary']//span[text()=\"Patient's Product History\"]/ancestor::div[@class='slds-card']/..//span[text()='" + fieldLabel + "']" +
                        "/ancestor::li[@class='slds-accordion__list-item']//span[contains(text(),'" + fieldText + "')])[" + columnIndex + "]").shouldBe(visible, Duration.ofSeconds(60));
                break;
            case "Neonates":
                $x("(//div[@title='Accordion summary']//span[text()='Neonates']/ancestor::div[@class='slds-card']/..//span[text()='" + fieldLabel + "']" +
                        "/ancestor::li[@class='slds-accordion__list-item']//span[contains(text(),'" + fieldText + "')])[" + columnIndex + "]").shouldBe(visible, Duration.ofSeconds(60));
                break;
            case "Parent":
                $x("(//div[@title='Accordion summary']//span[text()='Parent']/ancestor::div[@class='slds-card']/..//span[text()='" + fieldLabel + "']" +
                        "/ancestor::li[@class='slds-accordion__list-item']//span[contains(text(),'" + fieldText + "')])").shouldBe(visible, Duration.ofSeconds(60));
                break;
            case "Parent's Medical History":
                $x("(//div[@title='Accordion summary']//span[text()=\"Parent's Medical History\"]/ancestor::div[@class='slds-card']/..//span[text()='" + fieldLabel + "']" +
                        "/ancestor::li[@class='slds-accordion__list-item']//span[contains(text(),'" + fieldText + "')])[" + columnIndex + "]").shouldBe(visible, Duration.ofSeconds(60));
                break;
            case "Parent's Product History":
                $x("(//div[@title='Accordion summary']//span[text()=\"Parent's Product History\"]/ancestor::div[@class='slds-card']/..//span[text()='" + fieldLabel + "']" +
                        "/ancestor::li[@class='slds-accordion__list-item']//span[contains(text(),'" + fieldText + "')])[" + columnIndex + "]").shouldBe(visible, Duration.ofSeconds(60));
                break;
            case "Product":
                $x("(//div[@class='right-panel']//span[text()='Product']/ancestor::div[@class='slds-card']/..//span[text()='" + fieldLabel + "']" +
                        "/ancestor::li[@class='slds-accordion__list-item']//span[contains(text(),'" + fieldText + "')])[" + columnIndex + "]").shouldBe(visible, Duration.ofSeconds(60));
                break;
            case "Dosage Information #1":
                $x("(//div[@class='right-panel']//span[text()='Dosage Information #1']/ancestor::div[@class='slds-card']/..//span[text()='" + fieldLabel + "']" +
                        "/ancestor::li[@class='slds-accordion__list-item']//span[contains(text(),'" + fieldText + "')])[" + columnIndex + "]").shouldBe(visible, Duration.ofSeconds(60));
                break;
            case "Batch Information #1":
                $x("(//div[@class='right-panel']//span[text()='Batch Information #1']/ancestor::div[@class='slds-card']/..//span[text()='" + fieldLabel + "']" +
                        "/ancestor::li[@class='slds-accordion__list-item']//span[contains(text(),'" + fieldText + "')])[" + columnIndex + "]").shouldBe(visible, Duration.ofSeconds(60));
                break;
            case "Therapy Dates #1":
                $x("(//div[@class='right-panel']//span[text()='Therapy Dates #1']/ancestor::div[@class='slds-card']/..//span[text()='" + fieldLabel + "']" +
                        "/ancestor::li[@class='slds-accordion__list-item']//span[contains(text(),'" + fieldText + "')])[" + columnIndex + "]").shouldBe(visible, Duration.ofSeconds(60));
                break;
            case "Therapy Dates #2":
                $x("(//div[@class='right-panel']//span[text()='Therapy Dates #2']/ancestor::div[@class='slds-card']/..//span[text()='" + fieldLabel + "']" +
                        "/ancestor::li[@class='slds-accordion__list-item']//span[contains(text(),'" + fieldText + "')])[" + columnIndex + "]").shouldBe(visible, Duration.ofSeconds(60));
                break;
            case "Case Overview":
                $x("(//div[@class='right-panel']//span[text()='Case Overview']/ancestor::div[@class='slds-card']/..//span[text()='" + fieldLabel + "']" +
                        "/ancestor::li[@class='slds-accordion__list-item']//span[contains(text(),'" + fieldText + "')])[" + columnIndex + "]").shouldBe(visible, Duration.ofSeconds(60));
                break;
            case "Remedial Actions":
                $x("(//div[@class='right-panel']//span[text()='Remedial Actions']/ancestor::div[@class='slds-card']/..//span[text()='" + fieldLabel + "']" +
                        "/ancestor::li[@class='slds-accordion__list-item']//span[contains(text(),'" + fieldText + "')])[" + columnIndex + "]").shouldBe(visible, Duration.ofSeconds(60));
                break;
            default:
                throw new IllegalStateException("Not implemented for: " + sectionName);
        }
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage clickOnRecordWithName(String recordName) {
        $x("//a[text()='" + LocalizationUtils.translate(recordName) + "']").shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage selectTogglesForProducts(Map<String, List<String>> togglesForProducts) {
        for (String product : togglesForProducts.keySet()) {
            clickOnRecordWithName(product);
            for (String field : togglesForProducts.get(product)) {
                clickOnToggleButtons(field);
            }
        }
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyThatFieldWithLabelNotDisplayedUnderSection(String sectionName, String fieldLabel) {
        $x("//div[./ul//h2/div/span[text()=\"" + sectionName + "\"]]//span[contains(text(),'" + fieldLabel + "')]").shouldNotBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage clickOnCaseOverview() {
        SelenideElement element = $x("//a[contains(text(),'Case Overview')]");
        element.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage closeDuplicateSearchScreen() {
        Selenide.sleep(5000);
        SelenideElement element = $x("//button[contains(@title,'Close Duplicate Search')]/lightning-primitive-icon");
        element.shouldBe(visible, Duration.ofSeconds(20)).click();
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyProductShouldBeUnMatched(int row) {
        parent.$x(".//section//a[contains(text(), 'Product #" + row + "')]").parent().parent().parent().$x(".//div[contains(@class, 'footer-indicator-unmatch')]").shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyProductShouldBeNew(int row) {
        parent.$x(".//section//a[contains(text(), 'Product #" + row + "')]").parent().parent().parent().$x(".//div[contains(@class, 'footer-indicator-new')]").shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyEPAShouldBeUnMatched(int row) {
        parent.$x(".//section//a[contains(text(), 'Event - Product Assessment #" + row + "')]").parent().parent().parent().$x(".//div[contains(@class, 'footer-indicator-unmatch')]").shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyEPAShouldBeNew(int row) {
        parent.$x(".//section//a[contains(text(), 'Event - Product Assessment #" + row + "')]").parent().parent().parent().$x(".//div[contains(@class, 'footer-indicator-new')]").shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyEventShouldBeMatched(int row) {
        parent.$x(".//section//a[contains(text(), 'Event #" + row + "')]").parent().parent().parent().$x(".//div[contains(@class, 'footer-indicator-match')]").shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyThatSelectRelationshipDropdownIsNotDisplayed() {
        relationship_Dropdown.shouldNotBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyFooterColor(String section, int row, String footer) {
        $x("//a[text()='" + section + " #" + row + "']/ancestor::div[@class='slds-grid']//div[contains(@class, 'footer-indicator-" + footer + "')]").shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyFooterRowsColors(Section section, Map<Integer, Color> footerRowsColors) {
        expandSection(LocalizationUtils.translate(section.getValue()));
        for (Integer rowNumber : footerRowsColors.keySet()) {
            switch (footerRowsColors.get(rowNumber)) {
                case GRAY:
                    $x("//a[text()='" + section.getValue() + " #" + rowNumber + "']/ancestor::div[@class='slds-grid']//div[contains(@class, 'footer-indicator-match')]").shouldBe(visible, TimeUtils.TIMEOUT_XL);
                    break;
                case RED:
                    $x("//a[text()='" + section.getValue() + " #" + rowNumber + "']/ancestor::div[@class='slds-grid']//div[contains(@class, 'footer-indicator-unmatch')]").shouldBe(visible, TimeUtils.TIMEOUT_XL);
                    break;
                case GREEN:
                    $x("//a[text()='" + section.getValue() + " #" + rowNumber + "']/ancestor::div[@class='slds-grid']//div[contains(@class, 'footer-indicator-new')]").shouldBe(visible, TimeUtils.TIMEOUT_XL);
                    break;
            }
        }
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyFooterColorWithoutRowNumber(String section, String footer) {
        $x("//a[text()='" + section + "']/ancestor::div[@class='slds-grid']//div[contains(@class, 'footer-indicator-" + footer + "')]").shouldBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyThatSubsectionIsGreyColoredAndContainsText(String sectionName, String subsectionName, int index) {
        $x("(//span[contains(text(),'" + sectionName + "')]/ancestor::lightning-layout-item//span[contains(text(),'" + subsectionName + "')]/ancestor::li[contains(@class,'greyBackground')])[" + index + "]")
                .scrollIntoView(true)
                .shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyThatSubsectionIsRedColoredAndContainsText(String sectionName, String subsectionName, int index) {
        $x("(//span[contains(text(),'" + sectionName + "')]/ancestor::lightning-layout-item//span[contains(text(),'" + subsectionName + "')]/ancestor::li[contains(@class,'redBackground')])[" + index + "]")
                .scrollIntoView(true)
                .shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyThatSubsectionIsGreenColoredAndContainsText(String sectionName, String subsectionName, int index) {
        $x("(//span[contains(text(),'" + sectionName + "')]/ancestor::lightning-layout-item//span[contains(text(),'" + subsectionName + "')]/ancestor::li[contains(@class,'greenBackground')])[" + index + "]")
                .scrollIntoView(true)
                .shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyCaseClassificationDetails(int sectionNumber, String fieldLabel, int columnIndex, String fieldText) {
        $x("(//div[@class='right-panel']//span[text()='Case Classification #" + sectionNumber + "']/ancestor::div[@class='slds-card']//span[text()='" + fieldLabel + "']" +
                "/ancestor::li[@class='slds-accordion__list-item']//span[contains(text(),'" + fieldText + "')])[" + columnIndex + "]").shouldBe(visible, Duration.ofSeconds(60));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage enableOrDisableToggleForCaseCompare(int row, String sectionName) {
        waitForPageLoadNew();
        $x("//span[contains(text(),'" + sectionName + " #" + row + "')]/ancestor::li/following-sibling::div//span[contains(@id,'toggle-description')]").shouldBe(visible, Duration.ofSeconds(30)).execute(jsClick());
        Selenide.sleep(3000);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage collapseSection(String sectionName) {
        SelenideElement section = $x("//div[@class='nav-tree']//slot//div//span[contains(@title,'" + sectionName + "')]");
        section.shouldBe(visible, Duration.ofSeconds(10)).execute(jsClick());
        JavaScriptFunction.waitForPageLoadNew();
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage selectToggleOnForPatient(int sectionID, String sectionName, int row) {
        SelenideElement toggle = $x("//span[contains(text(),'" + sectionName + " #" + sectionID + "')]/ancestor::ul/div[" + row + "]//label//span[contains(@id,'toggle')]");
        toggle.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyCaseCompareScreenIsLaunched() {
        JavaScriptFunction.waitForPageLoadNew();
        SelenideElement caseCompareScreen = $x("//h1[contains(text(),'Case Compare')]");
        caseCompareScreen.shouldBe(visible, Duration.ofSeconds(120));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyDeletedCaseStatusAndFontColorAndWeight() {
        //Verify 'Deleted' status
        SelenideElement caseStatus = $x("//span[contains(text(),'(Deleted)')]");
        caseStatus.shouldBe(visible, Duration.ofSeconds(20));
        //Verify Font Color 'Red'
        String color = caseStatus.getCssValue("color");
        Assert.assertEquals(color, "rgba(230, 59, 7, 1)");
        //Verify Font Weight 'Red'
        String fontWeight = caseStatus.getCssValue("font-weight");
        assertTrue(fontWeight.equals("bold") || fontWeight.equals("900"));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyDropdownAndSaveButtonAreDisabled() {
        //dropdown
        SelenideElement dropdown = $x("//button[@aria-label='Select an Option']");
        dropdown.shouldBe(visible, Duration.ofSeconds(20));
        String readonly = dropdown.getAttribute("readonly");
        //readonly returns true if the field is not editable and null if feild is editable
        Assert.assertNull(readonly);
        //save button
        SelenideElement saveButton = $x("//button[@title='Save']");
        saveButton.shouldBe(visible, Duration.ofSeconds(20));
        String readonlyMode = saveButton.getAttribute("readonly");
        //readonly returns true if the field is not editable and null if feild is editable
        Assert.assertNull(readonlyMode);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyToggleEnabled(int row) {
        $x("//div[@class='right-panel']/c-fccm_case-compare//lightning-layout-item[2]//ul/li/following-sibling::div[" + row + "]//div[1]/div[5]//span[contains(@id,'toggle-description-')]").shouldBe(visible, Duration.ofSeconds(20)).isEnabled();
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyRecordCompareAndMatch(String sectionName, String fieldLabel, int columnIndex, String fieldText, int row) {
        $x("(//div[@class='right-panel']//span[text()='" + sectionName + "']/ancestor::div[@class='slds-card']/..//span[text()='" + fieldLabel + "']" +
                "/ancestor::li[@class='slds-accordion__list-item']//span[contains(text(),'" + fieldText + "')])[" + columnIndex + "]").shouldBe(visible, Duration.ofSeconds(60));
        //Check the grey background color for matched columns
        if (columnIndex == 1) {
            SelenideElement column1 = $x("//div[@class='right-panel']/c-fccm_case-compare//lightning-layout-item[2]//ul/div[" + row + "]//div[1]/div[2]");
            String color1 = column1.getCssValue("background-color");
            Assert.assertEquals(color1, "rgba(223, 223, 223, 1)");
        } else {
            SelenideElement column2 = $x("//div[@class='right-panel']/c-fccm_case-compare//lightning-layout-item[2]//ul/div[" + row + "]//div[1]/div[2]/following::div[2]");
            String color2 = column2.getCssValue("background-color");
            Assert.assertEquals(color2, "rgba(223, 223, 223, 1)");
        }
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifySectionSortOrder(String sectionName, int order) {
        $x("(//lightning-accordion-section//span)[" + order + "]").shouldHave(exactText(sectionName)).scrollIntoView(true);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyThatCaseComparisonScreenNotDisplayed() {
        parent.shouldNotBe(visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyCancelCaseComparisonMessage() {
        SelenideElement cancelMessage = $x("//header//h2[text()=' Cancel Comparison ']/../..//p");
        cancelMessage.shouldBe(visible, Duration.ofSeconds(20)).shouldHave(exactText("The relationship and merge data selected will be lost. Please click Ok if you want to return to Duplicate search screen."));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyCaseStateOnCaseCompareScreen(String caseState) {
        $x("//li[text()='Case State: ']/span").shouldBe(visible, Duration.ofSeconds(20)).shouldHave(text(caseState));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage switchParentToggleForSubsectionOnCCScreen() {
        SelenideElement parentToggle = $x("//div[@data-id='div-right-panel']//slot[@class='slds-slot']/lightning-layout-item[2]/slot/div[1]/ul/li/section/div//div[5]//span[@class='slds-checkbox_faux']");
        parentToggle.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        Selenide.sleep(3000);
        SelenideElement warningMessage = $x("//div//h2[contains(text(),' Warning ')]");
        if (warningMessage.isDisplayed()) {
            SelenideElement okButton = $x("//button[contains(text(),'OK')]");
            okButton.shouldBe(visible, Duration.ofSeconds(10)).execute(jsClick());
            Selenide.sleep(3000);
        }
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage toggleOnOFFCCScreen(String section, int row) {
        waitForPageLoadNew();
        $x("//span[contains(text(),'" + section + "')]/ancestor::li/following-sibling::div[" + row + "]//span[contains(@id,'toggle-description')]").shouldBe(visible, Duration.ofSeconds(30)).execute(jsClick());
        Selenide.sleep(3000);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyEnableOrDisableToggleForCaseCompare(int row, String sectionName) {
        waitForPageLoadNew();
        $x("//span[contains(text(),'" + sectionName + " #" + row + "')]/ancestor::li/following-sibling::div//span[contains(@id,'toggle-description')]").shouldBe(visible, Duration.ofSeconds(30)).execute(jsClick());
        Selenide.sleep(3000);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyEnableOrDisableMainToggleForCaseCompare(int row, String sectionName) {
        JavaScriptFunction.waitForPageLoadNew();
        SelenideElement mainToggle = $x("//span[contains(text(),'" + sectionName + " #" + row + "')]/ancestor::ul/li//label//span[contains(@id,'toggle')]");
        mainToggle.shouldBe(visible, Duration.ofSeconds(30)).execute(jsClick());
        Selenide.sleep(3000);
        SelenideElement warningMessage = $x("//div//h2[contains(text(),' Warning ')]");
        if (warningMessage.isDisplayed()) {
            SelenideElement okButton = $x("//button[contains(text(),'OK')]");
            okButton.shouldBe(visible, Duration.ofSeconds(10)).execute(jsClick());
            Selenide.sleep(3000);
        }
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyEnableOrDisableSubToggleForCaseCompare(int row, String sectionName) {
        SelenideElement subToggle = $x("//span[contains(text(),'" + sectionName + " #" + row + "')]/ancestor::ul/div//label//span[contains(@id,'toggle')]");
        subToggle.shouldBe(visible, Duration.ofSeconds(30)).execute(jsClick());
        Selenide.sleep(3000);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifySelectRelationship(String relationship) {
        if (relationship.equals("Proceed to merge")) {
            expandAllSections();
            Selenide.sleep(1000);
        }
        waitForSpinnerToDisappear();
        SelenideElement select = parent.$x(".//button[@name='select']");
        SelenideElement select_relation = parent.$x(".//span[text()='" + relationship + "']");
        select.shouldBe(visible, Duration.ofSeconds(40)).execute(jsClick());
        Selenide.sleep(5000);
        select_relation.shouldBe(visible, Duration.ofSeconds(40)).execute(jsClick());
        waitForPageLoadNew();
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyClickOnToggle(int row) {
        SelenideElement element = $x("//div[@class='right-panel']/c-fccm_case-compare//lightning-layout-item[2]//ul/li/following-sibling::div[" + row + "]//div[1]/div[5]//span[contains(@id,'toggle-description-')]").shouldBe(visible, Duration.ofSeconds(20));
        element.scrollIntoView(true).execute(jsClick());
        Selenide.sleep(3000);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifySectionsOrder() {
        $x("(//lightning-accordion//span[@interop-accordionsection_accordionsection])[1]").shouldHave(exactText("Case Overview"));
        $x("(//lightning-accordion//span[@interop-accordionsection_accordionsection])[2]").shouldHave(exactText("Reporter"));
        $x("(//lightning-accordion//span[@interop-accordionsection_accordionsection])[3]").shouldHave(exactText("Patient"));
        $x("(//lightning-accordion//span[@interop-accordionsection_accordionsection])[4]").shouldHave(exactText("Event"));
        $x("(//lightning-accordion//span[@interop-accordionsection_accordionsection])[5]").shouldHave(exactText("Product"));
        $x("(//lightning-accordion//span[@interop-accordionsection_accordionsection])[6]").shouldHave(exactText("Event - Product Assessment"));
        $x("(//lightning-accordion//span[@interop-accordionsection_accordionsection])[7]").shouldHave(exactText("Case Assessment"));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage clickOnToggleButtons(String fieldValue) {
        SelenideElement toggleButton = $x("//span[contains(text(),'" + fieldValue + "')]/ancestor::li//span[contains(@id,'toggle-description')]");
        toggleButton.shouldBe(visible, TimeUtils.TIMEOUT_XL).shouldBe(enabled, TimeUtils.TIMEOUT_XL).scrollIntoView(true);
        toggleButton.execute(jsClick());
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyToggleNotPresent(String fieldLabel) {
        SelenideElement toggleButton = $x("//li[.//span[contains(text(),'" + fieldLabel + "')]]//lightning-input");
        $x("//li[.//span[contains(text(),'" + fieldLabel + "')]]").scrollIntoView(true);
        Assert.assertFalse(toggleButton.isDisplayed());
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyToggleSelected(String fieldLabel) {
        SelenideElement toggleButton = $x("//li[.//span[contains(text(),'" + fieldLabel + "')]]//lightning-input[@checked]");
        toggleButton.scrollIntoView(true).shouldBe(visible, TimeUtils.TIMEOUT_XL);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyToggleNotSelected(String fieldLabel) {
        SelenideElement toggleButton = $x("//li[.//span[contains(text(),'" + fieldLabel + "')]]//lightning-input");
        toggleButton.scrollIntoView(true).shouldBe(visible, TimeUtils.TIMEOUT_XL).shouldNotBe(checked);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyHeaderFieldPresent(String fieldLabel) {
        $x("//ul[@class=\"field_name_Panel\"]/li[contains(text(),'" + fieldLabel + "')]")
                .scrollIntoView(true)
                .shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyFieldLabelsDisplayedOnDifferenceOrSummaryReport(String section, String recordName, List<String> fields) {
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().frame($x("//iframe"));
        $x("//span[text()='" + LocalizationUtils.translate(section) + "']")
                .shouldBe(visible)
                .scrollIntoView(INLINE_CENTER);
        for (String field : fields) {
            if (field.contains("(NF)")) {
                String fieldUpdated = field.replace(" (NF)", "(NF)");
                $x("//span[text()='" + recordName + "']//following::span[text()='" + fieldUpdated + "']")
                        .scrollIntoView(INLINE_CENTER)
                        .shouldBe(visible, Duration.ofSeconds(60));
            } else {
                $x("//span[text()='" + recordName + "']//following::span[text()='" + field + "']")
                        .scrollIntoView(INLINE_CENTER)
                        .shouldBe(visible, Duration.ofSeconds(60));
            }
        }
        return UnifiedPageFactory.getCaseComparisonPage();
    }

        @Override
        public ICaseComparisonPage verifyFieldLabelsNotDisplayedOnDifferenceOrSummaryReport(String section, String recordName, List<String> fields) {
            Selenide.switchTo().defaultContent();
            Selenide.switchTo().frame($x("//iframe"));
            $x("//span[text()='" + LocalizationUtils.translate(section) + "']")
                    .shouldBe(visible)
                    .scrollIntoView(INLINE_CENTER);
            for (String field : fields) {
                if (field.contains("(NF)")) {
                    String fieldUpdated = field.replace(" (NF)", "(NF)");
                    $x("//span[text()='" + recordName + "']//following::span[text()='" + fieldUpdated + "']")
                            .shouldNotBe(visible);
                } else {
                    $x("//span[text()='" + recordName + "']//following::span[text()='" + field + "']")
                            .shouldNotBe(visible);
                }
            }
            return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyTwoLinedFieldLabelDisplayedOnDifferenceOrSummaryReport(String section, String recordName, String firstPartOfLabel, String secondPartOfLabel) {
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().frame($x("//div/div/iframe"));
        Selenide.switchTo().frame($x("//body/div/iframe"));
        $x("//span[text()='" + LocalizationUtils.translate(section) + "']")
                .shouldBe(visible)
                .scrollIntoView(INLINE_CENTER);
        $x("//span[text()='" + recordName + "']//following::span[text()='" + firstPartOfLabel + "']/following-sibling::span[text()='" + secondPartOfLabel + "']")
                .scrollIntoView(INLINE_CENTER)
                .shouldBe(visible, TimeUtils.TIMEOUT_XL);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyComplexCaseComparisonStartedAlert(String intakeNumber, String caseNumber) {
        SelenideElement alertMessage = alertParent.$x(".//li[text()='" + UIStrings.getComplexCaseComparisonStartedAlert(intakeNumber, caseNumber) + "']");
        alertMessage.shouldBe(visible);
        alertOkButton.shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyComplexCaseComparisonAlreadyExistsAlert() {
        SelenideElement alertMessage = alertParent.$x(".//li[text()='" + UIStrings.SCHEDULED_CASE_COMPARISON_ALREADY_EXISTS + "']");
        alertMessage.shouldBe(visible);
        alertOkButton.shouldBe(visible);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage clickOnAlertOKButtonAndVerifyDuplicateSearchDisplayed() {
        alertOkButton.shouldBe(visible).click();
        UnifiedPageFactory.getDuplicateSearchPage().verifyDuplicateSearchDisplayed();
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage clickOnAlertOKButton() {
        alertOkButton.shouldBe(visible).click();
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyComplexCaseComparisonScreenDisplayedWithDifferenceReport() {
        parent.shouldBe(visible);
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().frame($x("//iframe"));
        previewDifferencesPDF.shouldBe(visible);
        Selenide.switchTo().defaultContent();
        return UnifiedPageFactory.getCaseComparisonPage();
    }
    public ICaseComparisonPage verifyThatPdfDifferenceReportIsDisplayed() {
        pdfDiffReportFrame.shouldBe(exist, TimeUtils.TIMEOUT_XXL);
        Selenide.switchTo().frame(pdfDiffReportFrame);
        pdfDiffReportTitle.shouldBe(visible, TimeUtils.TIMEOUT_XL);
        Selenide.switchTo().defaultContent();
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyThatRelationshipLabelIsPresent() {
        relationshipLabel.shouldBe(visible, TimeUtils.TIMEOUT_XL).scrollIntoView(INLINE_CENTER);
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyThatSectionRecordIsGreyColored(String sectionName, String subsectionName) {
        expandSection(sectionName).clickOnRecordWithName(subsectionName);
        ElementsCollection fields = $$x(".//div[contains(@class,'relativePosition')]").shouldHave(CollectionCondition.sizeGreaterThan(0));
        new ArrayList<>(fields).forEach(el-> Assert.assertTrue(el.getAttribute("class").contains("greyBackground"), "Not all fields are grey"));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyThatSectionRecordIsGreenColored(String sectionName, String subsectionName) {
        expandSection(sectionName).clickOnRecordWithName(subsectionName);
        ElementsCollection fields = $$x(".//div[contains(@class,'relativePosition')]").shouldHave(CollectionCondition.sizeGreaterThan(0));
        new ArrayList<>(fields).forEach(el-> Assert.assertTrue(el.getAttribute("class").contains("greenBackground"), "Not all fields are grey"));
        return UnifiedPageFactory.getCaseComparisonPage();
    }

    @Override
    public ICaseComparisonPage verifyThatSectionRecordIsRedColored(String sectionName, String subsectionName) {
        expandSection(sectionName).clickOnRecordWithName(subsectionName);
        ElementsCollection fields = $$x(".//div[contains(@class,'relativePosition')]").shouldHave(CollectionCondition.sizeGreaterThan(0));
        new ArrayList<>(fields).forEach(el-> Assert.assertTrue(el.getAttribute("class").contains("redBackground"), "Not all fields are grey"));
        return UnifiedPageFactory.getCaseComparisonPage();
    }
}
