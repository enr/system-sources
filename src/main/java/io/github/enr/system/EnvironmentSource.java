package io.github.enr.system;

import java.util.Map;

/**
 * Source of the environment variables. Code that depends on it, instead of calling {@link System}
 * directly, can be tested with any set of variables.
 */
public interface EnvironmentSource {

  /**
   * Returns all the environment variables.
   *
   * @return the values of the variables by name
   */
  default Map<String, String> getEnv() {
    return System.getenv();
  }

  /**
   * Returns the value of an environment variable.
   *
   * @param key the name of the variable
   * @return the value, or null if the variable is not defined
   */
  default String getEnvironmentVar(String key) {
    return System.getenv(key);
  }

  /**
   * Returns the source that reads the variables of the current process.
   *
   * @return the source
   */
  public static EnvironmentSource actual() {
    return ActualSource.ENVIRONMENT;
  }
}
