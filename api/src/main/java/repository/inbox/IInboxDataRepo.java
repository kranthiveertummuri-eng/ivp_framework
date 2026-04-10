package repository.inbox;

import data.models.AS2InboxItems;
import data.models.InboxItems;
import data.models.box.Attachment;

import java.util.List;

public interface IInboxDataRepo {

    InboxItems getGlobalEmailInboxModel();

    InboxItems getGlobalAfricaEmailInboxModel();

    InboxItems getGlobalAsiaEmailInboxModel();

    InboxItems getAffiliateEmailInboxModel();

    AS2InboxItems getAS2InboxModel();

    InboxItems getRealGlobalEmailInboxModel(String boxFolderId, List<Attachment> attachments);

    InboxItems getRealJpEmailInboxModel(String boxFolderId, List<Attachment> attachments);

    InboxItems getRealItAffiliateEmailInboxModel(String boxFolderId, List<Attachment> attachments);

    InboxItems getGlobalEmailInboxModel(String subject);

    InboxItems getRealCAAffiliateEmailInboxModel(String boxFolderId, List<Attachment> attachments);

}
