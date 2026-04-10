package domain.web.pageobjects.components.caseintake.itemcomponents;

import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IDeleteRowOverlay;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IStudyOverlay;
import domain.web.pageobjects.overlays.caseintake.recordinformation.ICaseStudyFullView;

import java.util.List;

public interface ICSStudyComponent extends ExpandableSection {

    IStudyOverlay openStudyOverlay();

    ICSStudyComponent verifyNewButtonDisplayed(boolean isDisplayed);

    ICSStudyComponent verifyEditBtnDisplayed(boolean isDisplayed);

    ICSStudyComponent verifyDeleteBtnDisplayed(boolean isDisplayed);

    boolean isStudyRecordExist();

    IStudyOverlay editStudyOverlay();

    IDeleteRowOverlay deleteRow();

    ICSStudyComponent verifyTableColumns(List<String> columns);

    ICSStudyComponent verifyCodedStatus(Row row, boolean isValid);

    ICaseStudyFullView openRelatedRecord(Row row);
}
