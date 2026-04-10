package domain.web.featuresimpl.caseprocessing;

import data.dto.RouteCaseBackwardsDto;
import data.enums.caseprocessing.CaseStage;
import data.models.caseintake.CaseComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.APIPageFactory;
import utils.RandomUtil;
import utils.TestContext;

import java.util.List;

import static data.enums.caseprocessing.CaseStage.*;
import static data.enums.caseprocessing.TaskEnum.*;

public class VerifyAvailableTargetOptionsInRoutingOverlayFeature implements Feature {
    private final List<String> optionsAvailable;
    private final List<String> optionsNotAvailable;

    public VerifyAvailableTargetOptionsInRoutingOverlayFeature(List<String> optionsThatShouldAvailable,
                                                               List<String> optionsShouldNotAvailable) {
        this.optionsAvailable= optionsThatShouldAvailable;
        this.optionsNotAvailable = optionsShouldNotAvailable;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory
                .getRoutingCommentOverlay()
                        .verifyAvailableTargetOptions(optionsAvailable)
                .verifyTargetOptionsNotAvailable(optionsNotAvailable);
    }
}
