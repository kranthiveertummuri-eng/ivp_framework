package domain.web.featuresimpl.caseintake.study;

import data.dto.StudyGridDto;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyStudyInStudyGridFeature implements Feature {

    private final StudyGridDto studyGridDto;

    public VerifyStudyInStudyGridFeature(final StudyGridDto studyGridDto) {
        this.studyGridDto = studyGridDto;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        if (studyGridDto.getCoded() != null) {
            UnifiedPageFactory.getCaseDetailsPage()
                    .verifyStudyEncoding(studyGridDto.getProtocolId(), studyGridDto.getCoded());
        }
    }
}
