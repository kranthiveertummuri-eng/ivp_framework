package domain.web.pageobjects.components.caseintake.itemcomponents;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import domain.web.page_objects_unified.pages.INarrativeCaseCommentsFullView;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.caseintake.IIntakePageSimilarComponent;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.INarrativeOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.openqa.selenium.By;
import utils.LocalizationUtils;

import static com.codeborne.selenide.Condition.text;
import static data.enums.caseintake.Button.*;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.SeleniumUtils.*;

public class CSNarrativeAndCaseCommentsComponent implements ICSNarrativeAndCaseCommentsComponent, ExpandableSection {

    private final IIntakePageSimilarComponent patientComponent;
    private final SelenideElement narrativeComponent, patientRecord, expandCsrSection;

    public CSNarrativeAndCaseCommentsComponent(SelenideElement parent, By gridParent) {
        this.narrativeComponent = parent.$x(".//span[contains(@id,'CSR_Assessment__c')]");
        this.patientComponent = CaseIntakePageFactory.getWrappedIntakePageComponent(parent, "Patient", gridParent);
        this.patientRecord = narrativeComponent.$x(".//tbody//tr");
        this.expandCsrSection = narrativeComponent.$$("h2").find(text(LocalizationUtils.translate("Narrative and Case Comments"))).closest("span[contains(@class,'CSR_Grid')]").$x("div//button");
    }

    @Override
    public SelenideElement expandSectionButton() {
        return expandCsrSection;
    }

    @Override
    public INarrativeOverlay openNarrativeOverlay() {
        getButtonByName(narrativeComponent, NEW).shouldBe(Condition.enabled).execute(jsClick());
        waitForHTML();
        return CaseIntakePageFactory.getNarrativeOverlay();
    }

    @Override
    public INarrativeOverlay editRow(Row row) {
        patientComponent.editRow(row);
        return CaseIntakePageFactory.getNarrativeOverlay();
    }

    @Override
    public INarrativeCaseCommentsFullView openRelatedRecord() {
        expandSection();
        waitForHTML();
        patientComponent.clickRowLink(Row.builder().build());
        waitForHTML();
        return UnifiedPageFactory.getNarrativeCaseCommentsFullView();
    }


    @Override
    public ICSNarrativeAndCaseCommentsComponent verifyNewButtonDisplayed(boolean isDisplayed) {
        verifyElementDisplayed(getButtonByName(narrativeComponent, NEW), isDisplayed);
        return this;
    }

    @Override
    public ICSNarrativeAndCaseCommentsComponent verifyEditBtnDisplayed(boolean isDisplayed) {
        verifyElementDisplayed(getButtonByAttributeName(narrativeComponent, EDIT), isDisplayed);
        return this;
    }

    @Override
    public ICSNarrativeAndCaseCommentsComponent verifyDeleteBtnDisplayed(boolean isDisplayed) {
        verifyElementDisplayed(getButtonByAttributeName(narrativeComponent, DELETE), isDisplayed);
        return this;
    }

    @Override
    public boolean isPatientRecordExist() {
        return patientRecord.exists();
    }

}
