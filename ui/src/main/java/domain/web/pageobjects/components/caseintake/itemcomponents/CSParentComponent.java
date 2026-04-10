package domain.web.pageobjects.components.caseintake.itemcomponents;

import com.codeborne.selenide.SelenideElement;
import domain.web.page_objects_unified.pages.IPatientFullViewEdit;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.caseintake.IIntakePageSimilarComponent;
import domain.web.pageobjects.components.grid.Cell;
import domain.web.pageobjects.components.grid.CellType;
import domain.web.pageobjects.components.grid.GridLocator;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IParentOverlay;
import domain.web.pageobjects.overlays.caseintake.recordinformation.parent.IParentFullView;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Condition.*;
import static data.enums.caseintake.Button.*;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.SeleniumUtils.*;

public class CSParentComponent implements ICSParentComponent {

    private final IIntakePageSimilarComponent parentComponent;
    private final SelenideElement parentComponentParent, parentRecord, editButton, deleteButton, expandCsrSection;

    public CSParentComponent(SelenideElement parent, By gridParent) {
        this.parentComponentParent = parent.$x(".//span[contains(@id,'CSR_Parent')]");
        this.parentComponent = CaseIntakePageFactory.getWrappedIntakePageComponent(parent, "Parent", gridParent);
        this.parentRecord = parentComponentParent.$x(".//tbody//tr");
        this.editButton = parentComponentParent.$$("h2").find(matchText("Parent" + ".*")).closest("span[contains(@class,'CSR_Grid')]").$$("button").findBy(attribute("name", EDIT.getName().toLowerCase()));
        this.deleteButton = parentComponentParent.$$("h2").find(matchText("Parent" + ".*")).closest("span[contains(@class,'CSR_Grid')]").$$("button").findBy(attribute("name", DELETE.getName().toLowerCase()));
        this.expandCsrSection = parentComponentParent.$$("h2").find(text("Parent")).closest("span[contains(@class,'CSR_Grid')]").$x("div//button" );
    }

    @Override
    public SelenideElement expandSectionButton() {
        return expandCsrSection;
    }

    @Override
    public IParentOverlay openParentOverlay() {
        parentComponent.clickNew();
        waitForHTML();
        return CaseIntakePageFactory.getParentOverlay();
    }

    @Override
    public IPatientFullViewEdit editRow() {
        parentComponent.editRow(getRow());
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public ICSParentComponent verifyNewButtonDisplayed(boolean isDisplayed) {
        verifyElementDisplayed(getButtonByAttributeName(parentComponentParent, NEW), isDisplayed);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord().getParentComponent();
    }

    @Override
    public ICSParentComponent verifyEditBtnDisplayed(boolean isDisplayed) {
        expandSection();
        verifyElementDisplayed(getButtonByAttributeName(parentComponentParent, EDIT), isDisplayed);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord().getParentComponent();
    }

    @Override
    public ICSParentComponent verifyDeleteBtnDisplayed(boolean isDisplayed) {
        expandSection();
        verifyElementDisplayed(getButtonByAttributeName(parentComponentParent, DELETE), isDisplayed);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord().getParentComponent();
    }

    @Override
    public boolean isParentRecordExist() {
        expandSection();
        return parentRecord.exists();
    }

    @Override
    public IParentFullView clickParentLink() {
        waitForHTML();
        expandSection();
        parentComponent.clickRowLink(getRow());
        waitForHTML();
        return CaseIntakePageFactory.getParentFullView();
    }

    private Row getRow() {
        Row.RowBuilder row = Row.builder();
        return row.cell(Cell.builder()
                .columnName("Gender")
                .type(CellType.CONTENT)
                .value("Female")
                .subLocator(new GridLocator(By.cssSelector(".slds-truncate")))
                .build())
                .build();
    }
}
