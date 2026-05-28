package re.edu.hackathon.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import re.edu.hackathon.utils.emuns.Status;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class BookRequestDto {
    @NotBlank(message = "Tiêu đề không được để trống")
    private String title;
    @NotBlank(message = "Tên Tác giả không được để trống")
    private String author;
    @Min(value = 0, message = "Giá không được âm")
    private Double price;
    private Status status;
    private boolean is_deleted;
}
