package domain.web.featuresimpl.caseintake.intakeitems;

import data.dto.InitialFollowUpGridDto;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.ICaseDetails;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.Objects;

public class VerifyInitialFollowUpInInitialFollowUpGridFeature implements Feature {

    private final InitialFollowUpGridDto initialFollowUpGridDto;

    public VerifyInitialFollowUpInInitialFollowUpGridFeature(final InitialFollowUpGridDto initialFollowUpGridDto) {
        this.initialFollowUpGridDto = initialFollowUpGridDto;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        ICaseDetails caseDetailsPage = UnifiedPageFactory.getCaseDetailsPage();
        if (Objects.nonNull(initialFollowUpGridDto.getMrd()))
            caseDetailsPage.verifyMrdInInitialFollowUP(initialFollowUpGridDto.getMrd());
        if (Objects.nonNull(initialFollowUpGridDto.getLrd()))
            caseDetailsPage.verifyLrdInInitialFollowUP(initialFollowUpGridDto.getInitialFollowUp(), initialFollowUpGridDto.getLrd());
        if (Objects.nonNull(initialFollowUpGridDto.getCrd()))
            caseDetailsPage.verifyCrdInInitialFollowUP(initialFollowUpGridDto.getInitialFollowUp(), initialFollowUpGridDto.getCrd());
    }
}
