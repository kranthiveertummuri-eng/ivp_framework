package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.SelenideElement;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.pageobjects.components.FullViewComponent;
import domain.web.pageobjects.components.GridComponent;
import domain.web.pageobjects.components.RelatedList;
import org.testng.Assert;
import data.constans.UIStrings;
import utils.TimeUtils;

import java.util.Arrays;
import java.util.List;

import static com.codeborne.selenide.Selenide.$x;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;
import static utils.LocalizationUtils.translate;

public class ParentFullView implements IParentFullView {

    private final SelenideElement parent = $x(".//section[contains(@class,'tabContent active')]");
    private final SelenideElement pageParent = $x("//*[@role='tabpanel'][@aria-expanded='true']//section[contains(@class, 'tabContent active')][.//h3//text()='" + translate(UIStrings.PARENT_DETAILS) + "']");

    private final GridComponent gridComponent = new GridComponent(pageParent);
    private final FullViewComponent fullViewComponent = new FullViewComponent(pageParent);

    @Override
    public IParentFullViewEdit clickOnEditButtonFullView() {
        getCaseProcessingComponents(parent, this).clickOnEditButtonFullView();
        return UnifiedPageFactory.getParentFullViewEditPage();
    }

    @Override
    public IParentFullView clickOnCancelButtonFullView() {
        getCaseProcessingComponents(parent, this).clickOnCancelButtonFullView();
        return UnifiedPageFactory.getParentFullViewPage();
    }

    @Override
    public IParentFullView clickOnSaveButtonFullView() {
        getCaseProcessingComponents(parent, this).clickOnSaveButtonFullView();
        return UnifiedPageFactory.getParentFullViewPage();
    }

    @Override
    public IParentFullView verifyInitialNFValue(String nfValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Initials (NullFlavor)", nfValue);
        return UnifiedPageFactory.getParentFullViewPage();
    }

    @Override
    public IParentFullView verifyInitial(String initial) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Initials", initial);
        return UnifiedPageFactory.getParentFullViewPage();
    }

    @Override
    public IParentFullView verifyDateOfBirth(String dateOfBirth) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Date of Birth (actual)", dateOfBirth);
        return UnifiedPageFactory.getParentFullViewPage();
    }

    @Override
    public IParentFullView verifyDateOfBirthNFValue(String nfValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Date of Birth (NullFlavor)", nfValue);
        return UnifiedPageFactory.getParentFullViewPage();
    }

    @Override
    public IParentFullView verifyAge(String age, String ageUnit) {
        getCaseProcessingComponents(parent, this).verifyComboUnitInFullView(parent, "Age", age, ageUnit);
        return UnifiedPageFactory.getParentFullViewPage();
    }

    @Override
    public IParentFullView verifyAgeGroup(String ageGroup) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Age Group", ageGroup);
        return UnifiedPageFactory.getParentFullViewPage();
    }

    @Override
    public IParentFullView verifyGender(String gender) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Gender", gender);
        return UnifiedPageFactory.getParentFullViewPage();
    }

    @Override
    public IParentFullView verifyGenderNFValue(String nfValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Gender NF", nfValue);
        return UnifiedPageFactory.getParentFullViewPage();
    }

    @Override
    public IParentFullView verifyWeight(String weight, String weightUnit) {
        getCaseProcessingComponents(parent, this).verifyComboUnitInFullView(parent, "Weight", weight, weightUnit);
        return UnifiedPageFactory.getParentFullViewPage();
    }

    @Override
    public IParentFullView verifyHeight(String height, String heightUnit) {
        getCaseProcessingComponents(parent, this).verifyComboUnitInFullView(parent, "Height", height, heightUnit);
        return UnifiedPageFactory.getParentFullViewPage();
    }

    @Override
    public IParentFullView verifyPregnant(String pregnant) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Pregnant", pregnant);
        return UnifiedPageFactory.getParentFullViewPage();
    }

    @Override
    public IParentFullView verifyLMPDate(String lmpDateValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Last Menstrual Period", lmpDateValue);
        return UnifiedPageFactory.getParentFullViewPage();
    }

    @Override
    public IParentFullView verifyLMPDateNFValue(String nfValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "LMP Date NF", nfValue);
        return UnifiedPageFactory.getParentFullViewPage();
    }

    @Override
    public IParentFullView verifyBreastFeeding(String breastFeeding) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Breastfeeding", breastFeeding);
        return UnifiedPageFactory.getParentFullViewPage();
    }

    @Override
    public IParentFullView verifyEthnicity(String ethnicity) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Ethnicity", ethnicity);
        return UnifiedPageFactory.getParentFullViewPage();
    }

    @Override
    public IParentFullView verifyComments(String comments) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Comments", comments, 0);
        return UnifiedPageFactory.getParentFullViewPage();
    }

    @Override
    public IParentFullView verifyProtectConfCB(String flag) {
        getCaseProcessingComponents(parent, this).verifySelectDeselectCheckbox(parent, "Protect Confidentiality", flag);
        return UnifiedPageFactory.getParentFullViewPage();
    }


    @Override
    public IParentFullView verifyDueDate(String dueDateValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Due Date", dueDateValue);
        return UnifiedPageFactory.getParentFullViewPage();
    }

    @Override
    public IParentFullView verifyPregnancyType(String pregType) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Pregnancy Type", pregType);
        return UnifiedPageFactory.getParentFullViewPage();
    }

    @Override
    public IParentFullView verifyNumberOfFetus(String numOfFetusValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Number of Fetus(es)", numOfFetusValue);
        return UnifiedPageFactory.getParentFullViewPage();
    }

    @Override
    public IParentFullView verifyGestationPeriod(String gestationPeriod, String gestationPeriodUnit) {
        getCaseProcessingComponents(parent, this).verifyComboUnitInFullView(parent, "Gestation Period", gestationPeriod, gestationPeriodUnit);
        return UnifiedPageFactory.getParentFullViewPage();
    }

    @Override
    public IParentFullView verifyPregnancyComments(String pregCommentsValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Comments", pregCommentsValue, 1);
        return UnifiedPageFactory.getParentFullViewPage();
    }

    @Override
    public IParentFullView verifyNeonateSectionDisplayed(String pregCommentsValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Comments", pregCommentsValue, 1);
        return UnifiedPageFactory.getParentFullViewPage();
    }

    @Override
    public IParentFullView verifyRace(List<String> expectedRaces) {
        TimeUtils.tryWaitUntil(() -> fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_M_Z.RACE__PARENT__PARENT_DETAILS.getLocalizedLabel()).split(";").length == expectedRaces.size());
        List<String> actualRaces = Arrays.asList(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_M_Z.RACE__PARENT__PARENT_DETAILS.getLocalizedLabel()).split(";"));
        Assert.assertEqualsNoOrder(actualRaces, expectedRaces, "Races do not match. Expected: " + expectedRaces + " Actual: " + actualRaces);
        return UnifiedPageFactory.getParentFullViewPage();
    }

    // Related lists
    // Parent's Product History
    @Override
    public IParentProductHistoryFullViewEdit clickNewParentProductHistory() {
        gridComponent.clickNewButtonOnGrid(translate(RelatedList.PARENTS_PRODUCT_HISTORY.getText()));
        return UnifiedPageFactory.getParentProductHistoryFullViewEditPage();
    }

    @Override
    public IParentFullView verifyThatParentsProductHistoryIsEncoded(String itemName) {
        return verifyThatParentsProductHistoryIsEncoded(itemName, true);
    }

    @Override
    public IParentFullView verifyThatParentsProductHistoryIsEncoded(String itemName, boolean shouldBeEncoded) {
        Assert.assertEquals(gridComponent.checkIfRowWithTextHasEncodedCell(translate(RelatedList.PARENTS_PRODUCT_HISTORY.getText()), itemName), shouldBeEncoded);
        return UnifiedPageFactory.getParentFullViewPage();
    }

    @Override
    public IParentProductHistoryFullView clickOnParentsProductHistoryOnGrid(String itemName) {
        gridComponent.clickOnCellButtonThatContainsText(translate(RelatedList.PARENTS_PRODUCT_HISTORY.getText()), itemName);
        return UnifiedPageFactory.getParentProductHistoryFullView();
    }

    @Override
    public IParentMedicalHistoryFullViewEdit clickNewParentMedicalHistory() {
        gridComponent.clickNewButtonOnGrid(translate(RelatedList.PARENTS_MEDICAL_HISTORY.getText()));
        return UnifiedPageFactory.getParentMedicalHistoryFullViewEdit();
    }
}
