package domain.web.pageobjects.components.caseintake.itemcomponents;

import domain.web.page_objects_unified.pages.IPatientFullViewEdit;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IParentOverlay;
import domain.web.pageobjects.overlays.caseintake.recordinformation.parent.IParentFullView;

public interface ICSParentComponent extends ExpandableSection {

    IParentOverlay openParentOverlay();

    IPatientFullViewEdit editRow();

    ICSParentComponent verifyNewButtonDisplayed(boolean isDisplayed);

    ICSParentComponent verifyEditBtnDisplayed(boolean isDisplayed);

    ICSParentComponent verifyDeleteBtnDisplayed(boolean isDisplayed);

    boolean isParentRecordExist();

    IParentFullView clickParentLink();
}
