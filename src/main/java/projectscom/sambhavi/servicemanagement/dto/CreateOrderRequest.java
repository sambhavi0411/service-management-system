package projectscom.sambhavi.servicemanagement.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateOrderRequest {

    @NotBlank
    private String customerName;

    @NotBlank
    private String productName;

    @NotNull
    private Integer quantity;

    @NotNull
    private Double price;
}
