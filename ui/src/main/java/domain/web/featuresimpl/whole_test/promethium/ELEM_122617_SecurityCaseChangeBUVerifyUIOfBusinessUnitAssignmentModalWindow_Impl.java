package domain.web.featuresimpl.whole_test.promethium;

import data.enums.caseintake.Button;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.List;

public class ELEM_122617_SecurityCaseChangeBUVerifyUIOfBusinessUnitAssignmentModalWindow_Impl implements Feature {

    @Override
    public void init() {
    }

    @Override
    public void execute() {

        UnifiedPageFactory.getWrappedIntakeItemRecord()
                .recordPageHeader()
                .changeBU()
                .verifyIfAssignBackToTheCurrentBUIsEnabled(false);
    }
}
