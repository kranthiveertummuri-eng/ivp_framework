package data.enums.caseintake;

import utils.LocalizationUtils;

public enum TableColumns {

    INBOX_ITEM("Inbox Item#", "受信箱アイテム番号"),
    INTAKE_ITEM("Intake Item #", "インテイクアイテム番号"),
    CHANNEL("Channel", "チャネル"),
    OWNER_LAST_NAME("Owner Last Name", ""),
    DATE_RECEIVED("Date Received", "受領日"),
    STATUS("Inbox Status", "受信トレイのステータス"),
    CASE_ID("Case ID", ""),
    CASE_NUMBER("Case Number", ""),
    DOCUMENT_PROCESSING_STATUS("Document Processing Status", "ドキュメント処理ステータス");

    private final String column;
    private final String jpColumn;

    TableColumns(String column, String jpColumn) {
        this.column = column;
        this.jpColumn = jpColumn;
    }

    public String getColumn() {

        return LocalizationUtils.translate(column);
    }

    public String getJapanColumn() {
        return jpColumn;
    }
}
