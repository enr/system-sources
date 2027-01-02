package io.github.enr.system;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;

record ClockDateTimeSource(Clock clock) implements DateTimeSource {

  @Override
  public LocalDateTime nowAsLocalDateTime() {
    return LocalDateTime.now(clock);
  }

  @Override
  public LocalDate nowAsLocalDate() {
    return LocalDate.now(clock);
  }

  @Override
  public Instant nowAsInstant() {
    return clock.instant();
  }

  @Override
  public java.util.Date nowAsUtilDate() {
    return new java.util.Date(clock.millis());
  }

  @Override
  public java.sql.Date nowAsSqlDate() {
    return new java.sql.Date(clock.millis());
  }

  @Override
  public long currentTimeMillis() {
    return clock.millis();
  }
}
