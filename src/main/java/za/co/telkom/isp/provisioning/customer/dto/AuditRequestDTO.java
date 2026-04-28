package za.co.telkom.isp.provisioning.customer.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(description = "Request payload to submit an audit event")
public record AuditRequestDTO(

    @Schema(description = "Type of the event", example = "ORDER_CONFIRMATION")
    @NotBlank(message = "eventType is required")
    String eventType,

    @Schema(description = "Name of the event", example = "Order Confirmation")
    @NotBlank(message = "eventName is required")
    String eventName
) {}
