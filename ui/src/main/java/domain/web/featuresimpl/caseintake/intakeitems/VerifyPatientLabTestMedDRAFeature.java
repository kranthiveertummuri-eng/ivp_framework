package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.grid.Cell;
import domain.web.pageobjects.components.grid.CellType;
import domain.web.pageobjects.components.grid.GridLocator;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.IPatientLabTestOverlay;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IMedDRABrowserOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.PatientLabTestComponentModel;
import org.openqa.selenium.By;

import java.util.Objects;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyPatientLabTestMedDRAFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private IIntakeItemRecordPage page;
    private IPatientLabTestOverlay labTestOverlay;
    private PatientLabTestComponentModel labModel;
    private IMedDRABrowserOverlay medDRABrowserOverlay;
    private boolean useMedDRABrowserSearch;
    private String recordName;

    public VerifyPatientLabTestMedDRAFeature(InboxComponentModel model, boolean useMedDRABrowserSearch, PatientLabTestComponentModel labModel) {
        this.model = model;
        this.labModel = labModel;
        this.useMedDRABrowserSearch = useMedDRABrowserSearch;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        labTestOverlay = page.getPatientLabTestComponent().clickNewButton();
        labTestOverlay.verifyPopupOpen();

        if (Objects.nonNull(labModel.getTestName())) {
            if (useMedDRABrowserSearch) {
                medDRABrowserOverlay = labTestOverlay.openMedDRABrowser();
                recordName = medDRABrowserOverlay.populateSearchTerm(labModel.getTestName())
                        .clickSearchButton()
                        .getRecordByID(1);
                medDRABrowserOverlay.selectRecordByID(1).clickConfirmButton();
                page.verifyToasterMessage("Encoded successfully.");
                waitForHTML();
            } else {
                fillProduct();
                medDRABrowserOverlay = labTestOverlay.openMedDRABrowser();
                recordName = medDRABrowserOverlay.clickSearchButton().getRecordByID(1);
                medDRABrowserOverlay.selectRecordByID(1).clickConfirmButton();
                page.verifyToasterMessage("Encoded successfully.");
                waitForHTML();
                recordName = labModel.getTestName();
            }
        }
        labTestOverlay.fillLabTestField();
        saveAndVerifyRecord();
    }

    private void saveAndVerifyRecord() {
        labTestOverlay.save();
        page.getPatientLabTestComponent()
                .verifyComponentExist()
                .isRowDisplayed(getRow(), true);
    }

    private void fillProduct() {
        if (Objects.nonNull(labModel.getTestName()))
            labTestOverlay.fillLabTestReported(labModel.getTestName());
    }

    private Row getRow() {
        Row.RowBuilder row = Row.builder();
        if (labModel.getTestName() != null) {
            row.cell(
                    Cell.builder()
                            .columnName("Lab Test Reported")
                            .type(CellType.CONTENT)
                            .value(recordName)
                            .subLocator(new GridLocator(By.cssSelector("lightning-button")))
                            .build());
        }

        if (labModel.getResult() != null) {
            row.cell(
                    Cell.builder()
                            .columnName("Result")
                            .type(CellType.CONTENT)
                            .value(labModel.getResult())
                            .subLocator(new GridLocator(By.cssSelector("lightning-base-formatted-text")))
                            .build());
        }
        return row.build();
    }
}