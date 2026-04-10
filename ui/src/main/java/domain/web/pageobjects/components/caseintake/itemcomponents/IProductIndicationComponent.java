package domain.web.pageobjects.components.caseintake.itemcomponents;

import domain.web.page_objects_unified.pages.IProductIndicatorFullViewEdit;
import domain.web.pageobjects.components.grid.Row;
import data.models.caseintake.ProductComponentModel;

public interface IProductIndicationComponent extends ExpandableSection {

    IProductIndicatorFullViewEdit clickNewButton();

    IProductIndicationComponent isRowDisplayed(Row row, boolean isDisplayed);

    IProductIndicationComponent verifyComponentExist();

    IProductIndicatorFullViewEdit editRow(ProductComponentModel productModel);

    IProductIndicatorFullViewEdit verifyProductIndicationRecords(int records);
}
