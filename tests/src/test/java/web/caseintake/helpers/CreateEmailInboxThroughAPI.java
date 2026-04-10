package web.caseintake.helpers;

import data.dto.EmailDto;
import data.dto.SDDto;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.Feature;
import utils.FileUtil;
import utils.TestContext;

import java.io.File;
import java.util.HashMap;
import java.util.Map;


public class CreateEmailInboxThroughAPI implements Feature {

    private SDDto sdDto;
    private final EmailDto emailDto;

    public CreateEmailInboxThroughAPI(EmailDto emailDto) {
        this.emailDto = emailDto;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        InboxComponentModel inboxModel = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem(ciomsAttachment());
        emailDto.setInboxId(inboxModel.getId());
        TestContext.setInboxId(inboxModel.getId());
        TestContext.setInboxNumber(inboxModel.getInboxItem());
    }

    private Map<File, String> ciomsAttachment() {
        Map<File, String> ciomsAttachment = new HashMap<>();
        ciomsAttachment.put(FileUtil.getFileFromEmailAttachmentsByName(emailDto.getAttachmentFileName()), "application/pdf");
        return ciomsAttachment;
    }

}
