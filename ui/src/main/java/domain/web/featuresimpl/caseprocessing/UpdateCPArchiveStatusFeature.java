package domain.web.featuresimpl.caseprocessing;

import com.codeborne.selenide.Selenide;
import data.enums.caseintake.ItemsCategory;
import data.picklists.ArchiveJustificationSnowflake;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseprocessing.IArchiveCPUIOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.CaseItemRecordBasePage;
import helpers.SOQLHelpers;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;

import static org.testng.Assert.assertEquals;

public class UpdateCPArchiveStatusFeature extends CaseItemRecordBasePage implements Feature {

    private IIntakeItemRecordPage page;
    private InboxComponentModel model;
    private CaseComponentModel caseModel;

    public UpdateCPArchiveStatusFeature(InboxComponentModel model, CaseComponentModel caseModel) {
        this.model = model;
        this.caseModel = caseModel;
    }

    @Override
    public void init() {
        page = openCaseItemRecordPage(ItemsCategory.ALL_CASES, model);
    }

    @Override
    public void execute() {
        page.recordPageHeader().clickCPArchiveMultifunctionalBtn();
        IArchiveCPUIOverlay archiveOverlay = CaseIntakePageFactory.getWrappedArchiveCPUIOverlay();
        archiveOverlay.verifyPopupOpen()
                .selectJustification(caseModel.getCaseArchive());

        if (caseModel.getCaseArchive().getName().equals(ArchiveJustificationSnowflake.OTHER.getLabelLocalized())) {
            archiveOverlay.typeJustification(caseModel.getCaseArchiveJustificationOther());
        } else {
            archiveOverlay.typeJustification("");
        }
        archiveOverlay.save();
        Selenide.sleep(10000);

        assertEquals(SOQLHelpers.getArchiveJustificationCP(model.getId()), caseModel.getCaseArchive().getName(),
                "Case Archive Justification is not modified!");
        assertEquals(SOQLHelpers.getArchiveJustificationOtherCP(model.getId()),
                caseModel.getCaseArchiveJustificationOther().equals("") ? null : caseModel.getCaseArchiveJustificationOther(),
                "Case Archive Justification Other is not modified!");
    }
}