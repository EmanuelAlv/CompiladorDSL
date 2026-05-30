// Generated from c:/Users/alvar/Downloads/DomoticDSL_Java26/DomoticDSL_Java26/src/main/antlr4/com/domoticdsl/DomoticDSL.g4 by ANTLR 4.13.1
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link DomoticDSLParser}.
 */
public interface DomoticDSLListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link DomoticDSLParser#programa}.
	 * @param ctx the parse tree
	 */
	void enterPrograma(DomoticDSLParser.ProgramaContext ctx);
	/**
	 * Exit a parse tree produced by {@link DomoticDSLParser#programa}.
	 * @param ctx the parse tree
	 */
	void exitPrograma(DomoticDSLParser.ProgramaContext ctx);
	/**
	 * Enter a parse tree produced by {@link DomoticDSLParser#instruccion}.
	 * @param ctx the parse tree
	 */
	void enterInstruccion(DomoticDSLParser.InstruccionContext ctx);
	/**
	 * Exit a parse tree produced by {@link DomoticDSLParser#instruccion}.
	 * @param ctx the parse tree
	 */
	void exitInstruccion(DomoticDSLParser.InstruccionContext ctx);
	/**
	 * Enter a parse tree produced by {@link DomoticDSLParser#declaracion}.
	 * @param ctx the parse tree
	 */
	void enterDeclaracion(DomoticDSLParser.DeclaracionContext ctx);
	/**
	 * Exit a parse tree produced by {@link DomoticDSLParser#declaracion}.
	 * @param ctx the parse tree
	 */
	void exitDeclaracion(DomoticDSLParser.DeclaracionContext ctx);
	/**
	 * Enter a parse tree produced by {@link DomoticDSLParser#tipo}.
	 * @param ctx the parse tree
	 */
	void enterTipo(DomoticDSLParser.TipoContext ctx);
	/**
	 * Exit a parse tree produced by {@link DomoticDSLParser#tipo}.
	 * @param ctx the parse tree
	 */
	void exitTipo(DomoticDSLParser.TipoContext ctx);
	/**
	 * Enter a parse tree produced by {@link DomoticDSLParser#regla}.
	 * @param ctx the parse tree
	 */
	void enterRegla(DomoticDSLParser.ReglaContext ctx);
	/**
	 * Exit a parse tree produced by {@link DomoticDSLParser#regla}.
	 * @param ctx the parse tree
	 */
	void exitRegla(DomoticDSLParser.ReglaContext ctx);
	/**
	 * Enter a parse tree produced by {@link DomoticDSLParser#condicion}.
	 * @param ctx the parse tree
	 */
	void enterCondicion(DomoticDSLParser.CondicionContext ctx);
	/**
	 * Exit a parse tree produced by {@link DomoticDSLParser#condicion}.
	 * @param ctx the parse tree
	 */
	void exitCondicion(DomoticDSLParser.CondicionContext ctx);
	/**
	 * Enter a parse tree produced by {@link DomoticDSLParser#operador}.
	 * @param ctx the parse tree
	 */
	void enterOperador(DomoticDSLParser.OperadorContext ctx);
	/**
	 * Exit a parse tree produced by {@link DomoticDSLParser#operador}.
	 * @param ctx the parse tree
	 */
	void exitOperador(DomoticDSLParser.OperadorContext ctx);
	/**
	 * Enter a parse tree produced by {@link DomoticDSLParser#accion}.
	 * @param ctx the parse tree
	 */
	void enterAccion(DomoticDSLParser.AccionContext ctx);
	/**
	 * Exit a parse tree produced by {@link DomoticDSLParser#accion}.
	 * @param ctx the parse tree
	 */
	void exitAccion(DomoticDSLParser.AccionContext ctx);
	/**
	 * Enter a parse tree produced by {@link DomoticDSLParser#valor}.
	 * @param ctx the parse tree
	 */
	void enterValor(DomoticDSLParser.ValorContext ctx);
	/**
	 * Exit a parse tree produced by {@link DomoticDSLParser#valor}.
	 * @param ctx the parse tree
	 */
	void exitValor(DomoticDSLParser.ValorContext ctx);
}