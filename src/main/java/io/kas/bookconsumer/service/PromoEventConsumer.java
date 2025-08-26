package io.kas.bookconsumer.service;

import io.kas.bookconsumer.dto.PromoEvent;
import io.kas.bookconsumer.dto.PromoPayload;
import io.kas.bookconsumer.model.Book;
import io.kas.bookconsumer.model.PromoInfo;
import io.kas.bookconsumer.repository.BookRepository;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.Comparator;
import java.util.UUID;

@Service
public class PromoEventConsumer {

  private final BookRepository bookRepository;

  public PromoEventConsumer(BookRepository bookRepository) {
    this.bookRepository = bookRepository;
  }

  @KafkaListener(topics = "promo-topic", groupId = "book-consumer")
  public void consume(ConsumerRecord<String, PromoEvent> record) {
    PromoEvent event = record.value();
    UUID bookId = UUID.fromString(event.getBookId());

    bookRepository.findById(bookId)
        .flatMap(book -> applyPromoEvent(book, event))
        .flatMap(bookRepository::save)
        .subscribe(); // subscribe to execute pipeline
  }

  private Mono<Book> applyPromoEvent(Book book, PromoEvent event) {
    PromoPayload payload = event.getPayload();
    UUID promoId = UUID.fromString(payload.getPromoId());

    switch (event.getEventType()) {
      case "PROMO_ACTIVATED" -> {
        boolean updated = false;
        for (PromoInfo pi : book.getPromos()) {
          if (pi.getPromoId().equals(promoId)) {
            pi.setAmount(payload.getPromoValue());
            updated = true;
            break;
          }
        }
        if (!updated) {
          book.getPromos().add(new PromoInfo(promoId, payload.getPromoValue()));
        }
      }
      case "PROMO_EXPIRED" -> {
        book.getPromos().removeIf(pi -> pi.getPromoId().equals(promoId));
      }
    }

    // recalc max discount
    book.setDiscount(
        book.getPromos().stream()
            .map(PromoInfo::getAmount)
            .max(Comparator.naturalOrder())
            .orElse(0)
    );

    return Mono.just(book);
  }
}

