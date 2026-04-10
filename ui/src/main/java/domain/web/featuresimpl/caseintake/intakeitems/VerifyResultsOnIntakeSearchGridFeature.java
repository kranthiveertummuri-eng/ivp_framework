package domain.web.featuresimpl.caseintake.intakeitems;

import data.dto.IntakeSearchResultsDto;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyResultsOnIntakeSearchGridFeature extends IntakeRecordBaseFeature implements Feature {

    private final IntakeSearchResultsDto intakeSearchResultsDto;

    public VerifyResultsOnIntakeSearchGridFeature(IntakeSearchResultsDto intakeSearchResultsDto) {
        this.intakeSearchResultsDto = intakeSearchResultsDto;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        if (intakeSearchResultsDto.getManufacturerReceiptDate() != null) {
            UnifiedPageFactory.getIntakeSearchPage()
                    .verifyGridValueForColumnOnIntakeSearch(intakeSearchResultsDto.getIntakeNumber(), UiSheetLabelsFromSnowflake_M_Z.MANUFACTURER_RECEIPT_DATE__CASE_OVERVIEW__INITIAL_FOLLOW_UP.getLocalizedLabel(), intakeSearchResultsDto.getManufacturerReceiptDate());
        }
    }
}