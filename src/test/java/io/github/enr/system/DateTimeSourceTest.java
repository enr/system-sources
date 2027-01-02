package io.github.enr.system;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.awaitility.Awaitility.with;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.concurrent.TimeUnit;

import org.junit.jupiter.api.Test;

class DateTimeSourceTest {

  @Test
  void testSystemMillis() {
    DateTimeSource sut = DateTimeSource.actual();
    long pre = System.currentTimeMillis();
    with().pollDelay(10, TimeUnit.MILLISECONDS).await().until(() -> true);
    long res = sut.currentTimeMillis();
    with().pollDelay(10, TimeUnit.MILLISECONDS).await().until(() -> true);
    long post = System.currentTimeMillis();
    assertThat(res).as("result system millis").isGreaterThan(pre).isLessThan(post);
  }

  @Test
  void allMethodsReadTheSameClock() {
    Instant instant = Instant.parse("2020-01-01T23:30:00Z");
    DateTimeSource sut = DateTimeSource.of(Clock.fixed(instant, ZoneId.of("Europe/Rome")));
    assertThat(sut.nowAsInstant()).isEqualTo(instant);
    assertThat(sut.currentTimeMillis()).isEqualTo(instant.toEpochMilli());
    assertThat(sut.nowAsUtilDate()).isEqualTo(java.util.Date.from(instant));
    assertThat(sut.nowAsSqlDate()).isEqualTo(new java.sql.Date(instant.toEpochMilli()));
    // the next day in the zone of the clock
    assertThat(sut.nowAsLocalDateTime()).isEqualTo(LocalDateTime.of(2020, 1, 2, 0, 30));
    assertThat(sut.nowAsLocalDate()).isEqualTo(LocalDate.of(2020, 1, 2));
  }

  @Test
  void fixedSourceAlwaysReturnsTheGivenDateTime() {
    LocalDateTime dateTime = LocalDateTime.of(2020, 1, 1, 12, 0);
    DateTimeSource sut = DateTimeSource.fixed(dateTime);
    assertThat(sut.nowAsLocalDateTime()).isEqualTo(dateTime);
    assertThat(sut.nowAsLocalDate()).isEqualTo(dateTime.toLocalDate());
    assertThat(sut.nowAsInstant()).isEqualTo(dateTime.atZone(ZoneId.systemDefault()).toInstant());
  }

  @Test
  void nullArgumentsAreRejected() {
    assertThatThrownBy(() -> DateTimeSource.of(null)).isInstanceOf(NullPointerException.class)
        .hasMessageContaining("clock");
    assertThatThrownBy(() -> DateTimeSource.fixed(null)).isInstanceOf(NullPointerException.class)
        .hasMessageContaining("dateTime");
  }
}
