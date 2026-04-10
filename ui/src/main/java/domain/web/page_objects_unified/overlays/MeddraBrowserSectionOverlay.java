package domain.web.page_objects_unified.overlays;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.SelenideElement;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.OverlaysComponent;
import org.openqa.selenium.support.ui.Select;
import utils.TimeUtils;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$x;
import static data.SystemProperties.NAMESPACE_CORE;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;

public class MeddraBrowserSectionOverlay implements IMeddraBrowserSectionOverlay {

    //SelenideElement parent =$x("//div[@class='custom-zoom DIVPCOREMeddraBrowser']");
    SelenideElement parent = $x("//div[@class='custom-zoom " + NAMESPACE_CORE + "MeddraBrowser']");
    SelenideElement parentFullView = $x(".//div[@class='oneWorkspace active hasFixedFooter hasActiveSubtab navexWorkspace']");
    SelenideElement searchHistory_Btn = parent.$x(".//button[@title='Search History']");
    SelenideElement SearchTerm_Txt = parent.$$("label").find(text("Search Term")).sibling(0).$x(".//input");
    SelenideElement hierarchyName_Dropdown = parent.$$("span").find(exactText("Hierarchy Name")).parent().parent().$x(".//select");
    SelenideElement selectVersion_Dropdown = parent.$$("span").find(exactText("Version")).parent().parent().$x(".//select");
    SelenideElement selectLanguage_Dropdown = parent.$$("span").find(exactText("Language")).parent().parent().$x(".//select");
    SelenideElement search_Btn = parent.$$("button").find(exactText("Search"));
    SelenideElement selectPTValue = parent.$$("h2").find(text("PT")).$x("./following-sibling::div//a");
    SelenideElement selectLLTValue = parent.$$("h2").find(text("LLT")).$x("./following-sibling::div//a");
    SelenideElement selectSynonymsValue = parent.$$("h2").find(text("SYNONYMS")).$x("./following-sibling::div//a");
    SelenideElement selectSecSynonymsValue = parent.$$("h2").find(text("SYNONYMS")).$x("./following-sibling::div//a", 1);
    SelenideElement select_Btn = $x("//button[contains(text(),'Select')]");
    SelenideElement medDRASearchButton = $x("//button[@title='MedDRA Launcher']");
    //SelenideElement selectSecSynonymsValue = parent.$$("h2").find(text("SYNONYMS")).$x("/descendant::*[text()='SYNONYMS']/parent::div//a)[2]");
    //.$x("//h2[contains(text(),'PT')]/following-sibling::div//a");

    SelenideElement selectedHierarchyTerm = parent.$x(".//select[@name='hierarchyname']");
    SelenideElement closeButton = parent.$x(".//ancestor::div[contains(@class, 'active')]//button[@title='Close this window'] ");
    private final Duration timeout = TimeUtils.TIMEOUT_XL;
    OverlaysComponent overlaysComponent = new OverlaysComponent(parent);

    @Override
    public IMeddraBrowserSectionOverlay clickMedDRASearchButton() {
        medDRASearchButton.shouldBe(visible).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getMeddraBrowserSectionOverlay();
    }

    @Override
    public IMeddraBrowserSectionOverlay clickOnSearchHistory() {
        searchHistory_Btn.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled).click();
        return UnifiedPageFactory.getMeddraBrowserSectionOverlay();
    }

    //Need to be update
    @Override
    public IMeddraBrowserSectionOverlay selectSMQ(String selectSMQ) {
        return UnifiedPageFactory.getMeddraBrowserSectionOverlay();
    }

    @Override
    public IMeddraBrowserSectionOverlay fillSearchTerm(String searchTerm) {
        SearchTerm_Txt.shouldBe(visible, TimeUtils.TIMEOUT_XL).shouldBe(enabled);
        SearchTerm_Txt.click();
        SearchTerm_Txt.clear();
        SearchTerm_Txt.setValue(searchTerm);
        return UnifiedPageFactory.getMeddraBrowserSectionOverlay();
    }

    @Override
    public IMeddraBrowserSectionOverlay selectHierarchyName(String hierarchyName) {
        Select hierarchyNameSelector = new Select(hierarchyName_Dropdown);
        hierarchyNameSelector.selectByVisibleText(hierarchyName);
        return UnifiedPageFactory.getMeddraBrowserSectionOverlay();
    }

    @Override
    public IMeddraBrowserSectionOverlay selectVersion(String version) {
        Select VersionSelector = new Select(selectVersion_Dropdown);
        VersionSelector.selectByVisibleText(version);
        return UnifiedPageFactory.getMeddraBrowserSectionOverlay();
    }

    @Override
    public IMeddraBrowserSectionOverlay selectLanguage(String language) {
        Select languageSelector = new Select(selectLanguage_Dropdown);
        languageSelector.selectByVisibleText(language);
        return UnifiedPageFactory.getMeddraBrowserSectionOverlay();
    }


    //Need to be update
    @Override
    public IMeddraBrowserSectionOverlay toggleOnFullSearch() {
        return UnifiedPageFactory.getMeddraBrowserSectionOverlay();
    }

    //Need to be update
    @Override
    public IMeddraBrowserSectionOverlay toggleOffFullSearch() {
        return UnifiedPageFactory.getMeddraBrowserSectionOverlay();
    }

    //Need to be update
    @Override
    public IMeddraBrowserSectionOverlay toggleOnNonCurrent() {
        return UnifiedPageFactory.getMeddraBrowserSectionOverlay();
    }

    //Need to be update
    @Override
    public IMeddraBrowserSectionOverlay toggleOffNonCurrent() {
        return UnifiedPageFactory.getMeddraBrowserSectionOverlay();
    }

    @Override
    public IMeddraBrowserSectionOverlay clickOnSearchButton() {
        search_Btn.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled).click();
        return UnifiedPageFactory.getMeddraBrowserSectionOverlay();
    }

    @Override
    public IMeddraBrowserSectionOverlay selectPTValue() {
        selectPTValue.shouldBe(visible, timeout).click();
        return UnifiedPageFactory.getMeddraBrowserSectionOverlay();
    }

    @Override
    public IMeddraBrowserSectionOverlay selectLLTValue() {
        selectLLTValue.shouldBe(visible, Duration.ofSeconds(45)).click();
        return UnifiedPageFactory.getMeddraBrowserSectionOverlay();
    }

    @Override
    public IMeddraBrowserSectionOverlay selectSynonymsValue() {
        selectSynonymsValue.shouldBe(visible, TimeUtils.TIMEOUT_XL).click();
        return UnifiedPageFactory.getMeddraBrowserSectionOverlay();
    }

    @Override
    public IMeddraBrowserSectionOverlay selectSecondarySynonymsValue() {
        selectSecSynonymsValue.shouldBe(visible, TimeUtils.TIMEOUT_XL).click();
        return UnifiedPageFactory.getMeddraBrowserSectionOverlay();
    }

    @Override
    public IMeddraBrowserSectionOverlay verifyEventasReported(String eventMedDraSOC) {

        getCaseProcessingComponents(parentFullView, this).verifyTextInFullView(parentFullView, "Event As Reported", eventMedDraSOC);
        return UnifiedPageFactory.getMeddraBrowserSectionOverlay();
    }

    @Override
    public IMeddraBrowserSectionOverlay verifyEventMedDRASOC(String eventMedDraSOC) {
        getCaseProcessingComponents(parentFullView, this).verifyTextInFullView(parentFullView, "Event - MedDRA SOC", eventMedDraSOC);
        return UnifiedPageFactory.getMeddraBrowserSectionOverlay();
    }

    @Override
    public IMeddraBrowserSectionOverlay verifyEventMedDRAHLGT(String eventMedDraHLGT) {
        getCaseProcessingComponents(parentFullView, this).verifyTextInFullView(parentFullView, "Event - MedDRA HLGT", eventMedDraHLGT);
        return UnifiedPageFactory.getMeddraBrowserSectionOverlay();
    }

    @Override
    public IMeddraBrowserSectionOverlay verifyEventMedDRAHLT(String eventMedDraHLT) {
        getCaseProcessingComponents(parentFullView, this).verifyTextInFullView(parentFullView, "Event - MedDRA HLT", eventMedDraHLT);
        return UnifiedPageFactory.getMeddraBrowserSectionOverlay();
    }

    @Override
    public IMeddraBrowserSectionOverlay verifyEventMedDRAPT(String eventMedDraPT) {
        getCaseProcessingComponents(parentFullView, this).verifyTextInFullView(parentFullView, "Event - MedDRA PT", eventMedDraPT);
        return UnifiedPageFactory.getMeddraBrowserSectionOverlay();
    }

    @Override
    public IMeddraBrowserSectionOverlay verifyEventMedDRALLT(String eventMedDraLLT) {
        getCaseProcessingComponents(parentFullView, this).verifyTextInFullView(parentFullView, "Event - MedDRA LLT", eventMedDraLLT);
        return UnifiedPageFactory.getMeddraBrowserSectionOverlay();
    }

    @Override
    public IMeddraBrowserSectionOverlay verifySelectedHierarchyTerm(String expectedHierarchyTerm) {
        selectedHierarchyTerm.shouldBe(visible, Duration.ofSeconds(10));
        selectedHierarchyTerm.shouldHave(text(expectedHierarchyTerm));
        return UnifiedPageFactory.getMeddraBrowserSectionOverlay();
    }

    @Override
    public IMeddraBrowserSectionOverlay clickOnCloseThisWindowButton() {
        closeButton.shouldBe(visible).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getMeddraBrowserSectionOverlay();
    }
    @Override
    public IMeddraBrowserSectionOverlay clickOnSelectButton() {
        select_Btn.shouldBe(enabled, TimeUtils.TIMEOUT_XL).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getMeddraBrowserSectionOverlay();
    }
    @Override
    public IMeddraBrowserSectionOverlay verifyMedDRAHierarchyValuesbyFieldName(String field, String value) {
        SelenideElement medDRAValue = $x("//span[b[contains(text(),'"+field+"')]][contains(@title,'"+value+"')]");
        medDRAValue.shouldBe(visible);
        return UnifiedPageFactory.getMeddraBrowserSectionOverlay();
    }
}
