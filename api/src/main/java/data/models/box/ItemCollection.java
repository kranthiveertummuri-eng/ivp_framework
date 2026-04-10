package data.models.box;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class ItemCollection {
    @JsonProperty("total_count")
    private int totalCount;
    private List<Entry> entries;
    private int offset;
    private int limit;
    private List<Order> order;
}
