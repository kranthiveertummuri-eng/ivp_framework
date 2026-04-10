package domain.web.featuresimpl.caseprocessing;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.intakeitems.IntakeRecordBaseFeature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class verifyReferencesCount_Impl extends IntakeRecordBaseFeature implements Feature {

    int expCount;
    public verifyReferencesCount_Impl(int expCount) {
        this.expCount = expCount;
    }
    @Override
    public void init() {
    }
    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .verifyReferencesCount(expCount);
    }
}