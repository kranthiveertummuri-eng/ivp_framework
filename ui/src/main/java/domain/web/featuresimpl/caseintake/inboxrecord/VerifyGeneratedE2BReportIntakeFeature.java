package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.intakeitems.IntakeRecordBaseFeature;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.dto.SDDto;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class VerifyGeneratedE2BReportIntakeFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private final SDDto sdDto;
    private IIntakeItemRecordPage page;

    public VerifyGeneratedE2BReportIntakeFeature(InboxComponentModel model, SDDto sdDto) {
        this.model = model;
        this.sdDto = sdDto;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        SDTableFeature sdTableFeature = new SDTableFeature(sdDto);
        sdTableFeature.isE2BViewerIconDisplayed(true);
    }
}
