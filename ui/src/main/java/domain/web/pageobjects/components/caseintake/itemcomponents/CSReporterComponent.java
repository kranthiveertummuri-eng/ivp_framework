package domain.web.pageobjects.components.caseintake.itemcomponents;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import domain.web.page_objects_unified.pages.IReporterFullView;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.caseintake.IIntakePageSimilarComponent;
import domain.web.pageobjects.components.grid.Cell;
import domain.web.pageobjects.components.grid.CellType;
import domain.web.pageobjects.components.grid.GridLocator;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IDeleteRowOverlay;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IReporterOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.openqa.selenium.By;
import utils.JavaScriptFunction;
import utils.LocalizationUtils;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$$x;
import static data.enums.caseintake.Button.*;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.SeleniumUtils.getButtonByAttributeName;
import static utils.SeleniumUtils.verifyElementDisplayed;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class CSReporterComponent implements ICSReporterComponent, ExpandableSection {

    private final IIntakePageSimilarComponent reporterComponent;
    private final SelenideElement newBtn, expandCsrSection, editBtn, deleteBtn, reporterParent, reporterRecord, editButton;

    public CSReporterComponent(SelenideElement parent, By gridParent) {
        this.reporterParent = parent.$x(".//span[contains(@id,'CSR_Reporter')]");
        this.reporterComponent = CaseIntakePageFactory.getWrappedIntakePageComponent(parent, "Reporters", gridParent);
        this.newBtn = reporterParent.$x(".//button[@title='" + NEW.getName() + "' or text()='New']");
        this.editBtn = reporterParent.$$("h2").find(matchText("Reporters" + ".*")).closest("span[contains(@class,'CSR_Grid')]").$$("button").findBy(attribute("name", EDIT.getName().toLowerCase()));
        this.deleteBtn = reporterParent.$$("h2").find(matchText("Reporters" + ".*")).closest("span[contains(@class,'CSR_Grid')]").$$("button").findBy(attribute("name", DELETE.getName().toLowerCase()));
        this.expandCsrSection = reporterParent.$$("h2").find(text(LocalizationUtils.translate("Reporters"))).closest("span[contains(@class,'CSR_Grid')]").$x("div//button" );
        this.editButton = $$x("//button[@title='" + EDIT.getName() + "']").last();
        this.reporterRecord = reporterParent.$x(".//tbody//tr");
    }

    @Override
    public SelenideElement expandSectionButton() {
        return expandCsrSection;
    }

    @Override
    public IReporterOverlay openReporterOverlay() {
        waitForSpinnerToDisappear();
        newBtn.shouldBe(Condition.enabled).execute(jsClick());
        waitForHTML();
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IReporterOverlay editRow() {
        reporterComponent.editRow(getRow());
        waitForHTML();
        return CaseIntakePageFactory.getReportOverlay();
    }

    @Override
    public IDeleteRowOverlay deleteRow() {
        reporterComponent.deleteRow(getRow());
        waitForHTML();
        return CaseIntakePageFactory.getDeleteRowOverlay();
    }

    @Override
    public ICSReporterComponent verifyNewButtonDisplayed(boolean isDisplayed) {
        verifyElementDisplayed(newBtn, isDisplayed);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord().getReporterComponent();
    }

    @Override
    public ICSReporterComponent verifyEditBtnDisplayed(boolean isDisplayed) {
        expandSection();
        verifyElementDisplayed(getButtonByAttributeName(reporterParent, EDIT), isDisplayed);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord().getReporterComponent();
    }

    @Override
    public ICSReporterComponent verifyDeleteBtnDisplayed(boolean isDisplayed) {
        expandSection();
        verifyElementDisplayed(getButtonByAttributeName(reporterParent, DELETE), isDisplayed);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord().getReporterComponent();
    }
    @Override
    public IReporterOverlay clickReporterLink() {
        waitForHTML();
        expandSection();
        reporterComponent.clickRowLink(getRow());
        waitForHTML();
        return CaseIntakePageFactory.getReportOverlay();
    }
    @Override
    public IReporterOverlay edit() {
        editButton.execute(JavaScriptFunction.jsClick());
        waitForHTML();
        return CaseIntakePageFactory.getReportOverlay();
    }

    private Row getRow() {
        Row.RowBuilder row = Row.builder();
        return row.cell(Cell.builder()
                .columnName(LocalizationUtils.translate("Name"))
                .type(CellType.CONTENT)
                .value("Unknown")
                .subLocator(new GridLocator(By.cssSelector(".slds-truncate")))
                .build())
                .build();
    }
}
