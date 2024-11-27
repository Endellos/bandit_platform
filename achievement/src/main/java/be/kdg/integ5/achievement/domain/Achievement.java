package be.kdg.integ5.achievement.domain;

import be.kdg.integ5.achievement.core.util.JsonUtil;
import be.kdg.integ5.common.events.sharedKernel.GameTerminatedEvent;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;

import java.util.*;
import java.util.function.BiPredicate;

@Slf4j
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Achievement {
    private UUID achievementId;
    private UUID gameId;
    private String name;
    private String description;
    private String criteria; // JSON string containing the criteria
    private int winsRequired;
    private String iconUrl;

    public Boolean calculateIfPlayerIsWorthyOfThisAchievementOrNot(GameTerminatedEvent event) throws Exception {
        log.info("1");
        String userPerformanceJson = event.userPerformance();
        Map<String, Object> userPerformance = JsonUtil.extractKeyValuePairs(userPerformanceJson);
        log.info("2");
        List<Map<String, Object>> criteriaList = JsonUtil.extractCriteria(this.criteria);

        log.info("3");

        Map<String, BiPredicate<Object, Object>> operators = new HashMap<>();
        operators.put("==", Objects::equals);
        operators.put("!=", (a, b) -> !Objects.equals(a, b));
        operators.put(">=", (a, b) -> compare(a, b) >= 0);
        operators.put("<=", (a, b) -> compare(a, b) <= 0);
        operators.put(">", (a, b) -> compare(a, b) > 0);
        operators.put("<", (a, b) -> compare(a, b) < 0);

        log.info("4");

        for (Map<String, Object> criterion : criteriaList) {
            String key = (String) criterion.get("key");
            String operator = (String) criterion.get("operator");
            Object expectedValue = criterion.get("value");
            Object actualValue = userPerformance.get(key);

            log.info("5");

            if (actualValue == null) {
                log.info("User performance does not contain key: " + key);
                return false;
            }

            log.info("6");


            BiPredicate<Object, Object> operatorFunction = operators.get(operator);
            if (operatorFunction == null) {
                log.info("Unsupported operator: " + operator);

                return false;
            }

            log.info("7");

            boolean result = operatorFunction.test(actualValue, expectedValue);
            if (!result) {
                log.info("Criterion not met: " + key + " " + operator + " " + expectedValue + " (actual: " + actualValue + ")");
                return false;
            }

            log.info("8");
        }


        log.info("9");
        return true;
    }

    private static int compare(Object a, Object b) {
        if (a instanceof Number && b instanceof Number) {
            Double aDouble = ((Number) a).doubleValue();
            Double bDouble = ((Number) b).doubleValue();
            return Double.compare(aDouble, bDouble);
        } else if (a instanceof Comparable && b instanceof Comparable) {
            return ((Comparable) a).compareTo(b);
        } else {
            throw new IllegalArgumentException("Cannot compare non-comparable objects: " + a + ", " + b);
        }
    }
}
