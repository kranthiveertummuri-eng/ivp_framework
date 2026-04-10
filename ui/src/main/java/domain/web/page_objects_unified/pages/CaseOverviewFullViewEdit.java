package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.sobjectfields.CaseFields;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.pageobjects.components.FullViewEditComponent;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import org.openqa.selenium.Keys;
import org.testng.Assert;
import utils.DateUtil;
import utils.JavaScriptFunction;
import utils.LocalizationUtils;
import utils.TimeUtils;

import java.time.Duration;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.actions;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;
import static utils.JavaScriptFunction.jsClick;
import static utils.SeleniumUtils.INLINE_CENTER;

public class CaseOverviewFullViewEdit implements ICaseOverviewFullViewEdit {
    private final SelenideElement parent = GlobalHeader.ACTIVE_WINDOW_PARENT;
    private final SelenideElement caseOverviewCaseType = parent.$x(".//*[text()='Case Type']/parent::* //input");
    private final SelenideElement caseOverviewCaseCat =  parent.$x(".//*[text()='Case Category']/parent::* //input");

    private final SelenideElement caseOverviewCountryOfIncidence = $x("//input[contains(@name,'__Country_Of_Incidence__c')]");
    private final SelenideElement caseOverviewOverrideCSCB = $x("//label/following-sibling::div/span/input[contains(@name,'__Override_Case_Seriousness__c')]");

    private final SelenideElement caseOverviewNonSeriousCB = $x("//span[text()='Non-Serious']/parent::label/following-sibling::div/span/input[contains(@name,'__Non_Serious__c')]");
    private final SelenideElement caseOverviewMedicallySignificantCB = $x("//span[text()='Medically Significant']/parent::label/following-sibling::div/span/input[contains(@name,'Medically_Significant__c')]");
    private final SelenideElement caseOverviewRequiringInterventionCB = $x("//span[text()='Requiring Intervention']/parent::label/following-sibling::div/span/input[contains(@name,'__Intervention_Required__c')]");
    private final SelenideElement caseOverviewCausedProlongedHospitalizationCB = $x("//span[text()='Caused / Prolonged Hospitalization']/parent::label/following-sibling::div/span/input[contains(@name,'__Hospitalization__c')]");
    private final SelenideElement caseOverviewLifeThreateningCB = $x("//span[text()='Life Threatening']/parent::label/following-sibling::div/span/input[contains(@name,'__Life_Threatening__c')]");
    private final SelenideElement caseOverviewResultsinDeathCB = $x("//span[text()='Results in Death']/parent::label/following-sibling::div/span/input[contains(@name,'__Death__c')]");
    private final SelenideElement caseOverviewDisablingIncapacitatingCB = $x("//span[text()='Disabling / Incapacitating']/parent::label/following-sibling::div/span/input[contains(@name,'__Disabling__c')]");
    private final SelenideElement caseOverviewCongenitalAnomalyBirthDefectCB = $x("//span[text()='Congenital Anomaly / Birth Defect']/parent::label/following-sibling::div/span/input[contains(@name,'__Congenital_Anomaly__c')]");
    private final SelenideElement caseOverviewJustificationTextbox = $x("//textarea[contains(@name,'__Seriousness_Override_Justif_EN__c')]");
    private final SelenideElement studyPopMessage = $x("//p[text()='Study & CSR Study Product Group Details will be removed. Are you sure you want to proceed?']");
    private final SelenideElement studyPopMessageYesBtn = $x("//p[text()='Study & CSR Study Product Group Details will be removed. Are you sure you want to proceed?']/parent::*/following-sibling::footer//button[2]");
    private final SelenideElement studyRecordDeleteMsg = $x(" //span[text()='Delete Successful']");
    private final SelenideElement literaturePopMessage = $x("//p[text()='Literature Details will be removed. Are you sure you want to proceed?']");
    private final SelenideElement literaturePopMessageYesBtn = $x("//p[text()='Literature Details will be removed. Are you sure you want to proceed?']/parent::*/following-sibling::footer//button[2]");
    private final SelenideElement caseOverviewCaseCategory = $x("//input[contains(@name,'__Category__c')]");
    private final SelenideElement mrdCalendarButton = Selenide.$x("//div[contains(@class,'IVPBASECSRDate')]//lightning-primitive-icon");
    private final SelenideElement mrdInput = Selenide.$x("//input[@name = '" + CaseFields.MANUFACTURER_RECEIPT_DATE.getName() + "']");
    private final SelenideElement todayButton = Selenide.$x("//lightning-calendar//button[@name='today']");
    private final SelenideElement caseCategory = parent.$x(".//*[text()='Case Category']/parent::* //input");

    private final FullViewEditComponent fullViewEditComponent = new FullViewEditComponent(parent);


    @Override
    public ICaseOverviewFullViewEdit clickOnCancelButtonFullView() {
        getCaseProcessingComponents(parent, this).clickOnCancelButtonFullView();
        return UnifiedPageFactory.getCaseOverviewFullViewEdit();
    }

    @Override
    public ICaseOverviewFullViewEdit clickOnSaveButtonFullView() {
        getCaseProcessingComponents(parent, this).clickOnSaveButtonFullView();
        TimeUtils.tryWaitUntil(() -> !fullViewEditComponent.checkIfButtonExists(UIStrings.SAVE));
        return UnifiedPageFactory.getCaseOverviewFullViewEdit();
    }

    @Override
    public ICaseOverviewFullViewEdit verifyNumberofPatientDisable() {
        getCaseProcessingComponents(parent, this).verifyFieldDisabled(parent, "Number of Patients");
        return UnifiedPageFactory.getCaseOverviewFullViewEdit();
    }

    @Override
    public ICaseOverviewFullViewEdit verifyLiteraturePopMessage() {
        literaturePopMessage.shouldBe(visible).exists();
        return UnifiedPageFactory.getCaseOverviewFullViewEdit();
    }

    @Override
    public ICaseOverviewFullViewEdit verifyStudyPopMessage() {
        studyPopMessage.shouldBe(visible, Duration.ofSeconds(30)).exists();
        return UnifiedPageFactory.getCaseOverviewFullViewEdit();
    }

    @Override
    public ICaseOverviewFullViewEdit verifyDeleteMsg() {
        studyRecordDeleteMsg.shouldBe(visible).exists();
        return UnifiedPageFactory.getCaseOverviewFullViewEdit();
    }

    @Override
    public ICaseOverviewFullViewEdit clickStudyPopMessageYesBtn() {
        studyPopMessageYesBtn.shouldBe(visible).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getCaseOverviewFullViewEdit();
    }

    @Override
    public ICaseOverviewFullViewEdit clickLiteraturePopMessageYesBtn() {
        literaturePopMessageYesBtn.shouldBe(visible).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getCaseOverviewFullViewEdit();
    }

    @Override
    public ICaseOverviewFullViewEdit clearCaseType() {
        caseOverviewCaseType.shouldBe(visible, Duration.ofSeconds(30)).clear();
        return UnifiedPageFactory.getCaseOverviewFullViewEdit();
    }

    @Override
    public ICaseOverviewFullViewEdit clearCaseCat() {
        caseOverviewCaseCat.shouldBe(visible, Duration.ofSeconds(30)).clear();
        return UnifiedPageFactory.getCaseOverviewFullViewEdit();
    }

    @Override
    public ICaseOverviewFullViewEdit clearCountryOfIncidence() {
        caseOverviewCountryOfIncidence.shouldBe(visible, Duration.ofSeconds(30)).clear();
        return UnifiedPageFactory.getCaseOverviewFullViewEdit();
    }

    @Override
    public ICaseOverviewFullViewEdit enterJustificatonText(String JustiText) {
        caseOverviewJustificationTextbox.shouldBe(visible).sendKeys(JustiText);
        return UnifiedPageFactory.getCaseOverviewFullViewEdit();
    }

    @Override
    public ICaseOverviewFullViewEdit clickOverrideCSCB() {
        caseOverviewOverrideCSCB.shouldBe(enabled, Duration.ofSeconds(10));
        if (!(caseOverviewOverrideCSCB.isSelected()))
            caseOverviewOverrideCSCB.execute(jsClick());
        return UnifiedPageFactory.getCaseOverviewFullViewEdit();
    }

    @Override
    public ICaseOverviewFullViewEdit clickNonseriousCB() {
        caseOverviewNonSeriousCB.shouldBe(enabled, Duration.ofSeconds(10));
        if (!(caseOverviewNonSeriousCB.isSelected()))
            caseOverviewNonSeriousCB.click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getCaseOverviewFullViewEdit();
    }

    @Override
    public ICaseOverviewFullViewEdit clickMedicallySignificantCB() {
        caseOverviewMedicallySignificantCB.shouldBe(enabled, Duration.ofSeconds(10));
        if (!(caseOverviewMedicallySignificantCB.isSelected()))
            caseOverviewMedicallySignificantCB.click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getCaseOverviewFullViewEdit();
    }

    @Override
    public ICaseOverviewFullViewEdit clickRequiringInterventionCB() {
        caseOverviewRequiringInterventionCB.shouldBe(enabled, Duration.ofSeconds(10));
        if (!(caseOverviewRequiringInterventionCB.isSelected()))
            caseOverviewRequiringInterventionCB.click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getCaseOverviewFullViewEdit();
    }

    @Override
    public ICaseOverviewFullViewEdit clickCausedProlongedHospitalizationCB() {
        caseOverviewCausedProlongedHospitalizationCB.shouldBe(enabled, Duration.ofSeconds(10));
        if (!(caseOverviewCausedProlongedHospitalizationCB.isSelected()))
            caseOverviewCausedProlongedHospitalizationCB.click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getCaseOverviewFullViewEdit();
    }

    @Override
    public ICaseOverviewFullViewEdit clickLifeThreateningCB() {
        caseOverviewLifeThreateningCB.shouldBe(enabled, Duration.ofSeconds(10));
        if (!(caseOverviewLifeThreateningCB.isSelected()))
            caseOverviewLifeThreateningCB.execute(jsClick());
        return UnifiedPageFactory.getCaseOverviewFullViewEdit();
    }
    @Override
    public ICaseOverviewFullViewEdit unCheckLifeThreateningCB() {
        if (caseOverviewLifeThreateningCB.isSelected())
            caseOverviewLifeThreateningCB.execute(jsClick());
        return UnifiedPageFactory.getCaseOverviewFullViewEdit();
    }

    @Override
    public ICaseOverviewFullViewEdit clickResultsinDeathCB() {
        caseOverviewResultsinDeathCB.shouldBe(enabled, Duration.ofSeconds(10));
        if (!(caseOverviewResultsinDeathCB.isSelected()))
            caseOverviewResultsinDeathCB.click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getCaseOverviewFullViewEdit();
    }

    @Override
    public ICaseOverviewFullViewEdit clickDisablingIncapacitatingCB() {
        caseOverviewDisablingIncapacitatingCB.shouldBe(enabled, Duration.ofSeconds(10));
        if (!(caseOverviewDisablingIncapacitatingCB.isSelected()))
            caseOverviewDisablingIncapacitatingCB.click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getCaseOverviewFullViewEdit();
    }

    @Override
    public ICaseOverviewFullViewEdit clickCongenitalAnomalyBirthDefectCB() {
        caseOverviewCongenitalAnomalyBirthDefectCB.shouldBe(enabled, Duration.ofSeconds(10));
        if (!(caseOverviewCongenitalAnomalyBirthDefectCB.isSelected()))
            caseOverviewCongenitalAnomalyBirthDefectCB.click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getCaseOverviewFullViewEdit();
    }

    @Override
    public ICaseOverviewFullViewEdit selectCountryOfIncidence(String countryOfIncidence) {
        selectItem(parent, "Country Of Incidence", countryOfIncidence);
        return UnifiedPageFactory.getCaseOverviewFullViewEdit();
    }

    @Override
    public ICaseOverviewFullViewEdit verifyCOIChange(String val) {
        SelenideElement msg = $x("//button[text()='" + val + "']"); // val = Continue or Cancel
        msg.shouldBe(visible, Duration.ofSeconds(15)).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getCaseOverviewFullViewEdit();
    }

    @Override
    public ICaseOverviewFullViewEdit selectCaseType(String caseType) {
        caseOverviewCaseType.shouldBe(visible).clear();
        selectItem(parent, "Case Type", caseType);
        return UnifiedPageFactory.getCaseOverviewFullViewEdit();
    }
    @Override
    public ICaseOverviewFullViewEdit selectCaseValidity(String caseValidity) {
        TimeUtils.tryWaitUntil(() -> fullViewEditComponent.checkIfFieldIsVisible(UiSheetLabelsFromSnowflake_A_C.CASE_VALIDITY__CASE_OVERVIEW__NA.getLocalizedLabel()), TimeUtils.TIMEOUT_XL);
        fullViewEditComponent.setValueToComboBoxField(UiSheetLabelsFromSnowflake_A_C.CASE_VALIDITY__CASE_OVERVIEW__NA.getLocalizedLabel(), caseValidity);
        return UnifiedPageFactory.getCaseOverviewFullViewEdit();
    }

    @Override
    public ICaseOverviewFullViewEdit selectCaseCategory(String caseCategory) {
        JavaScriptFunction.waitForPageLoadNew();
        caseOverviewCaseCategory.shouldBe(visible).clear();
        selectItem(parent, "Case Category", caseCategory);
        return UnifiedPageFactory.getCaseOverviewFullViewEdit();

    }
    @Override
    public ICaseOverviewFullViewEdit verifyCaseCategoryPickListValues(List<String> expectedValues) {

        Selenide.executeJavaScript("arguments[0].focus();",caseCategory);
        List<String> actual = caseCategory.$$x("./ancestor::span/following-sibling::* //li//span")
                .stream().map(e->e.getText()).sorted().collect(Collectors.toList());
        Assert.assertEquals(actual,expectedValues);
        return UnifiedPageFactory.getCaseOverviewFullViewEdit();

    }

    public void selectItem(SelenideElement parent, String comboboxName, String item) {
        SelenideElement comboboxInput = parent.$$x(".//label").find(exactText(comboboxName)).parent().parent().parent().$x(".//input");
        //JavaScriptFunction.waitForPageLoad();
        JavaScriptFunction.waitForElementGetLoad(comboboxInput);
        comboboxInput.shouldBe(visible, Duration.ofSeconds(10)).shouldBe(enabled, Duration.ofSeconds(10));
        JavaScriptFunction.scrollIntoView(comboboxInput);
        comboboxInput.clear();
        comboboxInput.sendKeys(item);
        Selenide.sleep(300);
        actions().sendKeys(Keys.ARROW_DOWN).pause(500).sendKeys(Keys.ENTER).build().perform();
        actions().doubleClick(comboboxInput);

    }

    @Override
    public ICaseOverviewFullViewEdit selectMrdJustification(String mrdJustification) {
        fullViewEditComponent.setValueToComboBoxField(UiSheetLabelsFromSnowflake_M_Z.MRD_JUSTIFICATION__CASE_OVERVIEW__NA.getLocalizedLabel(), mrdJustification);
        return UnifiedPageFactory.getCaseOverviewFullViewEdit();
    }

    @Override
    public ICaseOverviewFullViewEdit verifyIfMrdJustificationOtherIsEnabled(Boolean shouldBeEnabled) {
        TimeUtils.tryWaitUntil(() -> fullViewEditComponent.checkIfFieldIsEnabled(UiSheetLabelsFromSnowflake_M_Z.MRD_JUSTIFICATION_DESCRIPTION__CASE_OVERVIEW__NA.getLocalizedLabel()) == shouldBeEnabled);
        Assert.assertEquals(fullViewEditComponent.checkIfFieldIsEnabled(UiSheetLabelsFromSnowflake_M_Z.MRD_JUSTIFICATION_DESCRIPTION__CASE_OVERVIEW__NA.getLocalizedLabel()), shouldBeEnabled,
                "MRD Justification Description e");
        return UnifiedPageFactory.getCaseOverviewFullViewEdit();
    }
    @Override
    public ICaseOverviewFullViewEdit setMrdJustificationDescription(String mrdJustification) {
        fullViewEditComponent.setValueToTextAreaField(UiSheetLabelsFromSnowflake_M_Z.MRD_JUSTIFICATION_DESCRIPTION__CASE_OVERVIEW__NA.getLocalizedLabel(), mrdJustification);
        return UnifiedPageFactory.getCaseOverviewFullViewEdit();
    }

    @Override
    public ICaseOverviewFullViewEdit setMrdAsToday() {
        mrdCalendarButton.shouldBe(visible).execute(jsClick());
        todayButton.shouldBe(visible).execute(jsClick());
        return UnifiedPageFactory.getCaseOverviewFullViewEdit();
    }
    @Override
    public ICaseOverviewFullViewEdit setMrd(String date) {
        mrdInput.shouldBe(visible, TimeUtils.TIMEOUT_XL)
                .scrollIntoView(INLINE_CENTER)
                .setValue("")
                .setValue(date)
                .sendKeys(Keys.TAB);
        return UnifiedPageFactory.getCaseOverviewFullViewEdit();
    }

    @Override
    public ICaseOverviewFullViewEdit waitUntilLoaded() {
        TimeUtils.tryWaitUntil(() -> fullViewEditComponent.isSaveButtonEnabled(), TimeUtils.TIMEOUT_XXL);
        JavaScriptFunction.waitForPageLoadNew();
        return UnifiedPageFactory.getCaseOverviewFullViewEdit();
    }

    @Override
    public ICaseOverviewFullViewEdit fillFields(IntakeComponentModel intakeComponentModel) {
        if (intakeComponentModel.getCaseType() != null) {
            selectCaseType(intakeComponentModel.getCaseType());
        }
        if (intakeComponentModel.getCaseCategory() != null) {
            selectCaseCategory(intakeComponentModel.getCaseCategory());
        }
        if (intakeComponentModel.getCountryOfIncidence() != null) {
            if (intakeComponentModel.getCountryOfIncidence().isEmpty()) {
                fullViewEditComponent.setValueToInputField(LocalizationUtils.translate("Country Of Incidence"), "");
            } else {
                selectCountryOfIncidence(intakeComponentModel.getCountryOfIncidence());
            }
        }
        if (intakeComponentModel.getManufacturerReceiptDate() != null) {
            setMrd(DateUtil.convertLocalDateToStringFullDate(intakeComponentModel.getManufacturerReceiptDate()));
        }
        if (intakeComponentModel.getMrdJustification() != null) {
            selectMrdJustification(intakeComponentModel.getMrdJustification());
        }
        return UnifiedPageFactory.getCaseOverviewFullViewEdit();
    }
    @Override
    public ICaseOverviewFullViewEdit fillFields(CaseComponentModel caseComponentModel) {
        if (Objects.nonNull(caseComponentModel.getCaseType())) {
            selectCaseType(caseComponentModel.getCaseType().getLabelLocalized());
        }
        if (Objects.nonNull(caseComponentModel.getCaseCategory())) {
            selectCaseCategory(caseComponentModel.getCaseCategory().getLabelLocalized());
        }
        if (Objects.nonNull(caseComponentModel.getCountryOfIncidence())) {
            selectCountryOfIncidence(caseComponentModel.getCountryOfIncidence().getLabelLocalized());
        }
        if(Objects.nonNull(caseComponentModel.getCaseValidity())){
            selectCaseValidity(caseComponentModel.getCaseValidity().getValidity());
        }
        return UnifiedPageFactory.getCaseOverviewFullViewEdit();
    }

}
