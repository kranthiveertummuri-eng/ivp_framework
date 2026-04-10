package domain.web.page_objects_unified.overlays;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import data.sobjectfields.CSRReporterFields;
import domain.web.page_objects_unified.pages.IReporterFullViewEdit;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.OverlaysComponent;
import org.testng.Assert;
import utils.LocalizationUtils;
import utils.TimeUtils;
import data.constans.UIStrings;

import java.time.Duration;
import java.util.List;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$x;
import static utils.LocalizationUtils.translate;

public class CPReporterBrowserOverlay implements ICPReporterBrowserOverlay {

    private final SelenideElement parent = $x("//div[@role='dialog'][.//*[text()='" + translate(UIStrings.REPORTER_BROWSER) + "']]");

    private final OverlaysComponent overlaysComponent = new OverlaysComponent(parent);
    private final SelenideElement settingIcon = parent.$x(".//button[@title='" + LocalizationUtils.translate("Settings") + "']");
    private final SelenideElement selectiontoAvailable_btn = $x("//div[@class='DESKTOP uiModal open active']//button[@title='" + LocalizationUtils.translate("Move selection to Available") + "']");

    @Override
    public ICPReporterBrowserOverlay clickReporterSearchTab() {
        overlaysComponent.clickButton(translate(UIStrings.REPORTER_SEARCH));
        return UnifiedPageFactory.getReporterBrowserOverlay();
    }

    @Override
    public ICPReporterBrowserOverlay clickInstitutionLookUpTab() {
        overlaysComponent.clickButton(translate(UIStrings.INSTITUTION_LOOKUP));
        return UnifiedPageFactory.getReporterBrowserOverlay();
    }

    @Override
    public ICPReporterBrowserOverlay setInstitutionID(String institutionID) {
        overlaysComponent.setValueToInputField(translate(CSRReporterFields.INSTITUTION_ID.getLabel()), institutionID);
        return UnifiedPageFactory.getReporterBrowserOverlay();
    }

    @Override
    public ICPReporterBrowserOverlay setOrganizationInstitution(String organizationInstitution) {
        overlaysComponent.setValueToInputField(translate(CSRReporterFields.ORGANIZATION_JA.getLabel()), organizationInstitution);
        return UnifiedPageFactory.getReporterBrowserOverlay();
    }

    @Override
    public ICPReporterBrowserOverlay setDepartment(String department) {
        overlaysComponent.setValueToInputField(translate(CSRReporterFields.DEPARTMENT_JA.getLabel()), department);
        return UnifiedPageFactory.getReporterBrowserOverlay();
    }

    @Override
    public ICPReporterBrowserOverlay setHealthCareProfessional(String healthCareProfessional) {
        overlaysComponent.setValueToInputField(translate(CSRReporterFields.HEALTH_CARE_PROFESSIONAL.getLabel()), healthCareProfessional);
        return UnifiedPageFactory.getReporterBrowserOverlay();
    }

    @Override
    public ICPReporterBrowserOverlay setQualification(String qualification) {
        overlaysComponent.setValueToInputField(translate(CSRReporterFields.CALCULATED_QUALIFICATION.getLabel()), qualification);
        return UnifiedPageFactory.getReporterBrowserOverlay();
    }

    @Override
    public ICPReporterBrowserOverlay setQualificationDetail(String qualificationDetail) {
        overlaysComponent.setValueToInputField(translate(CSRReporterFields.QUALIFICATION_DETAIL.getLabel()), qualificationDetail);
        return UnifiedPageFactory.getReporterBrowserOverlay();
    }

    @Override
    public ICPReporterBrowserOverlay setPhoneNumber(String phoneNumber) {
        overlaysComponent.setValueToInputField(translate(CSRReporterFields.PHONE_NUMBER.getLabel()), phoneNumber);
        return UnifiedPageFactory.getReporterBrowserOverlay();
    }

    @Override
    public ICPReporterBrowserOverlay setEmailAddress(String emailAddress) {
        overlaysComponent.setValueToInputField(translate(CSRReporterFields.EMAIL_ADDRESS.getLabel()), emailAddress);
        return UnifiedPageFactory.getReporterBrowserOverlay();
    }

    @Override
    public ICPReporterBrowserOverlay setStreetAddress(String streetAddress) {
        overlaysComponent.setValueToInputField(translate(CSRReporterFields.STREET_ADDRESS_JA.getLabel()), streetAddress);
        return UnifiedPageFactory.getReporterBrowserOverlay();
    }

    @Override
    public ICPReporterBrowserOverlay setStreetAddress2(String streetAddress2) {
        overlaysComponent.setValueToInputField(translate(CSRReporterFields.STREET_ADDRESS_2_JA.getLabel()), streetAddress2);
        return UnifiedPageFactory.getReporterBrowserOverlay();
    }

    @Override
    public ICPReporterBrowserOverlay setCity(String city) {
        overlaysComponent.setValueToInputField(translate(CSRReporterFields.CITY_JA.getLabel()), city);
        return UnifiedPageFactory.getReporterBrowserOverlay();
    }

    @Override
    public ICPReporterBrowserOverlay setPostalCode(String postalCode) {
        overlaysComponent.setValueToInputField(translate(CSRReporterFields.POST_CODE.getLabel()), postalCode);
        return UnifiedPageFactory.getReporterBrowserOverlay();
    }

    @Override
    public ICPReporterBrowserOverlay setCountry(String country) {
        overlaysComponent.setValueToInputField(translate(CSRReporterFields.COUNTRY.getLabel()), country);
        return UnifiedPageFactory.getReporterBrowserOverlay();
    }

    @Override
    public ICPReporterBrowserOverlay setStateOrProvince(String stateOrProvince) {
        overlaysComponent.setValueToInputField(translate(CSRReporterFields.STATE_OR_PROVINCE_JA.getLabel()), stateOrProvince);
        return UnifiedPageFactory.getReporterBrowserOverlay();
    }

    @Override
    public ICPReporterBrowserOverlay setCounty(String county) {
        overlaysComponent.setValueToInputField(translate(CSRReporterFields.COUNTY_JA.getLabel()), county);
        return UnifiedPageFactory.getReporterBrowserOverlay();
    }


    @Override
    public ICPReporterBrowserOverlay setLastName(String county) {
        overlaysComponent.setValueToInputField(translate(CSRReporterFields.LAST_NAME_JA.getLabel()), county);
        return UnifiedPageFactory.getReporterBrowserOverlay();
    }

    @Override
    public ICPReporterBrowserOverlay setReporterId(String reporterId) {
        overlaysComponent.setValueToInputField(translate(CSRReporterFields.REPORTER_ID.getLabel()), reporterId);
        return UnifiedPageFactory.getReporterBrowserOverlay();
    }

    @Override
    public ICPReporterBrowserOverlay expandInstitutionInformation() {
        overlaysComponent.expandSection(translate(UIStrings.INSTITUTION_INFORMATION));
        return UnifiedPageFactory.getReporterBrowserOverlay();
    }

    @Override
    public ICPReporterBrowserOverlay expandQualificationInformation() {
        overlaysComponent.expandSection(translate(UIStrings.QUALIFICATION_INFORMATION));
        return UnifiedPageFactory.getReporterBrowserOverlay();
    }

    @Override
    public ICPReporterBrowserOverlay expandContactInformation() {
        overlaysComponent.expandSection(translate(UIStrings.CONTACT_INFORMATION));
        return UnifiedPageFactory.getReporterBrowserOverlay();
    }

    @Override
    public ICPReporterBrowserOverlay expandAddressInformation() {
        overlaysComponent.expandSection(translate(UIStrings.ADDRESS_INFORMATION));
        return UnifiedPageFactory.getReporterBrowserOverlay();
    }

    @Override
    public ICPReporterBrowserOverlay expandPersonalInformation() {
        overlaysComponent.expandSection(translate(UIStrings.PERSONAL_INFORMATION));
        return UnifiedPageFactory.getReporterBrowserOverlay();
    }

    @Override
    public ICPReporterBrowserOverlay clickSearchButton() {
        overlaysComponent.clickButton(translate(UIStrings.SEARCH));
        return UnifiedPageFactory.getReporterBrowserOverlay();
    }

    @Override
    public ICPReporterBrowserOverlay clickClearAllButton() {
        overlaysComponent.clickButton(translate(UIStrings.CLEAR_ALL));
        return UnifiedPageFactory.getReporterBrowserOverlay();
    }

    @Override
    public ICPReporterBrowserOverlay verifyThatSearchResultsGridIsNotEmpty() {
        TimeUtils.tryWaitUntil(() -> overlaysComponent.getCountOfRowsInGrid() > 0);
        Assert.assertTrue(overlaysComponent.getCountOfRowsInGrid() > 0);
        return UnifiedPageFactory.getReporterBrowserOverlay();
    }

    @Override
    public ICPReporterBrowserOverlay setTitle(String titleNAme) {
        overlaysComponent.setValueToInputField(translate(CSRReporterFields.TITLE.getLabel()), titleNAme);
        return UnifiedPageFactory.getReporterBrowserOverlay();
    }

    @Override
    public ICPReporterBrowserOverlay verifyLabelText(String labelName) {
        Assert.assertEquals(overlaysComponent.getLabelNameOfRowsInGrid(labelName), labelName);
        return UnifiedPageFactory.getReporterBrowserOverlay();
    }

    @Override
    public IReporterFullViewEdit clickSelectionButton() {
        overlaysComponent.clickButton(translate(UIStrings.SELECTION));
        return UnifiedPageFactory.getReporterFullViewEdit();
    }

    @Override
    public ICPReporterBrowserOverlay selectReporterRecordByFieldValue(String fieldValue) {
        $x("//tr[.//text()='" + fieldValue + "']//input").shouldBe(visible, TimeUtils.TIMEOUT_XL).click();
        return UnifiedPageFactory.getReporterBrowserOverlay();
    }

    @Override
    public ICPReporterBrowserOverlay clearFieldTitle() {
        overlaysComponent.clearFieldInput(translate(CSRReporterFields.TITLE.getLabel()));
        return UnifiedPageFactory.getReporterBrowserOverlay();
    }

    @Override
    public ICPReporterBrowserOverlay setFirstName(String name) {
        overlaysComponent.setValueToInputField(translate(CSRReporterFields.FIRST_NAME_JA.getLabel()), name);
        return UnifiedPageFactory.getReporterBrowserOverlay();
    }

    @Override
    public ICPReporterBrowserOverlay clickOnSettingIcon() {
        settingIcon.shouldBe(visible, Duration.ofSeconds(25)).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getReporterBrowserOverlay();
    }

    @Override
    public ICPReporterBrowserOverlay checkRemovedColumnDisappeared(String column) {
        String[] colArray = column.split(";");
        for (String a : colArray) {
            SelenideElement columnOnSearchGrid = parent.$$("span").find(exactText(LocalizationUtils.translate(a)));
            columnOnSearchGrid.shouldBe(disappear, TimeUtils.TIMEOUT_XL);
        }
        return UnifiedPageFactory.getReporterBrowserOverlay();
    }

    @Override
    public ICPReporterBrowserOverlay checkAddedColumnAppeared(String column) {
        String[] colArray = column.split(";");
        for (String a : colArray) {
            Assert.assertEquals(overlaysComponent.getLabelNameOfRowsInGrid(a), a);
        }
        return UnifiedPageFactory.getReporterBrowserOverlay();
    }

    @Override
    public ICPReporterBrowserOverlay checkDefaultColumnNotCustomizable(String column) {
        String[] colArray = column.split(";");
        for (String a : colArray) {
            SelenideElement columnItemRight = $x("//div[span='" + LocalizationUtils.translate("Selected") + "']//span[@title='" + LocalizationUtils.translate(a) + "']");
            SelenideElement columnItemleft = $x("//div[span='" + LocalizationUtils.translate("Available") + "']//span[@title='" + LocalizationUtils.translate(a) + "']");
            columnItemRight.shouldBe(visible).click(ClickOptions.usingJavaScript());
            selectiontoAvailable_btn.shouldBe(visible).click(ClickOptions.usingJavaScript());
            columnItemRight.shouldBe(appear, TimeUtils.TIMEOUT_L);
            columnItemleft.shouldBe(disappear, TimeUtils.TIMEOUT_L);
        }
        return UnifiedPageFactory.getReporterBrowserOverlay();
    }

    @Override
    public ICustomizeColumnsOverlay clickGearIcon() {
        overlaysComponent.clickButton(translate(UIStrings.SETTINGS));
        return UnifiedPageFactory.getCustomizeColumnsDialog();
    }

    @Override
    public ICPReporterBrowserOverlay verifyIfTableContainsSpecifiedColumns(List<String> listOfSpecifiedColumns, boolean shouldContain) {
        overlaysComponent.scrollToResultTableHeaderRow();
        TimeUtils.tryWaitUntil(() -> !getListOfResultTableColumns().isEmpty());
        Assert.assertEquals(getListOfResultTableColumns().containsAll(listOfSpecifiedColumns), shouldContain);
        return UnifiedPageFactory.getReporterBrowserOverlay();
    }

    private List<String> getListOfResultTableColumns() {
        return parent
                .shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .$$(" div.slds-truncate.slds-grid").texts();
    }

    @Override
    public ICPReporterBrowserOverlay verifyResultSectionColumns(List<String> listOfExpectedColumns) {
        overlaysComponent.scrollToResultTableHeaderRow();
        TimeUtils.tryWaitUntil(() -> !getListOfResultTableColumns().equals(listOfExpectedColumns));
        Assert.assertEquals(getListOfResultTableColumns(), listOfExpectedColumns);
        return UnifiedPageFactory.getReporterBrowserOverlay();
    }
}

