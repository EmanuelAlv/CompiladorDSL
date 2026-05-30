package com.domoticdsl.semantic;

import com.domoticdsl.DomoticDSLBaseVisitor;
import com.domoticdsl.DomoticDSLParser;
import com.domoticdsl.generator.models.ConditionNode;
import com.domoticdsl.generator.models.ProgramNode;
import com.domoticdsl.generator.models.RuleNode;
import com.domoticdsl.generator.models.VariableNode;

public class SemanticAnalyzer extends DomoticDSLBaseVisitor<Void> {
    private final SymbolTable symbolTable = new SymbolTable();
    private final ProgramNode program = new ProgramNode();

    public ProgramNode getProgram() {
        return program;
    }

    @Override
    public Void visitDeclaracion(DomoticDSLParser.DeclaracionContext ctx) {
        String type = ctx.tipo().getText();
        String name = ctx.ID().getText();
        Object value = parseValue(ctx.valor().getText());
        String valueType = inferType(value);

        if (!type.equals(valueType)) {
            throw new SemanticException("Tipo incompatible en variable '" + name + "': se esperaba " + type + " pero se recibió " + valueType + ".");
        }

        symbolTable.declare(name, type, value);
        program.addVariable(new VariableNode(name, type, value));
        return null;
    }

    @Override
    public Void visitRegla(DomoticDSLParser.ReglaContext ctx) {
        String variable = ctx.condicion().ID().getText();
        String operator = ctx.condicion().operador().getText();
        Object value = parseValue(ctx.condicion().valor().getText());
        String valueType = inferType(value);
        Symbol symbol = symbolTable.get(variable);

        if (!symbol.getType().equals(valueType)) {
            throw new SemanticException("Comparación inválida para '" + variable + "': " + symbol.getType() + " no puede compararse con " + valueType + ".");
        }

        validateOperator(symbol.getType(), operator);
        String action = ctx.accion().getChild(0).getText();
        program.addRule(new RuleNode(new ConditionNode(variable, operator, value), action));
        return null;
    }

    private Object parseValue(String raw) {
        if (raw.matches("[0-9]+")) return Integer.parseInt(raw);
        if (raw.equals("verdadero")) return true;
        if (raw.equals("falso")) return false;
        if (raw.startsWith("\"") && raw.endsWith("\"")) return raw.substring(1, raw.length() - 1);
        throw new SemanticException("Valor no reconocido: " + raw);
    }

    private String inferType(Object value) {
        if (value instanceof Integer) return "entero";
        if (value instanceof Boolean) return "booleano";
        if (value instanceof String) return "texto";
        throw new SemanticException("Tipo no reconocido para valor: " + value);
    }

    private void validateOperator(String type, String operator) {
        if ((type.equals("booleano") || type.equals("texto")) && !(operator.equals("==") || operator.equals("!="))) {
            throw new SemanticException("Operador inválido para tipo " + type + ": '" + operator + "'. Solo se permite == o !=.");
        }
    }
}
