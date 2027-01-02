package io.github.enr.system;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Objects;

/**
 * Source of the current date and time. Code that depends on it, instead of calling the system clock
 * directly, can be tested with a fixed date and time.
 */
public interface DateTimeSource {

  /**
   * Returns the current date and time.
   *
   * @return the current date and time, without a time zone
   */
  default LocalDateTime nowAsLocalDateTime() {
    return LocalDateTime.now();
  }

  /**
   * Returns the current date.
   *
   * @return the current date, without a time zone
   */
  default LocalDate nowAsLocalDate() {
    return LocalDate.now();
  }

  /**
   * Returns the current instant.
   *
   * @return the current instant
   */
  default Instant nowAsInstant() {
    return Instant.now();
  }

  /**
   * Returns the current instant as a {@code java.util.Date}.
   *
   * @return the current instant
   */
  default java.util.Date nowAsUtilDate() {
    return new java.util.Date();
  }

  /**
   * Returns the current instant as a {@code java.sql.Date}.
   *
   * @return the current instant
   */
  default java.sql.Date nowAsSqlDate() {
    return new java.sql.Date(System.currentTimeMillis());
  }

  /**
   * Returns the current time in milliseconds.
   *
   * @return the milliseconds since the epoch, as in {@link System#currentTimeMillis()}
   */
  default long currentTimeMillis() {
    return System.currentTimeMillis();
  }

  /**
   * Returns the source that reads the system clock, in the system default time zone.
   *
   * @return the source
   */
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
