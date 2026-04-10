package domain.web.pageobjects.overlays.IntakeForm;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import utils.JavaScriptFunction;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;
import static domain.web.pageobjects.pages.CaseIntakePageFactory.getLightingCombobox;
import static utils.JavaScriptFunction.jsClick;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class StudyBrowserSectionOverlay implements IStudyBrowserSectionOverlay {


    SelenideElement parent = $("div.slds-modal__content.slds-p-around--medium");

    SelenideElement studyTherapeuticArea_Txt = parent.$$("label").find(exactText("Therapeutic Area")).parent().$x(".//input");
    SelenideElement studyProjectID_Txt = parent.$$("").find(exactText("Project ID")).parent().$x(".//input");
    SelenideElement studyProtocolID_Txt = $x("(.//label[text()='Protocol ID'])[2]").parent().$x(".//input");
    SelenideElement studyReferenceNumbers_Txt = parent.$$("label").find(exactText("Study Reference Numbers")).parent().$x(".//input");
    SelenideElement studyProductName_Txt = parent.$$("label").find(exactText("Product Name")).parent().$x(".//input");
    SelenideElement studyFullSearch_ToggleBtn = parent.$$("label").find(exactText("Full search")).parent().$x(".//input");
    SelenideElement studyClearAll_Btn = parent.$$("button").find(exactText("Clear All"));
    SelenideElement studySearch_Btn = $x(".//button[text()='Search']");
    SelenideElement selectItem1_Radio = $x(".//span[text()='Select Item 1']");
    SelenideElement selectItem2_Radio = $x(".//span[text()='Select Item 2']");
    SelenideElement select_Btn = $x(".//button[text()='Select']");
    //SelenideElement inactiveSearchToggleButton = parent.$$("label").find(exactText("Inactive Studies")).parent().$x(".//input");
    SelenideElement inactiveSearchToggleButton = $x("//span[contains(text(),'Exclude Inactive Studies')]/ancestor::span/span[1]");


    @Override
    public IStudyBrowserSectionOverlay fillStudyTherapeuticArea(String studyTherapeuticArea) {
        studyTherapeuticArea_Txt.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled).setValue(studyTherapeuticArea);
        return CaseIntakePageFactory.getStudyBrowserSectionOverlay();
    }

    @Override
    public IStudyBrowserSectionOverlay fillStudyProjectID(String studyProjectID) {
        studyProjectID_Txt.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled).setValue(studyProjectID);
        return CaseIntakePageFactory.getStudyBrowserSectionOverlay();
    }

    @Override
    public IStudyBrowserSectionOverlay fillStudyProtocolID(String studyProtocolID) {
        studyProtocolID_Txt.shouldBe(visible, Duration.ofSeconds(20)).clear();
        studyProtocolID_Txt.setValue(studyProtocolID);
        return CaseIntakePageFactory.getStudyBrowserSectionOverlay();
    }

    @Override
    public IStudyBrowserSectionOverlay selectStudyType(String studyType) {
        getLightingCombobox(parent, "Study Type", this).selectItem(studyType);
        return CaseIntakePageFactory.getStudyBrowserSectionOverlay();
    }

    @Override
    public IStudyBrowserSectionOverlay fillStudyReferenceNumbers(String studyReferenceNumbers) {
        studyReferenceNumbers_Txt.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled).setValue(studyReferenceNumbers);
        return CaseIntakePageFactory.getStudyBrowserSectionOverlay();
    }

    @Override
    public IStudyBrowserSectionOverlay selectProductNameType(String productNameType) {
        getLightingCombobox(parent, "Product Name Type", this).selectItem(productNameType);
        return CaseIntakePageFactory.getStudyBrowserSectionOverlay();
    }

    @Override
    public IStudyBrowserSectionOverlay fillStudyProductName(String studyProductName) {
        studyProductName_Txt.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled).setValue(studyProductName);
        return CaseIntakePageFactory.getStudyBrowserSectionOverlay();
    }

    //Need to be update
    @Override
    public IStudyBrowserSectionOverlay toggleOnStudyFullSearch() {
        studyFullSearch_ToggleBtn.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled).execute(jsClick());
        return CaseIntakePageFactory.getStudyBrowserSectionOverlay();
    }

    //Need to be update
    @Override
    public IStudyBrowserSectionOverlay toggleOffStudyFullSearch() {
        studyFullSearch_ToggleBtn.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled).execute(jsClick());
        return CaseIntakePageFactory.getStudyBrowserSectionOverlay();
    }

    @Override
    public IStudyBrowserSectionOverlay clickOnClearAllButton() {
        studyClearAll_Btn.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled).execute(jsClick());
        return CaseIntakePageFactory.getStudyBrowserSectionOverlay();
    }

    @Override
    public IStudyBrowserSectionOverlay clickOnSearchButton() {
        studySearch_Btn.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled).execute(jsClick());
        return CaseIntakePageFactory.getStudyBrowserSectionOverlay();
    }

    @Override
    public IStudyBrowserSectionOverlay selectProtocolID(String BlindingType) {
        SelenideElement protocolID = $x("(.//lightning-base-formatted-text[text()='" + BlindingType + "']//preceding::span[text()][1])[1]");
        protocolID.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        return CaseIntakePageFactory.getStudyBrowserSectionOverlay();
    }

    @Override
    public IStudyBrowserSectionOverlay selectItemOne() {
        JavaScriptFunction.waitForPageLoad();
        selectItem1_Radio.shouldBe(visible, Duration.ofSeconds(30)).shouldBe(enabled, Duration.ofSeconds(20)).execute(jsClick());
        return CaseIntakePageFactory.getStudyBrowserSectionOverlay();
    }

    @Override
    public IStudyBrowserSectionOverlay selectStudyByStudyArmName(String studyArmName) {
        $x("//h2[text()='Study Browser']/../..//lightning-base-formatted-text[text()='" + studyArmName + "']/ancestor::tr//span[contains(text(),'Select')]")
                .shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled, Duration.ofSeconds(20)).execute(jsClick());
        return CaseIntakePageFactory.getStudyBrowserSectionOverlay();
    }

    @Override
    public IStudyBrowserSectionOverlay selectItemTwo() {
        selectItem2_Radio.shouldBe(visible, Duration.ofSeconds(10)).shouldBe(enabled, Duration.ofSeconds(20)).execute(jsClick());
        return CaseIntakePageFactory.getStudyBrowserSectionOverlay();
    }

    @Override
    public IStudySectionOverlay clickSelectBtn() {
        select_Btn.shouldBe(visible).click();
        waitForSpinnerToDisappear();
        select_Btn.shouldNotBe(visible);
        return CaseIntakePageFactory.getStudySectionOverlay();
    }

    @Override
    public IStudyBrowserSectionOverlay toggleOnForInactiveSearch() {
        JavaScriptFunction.waitForPageLoad();
        SelenideElement noticePopup=$x("//h2[contains(text(),'Notice')]");
        if(noticePopup.isDisplayed()){
            Selenide.sleep(3000);
            SelenideElement okButton=$x("//button[contains(text(),'OK')]");
            okButton.shouldBe(visible,Duration.ofSeconds(30));
            okButton.execute(jsClick());
            JavaScriptFunction.waitForPageLoad();
        }
        inactiveSearchToggleButton.shouldBe(visible,Duration.ofSeconds(30)).execute(jsClick());
        Selenide.sleep(3000);
        return CaseIntakePageFactory.getStudyBrowserSectionOverlay();
    }
}
