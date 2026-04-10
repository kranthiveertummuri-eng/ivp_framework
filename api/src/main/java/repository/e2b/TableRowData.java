package repository.e2b;

import lombok.*;

import java.util.Objects;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class TableRowData {
    private String elementName;
    private String elementNumber;
    private String elementData;
    private String sectionName;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TableRowData rowData = (TableRowData) o;
        return Objects.equals(elementName.replaceAll("\n", " "), rowData.elementName.replaceAll("\n", " "))
                && Objects.equals(elementNumber, rowData.elementNumber)
                && Objects.equals(elementData, rowData.elementData);
    }

    @Override
    public int hashCode() {
        return Objects.hash(elementName, elementNumber, elementData);
    }
}
