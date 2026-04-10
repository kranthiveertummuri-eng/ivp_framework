package domain.web.featuresimpl.caseprocessing;

import data.constans.UIStrings;
import data.models.caseintake.CaseComponentModel;
import data.picklists.CaseValiditySnowflake;
import data.picklists.ProductIndicatorSnowflake;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.APIPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import utils.TestContext;

import java.util.List;

import static data.enums.caseprocessing.CaseStage.*;
import static data.enums.caseprocessing.TaskEnum.*;

public class VerifyCaseOwnerAndCurrentStageFeature implements Feature {
    private final String stage ;
    private final String ownerName;

    public VerifyCaseOwnerAndCurrentStageFeature(String  stage, String ownerName) {
        this.stage = stage;
        this.ownerName = ownerName;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {

         UnifiedPageFactory.getWrappedIntakeItemRecord()
                .getActivityPublisherComponent()
                .verifyCurrentCaseStage(stage);

        UnifiedPageFactory.getWrappedIntakeItemRecord()
                .getActivityPublisherComponent()
                .verifyCurrentCaseOwner(ownerName);
    }
}
