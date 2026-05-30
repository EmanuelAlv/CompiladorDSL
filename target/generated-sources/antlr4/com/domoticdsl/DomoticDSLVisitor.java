// Generated from com/domoticdsl/DomoticDSL.g4 by ANTLR 4.13.1
package com.domoticdsl;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link DomoticDSLParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface DomoticDSLVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link DomoticDSLParser#programa}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrograma(DomoticDSLParser.ProgramaContext ctx);
	/**
	 * Visit a parse tree produced by {@link DomoticDSLParser#instruccion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInstruccion(DomoticDSLParser.InstruccionContext ctx);
	/**
	 * Visit a parse tree produced by {@link DomoticDSLParser#declaracion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclaracion(DomoticDSLParser.DeclaracionContext ctx);
	/**
	 * Visit a parse tree produced by {@link DomoticDSLParser#tipo}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTipo(DomoticDSLParser.TipoContext ctx);
	/**
	 * Visit a parse tree produced by {@link DomoticDSLParser#regla}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRegla(DomoticDSLParser.ReglaContext ctx);
	/**
	 * Visit a parse tree produced by {@link DomoticDSLParser#condicion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCondicion(DomoticDSLParser.CondicionContext ctx);
	/**
	 * Visit a parse tree produced by {@link DomoticDSLParser#operador}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOperador(DomoticDSLParser.OperadorContext ctx);
	/**
	 * Visit a parse tree produced by {@link DomoticDSLParser#accion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAccion(DomoticDSLParser.AccionContext ctx);
	/**
	 * Visit a parse tree produced by {@link DomoticDSLParser#valor}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValor(DomoticDSLParser.ValorContext ctx);
}