package domain.web.featuresimpl.caseintake.queryletter;

import data.constans.UIStrings;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import data.models.caseintake.QueryLetterComponentModel;

import java.util.Objects;

public class VerifyQueryLetterDetailsInQlDetailsFeature implements Feature {
    private final QueryLetterComponentModel queryLetterModel;

    public VerifyQueryLetterDetailsInQlDetailsFeature(QueryLetterComponentModel queryLetterModel) {
        this.queryLetterModel = queryLetterModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage().clickFirstQueryLetterInSidePanel();
        if (!Objects.isNull(queryLetterModel.getFrom()))
            UnifiedPageFactory.getQueryLetterFullView().verifySender(queryLetterModel.getFrom());
        if (Objects.nonNull(queryLetterModel.getTo()))
            UnifiedPageFactory.getQueryLetterFullView().verifyRecipients(queryLetterModel.getTo());
        if (Objects.nonNull(queryLetterModel.getCc()))
            UnifiedPageFactory.getQueryLetterFullView().verifyCc(queryLetterModel.getCc());
        if (Objects.nonNull(queryLetterModel.getBcc()))
            UnifiedPageFactory.getQueryLetterFullView().verifyBcc(queryLetterModel.getBcc());
        if (Objects.nonNull(queryLetterModel.getSubject()))
            UnifiedPageFactory.getQueryLetterFullView().verifySubject(queryLetterModel.getSubject());
        if (Objects.nonNull(queryLetterModel.getEmailBody()))
            UnifiedPageFactory.getQueryLetterFullView().verifyEmailBody(queryLetterModel.getEmailBody());
        if (Objects.nonNull(queryLetterModel.getStatus()))
            UnifiedPageFactory.getQueryLetterFullView().verifyStatus(queryLetterModel.getStatus());
        if (Objects.nonNull(queryLetterModel.getTimestamp()))
            UnifiedPageFactory.getQueryLetterFullView().verifyTimestamp(queryLetterModel.getTimestamp());

    }
}
