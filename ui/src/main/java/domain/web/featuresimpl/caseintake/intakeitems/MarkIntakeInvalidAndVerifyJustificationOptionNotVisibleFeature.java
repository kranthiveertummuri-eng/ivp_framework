package domain.web.featuresimpl.caseintake.intakeitems;

import data.picklists.InboxInvalidReason;
import data.enums.caseintake.InvalidJustificationReasonRemoved;
import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;

import java.util.Arrays;

public class MarkIntakeInvalidAndVerifyJustificationOptionNotVisibleFeature extends IntakeRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private IIntakeItemRecordPage page;

    public MarkIntakeInvalidAndVerifyJustificationOptionNotVisibleFeature(InboxComponentModel model) {
        this.model = model;
    }
    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        page.recordPageHeader()
                .markRecordAsInvalid()
                .clickYesButton();
        CaseIntakePageFactory.getWrappedMarkAsInvalidOverlay()
                .verifyInvalidReasonsNotExist(Arrays.asList(InvalidJustificationReasonRemoved.values()))
                .verifyInvalidReasons(Arrays.asList(InboxInvalidReason.values()))
                .cancel();
    }
}
