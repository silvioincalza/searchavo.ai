package ai.searchavo.search.usecase;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Names the use case and the scenario a test method exercises, with the business rules and
 * requirements that scenario must prove.
 *
 * <p>One method, one scenario. The main success scenario uses the annotation alone; each
 * alternative flow names itself, for example {@code @UseCase(id = "UC-001", scenario = "A1: Invalid
 * Query or Filter")}.
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface UseCase {
  /** The use case id, for example "UC-001". */
  String id();

  /** The flow the method exercises; defaults to the main success scenario. */
  String scenario() default "Main Success Scenario";

  /** The business rules of the use case the method must prove. */
  String[] businessRules() default {};

  /** The requirements the use case satisfies that the method must prove. */
  String[] requirements() default {};
}
