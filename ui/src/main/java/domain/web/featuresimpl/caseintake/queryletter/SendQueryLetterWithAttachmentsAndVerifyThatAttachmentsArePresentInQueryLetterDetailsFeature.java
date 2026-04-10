package domain.web.featuresimpl.caseintake.queryletter;

import data.picklists.QueryLetterStatusSnowflake;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.io.File;
import java.util.List;
import java.util.stream.Collectors;

import static data.SystemProperties.EMAILINTAKE_FROMEMAILADDRESS;

public class SendQueryLetterWithAttachmentsAndVerifyThatAttachmentsArePresentInQueryLetterDetailsFeature implements Feature {

    private final List<File> attachments;

    public SendQueryLetterWithAttachmentsAndVerifyThatAttachmentsArePresentInQueryLetterDetailsFeature(List<File> attachments) {
        this.attachments = attachments;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        List<String> attachmentsPaths = attachments.stream().map(File::getAbsolutePath).collect(Collectors.toList());
        List<String> attachmentsNames = attachments.stream().map(File::getName).collect(Collectors.toList());
        UnifiedPageFactory.getWrappedGlobalHeader()
                .openMultifunctionalMenuAndClickSendQueryLetter()
                .clickAddAndUploadFiles(attachmentsPaths)
                .setTo(EMAILINTAKE_FROMEMAILADDRESS)
                .clickSend()
                .verifyQueryLetterWasSentSuccessfullyPopUpIsDisplayed()
                .clickFirstQueryLetterInSidePanel()
                .verifyStatus(QueryLetterStatusSnowflake.SENT.getLabelLocalized())
                .verifyFileNamesArePresentInListOfAttachedFiles(attachmentsNames);
    }

}
