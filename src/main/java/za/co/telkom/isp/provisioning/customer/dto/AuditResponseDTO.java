package za.co.telkom.isp.provisioning.customer.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDateTime;

@Schema(description = "Confirmation response returned after an audit event is logged")
public record AuditResponseDTO(

    @Schema(description = "Unique confirmation ID for the audit event", example = "a3f1c2d4-...")
    String confirmationId,

    @Schema(description = "Status of the event", example = "CONFIRMED")
    String status,

    @Schema(description = "Human-readable message", example = "Order Confirmed")
    String message,

    @Schema(description = "Type of the event", example = "ORDER_CONFIRMATION")
    String eventType,

    @Schema(description = "Timestamp when the event was logged", example = "2026-04-21T10:00:00Z")
    LocalDateTime timestamp
) {}
