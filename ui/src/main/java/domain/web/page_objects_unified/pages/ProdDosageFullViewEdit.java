package domain.web.page_objects_unified.pages;


import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import data.picklists.NF;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import domain.web.pageobjects.components.FullViewEditComponent;
import data.models.caseintake.DosageComponentModel;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import utils.JavaScriptFunction;
import utils.StringUtilInternal;
import utils.TimeUtils;

import java.time.Duration;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;
import static domain.web.pageobjects.components.salesforce.GlobalHeader.ACTIVE_WINDOW_PARENT;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.SeleniumUtils.INLINE_CENTER;
import static utils.TimeUtils.waitABit;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class ProdDosageFullViewEdit implements IProdDosageFullViewEdit {
    private final SelenideElement parent = ACTIVE_WINDOW_PARENT;
    private final SelenideElement initial = parent.$$("span").findBy(text("Initials")).parent().$x(".//input");

    // public static final SelenideElement saveButton = parent.$x(".//button[text()='Save']");
    SelenideElement StartDate_Txt = $x("//input[contains(@name,'__Start_Date__c')]");
    SelenideElement duration_of_Drug_Administration = $x("//input[contains(@name,'__Duration__c')]");
    SelenideElement route_of_Administration_EDQM = $x("//input[contains(@name,'__Route_Text__c')]");
    SelenideElement parent_route_of_Administration_EDQM = $x("//input[contains(@name,'__Parent_Route_Text__c')]");
    SelenideElement EndDate_Txt = $x("//input[contains(@name,'__End_Date__c')]");
    SelenideElement todaysDate_Lnk = parent.$x(".//button[text()='Today']");
    SelenideElement Save_Btn = $x("//button[@type='submit']");
    SelenideElement continuing_CB = parent.$x(".//input[contains(@name,'__Continuing__c')]");
    SelenideElement action_Taken = $x("//input[contains(@name,'__Action_Taken__c')]");
    SelenideElement frequency = $x("//input[contains(@name,'__Frequency__c')]");
    SelenideElement doseNumber = $x("//input[contains(@name,'__Dose_Number__c')]");
    SelenideElement dosage = $x("//*[contains(@name,'Dosage_Text_EN__c')]");
    SelenideElement cycleSeries = $x("//*[contains(@name,'__Cycle__c')]");
    private final SelenideElement dosageDose = $x("//input[contains(@name,'Dose__c')]");
    private final SelenideElement doseUnit = $x("//label[text()='Unit']/parent::*//input[contains(@name, 'Dose_Unit__c')]");
    private final FullViewEditComponent fullViewEditComponent = new FullViewEditComponent(ACTIVE_WINDOW_PARENT);

    @Override
    public IProdDosageFullViewEdit clearDose() {
        dosageDose.shouldBe(visible, Duration.ofSeconds(15)).clear();
        return UnifiedPageFactory.getProdDosageFullViewEditPage();
    }

    @Override
    public IProdDosageFullViewEdit clearDoseNumber() {
        doseNumber.shouldBe(visible, Duration.ofSeconds(25)).clear();
        return UnifiedPageFactory.getProdDosageFullViewEditPage();
    }

    @Override
    public IProdDosageFullViewEdit clearDoseUnit() {
        doseUnit.shouldBe(visible, Duration.ofSeconds(5)).clear();
        return UnifiedPageFactory.getProdDosageFullViewEditPage();
    }

    @Override
    public IProdDosageFullViewEdit clearDoseStartDate() {
        StartDate_Txt.shouldBe(visible, Duration.ofSeconds(25)).clear();
        return UnifiedPageFactory.getProdDosageFullViewEditPage();
    }

    @Override
    public IProdDosageFullViewEdit clearDosage() {
        dosage.shouldBe(and("Clickable", visible, enabled)).click(ClickOptions.usingJavaScript());
        dosage.shouldBe(visible, Duration.ofSeconds(5)).clear();
        return UnifiedPageFactory.getProdDosageFullViewEditPage();
    }

    @Override
    public IProdDosageFullViewEdit enterDosage(String Dosage) {
        dosage.shouldBe(visible, Duration.ofSeconds(25)).setValue(Dosage);
        return UnifiedPageFactory.getProdDosageFullViewEditPage();
    }

    @Override
    public IProdDosageFullViewEdit enterDoseNumber(String Dosage) {
        doseNumber.shouldBe(visible, Duration.ofSeconds(25)).setValue(Dosage);
        return UnifiedPageFactory.getProdDosageFullViewEditPage();
    }

    @Override
    public IProdDosageFullViewEdit clearDoseEndDate() {
        EndDate_Txt.shouldBe(visible, Duration.ofSeconds(5)).clear();
        return UnifiedPageFactory.getProdDosageFullViewEditPage();
    }

    @Override
    public IProdDosageFullViewEdit clearFrequency() {
        frequency.shouldBe(visible, Duration.ofSeconds(5)).clear();
        return UnifiedPageFactory.getProdDosageFullViewEditPage();
    }

    @Override
    public IProdDosageFullViewEdit enterDoseStartDate(String DoseStartDate) {
        StartDate_Txt.shouldBe(visible, TimeUtils.TIMEOUT_XL).setValue(DoseStartDate);
        return UnifiedPageFactory.getProdDosageFullViewEditPage();
    }

    @Override
    public IProdDosageFullViewEdit enterDurationOfDrugAdministration(String DoseStartDate) {
        duration_of_Drug_Administration.shouldBe(visible, TimeUtils.TIMEOUT_XL).setValue(DoseStartDate);
        return UnifiedPageFactory.getProdDosageFullViewEditPage();
    }


    @Override
    public IProdDosageFullViewEdit verifyToolTip(String label, String toolTip) {
        Assert.assertEquals(toolTip,fullViewEditComponent.getToolTipTextMessage(label),
                "ToolTip text message for label "+label+" is incorrect");
        return this;
    }

    @Override
    public IProdDosageFullViewEdit verifyWarningDVC(String label, String expectedDVC) {

        String actualDVC = fullViewEditComponent.getFieldWarningMessage(label);
        Assert.assertEquals(expectedDVC, actualDVC);
        return UnifiedPageFactory.getProdDosageFullViewEditPage();
    }
    @Override
    public IProdDosageFullViewEdit verifyHelperMessageExist( String expectedMessage) {

       $x("//*[text()='"+expectedMessage+"']").shouldBe(exist,Duration.ofSeconds(20))
               .scrollIntoView(INLINE_CENTER).exists();

        return UnifiedPageFactory.getProdDosageFullViewEditPage();
    }

    @Override
    public IProdDosageFullViewEdit enterDoseEndDate(String DoseEndDate) {
        EndDate_Txt.shouldBe(visible, Duration.ofSeconds(5)).setValue(DoseEndDate);
        waitABit();
        return UnifiedPageFactory.getProdDosageFullViewEditPage();
    }

    @Override
    public IProdDosageFullViewEdit enterDose(String Dose) {
        dosageDose.shouldBe(visible, Duration.ofSeconds(5)).setValue(Dose);
        return UnifiedPageFactory.getProdDosageFullViewEditPage();
    }


    @Override
    public IProdDosageFullViewEdit setDoseAndUnit() {
        return UnifiedPageFactory.getProdDosageFullViewEditPage();
    }

    @Override
    public IProdDosageFullViewEdit setFrequency(String value) {
        getCaseProcessingComponents(ACTIVE_WINDOW_PARENT, UIStrings.FREQUENCY, this).selectPickList(value);
        return UnifiedPageFactory.getProdDosageFullViewEditPage();
    }

    @Override
    public IProdDosageFullViewEdit setRouteAdministration(String routeAdministration) {

        new Select($x("(//*[text()='"+UIStrings.ROUTE_OF_ADMINISTRATION+"']/parent::* //select)[last()]"))
                .selectByVisibleText(routeAdministration);
        return UnifiedPageFactory.getProdDosageFullViewEditPage();
    }

    @Override
    public IProdDosageFullViewEdit verifyRouteAdministrationEDQMIsDisabled() {

        Assert.assertFalse(route_of_Administration_EDQM.shouldBe(exist).scrollIntoView(INLINE_CENTER).isEnabled());

        return UnifiedPageFactory.getProdDosageFullViewEditPage();
    }

    @Override
    public IProdDosageFullViewEdit verifyAndSelectNFValues(String label, List<String> nfValues, String nfValue)
    {
        fullViewEditComponent.turnNFToggleOn(label);
        waitForHTML(); waitABit();
        List<String> actual  = fullViewEditComponent.getSelectPicklistValues(label.concat(UIStrings.NULL_FLAVOR_PREFIX));
        Assert.assertEquals(actual,nfValues);
        fullViewEditComponent.setValueToSelectField(label.concat(UIStrings.NULL_FLAVOR_PREFIX), nfValue);
        return UnifiedPageFactory.getProdDosageFullViewEditPage();

    }
    @Override
    public IProdDosageFullViewEdit verifyParentRouteAdministrationEDQMIsDisabled() {

        Assert.assertFalse(parent_route_of_Administration_EDQM.shouldBe(exist,Duration.ofSeconds(20)).scrollIntoView(INLINE_CENTER).isEnabled());

        return UnifiedPageFactory.getProdDosageFullViewEditPage();
    }

    @Override
    public IProdDosageFullViewEdit verifyNFListAndSelectRouteAdministrationNFValue(String nfValue) {
        $x("//*[contains(text(),'" + UIStrings.ROUTE_OF_ADMINISTRATION + "')]/ancestor::div[contains(@class,'customS')]/parent::*//input[contains(@name,'_NF_Toggle')]")
                .shouldBe(Condition.exist, Duration.ofSeconds(25)).execute(jsClick());

        Select field = new Select($x("(//*[text()='"+UIStrings.ROUTE_OF_ADMINISTRATION+" (NullFlavor)']/parent::* //select)[last()]"));

        List<String> actualNFValues = field.getOptions().stream().map(e->e.getText()).collect(Collectors.toList());
        List<String> expectedNFValues = List.of("--None--",NF.UNK.getText(),NF.ASKU.getText(),NF.NASK.getText());

        Assert.assertEquals(actualNFValues,expectedNFValues,"The values of actual NF is --> "+actualNFValues);

        field.selectByVisibleText(nfValue);

        return UnifiedPageFactory.getProdDosageFullViewEditPage();
    }


    @Override
    public IProdDosageFullViewEdit setParentRouteAdministration(String parentRouteAdministration) {

        new Select($x("(//*[text()='"+UIStrings.PARENT_ROUTE_OF_ADMINISTRATION+"']/parent::* //select)[last()]"))
                .selectByVisibleText(parentRouteAdministration);
        return UnifiedPageFactory.getProdDosageFullViewEditPage();
    }

    @Override
    public IProdDosageFullViewEdit verifyNFListAndSelectParentRouteAdministrationNFValue(String nfValue) {
        $x("//*[contains(text(),'" + UIStrings.PARENT_ROUTE_OF_ADMINISTRATION + "')]/ancestor::div[contains(@class,'customS')]/parent::*//input[contains(@name,'_NF_Toggle')]")
                .shouldBe(Condition.exist, Duration.ofSeconds(25)).execute(jsClick());

        Select field = new Select($x("(//*[text()='"+UIStrings.PARENT_ROUTE_OF_ADMINISTRATION+" (NullFlavor)']/parent::* //select)[last()]"));

        List<String> actualNFValues = field.getOptions().stream().map(e->e.getText()).collect(Collectors.toList());
        List<String> expectedNFValues = List.of("--None--",NF.UNK.getText(),NF.ASKU.getText(),NF.NASK.getText());

        Assert.assertEquals(actualNFValues,expectedNFValues,"The values of actual NF is --> "+actualNFValues);

        field.selectByVisibleText(nfValue);



        return UnifiedPageFactory.getProdDosageFullViewEditPage();
    }

    @Override
    public IProdDosageFullViewEdit verifyDoseSequencePickListValue(String label, List<String> expectedList) {
        List<String> actualList = fullViewEditComponent.getPickListValues(label);
        Assert.assertEquals(expectedList, actualList
                , "Actual Picklist is not matching for label --> " + label + actualList);
        return UnifiedPageFactory.getProdDosageFullViewEditPage();
    }

    @Override
    public IProdDosageFullViewEdit verifyVaccinationSitePickListValue(String label, List<String> expectedList) {

        List<String> actualValues = fullViewEditComponent.getComboListValue(UIStrings.VACCINATION_SITE);
        Assert.assertEquals(expectedList, actualValues
                , "Actual Picklist is not matching for label --> " + label + actualValues);
        return UnifiedPageFactory.getProdDosageFullViewEditPage();
    }

    @Override
    public IProdDosageFullViewEdit verifyHomeInfusionPickListValue(List<String> expectedList) {
        String label = UiSheetLabelsFromSnowflake_D_L.HOME_INFUSION__DRUG_VACCINE__DOSAGE_INFORMATION.getLocalizedLabel();
        List<String> actualList = fullViewEditComponent.getPickListValues(label);
        Assert.assertEquals(expectedList, actualList
                , "Actual Picklist is not matching for label --> " + label + actualList);
        return UnifiedPageFactory.getProdDosageFullViewEditPage();
    }

    @Override
    public IProdDosageFullViewEdit setCycleSeries(String value) {

        cycleSeries.shouldBe(visible, Duration.ofSeconds(20)).setValue(value);

        return UnifiedPageFactory.getProdDosageFullViewEditPage();
    }


    @Override
    public IProdDosageFullViewEdit selectVaccinationSitePickListValue(String value) {

        fullViewEditComponent.fillAndSelectInputField(UIStrings.VACCINATION_SITE,value);

        return UnifiedPageFactory.getProdDosageFullViewEditPage();
    }

    @Override
    public IProdDosageFullViewEdit selectDoseSequencePickListValue(String value) {

        getCaseProcessingComponents(ACTIVE_WINDOW_PARENT, UIStrings.DOSE_SEQUENCE, this).selectPickList(value);

        return UnifiedPageFactory.getProdDosageFullViewEditPage();
    }

    @Override
    public IProdDosageFullViewEdit selectDurationOfDrugAdminUnitPickListValue(String value) {

        getCaseProcessingComponents(parent, UIStrings.DURATION_OF_DRUG_ADMINISTRATION_UNIT, this).selectPickList(value);

        return UnifiedPageFactory.getProdDosageFullViewEditPage();
    }

    @Override
    public IProdDosageFullViewEdit selectDoseUnitPickListValue(String value) {

        getCaseProcessingComponents(parent, UIStrings.DOSE_UNIT, this).selectPickList(value);

        return UnifiedPageFactory.getProdDosageFullViewEditPage();
    }

    @Override
    public IProdDosageFullViewEdit selectHomeInfusionPickListValue(String value) {

        getCaseProcessingComponents(parent, UIStrings.HOME_INFUSION, this).selectPickList(value);

        return UnifiedPageFactory.getProdDosageFullViewEditPage();
    }

    @Override
    public IProdDosageFullViewEdit verifyLabel(String label) {
        fullViewEditComponent.checkIfFieldExists(label);
        return UnifiedPageFactory.getProdDosageFullViewEditPage();
    }


    @Override
    public IProdDosageFullViewEdit clickProdDosageNewButton() {
        getCaseProcessingComponents(parent, this).clickGridNewButton("Dosage Information");
        waitForSpinnerToDisappear();
        return UnifiedPageFactory.getProdDosageFullViewEditPage();
    }

    @Override
    public IProdDosageFullView clickProdDosageGridLink(String gridLink) {
        getCaseProcessingComponents(parent, this).clickGridLink("Start Date", gridLink);
        return UnifiedPageFactory.getProdDosageFullViewPage();
    }

    @Override
    public IProdDosageFullViewEdit clickProdDosageGridEditIcon(String gridLink) {
        getCaseProcessingComponents(parent, this).clickGridEditIcon("Dosage Information", gridLink);
        waitForSpinnerToDisappear();
        return UnifiedPageFactory.getProdDosageFullViewEditPage();
    }

    @Override
    public IProdDosageFullViewEdit clickProdDosageGridDeleteIcon(String gridLink) {
        getCaseProcessingComponents(parent, this).clickGridDeleteIcon("Medical History", gridLink);
        waitForSpinnerToDisappear();
        return UnifiedPageFactory.getProdDosageFullViewEditPage();
    }

    @Override
    public IProdDosageFullViewEdit clickProdDosageSaveButton() {
        fullViewEditComponent.clickOnSaveButton();
        return UnifiedPageFactory.getProdDosageFullViewEditPage();
    }

    @Override
    public IProdDosageFullViewEdit clickOnSaveButtonToVerifyDVC() {
        fullViewEditComponent.clickOnSaveButtonToVerifyDVC();
        return UnifiedPageFactory.getProdDosageFullViewEditPage();
    }

    @Override
    public IProdDosageFullViewEdit checkContinuingBox() {
        JavaScriptFunction.waitForPageLoad();
        continuing_CB.click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getProdDosageFullViewEditPage();
    }

    @Override
    public IProdDosageFullViewEdit selectActionTaken(String value) {
        action_Taken.setValue(value);
        action_Taken.selectOptionContainingText(value);
        return UnifiedPageFactory.getProdDosageFullViewEditPage();
    }

    @Override
    public IProdDosageFullViewEdit fillDosageInformationFields(DosageComponentModel dosageModel) {
        if (Objects.nonNull(dosageModel.getStartDate())) {
            enterDoseStartDate(StringUtilInternal.prepareStringForDateInput(dosageModel.getStartDate()));
        }
        if (Objects.nonNull(dosageModel.getEndDate())) {
            enterDoseEndDate(StringUtilInternal.prepareStringForDateInput(dosageModel.getEndDate()));
        }
        if(Objects.nonNull(dosageModel.getDurationOfAdministration())){
            enterDurationOfDrugAdministration(dosageModel.getDurationOfAdministration());
        }
        if(Objects.nonNull(dosageModel.getDurationOfAdministrationUnit())){
            selectDurationOfDrugAdminUnitPickListValue(dosageModel.getDurationOfAdministrationUnit());
        }
        if(Objects.nonNull(dosageModel.getDosageText())){
            enterDosage(dosageModel.getDosageText());
        }
        if(Objects.nonNull(dosageModel.getDose())){
            enterDose(dosageModel.getDose());
        }
        if(Objects.nonNull(dosageModel.getDoseUnit())){
            selectDoseUnitPickListValue(dosageModel.getDoseUnit());
        }
        if(Objects.nonNull(dosageModel.getFrequency())){
            setFrequency(dosageModel.getFrequency());
        }
        if(Objects.nonNull(dosageModel.getRouteOfAdministration())){
            setRouteAdministration(dosageModel.getRouteOfAdministration());
        }
        if(Objects.nonNull(dosageModel.getParentRouteOfAdministration())){
            setParentRouteAdministration(dosageModel.getParentRouteOfAdministration());
        }
        if(Objects.nonNull(dosageModel.getDoseSequence())){
            selectDoseSequencePickListValue(dosageModel.getDoseSequence());
        }
        if(Objects.nonNull(dosageModel.getHomeInfusion())){
            selectHomeInfusionPickListValue(dosageModel.getHomeInfusion());
        }
        if(Objects.nonNull(dosageModel.getDoseNumber())){
            enterDoseNumber(dosageModel.getDoseNumber());
        }
        if(Objects.nonNull(dosageModel.getVaccinationSite())){
            selectVaccinationSitePickListValue(dosageModel.getVaccinationSite());
        }
        if(Objects.nonNull(dosageModel.getCycleSeries())){
            setCycleSeries(dosageModel.getCycleSeries());
        }
        if(Objects.nonNull(dosageModel.getRouteOfAdministrationNF())){
            verifyNFListAndSelectRouteAdministrationNFValue(dosageModel.getRouteOfAdministrationNF());
        }

        return UnifiedPageFactory.getProdDosageFullViewEditPage();
    }
}
