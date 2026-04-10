package domain.web.featuresimpl.caseintake.intakeitems.pii;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.intakeitems.IntakeRecordBaseFeature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;

public class FillNarrativeAndCaseCommentFeature extends IntakeRecordBaseFeature implements Feature {

    private IIntakeItemRecordPage page;
    private InboxComponentModel model;
    private String comment;

    public FillNarrativeAndCaseCommentFeature(InboxComponentModel model, String comment) {
        this.model = model;
        this.comment = comment;
    }

    public FillNarrativeAndCaseCommentFeature(String comment) {
        this.comment = comment;
    }

    @Override
    public void init() {
        if(model!=null) {
            page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
        }else
            page = UnifiedPageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public void execute() {
        page.getCaseCommentComponent()
                .openNarrativeAndCaseCommentOverlay()
                .verifyPopUp(true)
                .fillCaseNarrativeField(comment)
                .save();
    }
}