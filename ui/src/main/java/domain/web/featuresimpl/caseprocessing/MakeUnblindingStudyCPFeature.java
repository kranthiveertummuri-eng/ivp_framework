package domain.web.featuresimpl.caseprocessing;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IStudyOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.CaseItemRecordBasePage;
import data.models.caseintake.InboxComponentModel;

import static utils.JavaScriptFunction.waitForHTML;

public class MakeUnblindingStudyCPFeature  extends CaseItemRecordBasePage implements Feature {

    private final InboxComponentModel model;
    private IIntakeItemRecordPage page;
    private IStudyOverlay study;

    public MakeUnblindingStudyCPFeature(InboxComponentModel model) {
        this.model = model;
    }

    @Override
    public void init() {
        page = openCaseItemRecordPage(ItemsCategory.ALL_CASES, model);
    }

    @Override
    public void execute() {
        study = page.getStudyComponent().openStudyOverlay();
        study.openStudyBrowser()
                .clickSearchBtn();
        study.save();
        waitForHTML();
    }

}