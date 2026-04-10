package data.constans;

import utils.LocalizationUtils;

public class UIMessages {

    public static final String SUCCESS = "Success";


    public static final String successfullyReleasedFromHold(String intakeNumber) {
        return String.format(LocalizationUtils.translate("Intake %s is successfully released from hold"), intakeNumber);
    }
    public static final String nameOwnsTheRecord(String queueName, String recordNumber) {
        return queueName + " now owns the record for " + recordNumber + ".";
    }
    public static final String nameOwnsTheRecordNoDot(String queueName, String recordNumber) {
        return queueName + " now owns the record for " + recordNumber;
    }
}
