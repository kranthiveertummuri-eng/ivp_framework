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

import java.util.List;
import java.util.stream.IntStream;

import static org.testng.Assert.assertEquals;

public class MultipleCaseArchiveWorklistFeature extends CaseItemRecordBasePage implements Feature {

    private ICaseItemsPage page = new CaseItemsPage();
    private List<InboxComponentModel> models;
    private CaseComponentModel caseModel;


    public MultipleCaseArchiveWorklistFeature(List<InboxComponentModel> models, CaseComponentModel caseModel) {
        this.models = models;
        this.caseModel = caseModel;
    }

    @Override
    public void init() {
        openCaseListView(ItemsCategory.ALL_CASES);
    }

    @Override
    public void execute() {

        IntStream.range(0, models.size()).forEach(d -> {
            TableFeature tableFeature = new TableFeature(models.get(d));
            tableFeature.searchRecord(models.get(d).getCaseItem());
            tableFeature.isItemPresent();
            tableFeature.selectRow();
        });

        IArchiveCPWorklistOverlay archiveWorklistOverlay = page.pageHeader()
                .clickArchiveBtn()
                .selectJustification(caseModel.getCaseArchive());

        if (caseModel.getCaseArchive().getName().equals(ArchiveJustificationSnowflake.OTHER.getLabelLocalized())) {
            archiveWorklistOverlay.typeJustification(caseModel.getCaseArchiveJustificationOther());
        } else {
            archiveWorklistOverlay.typeJustification("");
        }
        archiveWorklistOverlay.save()
                .confirmMultipleArchiveCase();
        page.verifyToasterMessage(String.format("%s actions were completed.", models.size()));
        Selenide.sleep(10000);


        IntStream.range(0, models.size()).forEach(d -> {
            assertEquals(SOQLHelpers.getArchiveJustificationCP(models.get(d).getId()), caseModel.getCaseArchive().getName(),
                    "Case Archive Justification is not modified!");
            assertEquals(SOQLHelpers.getArchiveJustificationOtherCP(models.get(d).getId()),
                    caseModel.getCaseArchiveJustificationOther().equals("") ? null : caseModel.getCaseArchiveJustificationOther(),
                    "Case Archive Justification Other is not modified!");
        });
    }
}