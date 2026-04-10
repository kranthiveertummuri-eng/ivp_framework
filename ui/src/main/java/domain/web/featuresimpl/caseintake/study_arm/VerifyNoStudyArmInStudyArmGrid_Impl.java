package domain.web.featuresimpl.caseintake.study_arm;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.Collections;

public class VerifyNoStudyArmInStudyArmGrid_Impl implements Feature {

    public VerifyNoStudyArmInStudyArmGrid_Impl() {
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
            UnifiedPageFactory.getCaseDetailsPage()
                    .verifyStudyArmsGridValues(Collections.emptyList());
        }
}
