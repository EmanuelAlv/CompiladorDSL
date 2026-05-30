package com.domoticdsl;

import com.domoticdsl.errors.CompilerErrorListener;
import com.domoticdsl.generator.JsonGenerator;
import com.domoticdsl.semantic.SemanticAnalyzer;
import com.domoticdsl.semantic.SemanticException;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;

public class Main {
    public static void main(String[] args) {
        String inputPath = args.length > 0 ? args[0] : "examples/valid/test.dom";
        String outputPath = args.length > 1 ? args[1] : "output/salida.json";

        try {
            CharStream input = CharStreams.fromFileName(inputPath);

            DomoticDSLLexer lexer = new DomoticDSLLexer(input);
            CompilerErrorListener lexerErrors = new CompilerErrorListener("LÉXICO");
            lexer.removeErrorListeners();
            lexer.addErrorListener(lexerErrors);

            CommonTokenStream tokens = new CommonTokenStream(lexer);
            DomoticDSLParser parser = new DomoticDSLParser(tokens);
            CompilerErrorListener parserErrors = new CompilerErrorListener("SINTÁCTICO");
            parser.removeErrorListeners();
            parser.addErrorListener(parserErrors);

            ParseTree tree = parser.programa();

            if (lexerErrors.hasErrors() || parserErrors.hasErrors()) {
                lexerErrors.getErrors().forEach(System.err::println);
                parserErrors.getErrors().forEach(System.err::println);
                System.exit(1);
            }

            SemanticAnalyzer semantic = new SemanticAnalyzer();
            semantic.visit(tree);

            JsonGenerator generator = new JsonGenerator();
            generator.generate(semantic.getProgram(), outputPath);

            System.out.println("Compilación exitosa.");
            System.out.println("Archivo de entrada: " + inputPath);
            System.out.println("JSON generado en: " + outputPath);
        } catch (SemanticException e) {
            System.err.println("[SEMÁNTICO] " + e.getMessage());
            System.exit(1);
        } catch (Exception e) {
            System.err.println("[ERROR] " + e.getMessage());
            System.exit(1);
        }
    }
}
