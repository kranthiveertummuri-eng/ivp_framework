package data.models;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;

import java.util.List;

@Builder
@Data
@Getter
public class AS2InboxItems {
    List<AS2InboxRequestModel> inboxItems;
}
