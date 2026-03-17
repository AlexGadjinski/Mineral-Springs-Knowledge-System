package app.inference.rule;

import app.model.spring.MineralSpring;
import java.util.Optional;

public interface MineralSpringRule {

    /**
     * Evaluates whether the provided mineral spring meets the rule's condition.
     *
     * @param mineralSpring the mineral spring to be evaluated
     * @return an {@code Optional} containing a textual explanation if the spring satisfies the rule;
     *         an empty {@code Optional} if it does not satisfy the rule or the rule is not applicable
     */
    Optional<String> isSatisfiedBy(MineralSpring mineralSpring);
}
