package domain.web.featuresimpl.caseintake.study_arm;

import data.dto.StudyArmGridDto;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyStudyArmInStudyArmGrid_Impl implements Feature {

    private final StudyArmGridDto studyArmGridDto;

    public VerifyStudyArmInStudyArmGrid_Impl(final StudyArmGridDto studyArmGridDto) {
        this.studyArmGridDto = studyArmGridDto;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        if (studyArmGridDto.getCoded() != null) {
            UnifiedPageFactory.getCaseDetailsPage()
                    .verifyStudyArmsEncoding(studyArmGridDto.getStudyArmName(), studyArmGridDto.getCoded());
        }
    }
}
