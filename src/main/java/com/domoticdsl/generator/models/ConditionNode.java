package com.domoticdsl.generator.models;

public class ConditionNode {
    private final String variable;
    private final String operator;
    private final Object value;

    public ConditionNode(String variable, String operator, Object value) {
        this.variable = variable;
        this.operator = operator;
        this.value = value;
    }

    public String getVariable() { return variable; }
    public String getOperator() { return operator; }
    public Object getValue() { return value; }
}
