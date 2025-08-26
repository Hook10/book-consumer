package io.kas.bookconsumer.model;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Version;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Document(collection = "books")
public class Book {

  @Id
  private UUID id;

  private String title;
  private List<String> authors;
  private String description;
  private String coverImage;
  private String publisher;
  private Integer publishedYear;
  private String language; // keep enum if you want
  private Integer pageCount;

  private List<PromoInfo> promos = new ArrayList<>();

  @Field(targetType = FieldType.DECIMAL128)
  private BigDecimal price;

  private Integer discount; // max promo value
  private String status;    // could be enum

  @Getter
  @Setter(AccessLevel.NONE)
  @Version
  private Long version;

}

