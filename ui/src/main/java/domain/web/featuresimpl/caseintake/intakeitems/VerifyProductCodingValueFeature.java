package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.grid.Cell;
import domain.web.pageobjects.components.grid.CellType;
import domain.web.pageobjects.components.grid.GridLocator;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.ICaseEventOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ProductComponentModel;
import org.openqa.selenium.By;

import java.util.List;

import static helpers.EnvironmentHelper.ENV;

public class VerifyProductCodingValueFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private final List<String> columns;
    private IIntakeItemRecordPage page;
    private ICaseEventOverlay event;
    private ProductComponentModel productModel;

    public VerifyProductCodingValueFeature(InboxComponentModel model, ProductComponentModel productModel, List<String> columns) {
        this.model = model;
        this.columns = columns;
        this.productModel = productModel;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        page.getProductComponent().verifyTableColumns(columns)
                .verifyCodedStatus(getRow(), productModel.getIsCoded());
        page.getProductComponent().openRelatedRecord(Row.builder().build())
                .verifyHierarchyFields(productModel.getIsCoded());
        page.closeLastWindow();
    }

    private Row getRow() {
        Row.RowBuilder row = Row.builder();
        return row.cell(Cell.builder()
                .columnName("Product Name As Reported")
                .type(CellType.CONTENT)
                .value(productModel.getProductNameAsReported())
                .subLocator(new GridLocator(By.cssSelector(".slds-truncate")))
                .build())
                .build();
    }
}