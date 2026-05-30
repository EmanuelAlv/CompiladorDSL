package com.domoticdsl.generator.models;

public class VariableNode {
    private final String name;
    private final String type;
    private final Object value;

    public VariableNode(String name, String type, Object value) {
        this.name = name;
        this.type = type;
        this.value = value;
    }

    public String getName() { return name; }
    public String getType() { return type; }
    public Object getValue() { return value; }
}
