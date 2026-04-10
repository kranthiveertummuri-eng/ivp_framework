package domain.web.pageobjects.components.caseintake;

import com.codeborne.selenide.*;
import com.codeborne.selenide.ex.ElementNotFound;
import data.enums.caseprocessing.ArchiveCPJustification;
import data.models.caseintake.CaseComponentModel;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseClassificationValues;
import data.picklists.CountrySnowflake;
import data.sobjectfields.CaseFields;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import domain.web.pageobjects.components.salesforce.IGlobalHeader;
import domain.web.pageobjects.overlays.caseintake.CPOverlayTemplate;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.CaseEventOverlay;
import domain.web.page_objects_unified.overlays.INoticeOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import org.testng.Assert;
import utils.*;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static data.enums.caseintake.Button.*;
import static java.time.Duration.ofSeconds;
import static org.assertj.core.api.Assertions.assertThat;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.fail;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.SeleniumUtils.*;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class CaseOverviewComponent<T> implements ICaseOverviewComponent<T> {

    private final SelenideElement caseOverviewParent, editButton, saveNewIntakeButton, saveButton, cancelButton, parent1, caseType, caseCategory,
            countryOfIncidence, localReceiptDate, centralReceiptDate, invalidJustification, invalidCaseDescription, overrideCaseSeriousness,
            medicallySignificant, duplicateSearchButton, countryOfIncidenceLabel, caseSeriousnessJustification,
            archiveDateCP, archiveJustificationDropdown, archiveJustificationOtherFld, aggregateReportingDropdown, warningSeriosnessArea, seriosnessMenuButton, otherSerious, manufacturerReceiptDate,caseListedness,caseClassification,
            cpEditButton,viewAll,translationOn,translationOff,justificationForOverridingCaseSeriousness_Field,
            justificationForOverridingCaseSeriousness_Txt,mrd_Justification_Description_Field,
            mrd_Justification_Description_Txt, caseSerious, interventionRequired, hospitalization, death, disabling,
            congenitalAnomaly, lifeThreatening, medicallyConfirmed, caseCausality, caseListednessField;
    SelenideElement caseValidity = $x("//button[contains(@name,'Case_Validity')]").closest("div").closest("div");
    ElementsCollection validityReasons = caseValidity.$$x(".//lightning-base-combobox-item");
    private T page;
    private final IGlobalHeader globalHeader = new GlobalHeader();


    public CaseOverviewComponent(SelenideElement parent, T page) {
        this.page = page;
        this.parent1 = parent;
        this.caseOverviewParent = parent.$("div.hide-new-csr-version-button");
        this.duplicateSearchButton = caseOverviewParent.$$("button").findBy(ownText(DUPLICATE_SEARCH.getName()));
        this.editButton = caseOverviewParent.$$("button").findBy(exactText(EDIT.getName()));
        this.saveButton = $$("button").findBy(exactText(SAVE.getName()));
        this.cancelButton = $$("button").findBy(exactText(CANCEL.getName()));
        this.caseType = $x("//label[text()='Case Type']").parent().$x(".//input");
        this.caseValidity = $x("//label[text()='Case Validity']").parent().$x(".//button");
        this.medicallyConfirmed = $x("//label[text()='Medically confirmed']").parent().$x(".//button[contains(@id, 'combobox-button')]");
        this.caseCategory = parent.$$("input").findBy(attribute("placeholder", "Search Case Category"));
        this.caseCausality = $x("//label[text()='Case Causality']").parent().$x(".//button");
        this.caseListednessField = $x("//label[text()='Case Listedness']").parent().$x(".//button");
        this.countryOfIncidence = parent.$$("input").findBy(attribute("placeholder", "Search Country of Incidence"));
        this.saveNewIntakeButton = parent.$$("button").findBy(attribute("title", "Save"));
        this.invalidJustification = $x("//input[contains(@name,'Invalid_Case_Justification')]");
        this.caseSeriousnessJustification = $x("//textarea[contains(@name, 'Seriousness_Override_Justif')]");
        this.invalidCaseDescription = $x("//input[contains(@name,'Invalid_Case_Desc')]");
        this.localReceiptDate = $x("//input[@class='slds-input' and contains(@name,'Local_Receipt_Date')]");
        this.centralReceiptDate = $x("//input[@class='slds-input' and contains(@name,'Central_Receipt_Date')]");
        this.overrideCaseSeriousness = $x("//input[contains(@name,'Override_Case_Seriousness')]");
        this.otherSerious = $x("//input[contains(@name, 'Other_Serious')]");
        this.caseSerious = $x("//input[contains(@name, 'Case_Seriousness')]");
        this.interventionRequired = $x("//input[contains(@name, 'Intervention_Required')]");
        this.hospitalization = $x("//input[contains(@name, 'Hospitalization__c')]");
        this.lifeThreatening = $x("//input[contains(@name, 'Life_Threatening')]");
        this.death = $x("//input[contains(@name, 'Death__c')]");
        this.disabling = $x("//input[contains(@name, 'Disabling__c')]");
        this.congenitalAnomaly = $x("//input[contains(@name, 'Congenital_Anomaly')]");
        this.medicallySignificant = $x("//input[contains(@name,'Medically_Significant')]");
        this.countryOfIncidenceLabel = $x("//label[text() = 'Country of Incidence']");
        this.aggregateReportingDropdown = parent.$x(".//label[text() = 'Aggregate Reporting Case Type']").parent().$x(".//button");
        this.archiveDateCP = parent.$x(".//div[contains(@id, 'Archive_Date__c')]");
        this.archiveJustificationDropdown = parent.$x(".//div[contains(@id, '__Archive_Justification__c')]");
        this.archiveJustificationOtherFld = parent.$x(".//div[contains(@id, 'Archive_Justification_Other__c')]");
        this.warningSeriosnessArea = $x(".//*[@class = 'slds-section slds-is-open custom-validity-business_warnings_section']");
        this.seriosnessMenuButton = $x(".//button[@name = 'CaseSeriousnessCriteria']");
        this.manufacturerReceiptDate = $x("//input[@class='slds-input' and contains(@name,'Manufacturer_Receipt_Date')]");
        this.caseListedness = $x("//div[contains(@class, 'Field')][.//span[text()='" + CaseFields.CASE_LISTEDNESS.getLabel() + "']]//lightning-formatted-text");
        this.caseClassification=parent.$x(".//div//input[@placeholder='Select a Case classification']");
        this.viewAll=$x("//label[text()='Case Classification']/..//div//button[text()='View All']");
        this.cpEditButton = $$("button").findBy(exactText(EDIT.getName()));
        this.translationOn = parent.$x(".//button//span[text()='" + LocalizationUtils.translate("translation on") + "']");
        this.translationOff = parent.$x(".//span[text()='" + LocalizationUtils.translate("translation off") + "']");
        this.justificationForOverridingCaseSeriousness_Field = parent.$$("label").findBy(text("Justification for overriding Case Seriousness"));
        this.justificationForOverridingCaseSeriousness_Txt = parent.$$("label").findBy(text("Justification for overriding Case Seriousness")).parent().$x(".//textarea");
        this.mrd_Justification_Description_Field = parent.$$("label").findBy(text("MRD Justification Description"));
        this.mrd_Justification_Description_Txt = parent.$$("label").findBy(text("MRD Justification Description")).parent().$x(".//textarea");
    }

    @Override
    public ICaseOverviewComponent edit() {
        waitForHTML();
        if (!editButton.exists()) {
            globalHeader.refreshActiveTab();
        }
        editButton.should(enabled, ofSeconds(30)).execute(JavaScriptFunction.jsClick());
        waitUntil(saveButton, enabled);
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent1, this);
    }

    @Override
    public IDuplicateSearchComponent clickOnDuplicateSearch() {
        waitForHTML();
        duplicateSearchButton.should(enabled).execute(JavaScriptFunction.jsClick());
        waitForSpinnerToDisappear();
        return CaseIntakePageFactory.getWrappedDuplicateSearchComponent(parent1, this);
    }

    @Override
    public IIntakeItemRecordPage save() {
        saveButton.should(enabled, ofSeconds(30)).execute(JavaScriptFunction.jsClick());
        waitForHTML();
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public IIntakeItemRecordPage cancel() {
        cancelButton.should(enabled).execute(JavaScriptFunction.jsClick());
        waitForHTML();
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public ICaseOverviewComponent verifyInvalidJustificationEnabled(boolean isEnabled) {
        SeleniumUtils.verifyElementEnabled(invalidJustification, isEnabled);
        waitForHTML();
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent1, this);
    }

    @Override
    public ICaseOverviewComponent verifyInvalidCaseDescriptionEnabled(boolean isEnabled) {
        SeleniumUtils.verifyElementEnabled(invalidCaseDescription, isEnabled);
        waitForHTML();
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent1, this);
    }

    @Override
    public ICaseOverviewComponent chooseCaseType(String caseTypeItem) {
        caseType.scrollIntoView(true).execute(jsClick());
        caseType.$x("(.//span[text()='"+caseTypeItem+"'])").click();
        waitForHTML();
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent1, this);
    }

    @Override
    public ICaseOverviewComponent chooseCaseCategory(CaseCategorySnowflake caseCategoryItem) {
        caseCategory.setValue(caseCategoryItem.getLabelLocalized());
        SeleniumUtils.selectFirstItemFromDropDown();
        waitForHTML();
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent1, this);
    }

    @Override
    public ICaseOverviewComponent isCheckboxExist(CaseEventOverlay.CaseEventOverlayFields checkbox, boolean isExist) {
        new CPOverlayTemplate(parent1).verifyIsCheckboxExist(checkbox.getName(), isExist);
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent1, this);
    }

    @Override
    public ICaseOverviewComponent checkOverrideCaseSeriousness(CaseComponentModel caseOverviewModel) {
        if (caseOverviewModel.getIsOverrideSeriousnessChecked())
            overrideCaseSeriousness.execute(JavaScriptFunction.jsClick());
        waitForHTML();
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent1, this);
    }

    @Override
    public ICaseOverviewComponent checkMedicallySignificant(CaseComponentModel caseOverviewModel) {
        if (caseOverviewModel.getIsMedicallySignificant())
            medicallySignificant.execute(JavaScriptFunction.jsClick());
        waitForHTML();
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent1, this);
    }


    @Override
    public ICaseOverviewComponent selectCaseValidity(CaseComponentModel caseOverviewModel) {
        JavaScriptFunction.waitForHTML();
        WaitUtils.until(() -> {
            clickOnCaseValidityReasonDropdown();
            validityReasons.shouldHave(CollectionCondition.sizeGreaterThan(0))
                    .find(Condition.exactText(caseOverviewModel.getCaseValidity().getValidity()))
                    .scrollIntoView(false)
                    .execute(JavaScriptFunction.jsClick());
        });
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent1, this);
    }

    @Override
    public ICaseOverviewComponent fillInvalidJustificationReason(CaseComponentModel caseOverviewModel) {
        invalidJustification.setValue(caseOverviewModel.getInvalidJustification().getLabelLocalized());
        SeleniumUtils.selectFirstItemFromDropDown();
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent1, this);
    }

    @Override
    public ICaseOverviewComponent selectCaseArchive(ArchiveCPJustification archiveJustification) {
        archiveJustificationDropdown.$x(".//input").scrollIntoView(true).execute(jsClick());
        archiveJustificationDropdown.$x(".//lightning-base-combobox")
                .$x(".//span[text() = '" + archiveJustification.getName() + "']").execute(jsClick());
        return this;
    }

    @Override
    public ICaseOverviewComponent fillCaseArchiveJustificationOther(String archiveJustification) {
        archiveJustificationOtherFld.$x(".//textarea").setValue(archiveJustification);
        return this;
    }

    @Override
    public ICaseOverviewComponent selectAggregateReportingValue(String aggregateReporting) {
        aggregateReportingDropdown.execute(jsClick());
        Selenide.sleep(500);
        parent1.$x(".//*[text() = '" + aggregateReporting + "']").execute(jsClick());
        return this;
    }


    @Override
    public ICaseOverviewComponent fillJustificationForOverridingCaseSeriousness(String reason) {
        caseSeriousnessJustification.setValue(reason);
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent1, this);
    }

    @Override
    public ICaseOverviewComponent fillInvalidCaseDescription(CaseComponentModel caseOverviewModel) {
        invalidCaseDescription.sendKeys(caseOverviewModel.getInvalidCaseDescription());
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent1, this);
    }

    private ICaseOverviewComponent clickOnCaseValidityReasonDropdown() {
        caseValidity.shouldBe(enabled).execute(JavaScriptFunction.jsClick());
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent1, this);
    }

    @Override
    public ICaseOverviewComponent fillCountryOfIncidence(CountrySnowflake country) {
        countryOfIncidence.clear();
        countryOfIncidence.setValue(country.getLabelLocalized());
        Selenide.sleep(500);
        SeleniumUtils.selectFirstItemFromDropDown();
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent1, this);
    }

    @Override
    public ICaseOverviewComponent fillLocalReceiptDate(CaseComponentModel caseOverviewModel) {
        localReceiptDate.setValue(caseOverviewModel.getLocalReceiptDate()).pressEnter();
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent1, this);
    }

    @Override
    public ICaseOverviewComponent fillCentralReceiptDate(CaseComponentModel caseOverviewModel) {
        centralReceiptDate.setValue(caseOverviewModel.getCentralReceiptDate()).pressEnter();
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent1, this);
    }

    @Override
    public ICaseOverviewComponent verifyInvalidCaseDescriptionFilled(CaseComponentModel caseOverviewModel) {
        assertThat(invalidCaseDescription.getValue()).isEqualTo(caseOverviewModel.getInvalidCaseDescription());
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent1, this);
    }

    @Override
    public ICaseOverviewComponent verifyCountryOfIncidenceFilled(CountrySnowflake country) {
        assertThat(countryOfIncidence.getValue()).isEqualTo(country.getLabelLocalized());
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent1, this);
    }

    @Override
    public ICaseOverviewComponent verifyCaseCategoryFilled(CaseComponentModel caseOverviewModel) {
        Assert.assertEquals(caseCategory.getValue(), caseOverviewModel.getCaseCategory().getLabelLocalized(), "Value missmatched");
        waitForHTML();
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent1, this);
    }

    @Override
    public ICaseOverviewComponent verifyCaseTypeFilled(CaseComponentModel caseOverviewModel) {
        Assert.assertEquals(caseType.getAttribute("value"), caseOverviewModel.getCaseType().getLabelLocalized(), "Case type value is missmatched");
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent1, this);
    }
    @Override
    public ICaseOverviewComponent verifyCaseValidityFilled(CaseComponentModel caseOverviewModel) {
        Assert.assertEquals(caseValidity.getAttribute("data-value"), caseOverviewModel.getCaseValidity().getValidity(), "Case Validity is missmatched");
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent1, this);
    }
    @Override
    public ICaseOverviewComponent verifyMedicallyCondirmedFilled(CaseComponentModel caseOverviewModel) {
        Assert.assertEquals(medicallyConfirmed.getAttribute("data-value"), caseOverviewModel.getMedicallyConfirmed().getLabelLocalized(), "Values missmatched");
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent1, this);
    }
    @Override
    public ICaseOverviewComponent verifyCaseCausalityFilled(CaseComponentModel caseOverviewModel) {
        Assert.assertEquals(caseCausality.getAttribute("data-value"), caseOverviewModel.getCaseCausality().getLabelLocalized(), "Values missmatched");
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent1, this);
    }
    @Override
    public ICaseOverviewComponent verifycaseListednessFilled(CaseComponentModel caseOverviewModel) {
        Assert.assertEquals(caseListednessField.getAttribute("data-value"), caseOverviewModel.getCaseListedness(), "Values Missmatched");
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent1, this);
    }

    @Override
    public ICaseOverviewComponent verifyEditButtonVisible(boolean isVisible) {
        verifyElementDisplayed(editButton, isVisible);
        return this;
    }

    @Override
    public ICaseOverviewComponent verifyDuplicateSearchButtonEnabled(boolean isEnabled) {
        verifyElementEnabled(duplicateSearchButton, isEnabled);
        return this;
    }

    @Override
    public ICaseOverviewComponent verifyEditButtonEnabled(boolean isEnabled) {
        verifyElementDisplayed(editButton, isEnabled);
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent1, this);
    }

    @Override
    public ICaseOverviewComponent verifyCOIErrorMessageDisplayed(boolean isDisplayed, String country) {
        countryOfIncidenceLabel.shouldBe(visible, ofSeconds(60)).scrollIntoView(true);
        SelenideElement countryOfIncidenceValue = countryOfIncidenceLabel.parent().$x(".//lightning-formatted-text");
        if (isDisplayed) {
            SelenideElement countryOfIncidenceError = countryOfIncidenceLabel.$x(".//ancestor::div[contains(@class, 'errors')]");
            assertEquals(countryOfIncidenceError.getCssValue("border-bottom-color"),
                    "rgba(251, 111, 56, 1)", "Color of error should have red color!");
            assertEquals(countryOfIncidenceValue.text(), "", "COI field is not blank!");
        } else {
            assertEquals(countryOfIncidenceValue.text(), country, "Country is wrong!");
        }
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent1, this);
    }

    @Override
    public ICaseOverviewComponent verifyDisabledArchiveFields() {
        archiveDateCP.scrollIntoView(false);
        SeleniumUtils.verifyElementContainsAttribute(archiveDateCP, "class", "disableField");
        SeleniumUtils.verifyElementContainsAttribute(archiveJustificationDropdown, "class", "disableField");
        SeleniumUtils.verifyElementContainsAttribute(archiveJustificationOtherFld, "class", "disableField");
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent1, this);
    }

    @Override
    public ICaseOverviewComponent verifyArchiveError() {
        fail("Need to add locator for error!");
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent1, this);
    }

    @Override
    public ICaseOverviewComponent isWarningSeriosnessMessageDisplayed(boolean isDisplayed) {
        verifyElementDisplayed(warningSeriosnessArea, isDisplayed);
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent1, this);
    }

    @Override
    public INoticeOverlay clickSeriosnessMenuButton() {
        seriosnessMenuButton.execute(jsClick());
        return CaseIntakePageFactory.getWrappedNoticeOverlay();
    }

    @Override
    public ICaseOverviewComponent verifyOtherSeriousCheckbox(boolean isChecked) {
        otherSerious.shouldBe(isChecked ? selected : not(selected));
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent1, this);
    }
    @Override
    public ICaseOverviewComponent verifyCaseSeriousCheckbox(boolean isChecked) {
        caseSerious.shouldBe(isChecked ? selected : not(selected));
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent1, this);
    }
    @Override
    public ICaseOverviewComponent verifyMedicallySignificantCheckbox(boolean isChecked) {
        medicallySignificant.shouldBe(isChecked ? selected : not(selected));
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent1, this);
    }
    @Override
    public ICaseOverviewComponent verifyInterventionRequiredCheckbox(boolean isChecked) {
        interventionRequired.shouldBe(isChecked ? selected : not(selected));
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent1, this);
    }
    @Override
    public ICaseOverviewComponent verifyHospitalizationCheckbox(boolean isChecked) {
        hospitalization.shouldBe(isChecked ? selected : not(selected));
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent1, this);
    }
    @Override
    public ICaseOverviewComponent verifyLifeThreateningCheckbox(boolean isChecked) {
        lifeThreatening.shouldBe(isChecked ? selected : not(selected));
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent1, this);
    }
    @Override
    public ICaseOverviewComponent verifyDeathRequiredCheckbox(boolean isChecked) {
        death.shouldBe(isChecked ? selected : not(selected));
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent1, this);
    }
    @Override
    public ICaseOverviewComponent verifyDisablingCheckbox(boolean isChecked) {
        disabling.shouldBe(isChecked ? selected : not(selected));
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent1, this);
    }
    @Override
    public ICaseOverviewComponent verifyCongenitalAnomalyCheckbox(boolean isChecked) {
        congenitalAnomaly.shouldBe(isChecked ? selected : not(selected));
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent1, this);
    }

    @Override
    public ICaseOverviewComponent verifyManufacturerReceiptDate(CaseComponentModel caseOverviewModel) {
        manufacturerReceiptDate.shouldHave(Condition.value(caseOverviewModel.getManufacturerReceiptDate()));
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent1, this);
    }

    @Override
    public ICaseOverviewComponent verifyCaseListedness(CaseComponentModel caseOverviewModel) {
        caseListednessField.shouldHave(text(caseOverviewModel.getCaseListedness()));
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent1, this);
    }

    @Override
    public ICaseOverviewComponent selectCaseClassification(List<CaseClassificationValues> dropDownValues){
        Selenide.sleep(5000);
        caseClassification.shouldBe(visible, Duration.ofSeconds(15)).scrollIntoView(true).execute(jsClick());
        dropDownValues.forEach(values -> {
            SelenideElement dropDownList= $x("//span[@id]//parent::div[@role='option'][@title='"+ values.getName() +"']");
            dropDownList.scrollIntoView(true);
            Selenide.sleep(2000);
            actions().moveToElement(dropDownList).click().build().perform();
        });
        List<String> outputList = new ArrayList<>(dropDownValues.size());
        for(CaseClassificationValues obj : dropDownValues){
            outputList.add(obj.getName());
        }
        ElementsCollection selectedValues=$$x("//li//lightning-icon[not(contains(@class, 'slds-hide'))]//parent::div[@role='option']");
        selectedValues.shouldHave(CollectionCondition.attributes("title", outputList));
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent1, this);
    }
    @Override
    public ICaseOverviewComponent selectAllCaseClassification(){
        selectingCaseClassification(true);
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent1, this);
    }
    @Override
    public ICaseOverviewComponent deSelectAllCaseClassification(){
        selectingCaseClassification(false);
        Assert.assertEquals(caseClassification.getValue(), 0 + " Options Selected", "Count of selected values didnt match");
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent1, this);
    }
    public void selectingCaseClassification(boolean isVerifyCount){
        Selenide.sleep(5000);
        caseClassification.shouldBe(visible, Duration.ofSeconds(15)).scrollIntoView(true).execute(jsClick());
        ElementsCollection dropDoWnList=$$x("//span[@id]//parent::div[@role='option']");
        dropDoWnList.asFixedIterable()
                .forEach(el -> {
                            el.scrollIntoView(true);
                            actions().moveToElement(el).click().build().perform();
                        }
                );
        if(isVerifyCount) {
            Assert.assertEquals(caseClassification.getValue(), dropDoWnList.size() + " Options Selected", "Count of selected values didnt match");
        }
    }
    @Override
    public IIntakeItemRecordPage verifyCaseClassification(List<CaseClassificationValues> selectedValues) {
        boolean viewAllExists=false;
        try{
            viewAllExists=viewAll.shouldBe(exist, Duration.ofSeconds(20)).exists();
        }catch (ElementNotFound ex) {
            ex.getMessage();
        }
        if(viewAllExists){
            System.out.println("Clicked on ViewAll Button");
            viewAll.shouldBe(visible, Duration.ofSeconds(10)).execute(jsClick());
        }
        selectedValues
                .forEach(el -> {
                    $x(".//label[text()='Case Classification']/..//div//span[text()= '" + el.getName() + "']").scrollIntoView(true).shouldBe(visible, Duration.ofSeconds(10));
                        }
                );
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }
    @Override
    public ICaseOverviewComponent cpEdit() {
        waitForHTML();
        if (!cpEditButton.exists()) {
            globalHeader.refreshActiveTab();
        }
        cpEditButton.should(enabled, ofSeconds(30)).execute(JavaScriptFunction.jsClick());
        waitUntil(saveButton, enabled);
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent1, this);
    }
    @Override
    public ICaseOverviewComponent verifyTranslationOnDisplayed(boolean isDisplayed) {
        waitForHTML();
        verifyElementDisplayed(translationOn, isDisplayed);
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent1, this);
    }
    @Override
    public ICaseOverviewComponent verifyTranslationOffDisplayed(boolean isDisplayed) {
        waitForHTML();
        verifyElementDisplayed(translationOff, isDisplayed);
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent1, this);
    }
    @Override
    public ICaseOverviewComponent clickOnTranslationOn() {
        translationOn.shouldBe(visible, TimeUtils.TIMEOUT_XL).execute(jsClick());
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent1, this);
    }
    @Override
    public ICaseOverviewComponent clickOnTranslationOff() {
        waitForHTML();
        translationOff.shouldBe(visible, TimeUtils.TIMEOUT_XL).execute(jsClick());
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent1, this);
    }
    @Override
    public ICaseOverviewComponent verifyJustificationOnTranslation(boolean isDisplayed) {
        verifyElementDisplayed(justificationForOverridingCaseSeriousness_Field, isDisplayed);
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent1, this);
    }
    @Override
    public ICaseOverviewComponent verifyMRDOnTranslation(boolean isDisplayed) {
        verifyElementDisplayed(mrd_Justification_Description_Field, isDisplayed);
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent1, this);
    }
    @Override
    public ICaseOverviewComponent fillJustificationOnTranslation(String justification) {
        justificationForOverridingCaseSeriousness_Txt.setValue(justification);
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent1, this);
    }
    @Override
    public ICaseOverviewComponent fillMRDOnTranslation(String mrd) {
        mrd_Justification_Description_Txt.setValue(mrd);
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent1, this);
    }
}