package domain.web.featuresimpl.chromium;

import data.enums.caseintake.ItemStatus;
import data.picklists.ArchiveJustificationSnowflake;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class ConvertInProgressIntakeToArchive implements Feature {

    private ArchiveJustificationSnowflake archiveJustification;

    public ConvertInProgressIntakeToArchive(ArchiveJustificationSnowflake archiveJustification) {
        this.archiveJustification = archiveJustification;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getWrappedIntakeItemRecord().recordPageHeader().archive().clickYesButton();
        UnifiedPageFactory.getArchiveJustificationOverlay()
                .selectArchiveJustification(archiveJustification)
                .clickSaveButton()
                .recordPageHeader()
                .verifyIntakeStatus(ItemStatus.ARCHIVED);
    }
}
