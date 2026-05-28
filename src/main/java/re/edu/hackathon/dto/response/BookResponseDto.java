package re.edu.hackathon.dto.response;

import lombok.*;
import re.edu.hackathon.utils.emuns.Status;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class BookResponseDto {
    private Long id;
    private String title;
    private String author;
    private Double price;
    private Status status;
    private boolean is_deleted;
}
