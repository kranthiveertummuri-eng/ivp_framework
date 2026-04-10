package domain.web.featuresimpl.caseintake.intakeitems;

import data.dto.RecordPageHeaderDto;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyRecordPageHeaderFields extends IntakeRecordBaseFeature implements Feature {

    private final RecordPageHeaderDto recordPageHeaderDto;

    public VerifyRecordPageHeaderFields(RecordPageHeaderDto recordPageHeaderDto) {
        this.recordPageHeaderDto = recordPageHeaderDto;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getRecordPageHeader()
                .verifyRecordPageHeaderFields(recordPageHeaderDto);

    }

}