package domain.web.featuresimpl.caseintake.intakeitems;

import com.codeborne.selenide.Selenide;
import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.grid.Cell;
import domain.web.pageobjects.components.grid.CellType;
import domain.web.pageobjects.components.grid.GridLocator;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.IPatientMedicalHistoryOverlay;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IMedDRABrowserOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ProductComponentModel;
import org.openqa.selenium.By;

import java.util.Objects;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyParentMedicalHistoryFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private IIntakeItemRecordPage page;
    private IPatientMedicalHistoryOverlay medicalHistoryOverlay;
    private ProductComponentModel productModel;
    private IMedDRABrowserOverlay medDRABrowserOverlay;
    private boolean useMedDRABrowserSearch;
    private String recordName;

    public VerifyParentMedicalHistoryFeature(InboxComponentModel model, boolean useMedDRABrowserSearch, ProductComponentModel productModel) {
        this.model = model;
        this.productModel = productModel;
        this.useMedDRABrowserSearch = useMedDRABrowserSearch;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        medicalHistoryOverlay = page.getParentMedicalHistoryComponent().clickNewButton();
        medicalHistoryOverlay.verifyPopupOpen();

        if (Objects.nonNull(productModel.getConditionAsReported())) {
            if (useMedDRABrowserSearch) {
                medDRABrowserOverlay = medicalHistoryOverlay.openMedDRABrowser();
                recordName = medDRABrowserOverlay.populateSearchTerm(productModel.getConditionAsReported())
                        .clickSearchButton()
                        .getRecordByID(1);
                medDRABrowserOverlay.selectRecordByID(1).clickConfirmButton();
                page.verifyToasterMessage("Encoded successfully.");
                waitForHTML();
                medicalHistoryOverlay.verifyConditionMedDRALLT(recordName);
            } else {
                fillProduct();
                medDRABrowserOverlay = medicalHistoryOverlay.openMedDRABrowser();
                recordName = medDRABrowserOverlay.clickSearchButton().getRecordByID(1);
                medDRABrowserOverlay.selectRecordByID(1).clickConfirmButton();
                page.verifyToasterMessage("Encoded successfully.");
                waitForHTML();
                medicalHistoryOverlay.verifyConditionMedDRALLT(recordName);
                recordName = productModel.getConditionAsReported();
            }
        }

        saveAndVerifyRecord();
    }

    private void saveAndVerifyRecord() {
        medicalHistoryOverlay.verifyPopupOpen().save();
        Selenide.refresh();
        waitForHTML();
        page.getParentMedicalHistoryComponent()
                .verifyComponentExist()
                .isRowDisplayed(getRow(), true);
    }

    private void fillProduct() {
        if (Objects.nonNull(productModel.getConditionAsReported()))
            medicalHistoryOverlay.fillConditionAsReported(productModel.getConditionAsReported());
    }

    private Row getRow() {
        Row.RowBuilder row = Row.builder();
        if (productModel.getConditionAsReported() != null) {
            row.cell(
                    Cell.builder()
                            .columnName("Condition As Reported")
                            .type(CellType.CONTENT)
                            .value(recordName)
                            .subLocator(new GridLocator(By.cssSelector("lightning-base-formatted-text")))
                            .build());
        }
        return row.build();
    }
}