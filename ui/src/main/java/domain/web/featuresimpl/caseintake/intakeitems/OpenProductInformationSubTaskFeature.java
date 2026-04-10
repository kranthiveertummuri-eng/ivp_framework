package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.grid.Cell;
import domain.web.pageobjects.components.grid.CellType;
import domain.web.pageobjects.components.grid.GridLocator;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ProductComponentModel;
import org.openqa.selenium.By;

public class OpenProductInformationSubTaskFeature extends IntakeRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private final ProductComponentModel productModel;
    private IIntakeItemRecordPage page;

    public OpenProductInformationSubTaskFeature(InboxComponentModel model, ProductComponentModel productModel) {
        this.model = model;
        this.productModel = productModel;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        page.getProductComponent().openProductInformationSubTask(getRow());
    }


    private Row getRow() {
        Row.RowBuilder row = Row.builder();
        if (productModel.getProductNameAsReported() != null) {
            row.cell(
                    Cell.builder()
                            .columnName("Product Name As Reported")
                            .type(CellType.CONTENT)
                            .value(productModel.getProductNameAsReported())
                            .subLocator(new GridLocator(By.cssSelector(".slds-truncate")))
                            .build());
        }
        if (productModel.getProductType() != null) {
            row.cell(
                    Cell.builder()
                            .columnName("Product Type")
                            .type(CellType.CONTENT)
                            .value(productModel.getProductType().getLabelLocalized())
                            .subLocator(new GridLocator(By.cssSelector("lightning-base-formatted-text")))
                            .build());
        }
        return row.build();
    }
}
