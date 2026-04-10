package domain.web.pageobjects.components.grid;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Builder
@Getter
@EqualsAndHashCode
@ToString
public class Cell {
    String columnName;
    CellType type;
    String value;
    GridLocator subLocator;
}
