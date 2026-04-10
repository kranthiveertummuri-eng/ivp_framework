package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.grid.Cell;
import domain.web.pageobjects.components.grid.CellType;
import domain.web.pageobjects.components.grid.GridLocator;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ProductComponentModel;
import org.openqa.selenium.By;

public class OpenProductSectionFeature extends IntakeRecordBaseFeature implements Feature {
    private InboxComponentModel model;
    private final ProductComponentModel productModel;
    private IIntakeItemRecordPage page;

    public OpenProductSectionFeature(InboxComponentModel model, ProductComponentModel productModel) {
        this.model = model;
        this.productModel = productModel;
    }
    public OpenProductSectionFeature(ProductComponentModel productModel) {
        this.productModel = productModel;
    }

    @Override
    public void init() {
        if(model!=null) {
            page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
        }else {
            page = UnifiedPageFactory.getWrappedIntakeItemRecord();
        }
    }

    @Override
    public void execute() {
        page.getProductComponent().openProductSection(getRow());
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
        return row.build();
    }
}
