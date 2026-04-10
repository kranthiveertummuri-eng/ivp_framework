package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.Button;
import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.caseintake.IRecordPageHeader;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;

import java.util.List;

import static data.enums.caseintake.Button.*;
import static helpers.EnvironmentHelper.ENV;

public class VerifyIntakeButtonsDisplayedFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private final List<Button> buttonList;
    private final boolean isDisplayed;
    private IIntakeItemRecordPage page;

    public VerifyIntakeButtonsDisplayedFeature(InboxComponentModel model, List<Button> buttonList, boolean isDisplayed) {
        this.model = model;
        this.buttonList = buttonList;
        this.isDisplayed = isDisplayed;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        IRecordPageHeader<IntakeItemRecordPage> pageHeader = page.recordPageHeader();
        if (buttonList.contains(ARCHIVE))
            pageHeader.verifyArchiveBtnDisplayed(isDisplayed);
        if (buttonList.contains(COMMENT))
            pageHeader.verifyCommentButtonDisplayed(ENV.getRelease().equalsIgnoreCase("V6")|| ENV.getRelease().equalsIgnoreCase("V7") ? false : true);
        if (buttonList.contains(CREATE_NEW_CASE))
            pageHeader.verifyCreateNewCaseBtnDisplayed(isDisplayed);
        if (buttonList.contains(ON_HOLD))
            pageHeader.verifyOnHoldBtnDisplayed(isDisplayed);
        if (buttonList.contains(MARK_AS_INVALID))
            pageHeader.verifyIsMarkAsInvalidButtonDisplayed(isDisplayed);
        if (buttonList.contains(NEW_TASK))
            pageHeader.verifyNewTaskBtnDisplayed(isDisplayed);
        if (buttonList.contains(UNARCHIVE))
            pageHeader.verifyUnarchiveBtnDisplayed(isDisplayed);
        if (buttonList.contains(RELEASE_HOLD))
            pageHeader.verifyReleaseHoldBtnDisplayed(isDisplayed);
        if (buttonList.contains(EDIT))
            page.getCaseOverviewComponent().verifyEditButtonVisible(isDisplayed);
        if (buttonList.contains(PRINT))
            pageHeader.verifyPrintBtnDisplayed(isDisplayed);
    }
}