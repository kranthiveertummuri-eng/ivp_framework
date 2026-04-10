package data.enums.casesubmission;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum AcknowledgmentModelParam {
    ACK_DOC_ID("acknowledgement_doc_id"),
    ACK_DATE("acknowledgment_date"),
    ACK_STATUS("acknowledgment_status"),
    DECODER_VIEWER_ACK("decoded_viewer_ack_doc_id"),
    REPORT_INSTANCE_ID("report_instance_id");

    private final String acknowledgmentModelParam;

}
