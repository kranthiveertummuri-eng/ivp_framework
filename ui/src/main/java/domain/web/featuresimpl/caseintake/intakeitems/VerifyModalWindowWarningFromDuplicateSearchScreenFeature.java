package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.overlays.ICreateNewCaseOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;

import java.util.Arrays;
import java.util.List;

import static data.enums.caseintake.ItemStatus.IN_PROGRESS;

public class VerifyModalWindowWarningFromDuplicateSearchScreenFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private final List<String> warnings;
    private IIntakeItemRecordPage page;

    public VerifyModalWindowWarningFromDuplicateSearchScreenFeature(InboxComponentModel model, String... warnings) {
        this.model = model;
        this.warnings = Arrays.asList(warnings);
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        ICreateNewCaseOverlay createNewCaseOverlay = page.getCaseOverviewComponent()
                .clickOnDuplicateSearch()
                .isDuplicateSearchComponentDisplayed()
                .clickSearchBtn()
                .createNewCase();

        createNewCaseOverlay.isPopupOpen()
                .clickYes();

        warnings.forEach(createNewCaseOverlay::verifyMessageDisplayed);
        createNewCaseOverlay.goBack();
        page.recordPageHeader().verifyIntakeStatus(IN_PROGRESS);
    }
}