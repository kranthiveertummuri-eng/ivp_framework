package domain.web.page_objects_unified.pages;

import com.aventstack.extentreports.Status;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import data.sobjectfields.ParentFields;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.pageobjects.components.FullViewEditComponent;
import org.testng.Assert;
import reporting.ExtentReports.ExtentTestManager;
import utils.JavaScriptFunction;
import utils.TimeUtils;

import java.time.Duration;
import java.util.List;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;
import static utils.TimeUtils.waitABit;

public class ParentFullViewEdit implements IParentFullViewEdit {


    //private final SelenideElement parent=$x("//section[@class='tabContent active']");
    private final SelenideElement parent = $x("//*");

    private final SelenideElement dob = parent.$$("label").findBy(text("Date of Birth")).parent().$x(".//input");
    private final SelenideElement lmp = parent.$$("label").findBy(text("Last Menstrual Period")).parent().$x(".//input");

    private final SelenideElement initial = parent.$$("span").findBy(text("Initials")).parent().$x(".//input");

    private final SelenideElement comments = parent.$$("label").findBy(text("Comments")).parent().$x(".//textarea[contains(@name, 'Comment_EN') and not (contains(@name, 'Preg'))]");
    private final SelenideElement pregnant_disabled = parent.$x(".//div[contains(@class, 'disableField') and contains(@id, 'Pregnant__c')]");
    private final SelenideElement lmp_disabled = parent.$x(".//div[contains(@class, 'disableField') and contains(@id, 'LMP_Date__c')]");
    private final SelenideElement breastfeeding_disabled = parent.$x(".//div[contains(@class, 'disableField') and contains(@id, 'Breastfeeding__c')]");

    //Pregnancy Details
    private final SelenideElement pregSection_disabled = parent.$x(".//div[contains(@class, 'disableField') and contains(@id, 'sPregnancy')]");
    private final SelenideElement dueDate = parent.$$("label").findBy(text("Due Date")).parent().$x(".//input");
    private final SelenideElement numOfFetus = parent.$$("label").findBy(text("Number of Fetus(es)")).parent().$x(".//input");
    private final SelenideElement pregComments = parent.$$("label").findBy(text("Comments")).parent().$x(".//textarea[contains(@name, 'Preg_Comment_EN')]");
   /* private final SelenideElement gestationPeriod= parent.$$("label").findBy(text("Gestation Period")).parent().$x(".//input");
    private final SelenideElement gestationPeriodUnit= parent.$$("label").findBy(text("Unit")).parent().$x(".//input[contains(@name, 'Gestation_Period_Unit')]");*/

    FullViewEditComponent fullViewEditComponent = new FullViewEditComponent(ParentFields.PARENT_OBJECT_NAME);

    @Override
    public IParentFullViewEdit clearLMPdate() {
        lmp.clear();
        return UnifiedPageFactory.getParentFullViewEditPage();
    }

    @Override
    public IParentFullViewEdit selectInitialNFValue(String nfValue) {
        getCaseProcessingComponents(parent, this).nullFlavorToggleOnOff("Initial", "On");
        getCaseProcessingComponents(parent, this).selectNullFlavorOptions("Initial", nfValue);
        return UnifiedPageFactory.getParentFullViewEditPage();
    }

    @Override
    public IParentFullViewEdit setInitial(String initials) {
        fullViewEditComponent.setValueToInputField(ParentFields.INITIALS, initials);
        return UnifiedPageFactory.getParentFullViewEditPage();
    }

    @Override
    public IParentFullViewEdit setDateOfBirth(String dateOfBirthValue) {
        dob.shouldBe(Condition.visible, Duration.ofSeconds(3)).setValue(dateOfBirthValue);
        return UnifiedPageFactory.getParentFullViewEditPage();
    }

    @Override
    public IParentFullViewEdit selectDateOfBirthNFValue(String nfValue) {
        getCaseProcessingComponents(parent, this).nullFlavorToggleOnOff("Birth_Date", "On");
        getCaseProcessingComponents(parent, this).selectNullFlavorOptions("Birth_Date", nfValue);
        return UnifiedPageFactory.getParentFullViewEditPage();
    }

    @Override
    public IParentFullViewEdit setAge(String age, String ageUnitValue) {
        getCaseProcessingComponents(parent, this).selectItem(parent, "Age", age, ageUnitValue);
        return UnifiedPageFactory.getParentFullViewEditPage();
    }

    @Override
    public IParentFullViewEdit selectAgeGroup(String ageGroup) {
        getCaseProcessingComponents(parent, this).selectItem(parent, "Age Group", ageGroup);
        return UnifiedPageFactory.getParentFullViewEditPage();
    }

    @Override
    public IParentFullViewEdit selectGender(String gender) {
        fullViewEditComponent.setValueToComboBoxField(UiSheetLabelsFromSnowflake_D_L.GENDER__PARENT__PARENT_DETAILS.getLocalizedLabel(), gender);
        return UnifiedPageFactory.getParentFullViewEditPage();
    }

    @Override
    public IParentFullViewEdit selectGenderNFValue(String nfValue) {
        getCaseProcessingComponents(parent, this).nullFlavorToggleOnOff("Gender", "On");
        getCaseProcessingComponents(parent, this).selectNullFlavorOptions("Gender", nfValue);
        return UnifiedPageFactory.getParentFullViewEditPage();
    }

    @Override
    public IParentFullViewEdit setWeight(String weight, String weightUnit) {
        getCaseProcessingComponents(parent, this).selectItem(parent, "Weight", weight, weightUnit);
        return UnifiedPageFactory.getParentFullViewEditPage();
    }

    @Override
    public IParentFullViewEdit setHeight(String height, String heightUnit) {
        getCaseProcessingComponents(parent, this).selectItem(parent, "Height", height, heightUnit);
        return UnifiedPageFactory.getParentFullViewEditPage();
    }

    @Override
    public IParentFullViewEdit selectPregnant(String pregnantValue) {
        getCaseProcessingComponents(parent, "Pregnant", this).selectItem(pregnantValue);
        return UnifiedPageFactory.getParentFullViewEditPage();
    }

    @Override
    public IParentFullViewEdit setLMPDate(String lmpDateValue) {
        lmp.shouldBe(visible, Duration.ofSeconds(10)).clear();
        Selenide.sleep(300);
        lmp.shouldBe(visible, Duration.ofSeconds(3)).val(lmpDateValue);
        Selenide.sleep(500);
        return UnifiedPageFactory.getParentFullViewEditPage();
    }

    @Override
    public IParentFullViewEdit selectLMPDateNFValue(String nfValue) {
        getCaseProcessingComponents(parent, this).nullFlavorToggleOnOff("LMP_Date", "On");
        getCaseProcessingComponents(parent, this).selectNullFlavorOptions("LMP_Date", nfValue);
        return UnifiedPageFactory.getParentFullViewEditPage();
    }

    @Override
    public IParentFullViewEdit selectBreastFeeding(String breastFeeding) {
        getCaseProcessingComponents(parent, "Breastfeeding", this).selectItem(breastFeeding);
        return UnifiedPageFactory.getParentFullViewEditPage();
    }

    @Override
    public IParentFullViewEdit selectEthnicity(String ethnicity) {
        getCaseProcessingComponents(parent, this).selectItem(parent, "Ethnicity", ethnicity);
        return UnifiedPageFactory.getParentFullViewEditPage();
    }

    @Override
    public IParentFullViewEdit setComments(String CommentsValue) {
        comments.shouldBe(Condition.visible, Duration.ofSeconds(3)).setValue(CommentsValue);
        return UnifiedPageFactory.getParentFullViewEditPage();
    }

    @Override
    public IParentFullViewEdit setDueDate(String dueDateValue) {
        dueDate.shouldBe(Condition.visible, Duration.ofSeconds(3)).setValue(dueDateValue);
        return UnifiedPageFactory.getParentFullViewEditPage();
    }

    @Override
    public IParentFullViewEdit selectPregnancyType(String pregType) {
        getCaseProcessingComponents(parent, "Pregnancy Type", this).selectItem(pregType);
        return UnifiedPageFactory.getParentFullViewEditPage();
    }

    @Override
    public IParentFullViewEdit setNumberOfFetus(String numOfFetusValue) {
        numOfFetus.shouldBe(Condition.visible, Duration.ofSeconds(3)).setValue(numOfFetusValue);
        return UnifiedPageFactory.getParentFullViewEditPage();
    }


    @Override
    public IParentFullViewEdit setGestationPeriod(String gestationPeriod, String gestationPeriodUnit) {
        getCaseProcessingComponents(parent, this).selectItem(parent, "Gestation Period", gestationPeriod, gestationPeriodUnit);
        return UnifiedPageFactory.getParentFullViewEditPage();
    }

    @Override
    public IParentFullViewEdit setPregnancyComments(String pregCommentsValue) {
        pregComments.shouldBe(Condition.visible, Duration.ofSeconds(3)).setValue(pregCommentsValue);
        return UnifiedPageFactory.getParentFullViewEditPage();
    }

    @Override
    public IParentFullViewEdit checkLMPFieldDisabled() {
        lmp_disabled.shouldBe(visible, Duration.ofSeconds(3)).isDisplayed();
        return UnifiedPageFactory.getParentFullViewEditPage();
    }

    @Override
    public IParentFullViewEdit checkBreastFeedingFieldDisabled() {
        breastfeeding_disabled.shouldBe(visible, Duration.ofSeconds(3)).isDisplayed();
        return UnifiedPageFactory.getParentFullViewEditPage();
    }

    @Override
    public IParentFullViewEdit checkPregnancyFieldDisabled() {
        pregnant_disabled.shouldBe(visible, Duration.ofSeconds(3)).isDisplayed();
        return UnifiedPageFactory.getParentFullViewEditPage();
    }

    @Override
    public IParentFullViewEdit checkPregnancySectionDisabled() {
        pregSection_disabled.shouldBe(visible, Duration.ofSeconds(3)).isDisplayed();
        return UnifiedPageFactory.getParentFullViewEditPage();
    }

    @Override
    public IParentFullViewEdit selectNFToggle(String labelName, String nfOption) {
        getCaseProcessingComponents(parent, this).nullFlavorToggleOnOff(labelName, nfOption);
        return UnifiedPageFactory.getParentFullViewEditPage();
    }

    @Override
    public List<String> getNullFlavorOptions(String labelName) {

        List<String> nfValues = getCaseProcessingComponents(parent, this).getNullFlavorOptions(labelName);
        ExtentTestManager.getTest().createNode(labelName + " NF Values:").log(Status.INFO, labelName + " NF Values:" + nfValues.toString());

        return nfValues;
    }

    @Override
    public IParentFullViewEdit verifyThatRaceFieldIsPresent() {
        JavaScriptFunction.waitForHTML(); waitABit();
        TimeUtils.tryWaitUntil(()-> fullViewEditComponent.checkIfFieldExists(UiSheetLabelsFromSnowflake_M_Z.RACE__PARENT__PARENT_DETAILS.getLocalizedLabel()));
        Assert.assertTrue(fullViewEditComponent.checkIfFieldExists(UiSheetLabelsFromSnowflake_M_Z.RACE__PARENT__PARENT_DETAILS.getLocalizedLabel()), "Race field is not present");
        return UnifiedPageFactory.getParentFullViewEditPage();
    }

    @Override
    public IParentFullViewEdit setRace(List<String> races) {
        TimeUtils.tryWaitUntil(() -> fullViewEditComponent.checkIfFieldExists(UiSheetLabelsFromSnowflake_M_Z.RACE__PARENT__PARENT_DETAILS.getLocalizedLabel()));
        fullViewEditComponent.setValuesToChosenInDuelingList(UiSheetLabelsFromSnowflake_M_Z.RACE__PARENT__PARENT_DETAILS.getLocalizedLabel(), races);
        return UnifiedPageFactory.getParentFullViewEditPage();
    }

    @Override
    public ICaseDetails clickSave() {
        fullViewEditComponent.clickOnSaveButton();
        return UnifiedPageFactory.getCaseDetailsPage();
    }


}
