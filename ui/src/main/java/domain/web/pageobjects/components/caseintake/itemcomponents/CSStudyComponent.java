package domain.web.pageobjects.components.caseintake.itemcomponents;

import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.ex.ElementNotFound;
import domain.web.pageobjects.components.caseintake.GridLocatorProvider;
import domain.web.pageobjects.components.caseintake.IIntakePageSimilarComponent;
import domain.web.pageobjects.components.grid.Grid;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IDeleteRowOverlay;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IStudyOverlay;
import domain.web.pageobjects.overlays.caseintake.recordinformation.ICaseStudyFullView;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.openqa.selenium.By;
import utils.LocalizationUtils;

import java.time.Duration;
import java.util.List;

import static com.codeborne.selenide.Condition.*;
import static data.enums.caseintake.Button.*;
import static org.testng.Assert.assertEquals;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.SeleniumUtils.*;

public class CSStudyComponent implements ICSStudyComponent {

    private final IIntakePageSimilarComponent studyComponent;
    private final SelenideElement studyParent, studyRecord, editButton, deleteButton, expandCsrSection;
    private Grid grid;

    public CSStudyComponent(SelenideElement parent, By gridParent) {
        this.studyParent = parent.$x(".//span[contains(@id,'CSR_Study')]");
        this.studyComponent = CaseIntakePageFactory.getWrappedIntakePageComponent(parent, LocalizationUtils.translate("Study"), gridParent);
        this.studyRecord = studyParent.$x(".//tbody//tr");
        this.grid = new Grid(GridLocatorProvider.getComponentGrid(), gridParent);
        this.editButton = studyParent.$$("h2").find(matchText("Study" + ".*")).closest("span[contains(@class,'CSR_Grid')]").$$("button").findBy(attribute("name", EDIT.getName().toLowerCase()));
        this.deleteButton = studyParent.$$("h2").find(matchText("Study" + ".*")).closest("span[contains(@class,'CSR_Grid')]").$$("button").findBy(attribute("name", DELETE.getName().toLowerCase()));
        this.expandCsrSection = studyParent.$$("h2").find(text(LocalizationUtils.translate("Study"))).closest("span[contains(@class,'CSR_Grid')]").$x("div//button" );
    }

    @Override
    public SelenideElement expandSectionButton() {
        return expandCsrSection;
    }

    @Override
    public IStudyOverlay openStudyOverlay() {
        try {
            studyComponent.clickNew();
        } catch (ElementNotFound e) {
            studyComponent.clickEditButton();
        }
        waitForHTML();
        return CaseIntakePageFactory.getStudyOverlay();
    }

    @Override
    public ICSStudyComponent verifyTableColumns(List<String> columns) {
        expandSection();
        grid.verifyColumns(columns);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord().getStudyComponent();
    }

    @Override
    public IStudyOverlay editStudyOverlay() {
        studyComponent.clickNew();
        waitForHTML();
        return CaseIntakePageFactory.getStudyOverlay();
    }

    @Override
    public ICSStudyComponent verifyNewButtonDisplayed(boolean isDisplayed) {
        verifyElementDisplayed(getButtonByAttributeName(studyParent, NEW), isDisplayed);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord().getStudyComponent();
    }

    @Override
    public ICSStudyComponent verifyEditBtnDisplayed(boolean isDisplayed) {
        expandSection();
        verifyElementDisplayed(getButtonByAttributeName(studyParent, EDIT), isDisplayed);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord().getStudyComponent();
    }

    @Override
    public ICSStudyComponent verifyDeleteBtnDisplayed(boolean isDisplayed) {
        expandSection();
        verifyElementDisplayed(getButtonByAttributeName(studyParent, DELETE), isDisplayed);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord().getStudyComponent();
    }

    @Override
    public boolean isStudyRecordExist() {
        if (!studyRecord.exists()){
            expandCsrSection.shouldBe(visible, Duration.ofSeconds(60));
            expandSection();
        }
        return studyRecord.exists();
    }

    @Override
    public IDeleteRowOverlay deleteRow() {
        expandSection();
        getButtonByAttributeName(studyParent, DELETE).execute(jsClick());
        waitForHTML();
        return CaseIntakePageFactory.getDeleteRowOverlay();
    }

    @Override
    public ICSStudyComponent verifyCodedStatus(Row row, boolean isValid) {
        String status = isValid ? "product_encoded" : "product_not_encoded";
        String cellValue = grid.getTextFromCellElement(row, "Coded");
        assertEquals(cellValue, status, "Event has wrong coded status!");
        return this;
    }

    @Override
    public ICaseStudyFullView openRelatedRecord(Row row) {
        expandSection();
        studyComponent.clickRowLink(row);
        return CaseIntakePageFactory.getCaseStudyFullView();
    }
}
