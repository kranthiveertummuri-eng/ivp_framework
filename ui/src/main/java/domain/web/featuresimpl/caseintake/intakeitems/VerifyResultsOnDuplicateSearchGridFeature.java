package domain.web.featuresimpl.caseintake.intakeitems;

import data.constans.UIStrings;
import data.dto.DuplicateSearchResultsDto;
import data.enums.caseintake.DuplicateSearchResultColumns;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import static utils.WaitUtils.waitForSpinnerToDisappear;

public class VerifyResultsOnDuplicateSearchGridFeature implements Feature {

    private final DuplicateSearchResultsDto duplicateSearchResultsDto;

    public VerifyResultsOnDuplicateSearchGridFeature(DuplicateSearchResultsDto duplicateSearchResultsDto) {
        this.duplicateSearchResultsDto = duplicateSearchResultsDto;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        waitForSpinnerToDisappear();
        UnifiedPageFactory.getDuplicateSearchPage()
                .expandViewAll();
        if (duplicateSearchResultsDto.getInitialReceiptDate() != null) {
            UnifiedPageFactory.getDuplicateSearchPage()
                    .verifyPotentialDuplicateColumnValue(duplicateSearchResultsDto.getCaseNumber(), UIStrings.INITIAL_RECEIPT_DATE, duplicateSearchResultsDto.getInitialReceiptDate());
        }
        if (duplicateSearchResultsDto.getPercentageResult() != null) {
            UnifiedPageFactory.getDuplicateSearchPage()
                    .verifyPotentialDuplicateColumnValue(duplicateSearchResultsDto.getCaseNumber(), UIStrings.PERCENTAGE_RESULT, duplicateSearchResultsDto.getPercentageResult());
        }
        if (duplicateSearchResultsDto.getCaseCategory() != null) {
            UnifiedPageFactory.getDuplicateSearchPage()
                    .verifyPotentialDuplicateColumnValue(duplicateSearchResultsDto.getCaseNumber(), UiSheetLabelsFromSnowflake_A_C.CASE_CATEGORY__CASE_OVERVIEW__NA.getLocalizedLabel(), duplicateSearchResultsDto.getCaseCategory());
        }
        if (duplicateSearchResultsDto.getOrganizationInstitution() != null) {
            UnifiedPageFactory.getDuplicateSearchPage()
                    .verifyPotentialDuplicateColumnValue(duplicateSearchResultsDto.getCaseNumber(), UiSheetLabelsFromSnowflake_M_Z.ORGANIZATION_INSTITUTION__REPORTER__NA.getLocalizedLabel(), duplicateSearchResultsDto.getOrganizationInstitution());
        }
        if (duplicateSearchResultsDto.getProjectIdPatientId() != null) {
            UnifiedPageFactory.getDuplicateSearchPage()
                    .verifyPotentialDuplicateColumnValue(duplicateSearchResultsDto.getCaseNumber(), UIStrings.PROJECT_ID_PATIENT_ID, duplicateSearchResultsDto.getProjectIdPatientId());
        }
        if (duplicateSearchResultsDto.getBusinessUnit() != null) {
            UnifiedPageFactory.getDuplicateSearchPage()
                    .verifyPotentialDuplicateColumnValue(duplicateSearchResultsDto.getCaseNumber(), UIStrings.BUSINESS_UNIT, duplicateSearchResultsDto.getBusinessUnit());
        }
        if (duplicateSearchResultsDto.getCaseStatus() != null) {
            UnifiedPageFactory.getDuplicateSearchPage()
                    .verifyPotentialDuplicateColumnValue(duplicateSearchResultsDto.getCaseNumber(), DuplicateSearchResultColumns.CASE_STATUS.getValue(), duplicateSearchResultsDto.getCaseStatus());
        }
        if (duplicateSearchResultsDto.getConfidenceScore() != null) {
            UnifiedPageFactory.getDuplicateSearchPage()
                    .verifyPotentialDuplicateColumnValue(duplicateSearchResultsDto.getCaseNumber(), UIStrings.CONFIDENCE_SCORE, duplicateSearchResultsDto.getConfidenceScore());
        }
        if (duplicateSearchResultsDto.getMatchingCriteria() != null) {
            UnifiedPageFactory.getDuplicateSearchPage()
                    .verifyPotentialDuplicateColumnValue(duplicateSearchResultsDto.getCaseNumber(), UIStrings.MATCHING_CRITERIA, duplicateSearchResultsDto.getMatchingCriteria());
        }
    }
}