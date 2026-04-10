package utils.wsc.api_query;

import data.enums.AppUser;

import java.time.ZoneId;

public interface IIntakeQuery {

    String getIntakeIdByIntakeName(String intakeName);

    int getBuGMTOffsetById(String intakeRecordId);

    ZoneId getBuTimeZoneById(String intakeRecordId);

    String getArchivedIntakeId();

    String getIntakeNameById(AppUser appUser, String intakeId);

    String getIntakeIdByInboxId(String inboxId);

    String getIntakeNameByInboxId(String inboxId);

    boolean checkIfIntakeIsAccessibleAndHasCaseTypeNonEmpty(String intakeName, AppUser user);

    boolean checkIfIntakeIsAccessibleAndHasCaseTypeNonEmpty(String intakeName);

    String getJustificationByIntakeId(String intakeId, AppUser user);
    String getInvalidIntakeId(AppUser user);

    String getRandomIntakeId(AppUser user);
}
