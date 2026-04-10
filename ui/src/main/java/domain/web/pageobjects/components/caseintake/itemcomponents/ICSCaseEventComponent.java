package domain.web.pageobjects.components.caseintake.itemcomponents;

import domain.web.page_objects_unified.pages.IEventFullView;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.ICaseEventOverlay;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IDeleteRowOverlay;

import java.util.List;

public interface ICSCaseEventComponent {
    ICaseEventOverlay openCaseEventOverlay();

    ICaseEventOverlay verifyIsRowPresent();

    ICaseEventOverlay editRecord();

    ICSCaseEventComponent verifyNewButtonDisplayed(boolean isDisplayed);

    ICSCaseEventComponent verifyEditBtnDisplayed(boolean isDisplayed);

    ICSCaseEventComponent verifyDeleteBtnDisplayed(boolean isDisplayed);

    ICaseEventOverlay openNewOrExistingCaseEventOverlay();

    ICSCaseEventComponent verifyComponentExist();

    ICaseEventOverlay verifyIsRowPresent(Row row);

    IEventFullView openRelatedRecord();

    IEventFullView openRelatedRecord(Row row);

    ICSCaseEventComponent verifyTableColumns(List<String> columns);

    ICSCaseEventComponent verifyCodedStatus(Row row, boolean isCoded);

    IDeleteRowOverlay deleteRow();
    IEventFullView openRecord(String productName);

}
