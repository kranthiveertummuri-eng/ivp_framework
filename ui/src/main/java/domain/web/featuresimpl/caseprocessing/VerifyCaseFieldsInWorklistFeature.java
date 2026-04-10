package domain.web.featuresimpl.caseprocessing;

import data.models.caseintake.CaseComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.caseprocessing.caseitems.ICaseItemsPage;

import java.util.Objects;

public class VerifyCaseFieldsInWorklistFeature implements Feature {

    private final CaseComponentModel caseComponentModel;

    public VerifyCaseFieldsInWorklistFeature(CaseComponentModel caseComponentModel) {
        this.caseComponentModel = caseComponentModel;
    }


    @Override
    public void init() {
    }

    @Override
    public void execute() {
        ICaseItemsPage iCaseItemsPage = UnifiedPageFactory.getCaseItemsPage();

        if (Objects.nonNull(caseComponentModel.getCaseOwner()))
            iCaseItemsPage.verifyCaseOwnerName(caseComponentModel.getCaseNumber(), caseComponentModel.getCaseOwner().getName());
        if (Objects.nonNull(caseComponentModel.getBusinessUnit()))
            iCaseItemsPage.verifyRecordBU(caseComponentModel.getCaseNumber(), caseComponentModel.getBusinessUnit());
    }

}