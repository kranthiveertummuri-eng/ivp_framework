package data.models.box;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class PathCollection {
    @JsonProperty("total_count")
    private int totalCount;
    private List<Entry> entries;
}
