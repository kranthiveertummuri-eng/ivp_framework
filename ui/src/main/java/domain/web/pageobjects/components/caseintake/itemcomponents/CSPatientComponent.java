package domain.web.pageobjects.components.caseintake.itemcomponents;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import domain.web.page_objects_unified.pages.IPatientFullView;
import domain.web.page_objects_unified.pages.IPatientFullViewEdit;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.caseintake.IIntakePageSimilarComponent;
import domain.web.pageobjects.components.grid.Cell;
import domain.web.pageobjects.components.grid.CellType;
import domain.web.pageobjects.components.grid.GridLocator;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.openqa.selenium.By;
import utils.LocalizationUtils;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static data.enums.caseintake.Button.*;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.SeleniumUtils.*;

public class CSPatientComponent implements ICSPatientComponent {

    private final IIntakePageSimilarComponent patientComponent;
    private final SelenideElement patientParent, patientRecord, editButton, deleteButton, expandCsrSection;

    public CSPatientComponent(SelenideElement parent, By gridParent) {
        this.patientParent = parent.$x(".//span[contains(@id,'CSR_Patient')]");
        this.patientComponent = CaseIntakePageFactory.getWrappedIntakePageComponent(parent, "Patient", gridParent);
        this.patientRecord = patientParent.$x(".//tbody//tr");
        this.editButton = patientParent.$$("h2").find(matchText("Patient" + ".*")).closest("span[contains(@class,'CSR_Grid')]").$$("button").findBy(attribute("name", EDIT.getName().toLowerCase()));
        this.deleteButton = patientParent.$$("h2").find(matchText("Patient" + ".*")).closest("span[contains(@class,'CSR_Grid')]").$$("button").findBy(attribute("name", DELETE.getName().toLowerCase()));
        this.expandCsrSection = patientParent.$$("h2").find(text(LocalizationUtils.translate("Patient"))).closest("span[contains(@class,'CSR_Grid')]").$x("div//button" );
    }

    @Override
    public SelenideElement expandSectionButton() {
        return expandCsrSection;
    }

    @Override
    public IPatientFullViewEdit openPatientOverlay() {
        waitForHTML();
        getButtonByName(patientParent, NEW).shouldBe(Condition.enabled).execute(jsClick());
        waitForHTML();
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullViewEdit editRow() {
        patientComponent.editRow(getRow());
        return UnifiedPageFactory.getPatientFullViewEditPage();
    }

    @Override
    public IPatientFullView clickPatientLink() {
        waitForHTML();
        if (!patientRecord.exists()){
            expandCsrSection.shouldBe(visible, Duration.ofSeconds(60));
            expandSection();
        }
        patientComponent.clickRowLink(getRow());
        waitForHTML();
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public ICSPatientComponent verifyNewButtonDisplayed(boolean isDisplayed) {
        verifyElementDisplayed(getButtonByAttributeName(patientParent, NEW), isDisplayed);
        return this;
    }

    @Override
    public ICSPatientComponent verifyEditBtnDisplayed(boolean isDisplayed) {
        expandSection();
        verifyElementDisplayed(getButtonByAttributeName(patientParent, EDIT), isDisplayed);
        return this;
    }

    @Override
    public ICSPatientComponent verifyDeleteBtnDisplayed(boolean isDisplayed) {
        expandSection();
        verifyElementDisplayed(getButtonByAttributeName(patientParent, DELETE), isDisplayed);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord().getPatientComponent();
    }

    @Override
    public boolean isPatientRecordExist() {
        if (!patientRecord.exists()){
            expandCsrSection.shouldBe(visible, Duration.ofSeconds(60));
            expandSection();
        }
        return patientRecord.exists();
    }

    private Row getRow() {
        Row.RowBuilder row = Row.builder();
        return row.cell(Cell.builder()
                .columnName(LocalizationUtils.translate("Gender"))
                .type(CellType.CONTENT)
                .value(LocalizationUtils.translate("Female"))
                .subLocator(new GridLocator(By.cssSelector(".slds-truncate")))
                .build())
                .build();
    }



}
