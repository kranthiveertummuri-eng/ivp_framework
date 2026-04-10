package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.grid.Cell;
import domain.web.pageobjects.components.grid.CellType;
import domain.web.pageobjects.components.grid.GridLocator;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.ICompanyDiagnosisOverlay;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IMedDRABrowserOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ProductComponentModel;
import org.openqa.selenium.By;

import java.util.Objects;

public class VerifyCompanyDiagnosisMedDRAFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private IIntakeItemRecordPage page;
    private ICompanyDiagnosisOverlay companyDiagnosisOverlay;
    private ProductComponentModel productModel;
    private IMedDRABrowserOverlay medDRABrowserOverlay;
    private boolean useMedDRABrowserSearch;
    private String recordName;

    public VerifyCompanyDiagnosisMedDRAFeature(InboxComponentModel model, boolean useMedDRABrowserSearch, ProductComponentModel productModel) {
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
        companyDiagnosisOverlay = page.getCompanyDiagnosisComponent().clickNewButton();
        companyDiagnosisOverlay.verifyPopupOpen();

        if (useMedDRABrowserSearch) {
            medDRABrowserOverlay = companyDiagnosisOverlay.openMedDRABrowser();
            recordName = medDRABrowserOverlay.populateSearchTerm(productModel.getCompanyDiagnosis())
                    .clickSearchButton()
                    .getRecordByID(1);
            medDRABrowserOverlay.selectRecordByID(1).clickConfirmButton();
            page.verifyToasterMessage("Encoded successfully.");
        } else {
            fillProduct();
            medDRABrowserOverlay = companyDiagnosisOverlay.openMedDRABrowser();
            recordName = medDRABrowserOverlay.clickSearchButton().getRecordByID(1);
            medDRABrowserOverlay.selectRecordByID(1).clickConfirmButton();
            page.verifyToasterMessage("Encoded successfully.");
            recordName = productModel.getCompanyDiagnosis();
        }
        saveAndVerifyRecord();
    }

    private void saveAndVerifyRecord() {
        companyDiagnosisOverlay.verifyPopupOpen().save();
        page.getCompanyDiagnosisComponent()
                .verifyComponentExist()
                .isRowDisplayed(getRow(), true);
    }

    private void fillProduct() {
        if (Objects.nonNull(productModel.getCompanyDiagnosis()))
            companyDiagnosisOverlay.fillCompanyDiagnosisFld(productModel.getCompanyDiagnosis());
    }

    private Row getRow() {
        Row.RowBuilder row = Row.builder();
        if (productModel.getCompanyDiagnosis() != null) {
            row.cell(
                    Cell.builder()
                            .columnName("Company Diagnosis")
                            .type(CellType.CONTENT)
                            .value(recordName)
                            .subLocator(new GridLocator(By.cssSelector(".slds-truncate")))
                            .build());
        }

        return row.build();
    }
}