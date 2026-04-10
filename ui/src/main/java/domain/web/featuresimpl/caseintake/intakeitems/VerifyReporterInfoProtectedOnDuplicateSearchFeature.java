package domain.web.featuresimpl.caseintake.intakeitems;

import data.picklists.Section;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IDuplicateSearchPage;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyReporterInfoProtectedOnDuplicateSearchFeature implements Feature {
    private final IDuplicateSearchPage duplicateSearchPage = UnifiedPageFactory.getDuplicateSearchPage();

    public VerifyReporterInfoProtectedOnDuplicateSearchFeature() {
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        duplicateSearchPage.verifyFieldProtected(Section.REPORTER.getValue(), UiSheetLabelsFromSnowflake_D_L.FIRST_NAME__REPORTER__NA.getLocalizedLabel())
                .verifyFieldProtected(Section.REPORTER.getValue(), UiSheetLabelsFromSnowflake_D_L.LAST_NAME__REPORTER__NA.getLocalizedLabel())
                .verifyFieldProtected(Section.REPORTER.getValue(), UiSheetLabelsFromSnowflake_M_Z.ORGANIZATION_INSTITUTION__REPORTER__NA.getLocalizedLabel());
    }
}