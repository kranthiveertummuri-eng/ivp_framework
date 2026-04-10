package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import utils.RandomUtil;

import java.util.Objects;

public class ChangeBusinessUnitAssignBackToTheCurrentBusinessUnitFeature implements Feature {

    private String message;

    public ChangeBusinessUnitAssignBackToTheCurrentBusinessUnitFeature() {
    }

    public ChangeBusinessUnitAssignBackToTheCurrentBusinessUnitFeature(String message) {
        this.message = message;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getWrappedIntakeItemRecord()
                .recordPageHeader()
                .changeBU()
                .verifyIfAssignBackToTheCurrentBUIsEnabled(true)
                .clickOnAssignBackToTheCurrentBU();
        if (Objects.nonNull(message)) {
            UnifiedPageFactory.getChangeBUOverlay()
                    .clickApply()
                    .verifyJustificationErrorMessage(message);
        }
        UnifiedPageFactory.getChangeBUOverlay()
                .setJustificationMessage(RandomUtil.getRandomString())
                .verifyApplyButtonEnabled(true)
                .clickApply();
    }
}
