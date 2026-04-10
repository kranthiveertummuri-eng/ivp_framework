package domain.web.featuresimpl.caseprocessing;

import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.inboxitems.TableFeature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.caseprocessing.caseitems.CaseItemsPage;
import domain.web.pageobjects.pages.caseprocessing.caseitems.ICaseItemsPage;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.CaseItemRecordBasePage;

import static data.enums.caseprocessing.ArchiveCPJustification.CASE_COMPLETE;

public class VerifyCaseCopyPIIToggleFeature extends CaseItemRecordBasePage implements Feature {
    private boolean PiiToggleIsSelected ;

    public VerifyCaseCopyPIIToggleFeature(boolean PiiToggleIsSelected) {
        this.PiiToggleIsSelected = PiiToggleIsSelected;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        UnifiedPageFactory
                .getCaseDetailsPage()
                .clickCaseCopyFromMultiFunctionalMenu()
                .verifyRemovePIIInformationButtonActiveInactive(PiiToggleIsSelected);
    }
}