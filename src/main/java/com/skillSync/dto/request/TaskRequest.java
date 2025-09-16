package com.skillSync.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TaskRequest {

    @NotBlank(message = "Title cannot be null")
    private String title;
    @NotBlank(message = "Description cannot be null")
    private String description;
    @NotBlank(message = "Status cannot be null")
    private String status;
}
