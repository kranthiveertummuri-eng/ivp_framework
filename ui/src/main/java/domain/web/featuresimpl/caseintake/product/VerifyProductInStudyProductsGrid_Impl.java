package domain.web.featuresimpl.caseintake.product;

import data.dto.StudyProductsGridDto;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IStudyFullView;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.Objects;

public class VerifyProductInStudyProductsGrid_Impl implements Feature {

    private final StudyProductsGridDto studyProductsGridDto;

    public VerifyProductInStudyProductsGrid_Impl(StudyProductsGridDto studyProductsGridDto) {
        this.studyProductsGridDto = studyProductsGridDto;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        IStudyFullView studyDetailsPage = UnifiedPageFactory.getStudyFullView();
        if (Objects.nonNull(studyProductsGridDto.getCoded()))
            studyDetailsPage.verifyProductEncoding(studyProductsGridDto.getProductNameAsReported(), studyProductsGridDto.getCoded());
        if (Objects.nonNull(studyProductsGridDto.getBlindingStatus()))
            studyDetailsPage.verifyStudyProductBlindingStatus(studyProductsGridDto.getProductNameAsReported(), studyProductsGridDto.getBlindingStatus());
        if (Objects.nonNull(studyProductsGridDto.getUnblindingDate()))
            studyDetailsPage.verifyStudyProductUnblindingDate(studyProductsGridDto.getProductNameAsReported(), studyProductsGridDto.getUnblindingDate());
        if (Objects.nonNull(studyProductsGridDto.getUnblindingUser()))
            studyDetailsPage.verifyStudyProductUnblindingUser(studyProductsGridDto.getProductNameAsReported(), studyProductsGridDto.getUnblindingUser());

        UnifiedPageFactory.getWrappedGlobalHeader()
                .closeActiveSubtabForCI();
    }
}
