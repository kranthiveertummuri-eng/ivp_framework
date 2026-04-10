package domain.web.featuresimpl.caseprocessing;

import com.codeborne.selenide.Selenide;
import data.enums.caseintake.ItemsCategory;
import data.picklists.ArchiveJustificationSnowflake;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.inboxitems.TableFeature;
import domain.web.pageobjects.overlays.caseprocessing.IArchiveCPWorklistOverlay;
import domain.web.pageobjects.pages.caseprocessing.caseitems.CaseItemsPage;
import domain.web.pageobjects.pages.caseprocessing.caseitems.ICaseItemsPage;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.CaseItemRecordBasePage;
import helpers.SOQLHelpers;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;

import static org.testng.Assert.assertEquals;

public class ArchiveCPWorklistFeature extends CaseItemRecordBasePage implements Feature {

    private ICaseItemsPage page = new CaseItemsPage();
    private InboxComponentModel model;
    private CaseComponentModel caseModel;


    public ArchiveCPWorklistFeature(InboxComponentModel model, CaseComponentModel caseModel) {
        this.model = model;
        this.caseModel = caseModel;
    }

    @Override
    public void init() {
        openCaseListView(ItemsCategory.ALL_CASES);
    }

    @Override
    public void execute() {
        TableFeature tableFeature = new TableFeature(model);
        tableFeature.searchRecord(model.getCaseItem());
        tableFeature.isItemPresent();
        tableFeature.selectRow();
        IArchiveCPWorklistOverlay archiveWorklistOverlay = page.pageHeader()
                .clickArchiveBtn()
                .selectJustification(caseModel.getCaseArchive());

        if (caseModel.getCaseArchive().getName().equals(ArchiveJustificationSnowflake.OTHER.getLabelLocalized())) {
            archiveWorklistOverlay.typeJustification(caseModel.getCaseArchiveJustificationOther());
        } else {
            archiveWorklistOverlay.typeJustification("");
        }
        archiveWorklistOverlay.save();
        page.verifyToasterMessage(String.format("Case \"" + model.getCaseItem() + "\" was saved."));
        Selenide.sleep(10000);


        assertEquals(SOQLHelpers.getArchiveJustificationCP(model.getId()), caseModel.getCaseArchive().getName(),
                "Case Archive Justification is not modified!");
        assertEquals(SOQLHelpers.getArchiveJustificationOtherCP(model.getId()),
                caseModel.getCaseArchiveJustificationOther().equals("") ? null : caseModel.getCaseArchiveJustificationOther(),
                "Case Archive Justification Other is not modified!");
    }
}