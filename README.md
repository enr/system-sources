# system-sources

![CI](https://github.com/enr/system-sources/workflows/CI/badge.svg)

[![Maven Central](https://img.shields.io/maven-central/v/io.github.enr/system-sources)](https://central.sonatype.com/artifact/io.github.enr/system-sources)

Java library providing components to access environment-based resources such as system properties, environment variables, and date/time sources.

Requires Java 25 or later.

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
DateTimeSource dts = DateTimeSource.actual();
ComponentUsingDateTime componentInApp = new ComponentUsingDateTime(dts);
```

In tests `ComponentUsingDateTime` receives a source with a fixed date and time, ensuring predictable results:

```java
DateTimeSource dts = DateTimeSource.fixed(LocalDateTime.of(2020, 1, 1, 0, 0));
ComponentUsingDateTime componentInTest = new ComponentUsingDateTime(dts);
```

All the methods of this source return the same moment. `DateTimeSource.of(Clock)` does the same with any
`java.time.Clock`, for example one in another time zone.

If you implement `DateTimeSource` yourself, override all the methods your component uses: the others keep returning the
actual date and time.

## Dependency

To get this project into your build:

```xml
<dependency>
    <groupId>io.github.enr</groupId>
    <artifactId>system-sources</artifactId>
    <version>0.3.0</version>
</dependency>
```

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
