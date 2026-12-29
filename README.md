# system-sources

![CI](https://github.com/enr/system-sources/workflows/CI/badge.svg)

[![Maven Central](https://img.shields.io/maven-central/v/io.github.enr/system-sources)](https://central.sonatype.com/artifact/io.github.enr/system-sources)

Java library providing components to access environment-based resources such as system properties, environment variables, and date/time sources.

Using this library improves the testability of components that depend on these resources.

Instead of accessing system resources directly (e.g., using `System.getenv(key)`), developers use the provided components. This allows for easy mocking of environment data in tests, ensuring predictable and reproducible behavior.

## Usage

The following examples demonstrate how to use the `DateTimeSource` component in your application and tests.

We have a component using `LocalDateTime`:

```java
class ComponentUsingDateTime {
  public LocalDateTime getCurrentDateTime() {
    return LocalDateTime.now();
  }
}
```

The component is changed to use `DateTimeSource` to get the current date and time.

```java
class ComponentUsingDateTime {
  private final DateTimeSource dts;
  public ComponentUsingDateTime(DateTimeSource dts) {
    this.dts = dts;
  }
  public LocalDateTime getCurrentDateTime() {
    return dts.nowAsLocalDateTime();
  }
}
```

In an application context the component uses default instance of `DateTimeSource`:

```java
DateTimeSource dts = new DateTimeSource() {};
ComponentUsingDateTime componentInApp = new ComponentUsingDateTime(dts);
```

A mock implementation of `DateTimeSource` is provided to `ComponentUsingDateTime` for testing purposes.

This mock returns a fixed date and time, ensuring predictable test results:

```java
DateTimeSource dts = new DateTimeSource() {
  @Override
  public LocalDateTime nowAsLocalDateTime() {
    return LocalDateTime.of(2020, 1, 1, 0, 0);
  }
}
ComponentUsingDateTime componentInTest = new ComponentUsingDateTime(dts);
```

## Dependency

To get this project into your build:

```xml
<dependency>
    <groupId>io.github.enr</groupId>
    <artifactId>system-sources</artifactId>
    <version>0.3.0</version>
</dependency>
```

### Upgrading from 0.2.x

Versions up to 0.2.1 are available only from JitPack, as `com.github.enr:system-sources`.
Since 0.3.0 the library is on Maven Central with a new groupId and new packages:

- groupId: `com.github.enr` is now `io.github.enr`
- package: `com.github.enr.system` is now `io.github.enr.system`

## Development

Build:

```
mvn install
```

Full check (test and formatting):

```
mvn -Pci
```

Repair formatting:

```
mvn -Pfmt
```

Fast build (skip any check and file generation):

```
mvn -Pfast
```
