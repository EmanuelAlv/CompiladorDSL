package com.domoticdsl.generator.models;

import java.util.ArrayList;
import java.util.List;

public class ProgramNode {
    private final List<VariableNode> variables = new ArrayList<>();
    private final List<RuleNode> rules = new ArrayList<>();

    public List<VariableNode> getVariables() { return variables; }
    public List<RuleNode> getRules() { return rules; }

    public void addVariable(VariableNode variable) { variables.add(variable); }
    public void addRule(RuleNode rule) { rules.add(rule); }
}
