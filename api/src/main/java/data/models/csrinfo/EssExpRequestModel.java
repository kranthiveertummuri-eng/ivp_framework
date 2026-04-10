package data.models.csrinfo;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;

@Builder
@Data
@Getter
public class EssExpRequestModel {
    public EssExpData data;
    public EssExpBody body;
    public MDNError error;
}