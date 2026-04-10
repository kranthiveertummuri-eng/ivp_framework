package data.dto;

import lombok.*;

@With
@Builder
@Getter
@Setter
@EqualsAndHashCode
@ToString
public class ToasterPopupDto {
    private String title;
    private String message;
}
