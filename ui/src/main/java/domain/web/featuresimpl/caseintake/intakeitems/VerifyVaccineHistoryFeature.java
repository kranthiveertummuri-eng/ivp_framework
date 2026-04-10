package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.grid.Cell;
import domain.web.pageobjects.components.grid.CellType;
import domain.web.pageobjects.components.grid.GridLocator;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.IPatientVaccineHistoryOverlay;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.ICPDBrowserOverlay;
import domain.web.page_objects_unified.overlays.IWhoDrugBrowserOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ProductComponentModel;
import org.openqa.selenium.By;

import java.util.Objects;

public class VerifyVaccineHistoryFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private IIntakeItemRecordPage page;
    private IPatientVaccineHistoryOverlay vaccineHistoryOverlay;
    private ProductComponentModel productModel;
    private ICPDBrowserOverlay cpdBrowserOverlay;
    private IWhoDrugBrowserOverlay whoDrugBrowserOverlay;

    public VerifyVaccineHistoryFeature(InboxComponentModel model, ProductComponentModel productModel) {
        this.model = model;
        this.productModel = productModel;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        vaccineHistoryOverlay = page.getPatientVaccineHistoryComponent().clickNewButton();
        vaccineHistoryOverlay.verifyPopupOpen();

        if (Objects.nonNull(productModel.getProductNameAsReported())) {
            fillProduct();
            whoDrugBrowserOverlay = vaccineHistoryOverlay.openWhoDrugBrowser();
            whoDrugBrowserOverlay.clickSearchBtn("All")
                    .selectFirstRecord();
            whoDrugBrowserOverlay.confirmEncoding();
        }
        vaccineHistoryOverlay.verifyPopupOpen().save();
        page.getPatientVaccineHistoryComponent()
                .verifyComponentExist()
                .isRowDisplayed(getRow(), true);
    }

    private void fillProduct() {
        if (Objects.nonNull(productModel.getProductNameAsReported()))
            vaccineHistoryOverlay.fillProductNameAsReported(productModel.getProductNameAsReported());
    }

    private Row getRow() {
        Row.RowBuilder row = Row.builder();
        if (productModel.getProductNameAsReported() != null) {
            row.cell(
                    Cell.builder()
                            .columnName("Product Name as Reported")
                            .type(CellType.CONTENT)
                            .value(productModel.getProductNameAsReported())
                            .subLocator(new GridLocator(By.cssSelector(".slds-button")))
                            .build());
        }
        return row.build();
    }
}