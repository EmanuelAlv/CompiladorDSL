package com.domoticdsl.semantic;

import java.util.LinkedHashMap;
import java.util.Map;

public class SymbolTable {
    private final Map<String, Symbol> symbols = new LinkedHashMap<>();

    public void declare(String name, String type, Object value) {
        if (symbols.containsKey(name)) {
            throw new SemanticException("Variable duplicada: '" + name + "'.");
        }
        symbols.put(name, new Symbol(name, type, value));
    }

    public Symbol get(String name) {
        Symbol symbol = symbols.get(name);
        if (symbol == null) {
            throw new SemanticException("Variable no declarada: '" + name + "'.");
        }
        return symbol;
    }
}
