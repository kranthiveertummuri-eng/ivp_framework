package domain.web.featuresimpl.caseintake.intakeitems;

import data.constans.UIStrings;
import data.models.caseintake.ReportersComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IReporterFullView;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.Objects;

public class VerifyReporterAllFieldsFullViewFeature extends IntakeRecordBaseFeature implements Feature {
    private final ReportersComponentModel reportersComponentModel;

    public VerifyReporterAllFieldsFullViewFeature(ReportersComponentModel reportersComponentModel) {
        this.reportersComponentModel = reportersComponentModel;
    }
    
    @Override
    public void init() {
    }

    @Override
    public void execute() {
        IReporterFullView iReporterFullView = UnifiedPageFactory.getReporterFullView();

        UnifiedPageFactory.getCaseProcessingComponents().clickGridLink(UIStrings.NAME,reportersComponentModel.getInitialFirstNameAndLastName());

        if(Objects.nonNull(reportersComponentModel.getEmailAddressNullFlavor()))
            iReporterFullView.verifyEmailAddressNullFlavor(reportersComponentModel.getEmailAddressNullFlavor());
    }
}
