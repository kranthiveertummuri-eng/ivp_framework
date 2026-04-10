package domain.web.featuresimpl.caseintake.inboxrecord;

import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.intakeitems.IntakeRecordBaseFeature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.List;


public class VerifyAttachmentsColumnFeature extends IntakeRecordBaseFeature implements Feature {
    private final List<String> columns;


    public VerifyAttachmentsColumnFeature(List<String> columns) {
        this.columns = columns;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .verifyOrderOfColumnsInAttachmentsGrid(columns);
    }
}
