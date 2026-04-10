package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.grid.Cell;
import domain.web.pageobjects.components.grid.CellType;
import domain.web.pageobjects.components.grid.GridLocator;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.IPatientProductHistoryOverlay;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IMedDRABrowserOverlay;
import domain.web.page_objects_unified.overlays.IWhoDrugBrowserOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ProductComponentModel;
import org.openqa.selenium.By;

import java.util.Objects;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyPatientProductHistoryFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private IIntakeItemRecordPage page;
    private IPatientProductHistoryOverlay productHistoryOverlay;
    private ProductComponentModel productModel;
    private IMedDRABrowserOverlay medDRABrowserOverlay;
    private IWhoDrugBrowserOverlay whoDrugBrowserOverlay;
    private boolean useMedDRABrowserSearch;
    private String recordName;

    public VerifyPatientProductHistoryFeature(InboxComponentModel model, boolean useMedDRABrowserSearch, ProductComponentModel productModel) {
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
        productHistoryOverlay = page.getPatientProductHistoryComponent().clickNewButton();
        productHistoryOverlay.verifyPopupOpen();

        if (Objects.nonNull(productModel.getProductNameAsReported())) {
            fillProduct();
            whoDrugBrowserOverlay = productHistoryOverlay.openWhoDrugBrowser();
            whoDrugBrowserOverlay.clickSearchBtn("All")
                    .selectFirstRecord();
            whoDrugBrowserOverlay.confirmEncoding();
        }

        if (Objects.nonNull(productModel.getReactionAsReported())) {
            if (useMedDRABrowserSearch) {
                medDRABrowserOverlay = productHistoryOverlay.openMedDRABrowser(productModel);
                recordName = medDRABrowserOverlay.populateSearchTerm(productModel.getReactionAsReported())
                        .clickSearchButton()
                        .getRecordByID(1);
                medDRABrowserOverlay.selectRecordByID(1).clickConfirmButton();
                page.verifyToasterMessage("Encoded successfully.");
                waitForHTML();
                productHistoryOverlay.verifyReactionMedDRALLT(recordName);
            } else {
                fillProduct();
                medDRABrowserOverlay = productHistoryOverlay.openMedDRABrowser(productModel);
                recordName = medDRABrowserOverlay.clickSearchButton().getRecordByID(1);
                medDRABrowserOverlay.selectRecordByID(1).clickConfirmButton();
                page.verifyToasterMessage("Encoded successfully.");
                waitForHTML();
                productHistoryOverlay.verifyReactionMedDRALLT(recordName);
                recordName = productModel.getReactionAsReported();
            }
        }

        if (Objects.nonNull(productModel.getIndicationAsReported())) {
            if (useMedDRABrowserSearch) {
                medDRABrowserOverlay = productHistoryOverlay.openMedDRABrowser(productModel);
                recordName = medDRABrowserOverlay.populateSearchTerm(productModel.getIndicationAsReported())
                        .clickSearchButton()
                        .getRecordByID(1);
                medDRABrowserOverlay.selectRecordByID(1).clickConfirmButton();
                page.verifyToasterMessage("Encoded successfully.");
                waitForHTML();
                productHistoryOverlay.verifyIndicationMedDRALLT(recordName);
            } else {
                fillProduct();
                medDRABrowserOverlay = productHistoryOverlay.openMedDRABrowser(productModel);
                recordName = medDRABrowserOverlay.clickSearchButton().getRecordByID(1);
                medDRABrowserOverlay.selectRecordByID(1).clickConfirmButton();
                page.verifyToasterMessage("Encoded successfully.");
                waitForHTML();
                productHistoryOverlay.verifyIndicationMedDRALLT(recordName);
                recordName = productModel.getIndicationAsReported();
            }
        }
        saveAndVerifyRecord();
    }

    private void saveAndVerifyRecord() {
        if (Objects.nonNull(productModel.getReactionAsReported())) {
            productHistoryOverlay.verifyPopupOpen().save();
            page.getPatientProductHistoryComponent()
                    .verifyComponentExist()
                    .openRelatedRecord(recordName)
                    .verifyReactionAsReported(recordName);
            page.closeLastWindow();
        } else {
            productHistoryOverlay.verifyPopupOpen().save();
            page.getPatientProductHistoryComponent()
                    .verifyComponentExist()
                    .isRowDisplayed(getRow(), true);
        }
    }

    private void fillProduct() {
        if (Objects.nonNull(productModel.getStartDate()))
            productHistoryOverlay.fillStartDate(productModel.getStartDate());
        if (Objects.nonNull(productModel.getProductNameAsReported()))
            productHistoryOverlay.fillProductNameAsReported(productModel.getProductNameAsReported());
        if (Objects.nonNull(productModel.getReactionAsReported()))
            productHistoryOverlay.fillReactionAsReported(productModel.getReactionAsReported());
        if (Objects.nonNull(productModel.getIndicationAsReported()))
            productHistoryOverlay.fillIndicationAsReported(productModel.getIndicationAsReported());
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

        if (productModel.getStartDate() != null) {
            row.cell(
                    Cell.builder()
                            .columnName("Start Date")
                            .type(CellType.CONTENT)
                            .value(productModel.getStartDate())
                            .subLocator(new GridLocator(By.cssSelector("lightning-button")))
                            .build());
        }

        if (productModel.getIndicationAsReported() != null) {
            row.cell(
                    Cell.builder()
                            .columnName("Indication As Reported")
                            .type(CellType.CONTENT)
                            .value(recordName)
                            .subLocator(new GridLocator(By.cssSelector("lightning-base-formatted-text")))
                            .build());
        }
        return row.build();
    }
}