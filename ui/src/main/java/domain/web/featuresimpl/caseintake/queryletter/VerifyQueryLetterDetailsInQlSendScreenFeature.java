package domain.web.featuresimpl.caseintake.queryletter;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import data.models.caseintake.QueryLetterComponentModel;

import java.io.File;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class VerifyQueryLetterDetailsInQlSendScreenFeature implements Feature {
    private final QueryLetterComponentModel queryLetterModel;

    public VerifyQueryLetterDetailsInQlSendScreenFeature(QueryLetterComponentModel queryLetterModel) {
        this.queryLetterModel = queryLetterModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getWrappedGlobalHeader()
                .openMultifunctionalMenuAndClickSendQueryLetter();
        if (!Objects.isNull(queryLetterModel.getFrom()))
            UnifiedPageFactory.getQueryLetterOverlay().verifyFrom(queryLetterModel.getFrom());
        if (Objects.nonNull(queryLetterModel.getTo()))
            UnifiedPageFactory.getQueryLetterOverlay().verifyTo(List.of(queryLetterModel.getTo()));
        if (Objects.nonNull(queryLetterModel.getCc()))
            UnifiedPageFactory.getQueryLetterOverlay().verifyCC(List.of(queryLetterModel.getCc()));
        if (Objects.nonNull(queryLetterModel.getBcc()))
            UnifiedPageFactory.getQueryLetterOverlay().verifyBCC(List.of(queryLetterModel.getBcc()));
        if (Objects.nonNull(queryLetterModel.getSubject()))
            UnifiedPageFactory.getQueryLetterOverlay().verifySubject(queryLetterModel.getSubject());
        if (Objects.nonNull(queryLetterModel.getEmailBody()))
            UnifiedPageFactory.getQueryLetterOverlay().verifyMailBody(queryLetterModel.getEmailBody());
        if (Objects.nonNull(queryLetterModel.getAttachments())) {
            List<String> attachmentsNames = queryLetterModel.getAttachments().stream().map(File::getName).collect(Collectors.toList());
            UnifiedPageFactory.getQueryLetterOverlay().verifyAttachmentFileNames(attachmentsNames);
        }
    }
}
