package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.grid.Cell;
import domain.web.pageobjects.components.grid.CellType;
import domain.web.pageobjects.components.grid.GridLocator;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.ICauseOfDeathAutopsyOverlay;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IMedDRABrowserOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ProductComponentModel;
import org.openqa.selenium.By;

import java.util.Objects;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyCauseOfDeathAutopsyFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private IIntakeItemRecordPage page;
    private ICauseOfDeathAutopsyOverlay causeOfDeathAutopsyOverlay;
    private ProductComponentModel productModel;
    private IMedDRABrowserOverlay medDRABrowserOverlay;
    private boolean useMedDRABrowserSearch;
    private String recordName;

    public VerifyCauseOfDeathAutopsyFeature(InboxComponentModel model, boolean useMedDRABrowserSearch, ProductComponentModel productModel) {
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
        causeOfDeathAutopsyOverlay = page.getCauseOfDeathAutopsyComponent().clickNewButton();
        causeOfDeathAutopsyOverlay.verifyPopupOpen();

        if (Objects.nonNull(productModel.getDescriptionAsReported())) {
            if (useMedDRABrowserSearch) {
                medDRABrowserOverlay = causeOfDeathAutopsyOverlay.openMedDRABrowser();
                recordName = medDRABrowserOverlay.populateSearchTerm(productModel.getDescriptionAsReported())
                        .clickSearchButton()
                        .getRecordByID(1);
                medDRABrowserOverlay.selectRecordByID(1).clickConfirmButton();
                page.verifyToasterMessage("Encoded successfully.");
                waitForHTML();
                causeOfDeathAutopsyOverlay.verifyDescriptionMedDRALLT(recordName);
            } else {
                fillProduct();
                medDRABrowserOverlay = causeOfDeathAutopsyOverlay.openMedDRABrowser();
                recordName = medDRABrowserOverlay.clickSearchButton().getRecordByID(1);
                medDRABrowserOverlay.selectRecordByID(1).clickConfirmButton();
                page.verifyToasterMessage("Encoded successfully.");
                waitForHTML();
                causeOfDeathAutopsyOverlay.verifyDescriptionMedDRALLT(recordName);
                recordName = productModel.getDescriptionAsReported();
            }
        }

        saveAndVerifyRecord();
    }

    private void saveAndVerifyRecord() {
        causeOfDeathAutopsyOverlay.verifyPopupOpen().save();
        page.getCauseOfDeathAutopsyComponent()
                .verifyComponentExist()
                .isRowDisplayed(getRow(), true);
    }

    private void fillProduct() {
        if (Objects.nonNull(productModel.getDescriptionAsReported()))
            causeOfDeathAutopsyOverlay.fillDescriptionAsReported(productModel.getDescriptionAsReported());
    }

    private Row getRow() {
        Row.RowBuilder row = Row.builder();
        if (productModel.getDescriptionAsReported() != null) {
            row.cell(
                    Cell.builder()
                            .columnName("Description As Reported")
                            .type(CellType.CONTENT)
                            .value(recordName)
                            .subLocator(new GridLocator(By.cssSelector("lightning-base-formatted-text")))
                            .build());
        }
        return row.build();
    }
}