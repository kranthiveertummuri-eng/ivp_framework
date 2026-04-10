package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.grid.Cell;
import domain.web.pageobjects.components.grid.CellType;
import domain.web.pageobjects.components.grid.GridLocator;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.IPatientProductHistoryOverlay;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.ICPDBrowserOverlay;
import domain.web.page_objects_unified.overlays.IWhoDrugBrowserOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ProductComponentModel;
import org.openqa.selenium.By;

import java.util.Objects;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyProductHistoryFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private IIntakeItemRecordPage page;
    private IPatientProductHistoryOverlay parentHistoryOverlay;
    private ProductComponentModel productModel;
    private ICPDBrowserOverlay cpdBrowserOverlay;
    private IWhoDrugBrowserOverlay whoDrugBrowserOverlay;

    public VerifyProductHistoryFeature(InboxComponentModel model, ProductComponentModel productModel) {
        this.model = model;
        this.productModel = productModel;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        parentHistoryOverlay = page.getParentProductHistoryComponent().clickNewButton();
        waitForHTML();
        parentHistoryOverlay.verifyPopupOpen();
        fillProduct();

        if (Objects.nonNull(productModel.getProductNameAsReported())) {
            whoDrugBrowserOverlay = parentHistoryOverlay.openWhoDrugBrowser();
            whoDrugBrowserOverlay.clickSearchBtn("All")
                    .selectFirstRecord();
            whoDrugBrowserOverlay.confirmEncoding();
        }

        parentHistoryOverlay.verifyPopupOpen().save();
        page.getParentProductHistoryComponent()
                .verifyComponentExist()
                .isRowDisplayed(getRow(), true);
    }

    private void fillProduct() {
        if (Objects.nonNull(productModel.getProductNameAsReported()))
            parentHistoryOverlay.fillProductNameAsReported(productModel.getProductNameAsReported());
    }

    private Row getRow() {
        Row.RowBuilder row = Row.builder();
        if (productModel.getProductNameAsReported() != null) {
            row.cell(
                    Cell.builder()
                            .columnName("Product Name As Reported")
                            .type(CellType.CONTENT)
                            .value(productModel.getProductNameAsReported())
                            .subLocator(new GridLocator(By.cssSelector("lightning-base-formatted-text")))
                            .build());
        }
        return row.build();
    }
}