package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.Button;
import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;

import java.util.List;

import static data.enums.caseintake.Button.*;

public class VerifyIntakeButtonsEnabledFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private final List<Button> buttonList;
    private final boolean isEnabled;
    private IIntakeItemRecordPage page;


    public VerifyIntakeButtonsEnabledFeature(InboxComponentModel model, List<Button> buttonList, boolean isEnabled) {
        this.model = model;
        this.buttonList = buttonList;
        this.isEnabled = isEnabled;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        if (buttonList.contains(UPLOAD))
            page.getSourceDocumentsComponent().verifyUploadButtonEnabled(isEnabled);
        if (buttonList.contains(DUPLICATE_SEARCH))
            page.getCaseOverviewComponent().verifyDuplicateSearchButtonEnabled(isEnabled);
        if (buttonList.contains(EDIT))
            page.getCaseOverviewComponent().verifyEditButtonVisible(isEnabled);
    }
}
