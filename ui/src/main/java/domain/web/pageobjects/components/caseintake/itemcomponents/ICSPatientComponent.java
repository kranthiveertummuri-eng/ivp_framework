package domain.web.pageobjects.components.caseintake.itemcomponents;

import domain.web.page_objects_unified.pages.IPatientFullView;
import domain.web.page_objects_unified.pages.IPatientFullViewEdit;

public interface ICSPatientComponent extends ExpandableSection {

    IPatientFullViewEdit openPatientOverlay();

    IPatientFullViewEdit editRow();

    ICSPatientComponent verifyNewButtonDisplayed(boolean isDisplayed);

    ICSPatientComponent verifyEditBtnDisplayed(boolean isDisplayed);

    ICSPatientComponent verifyDeleteBtnDisplayed(boolean isDisplayed);

    boolean isPatientRecordExist();

    IPatientFullView clickPatientLink();

}
