package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IProductIndicatorFullViewEdit;
import domain.web.pageobjects.components.grid.Cell;
import domain.web.pageobjects.components.grid.CellType;
import domain.web.pageobjects.components.grid.GridLocator;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IMedDRABrowserOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ProductComponentModel;
import org.openqa.selenium.By;

import java.util.Objects;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyProductIndicatorFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private IIntakeItemRecordPage page;
    private IProductIndicatorFullViewEdit productIndicatorOverlay;
    private ProductComponentModel productModel;
    private IMedDRABrowserOverlay medDRABrowserOverlay;
    private boolean useMedDRABrowserSearch;
    private String recordName;


    public VerifyProductIndicatorFeature(InboxComponentModel model, boolean useMedDRABrowserSearch, ProductComponentModel productModel) {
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
        productIndicatorOverlay = page.getProductIndicationComponent().clickNewButton();
        waitForHTML();
        productIndicatorOverlay.verifyPopupOpen();
        if (useMedDRABrowserSearch) {
            medDRABrowserOverlay = productIndicatorOverlay.openMedDRABrowser();
            recordName = medDRABrowserOverlay.populateSearchTerm(productModel.getIndicationAsReported())
                    .clickSearchButton()
                    .getRecordByID(1);
            medDRABrowserOverlay.selectRecordByID(1).clickConfirmButton();
            page.verifyToasterMessage("Encoded successfully.");
            waitForHTML();
            productIndicatorOverlay.verifyIndicationMedDRALLT(recordName);
        } else {
            fillProduct();
            medDRABrowserOverlay = productIndicatorOverlay.openMedDRABrowser();
            recordName = medDRABrowserOverlay.clickSearchButton().getRecordByID(1);
            medDRABrowserOverlay.selectRecordByID(1).clickConfirmButton();
            page.verifyToasterMessage("Encoded successfully.");
            waitForHTML();
            productIndicatorOverlay.verifyIndicationMedDRALLT(recordName);
            recordName = productModel.getIndicationAsReported();
        }

        productIndicatorOverlay.verifyPopupOpen().save();
        page.getProductIndicationComponent()
                .verifyComponentExist()
                .isRowDisplayed(getRow(), true);
    }

    private void fillProduct() {
        if (Objects.nonNull(productModel.getIndicationAsReported()))
            productIndicatorOverlay.fillProductIndicator(productModel.getIndicationAsReported());
    }

    private Row getRow() {
        Row.RowBuilder row = Row.builder();
        row.cell(
                Cell.builder()
                        .columnName("Indication As Reported")
                        .type(CellType.CONTENT)
                        .value(recordName)
                        .subLocator(new GridLocator(By.cssSelector("button.slds-button")))
                        .build());
        return row.build();
    }
}