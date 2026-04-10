package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.intakeitems.IntakeRecordBaseFeature;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.dto.SDDto;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyNotificationDuringGeneratingE2BViewerIntakeFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private final SDDto sdDto;
    private IIntakeItemRecordPage page;
    private String message;

    public VerifyNotificationDuringGeneratingE2BViewerIntakeFeature(InboxComponentModel model, SDDto sdDto, String message) {
        this.model = model;
        this.sdDto = sdDto;
        this.message = message;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        waitForHTML();
        SDTableFeature initialSDTableFeature = new SDTableFeature(sdDto);
        initialSDTableFeature.openE2BViewer();
        waitForHTML();
        page.getBoxPreviewerComponent().clickGenerateBtn()
                .verifyNotificationMessage(message)
                .closeNotificationPopUp();
    }
}
