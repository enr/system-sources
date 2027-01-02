package io.github.enr.system;

import java.util.Properties;

/**
 * Source of the system properties. Code that depends on it, instead of calling {@link System}
 * directly, can be tested with any set of properties.
 */
public interface SystemPropertiesSource {

  /**
   * Returns all the system properties.
   *
   * @return the properties
   */
  default Properties getProperties() {
    return System.getProperties();
  }

  /**
   * Returns the value of a system property.
   *
   * @param key the name of the property
   * @return the value, or null if the property is not defined
   */
  default String getProperty(String key) {
    return System.getProperty(key);
  }

  /**
   * Returns the value of a system property, or a default one.
   *
   * @param key the name of the property
   * @param defaultValue the value to return if the property is not defined
   * @return the value, or {@code defaultValue} if the property is not defined
   */
  default String getProperty(String key, String defaultValue) {
    return System.getProperty(key, defaultValue);
  }

  /**
   * Returns the source that reads the properties of the running JVM.
   *
   * @return the source
   */
  public static SystemPropertiesSource actual() {
    return ActualSource.SYSTEM_PROPERTIES;
  }
}
