package utils.wsc.api_query;

import data.enums.AppUser;

public interface IInboxQuery {

    String getInboxById(String inboxId);
    String getInboxById(String inboxId, AppUser appUser);

    String getReceivedAtValueById(String inboxRecordId);

    String getInboxIdByEmailSubject(String emailSubject);

    String getInboxNameByInboxID(String inboxID);

    String getDeltaJsonIDWithIntakeId(String intakeNumber, AppUser userToQuery);

    String getE2BInboxIdByStatusAndOwnerAndReceivedDate(String status, String ownerId, String dateReceived);

    String getRandomInboxId(AppUser user);

    String getRedactedFileNameByInboxItem(String inboxNumber, String fileName, AppUser user);
}
