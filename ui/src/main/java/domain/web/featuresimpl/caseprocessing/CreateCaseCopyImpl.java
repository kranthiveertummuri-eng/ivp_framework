package domain.web.featuresimpl.caseprocessing;

import data.enums.AppUser;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.CaseItemRecordBasePage;
import utils.TestContext;

public class CreateCaseCopyImpl extends CaseItemRecordBasePage implements Feature {

    String caseNumber;
    public CreateCaseCopyImpl(String caseNumber){
        this.caseNumber = caseNumber;
    }
    @Override
    public void init() {

    }

    @Override
    public void execute() {
        UnifiedPageFactory
                .getCaseDetailsPage()
                .clickCaseCopyFromMultiFunctionalMenu()
                .switchOffPIIToggle()
                .clickCreateButton();

        TestContext.setCaseId(UnifiedPageFactory.getCaseDetailsPage().getCopiedCaseId(caseNumber, AppUser.CASE_PROCESSING_SUPERVISOR));
    }
}