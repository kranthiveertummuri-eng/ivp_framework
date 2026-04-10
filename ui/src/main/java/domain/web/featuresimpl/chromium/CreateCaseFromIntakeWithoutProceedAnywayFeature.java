package domain.web.featuresimpl.chromium;

import data.enums.AppUser;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.IntakeItem.IIntakeItemScreen;
import utils.TestContext;
import utils.wsc.api_query.CaseQuery;

public class CreateCaseFromIntakeWithoutProceedAnywayFeature implements Feature {

    private final IIntakeItemScreen intakeScreenPage = CaseIntakePageFactory.getIntakeScreenPage();
    private AppUser appUser;

    public CreateCaseFromIntakeWithoutProceedAnywayFeature() {
    }

    public CreateCaseFromIntakeWithoutProceedAnywayFeature(AppUser appUser) {
        this.appUser = appUser;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        UnifiedPageFactory.getWrappedGlobalHeader()
                .waitUntilCreateNewCaseMultifunctionalMenuItemExists();

        intakeScreenPage.createCaseFromIntakeWithoutProceedAnyway();
        String caseNumber = intakeScreenPage.getCase();
        AppUser userForQuery = appUser == null ? AppUser.CASE_PROCESSING_SUPERVISOR : appUser;
        String caseId = CaseQuery.getCaseIdByCaseNumberAndStatus(caseNumber, userForQuery, "Initial");
        TestContext.setCaseNumber(caseNumber);
        TestContext.setCaseId(caseId);

    }
}