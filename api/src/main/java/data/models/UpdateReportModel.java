package data.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Getter;
import lombok.Value;

@Builder
@Getter
@Value
public class UpdateReportModel implements EditableModel<UpdateReportModel> {
    @JsonProperty("report_instance_id")
    String report_instance_id;
    @JsonProperty("file_id")
    String file_id;
    @JsonProperty("generation_status")
    String generation_status;
    @JsonProperty("report_type")
    String report_type;

    @Override
    public UpdateReportModel editOf(UpdateReportModel model) {
        UpdateReportModelBuilder builder = UpdateReportModel.builder();
        builder.report_instance_id(report_instance_id == null ? model.getReport_instance_id() : report_instance_id);
        builder.file_id(file_id == null ? model.getFile_id() : file_id);
        builder.generation_status(generation_status == null ? model.getGeneration_status() : generation_status);
        builder.report_type(report_type == null ? model.getReport_type() : report_type);
        return builder.build();
    }
}