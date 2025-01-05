package be.kdg.integ5.achievement.adaptor.out.Dtos;

import lombok.Data;

@Data
public class CriteriaDto {

    private String key;
    private String operator;
    private Object value;
}