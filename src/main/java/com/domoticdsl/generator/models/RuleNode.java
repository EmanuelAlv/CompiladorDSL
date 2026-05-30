package com.domoticdsl.generator.models;

public class RuleNode {
    private final ConditionNode condition;
    private final String action;

    public RuleNode(ConditionNode condition, String action) {
        this.condition = condition;
        this.action = action;
    }

    public ConditionNode getCondition() { return condition; }
    public String getAction() { return action; }
}
