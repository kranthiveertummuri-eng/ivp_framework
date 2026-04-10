package data.models.sfobjects;

import lombok.Builder;
import lombok.Data;


@Builder
@Data
public class AcknowledgementModel {

    String report_instance_id;
    @Builder.Default
    String acknowledgment_date = "2021-01-02 01:05:00";
    @Builder.Default
    String acknowledgment_status = "01";
    @Builder.Default
    String acknowledgement_doc_id = "793201466449";
    @Builder.Default
    String decoded_viewer_ack_doc_id = "793201466442";
}