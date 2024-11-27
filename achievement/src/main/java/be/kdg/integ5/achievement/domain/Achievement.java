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
        operators.put("==", (a, b) -> compareWithTypeConversion(a, b) == 0);
        operators.put("!=", (a, b) -> compareWithTypeConversion(a, b) != 0);
        operators.put(">=", (a, b) -> compareWithTypeConversion(a, b) >= 0);
        operators.put("<=", (a, b) -> compareWithTypeConversion(a, b) <= 0);
        operators.put(">", (a, b) -> compareWithTypeConversion(a, b) > 0);
        operators.put("<", (a, b) -> compareWithTypeConversion(a, b) < 0);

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


    private int compareWithTypeConversion(Object a, Object b) {
        Object valueA = convertToComparableType(a);
        Object valueB = convertToComparableType(b);

        if (valueA instanceof Number && valueB instanceof Number) {
            Double aDouble = ((Number) valueA).doubleValue();
            Double bDouble = ((Number) valueB).doubleValue();
            return Double.compare(aDouble, bDouble);
        } else if (valueA instanceof Boolean && valueB instanceof Boolean) {
            Boolean aBool = (Boolean) valueA;
            Boolean bBool = (Boolean) valueB;
            return aBool.compareTo(bBool);
        } else if (valueA instanceof String && valueB instanceof String) {
            String strA = (String) valueA;
            String strB = (String) valueB;
            return strA.compareTo(strB);
        } else {

            String strA = valueA.toString();
            String strB = valueB.toString();
            return strA.compareTo(strB);
        }
    }


    private Object convertToComparableType(Object obj) {
        if (obj instanceof String) {
            String str = (String) obj;


            if (str.equalsIgnoreCase("true") || str.equalsIgnoreCase("false")) {
                return Boolean.parseBoolean(str);
            }


            try {
                return Double.parseDouble(str);
            } catch (NumberFormatException e) {

            }
        }

        return obj;
    }
}
