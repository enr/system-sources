package io.github.enr.system;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Objects;

public interface DateTimeSource {

  default LocalDateTime nowAsLocalDateTime() {
    return LocalDateTime.now();
  }

  default LocalDate nowAsLocalDate() {
    return LocalDate.now();
  }

  default Instant nowAsInstant() {
    return Instant.now();
  }

  default java.util.Date nowAsUtilDate() {
    return new java.util.Date();
  }

  default java.sql.Date nowAsSqlDate() {
    return new java.sql.Date(System.currentTimeMillis());
  }

  default long currentTimeMillis() {
    return System.currentTimeMillis();
  }

  public static DateTimeSource actual() {
    return ActualSource.DATE_TIME;
  }

  /**
   * Returns a source whose methods all read the given clock, so they are consistent with each other.
   *
   * @param clock the clock, whose zone is used for the local date and time
   * @return the source
   */
  public static DateTimeSource of(Clock clock) {
    return new ClockDateTimeSource(Objects.requireNonNull(clock, "clock must not be null"));
  }

  /**
   * Returns a source whose methods always return the given date and time, in the system default time
   * zone. Useful in tests. For another time zone use
   * {@code DateTimeSource.of(Clock.fixed(instant, zone))}.
   *
   * @param dateTime the date and time
   * @return the source
   */
  public static DateTimeSource fixed(LocalDateTime dateTime) {
    Objects.requireNonNull(dateTime, "dateTime must not be null");
    ZoneId zone = ZoneId.systemDefault();
    return of(Clock.fixed(dateTime.atZone(zone).toInstant(), zone));
  }
}
