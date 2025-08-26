package io.kas.bookconsumer.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class PromoEvent {
  private String bookId;
  private String eventType; // PROMO_ACTIVATED, PROMO_EXPIRED
  private Instant occurredAt;
  private PromoPayload payload;
}
