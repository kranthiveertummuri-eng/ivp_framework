package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.dto.CaseCompareDto;
import data.models.caseintake.InboxComponentModel;

public class UpdateCaseIntakeStatusFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private IIntakeItemRecordPage page;
    private final String caseNumber;
    private final CaseCompareDto caseCompareDTO;

    public UpdateCaseIntakeStatusFeature(InboxComponentModel model, String caseNumber, CaseCompareDto caseCompareDTO) {
        this.model = model;
        this.caseNumber = caseNumber;
        this.caseCompareDTO = caseCompareDTO;

    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        page.getCaseOverviewComponent()
            .clickOnDuplicateSearch();

        page.getDuplicateSearchComponent().isDuplicateSearchComponentDisplayed()
                .checkSimpleSearch()
                .clickOnClearAllButton()
                .fillCaseID(caseNumber)
                .clickOnSearchButton()
                .clickOnCompareButton();
        page.getCaseCompareComponent()
            .selectRelationship(caseCompareDTO.getRelationship())
            .clickOnSaveButton()
            .selectJustification(caseCompareDTO.getJustification()).clickOkButton();
        page = openIntakeItemRecordPage(ItemsCategory.ALL, model);
        page.recordPageHeader().verifyIntakeStatus(caseCompareDTO.getIntakeStatus());
        // Commenting the below line because case fill up is taken by promethium as per new BR change
       // page.recordPageHeader().verifyCaseNumberFilled();
    }
}
