package se.dimage.LibraryAPI.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookRequestDTO {
    private final static String NOT_NULL = "cannot be null";
    private final static String NOT_BLANK = "cannot be blank";

    @NotNull(message = NOT_NULL)
    @NotBlank(message = NOT_BLANK)
    private String title;

    @NotBlank(message = NOT_BLANK)
    @NotNull(message = NOT_NULL)
    private String author;
}
