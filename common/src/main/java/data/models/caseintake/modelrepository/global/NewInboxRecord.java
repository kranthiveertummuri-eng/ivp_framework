package data.models.caseintake.modelrepository.global;

import data.models.caseintake.InboxComponentModel;

public class NewInboxRecord {

    public static InboxComponentModel getNewInboxItem(String inboxItem) {
        return InboxComponentModel.builder()
                .inboxItem(inboxItem)
                .build();
    }
}
