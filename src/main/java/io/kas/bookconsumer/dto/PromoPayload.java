package io.kas.bookconsumer.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PromoPayload {
  private String promoId;
  private Integer promoValue;
  private Instant startDate;
  private Instant endDate;
}
