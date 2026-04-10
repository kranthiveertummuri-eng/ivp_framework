package domain.web.pageobjects.components.caseintake.itemcomponents;

import domain.web.page_objects_unified.pages.IProductFullView;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IDeleteRowOverlay;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IProductOverlay;

import java.util.List;

public interface ICSProductComponent {

    IProductOverlay openProductOverlay();

    IProductOverlay editRow();

    IProductOverlay editRow(int productNumber);
    IProductOverlay editRow(String productName);

    ICSProductComponent verifyNewButtonDisplayed(boolean isDisplayed);

    ICSProductComponent verifyEditBtnDisplayed(boolean isDisplayed);

    ICSProductComponent verifyDeleteBtnDisplayed(boolean isDisplayed);

    IProductOverlay openProductInformationSubTask(Row row);

    ICSProductComponent verifyTableColumns(List<String> columns);

    ICSProductComponent verifyCodedStatus(Row row, boolean isValid);

    IProductFullView openRelatedRecord(Row row);
    IDeleteRowOverlay deleteRow();
    IProductOverlay openProductSection(Row row);
    IProductFullView openRecord(String productName);
}
