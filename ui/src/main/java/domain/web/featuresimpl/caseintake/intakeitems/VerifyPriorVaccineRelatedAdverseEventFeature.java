package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.grid.Cell;
import domain.web.pageobjects.components.grid.CellType;
import domain.web.pageobjects.components.grid.GridLocator;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.IPriorVaccineRelatedAdverseEventOverlay;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IMedDRABrowserOverlay;
import domain.web.page_objects_unified.overlays.IWhoDrugBrowserOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ProductComponentModel;
import org.openqa.selenium.By;

import java.util.Objects;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyPriorVaccineRelatedAdverseEventFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private IIntakeItemRecordPage page;
    private IPriorVaccineRelatedAdverseEventOverlay vaccineEventOverlay;
    private ProductComponentModel productModel;
    private IWhoDrugBrowserOverlay whoDrugBrowserOverlay;
    private IMedDRABrowserOverlay medDRABrowserOverlay;
    private boolean useMedDRABrowserSearch;
    private String recordName;

    public VerifyPriorVaccineRelatedAdverseEventFeature(InboxComponentModel model, boolean useMedDRABrowserSearch, ProductComponentModel productModel) {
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
        vaccineEventOverlay = page.getPriorVaccineRelatedAdverseEventsComponent().clickNewButton();
        vaccineEventOverlay.verifyPopupOpen();

        if (Objects.nonNull(productModel.getProductNameAsReported())) {
            fillProduct();
            whoDrugBrowserOverlay = vaccineEventOverlay.openWhoDrugBrowser();
            whoDrugBrowserOverlay.clickSearchBtn("All")
                    .selectFirstRecord();
            whoDrugBrowserOverlay.confirmEncoding();
        }

        if (Objects.nonNull(productModel.getAEAsReported())) {
            if (useMedDRABrowserSearch) {
                medDRABrowserOverlay = vaccineEventOverlay.openMedDRABrowser();
                recordName = medDRABrowserOverlay.populateSearchTerm(productModel.getAEAsReported())
                        .clickSearchButton()
                        .getRecordByID(1);
                medDRABrowserOverlay.selectRecordByID(1).clickConfirmButton();
                page.verifyToasterMessage("Encoded successfully.");
                waitForHTML();
                vaccineEventOverlay.verifyAEAsReportedMedDRALLT(recordName);
            } else {
                fillProduct();
                medDRABrowserOverlay = vaccineEventOverlay.openMedDRABrowser();
                recordName = medDRABrowserOverlay.clickSearchButton().getRecordByID(1);
                medDRABrowserOverlay.selectRecordByID(1).clickConfirmButton();
                page.verifyToasterMessage("Encoded successfully.");
                waitForHTML();
                vaccineEventOverlay.verifyAEAsReportedMedDRALLT(recordName);
                recordName = productModel.getAEAsReported();
            }
        }

        vaccineEventOverlay.verifyPopupOpen().save();
        page.getPriorVaccineRelatedAdverseEventsComponent()
                .verifyComponentExist()
                .isRowDisplayed(getRow(), true);
    }

    private void fillProduct() {
        if (Objects.nonNull(productModel.getProductNameAsReported()))
            vaccineEventOverlay.fillProductNameAsReported(productModel.getProductNameAsReported());
        if (Objects.nonNull(productModel.getPatientRelation()))
            vaccineEventOverlay.selectPatientRelation(productModel.getPatientRelation());
        if (Objects.nonNull(productModel.getAEAsReported()))
            vaccineEventOverlay.fillAEAsReported(productModel.getAEAsReported());
    }

    private Row getRow() {
        Row.RowBuilder row = Row.builder();
        if (productModel.getPatientRelation() != null) {
            row.cell(
                    Cell.builder()
                            .columnName("Patient Relation")
                            .type(CellType.CONTENT)
                            .value(productModel.getPatientRelation().getName())
                            .subLocator(new GridLocator(By.cssSelector(".slds-button")))
                            .build());
        }
        if (productModel.getProductNameAsReported() != null) {
            row.cell(
                    Cell.builder()
                            .columnName("Product Name as Reported")
                            .type(CellType.CONTENT)
                            .value(productModel.getProductNameAsReported())
                            .subLocator(new GridLocator(By.cssSelector("lightning-base-formatted-text")))
                            .build());
        }

        if (productModel.getAEAsReported() != null) {
            row.cell(
                    Cell.builder()
                            .columnName("AE as Reported")
                            .type(CellType.CONTENT)
                            .value(recordName)
                            .subLocator(new GridLocator(By.cssSelector("lightning-base-formatted-text")))
                            .build());
        }
        return row.build();
    }
}