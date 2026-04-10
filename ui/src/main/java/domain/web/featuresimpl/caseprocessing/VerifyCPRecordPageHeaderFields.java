package domain.web.featuresimpl.caseprocessing;

import data.dto.RecordPageHeaderDto;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.intakeitems.IntakeRecordBaseFeature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyCPRecordPageHeaderFields extends IntakeRecordBaseFeature implements Feature {

    private final RecordPageHeaderDto recordPageHeaderDto;

    public VerifyCPRecordPageHeaderFields(RecordPageHeaderDto recordPageHeaderDto) {
        this.recordPageHeaderDto = recordPageHeaderDto;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCPRecordPageHeader()
                .verifyCPRecordPageHeaderFields(recordPageHeaderDto);

    }

}