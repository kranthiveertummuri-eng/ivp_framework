package domain.web.pageobjects.components.grid;

import lombok.*;

import java.util.List;

@Builder
@Getter
@EqualsAndHashCode
@ToString
public class Row {
    @Singular
    List<Cell> cells;
}
