// Generated from com/domoticdsl/DomoticDSL.g4 by ANTLR 4.13.1
package com.domoticdsl;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue"})
public class DomoticDSLParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.1", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		SI=1, ENTONCES=2, ENTERO=3, BOOLEANO=4, TEXTO_TIPO=5, VERDADERO=6, FALSO=7, 
		ENCENDER_LUCES=8, APAGAR_LUCES=9, ABRIR_PUERTA=10, CERRAR_PUERTA=11, ACTIVAR_ALARMA=12, 
		DESACTIVAR_ALARMA=13, IGUAL=14, DIFERENTE=15, MAYOR_IGUAL=16, MENOR_IGUAL=17, 
		MAYOR=18, MENOR=19, ASIGNACION=20, PUNTO_COMA=21, PAREN_ABRE=22, PAREN_CIERRA=23, 
		ID=24, NUMERO=25, STRING=26, WS=27, ERROR_CHAR=28;
	public static final int
		RULE_programa = 0, RULE_instruccion = 1, RULE_declaracion = 2, RULE_tipo = 3, 
		RULE_regla = 4, RULE_condicion = 5, RULE_operador = 6, RULE_accion = 7, 
		RULE_valor = 8;
	private static String[] makeRuleNames() {
		return new String[] {
			"programa", "instruccion", "declaracion", "tipo", "regla", "condicion", 
			"operador", "accion", "valor"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'si'", "'entonces'", "'entero'", "'booleano'", "'texto'", "'verdadero'", 
			"'falso'", "'encenderLuces'", "'apagarLuces'", "'abrirPuerta'", "'cerrarPuerta'", 
			"'activarAlarma'", "'desactivarAlarma'", "'=='", "'!='", "'>='", "'<='", 
			"'>'", "'<'", "'='", "';'", "'('", "')'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "SI", "ENTONCES", "ENTERO", "BOOLEANO", "TEXTO_TIPO", "VERDADERO", 
			"FALSO", "ENCENDER_LUCES", "APAGAR_LUCES", "ABRIR_PUERTA", "CERRAR_PUERTA", 
			"ACTIVAR_ALARMA", "DESACTIVAR_ALARMA", "IGUAL", "DIFERENTE", "MAYOR_IGUAL", 
			"MENOR_IGUAL", "MAYOR", "MENOR", "ASIGNACION", "PUNTO_COMA", "PAREN_ABRE", 
			"PAREN_CIERRA", "ID", "NUMERO", "STRING", "WS", "ERROR_CHAR"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "DomoticDSL.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public DomoticDSLParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramaContext extends ParserRuleContext {
		public TerminalNode EOF() { return getToken(DomoticDSLParser.EOF, 0); }
		public List<InstruccionContext> instruccion() {
			return getRuleContexts(InstruccionContext.class);
		}
		public InstruccionContext instruccion(int i) {
			return getRuleContext(InstruccionContext.class,i);
		}
		public ProgramaContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_programa; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DomoticDSLListener ) ((DomoticDSLListener)listener).enterPrograma(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DomoticDSLListener ) ((DomoticDSLListener)listener).exitPrograma(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DomoticDSLVisitor ) return ((DomoticDSLVisitor<? extends T>)visitor).visitPrograma(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProgramaContext programa() throws RecognitionException {
		ProgramaContext _localctx = new ProgramaContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_programa);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(21);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 58L) != 0)) {
				{
				{
				setState(18);
				instruccion();
				}
				}
				setState(23);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(24);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class InstruccionContext extends ParserRuleContext {
		public DeclaracionContext declaracion() {
			return getRuleContext(DeclaracionContext.class,0);
		}
		public ReglaContext regla() {
			return getRuleContext(ReglaContext.class,0);
		}
		public InstruccionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_instruccion; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DomoticDSLListener ) ((DomoticDSLListener)listener).enterInstruccion(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DomoticDSLListener ) ((DomoticDSLListener)listener).exitInstruccion(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DomoticDSLVisitor ) return ((DomoticDSLVisitor<? extends T>)visitor).visitInstruccion(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InstruccionContext instruccion() throws RecognitionException {
		InstruccionContext _localctx = new InstruccionContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_instruccion);
		try {
			setState(28);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ENTERO:
			case BOOLEANO:
			case TEXTO_TIPO:
				enterOuterAlt(_localctx, 1);
				{
				setState(26);
				declaracion();
				}
				break;
			case SI:
				enterOuterAlt(_localctx, 2);
				{
				setState(27);
				regla();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DeclaracionContext extends ParserRuleContext {
		public TipoContext tipo() {
			return getRuleContext(TipoContext.class,0);
		}
		public TerminalNode ID() { return getToken(DomoticDSLParser.ID, 0); }
		public TerminalNode ASIGNACION() { return getToken(DomoticDSLParser.ASIGNACION, 0); }
		public ValorContext valor() {
			return getRuleContext(ValorContext.class,0);
		}
		public TerminalNode PUNTO_COMA() { return getToken(DomoticDSLParser.PUNTO_COMA, 0); }
		public DeclaracionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_declaracion; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DomoticDSLListener ) ((DomoticDSLListener)listener).enterDeclaracion(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DomoticDSLListener ) ((DomoticDSLListener)listener).exitDeclaracion(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DomoticDSLVisitor ) return ((DomoticDSLVisitor<? extends T>)visitor).visitDeclaracion(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeclaracionContext declaracion() throws RecognitionException {
		DeclaracionContext _localctx = new DeclaracionContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_declaracion);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(30);
			tipo();
			setState(31);
			match(ID);
			setState(32);
			match(ASIGNACION);
			setState(33);
			valor();
			setState(34);
			match(PUNTO_COMA);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TipoContext extends ParserRuleContext {
		public TerminalNode ENTERO() { return getToken(DomoticDSLParser.ENTERO, 0); }
		public TerminalNode BOOLEANO() { return getToken(DomoticDSLParser.BOOLEANO, 0); }
		public TerminalNode TEXTO_TIPO() { return getToken(DomoticDSLParser.TEXTO_TIPO, 0); }
		public TipoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_tipo; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DomoticDSLListener ) ((DomoticDSLListener)listener).enterTipo(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DomoticDSLListener ) ((DomoticDSLListener)listener).exitTipo(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DomoticDSLVisitor ) return ((DomoticDSLVisitor<? extends T>)visitor).visitTipo(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TipoContext tipo() throws RecognitionException {
		TipoContext _localctx = new TipoContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_tipo);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(36);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 56L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ReglaContext extends ParserRuleContext {
		public TerminalNode SI() { return getToken(DomoticDSLParser.SI, 0); }
		public CondicionContext condicion() {
			return getRuleContext(CondicionContext.class,0);
		}
		public TerminalNode ENTONCES() { return getToken(DomoticDSLParser.ENTONCES, 0); }
		public AccionContext accion() {
			return getRuleContext(AccionContext.class,0);
		}
		public TerminalNode PUNTO_COMA() { return getToken(DomoticDSLParser.PUNTO_COMA, 0); }
		public ReglaContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_regla; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DomoticDSLListener ) ((DomoticDSLListener)listener).enterRegla(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DomoticDSLListener ) ((DomoticDSLListener)listener).exitRegla(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DomoticDSLVisitor ) return ((DomoticDSLVisitor<? extends T>)visitor).visitRegla(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ReglaContext regla() throws RecognitionException {
		ReglaContext _localctx = new ReglaContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_regla);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(38);
			match(SI);
			setState(39);
			condicion();
			setState(40);
			match(ENTONCES);
			setState(41);
			accion();
			setState(42);
			match(PUNTO_COMA);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CondicionContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(DomoticDSLParser.ID, 0); }
		public OperadorContext operador() {
			return getRuleContext(OperadorContext.class,0);
		}
		public ValorContext valor() {
			return getRuleContext(ValorContext.class,0);
		}
		public CondicionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_condicion; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DomoticDSLListener ) ((DomoticDSLListener)listener).enterCondicion(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DomoticDSLListener ) ((DomoticDSLListener)listener).exitCondicion(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DomoticDSLVisitor ) return ((DomoticDSLVisitor<? extends T>)visitor).visitCondicion(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CondicionContext condicion() throws RecognitionException {
		CondicionContext _localctx = new CondicionContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_condicion);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(44);
			match(ID);
			setState(45);
			operador();
			setState(46);
			valor();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class OperadorContext extends ParserRuleContext {
		public TerminalNode IGUAL() { return getToken(DomoticDSLParser.IGUAL, 0); }
		public TerminalNode DIFERENTE() { return getToken(DomoticDSLParser.DIFERENTE, 0); }
		public TerminalNode MAYOR_IGUAL() { return getToken(DomoticDSLParser.MAYOR_IGUAL, 0); }
		public TerminalNode MENOR_IGUAL() { return getToken(DomoticDSLParser.MENOR_IGUAL, 0); }
		public TerminalNode MAYOR() { return getToken(DomoticDSLParser.MAYOR, 0); }
		public TerminalNode MENOR() { return getToken(DomoticDSLParser.MENOR, 0); }
		public OperadorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_operador; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DomoticDSLListener ) ((DomoticDSLListener)listener).enterOperador(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DomoticDSLListener ) ((DomoticDSLListener)listener).exitOperador(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DomoticDSLVisitor ) return ((DomoticDSLVisitor<? extends T>)visitor).visitOperador(this);
			else return visitor.visitChildren(this);
		}
	}

	public final OperadorContext operador() throws RecognitionException {
		OperadorContext _localctx = new OperadorContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_operador);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(48);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 1032192L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AccionContext extends ParserRuleContext {
		public TerminalNode ENCENDER_LUCES() { return getToken(DomoticDSLParser.ENCENDER_LUCES, 0); }
		public TerminalNode PAREN_ABRE() { return getToken(DomoticDSLParser.PAREN_ABRE, 0); }
		public TerminalNode PAREN_CIERRA() { return getToken(DomoticDSLParser.PAREN_CIERRA, 0); }
		public TerminalNode APAGAR_LUCES() { return getToken(DomoticDSLParser.APAGAR_LUCES, 0); }
		public TerminalNode ABRIR_PUERTA() { return getToken(DomoticDSLParser.ABRIR_PUERTA, 0); }
		public TerminalNode CERRAR_PUERTA() { return getToken(DomoticDSLParser.CERRAR_PUERTA, 0); }
		public TerminalNode ACTIVAR_ALARMA() { return getToken(DomoticDSLParser.ACTIVAR_ALARMA, 0); }
		public TerminalNode DESACTIVAR_ALARMA() { return getToken(DomoticDSLParser.DESACTIVAR_ALARMA, 0); }
		public AccionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_accion; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DomoticDSLListener ) ((DomoticDSLListener)listener).enterAccion(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DomoticDSLListener ) ((DomoticDSLListener)listener).exitAccion(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DomoticDSLVisitor ) return ((DomoticDSLVisitor<? extends T>)visitor).visitAccion(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AccionContext accion() throws RecognitionException {
		AccionContext _localctx = new AccionContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_accion);
		try {
			setState(68);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ENCENDER_LUCES:
				enterOuterAlt(_localctx, 1);
				{
				setState(50);
				match(ENCENDER_LUCES);
				setState(51);
				match(PAREN_ABRE);
				setState(52);
				match(PAREN_CIERRA);
				}
				break;
			case APAGAR_LUCES:
				enterOuterAlt(_localctx, 2);
				{
				setState(53);
				match(APAGAR_LUCES);
				setState(54);
				match(PAREN_ABRE);
				setState(55);
				match(PAREN_CIERRA);
				}
				break;
			case ABRIR_PUERTA:
				enterOuterAlt(_localctx, 3);
				{
				setState(56);
				match(ABRIR_PUERTA);
				setState(57);
				match(PAREN_ABRE);
				setState(58);
				match(PAREN_CIERRA);
				}
				break;
			case CERRAR_PUERTA:
				enterOuterAlt(_localctx, 4);
				{
				setState(59);
				match(CERRAR_PUERTA);
				setState(60);
				match(PAREN_ABRE);
				setState(61);
				match(PAREN_CIERRA);
				}
				break;
			case ACTIVAR_ALARMA:
				enterOuterAlt(_localctx, 5);
				{
				setState(62);
				match(ACTIVAR_ALARMA);
				setState(63);
				match(PAREN_ABRE);
				setState(64);
				match(PAREN_CIERRA);
				}
				break;
			case DESACTIVAR_ALARMA:
				enterOuterAlt(_localctx, 6);
				{
				setState(65);
				match(DESACTIVAR_ALARMA);
				setState(66);
				match(PAREN_ABRE);
				setState(67);
				match(PAREN_CIERRA);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ValorContext extends ParserRuleContext {
		public TerminalNode NUMERO() { return getToken(DomoticDSLParser.NUMERO, 0); }
		public TerminalNode STRING() { return getToken(DomoticDSLParser.STRING, 0); }
		public TerminalNode VERDADERO() { return getToken(DomoticDSLParser.VERDADERO, 0); }
		public TerminalNode FALSO() { return getToken(DomoticDSLParser.FALSO, 0); }
		public ValorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_valor; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DomoticDSLListener ) ((DomoticDSLListener)listener).enterValor(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DomoticDSLListener ) ((DomoticDSLListener)listener).exitValor(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DomoticDSLVisitor ) return ((DomoticDSLVisitor<? extends T>)visitor).visitValor(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ValorContext valor() throws RecognitionException {
		ValorContext _localctx = new ValorContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_valor);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(70);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 100663488L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static final String _serializedATN =
		"\u0004\u0001\u001cI\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0001\u0000\u0005\u0000\u0014\b\u0000\n\u0000\f\u0000\u0017"+
		"\t\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0003\u0001\u001d"+
		"\b\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0003\u0001\u0003\u0001\u0004\u0001\u0004\u0001\u0004\u0001"+
		"\u0004\u0001\u0004\u0001\u0004\u0001\u0005\u0001\u0005\u0001\u0005\u0001"+
		"\u0005\u0001\u0006\u0001\u0006\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0003\u0007E\b\u0007\u0001\b\u0001\b\u0001"+
		"\b\u0000\u0000\t\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010\u0000\u0003"+
		"\u0001\u0000\u0003\u0005\u0001\u0000\u000e\u0013\u0002\u0000\u0006\u0007"+
		"\u0019\u001aF\u0000\u0015\u0001\u0000\u0000\u0000\u0002\u001c\u0001\u0000"+
		"\u0000\u0000\u0004\u001e\u0001\u0000\u0000\u0000\u0006$\u0001\u0000\u0000"+
		"\u0000\b&\u0001\u0000\u0000\u0000\n,\u0001\u0000\u0000\u0000\f0\u0001"+
		"\u0000\u0000\u0000\u000eD\u0001\u0000\u0000\u0000\u0010F\u0001\u0000\u0000"+
		"\u0000\u0012\u0014\u0003\u0002\u0001\u0000\u0013\u0012\u0001\u0000\u0000"+
		"\u0000\u0014\u0017\u0001\u0000\u0000\u0000\u0015\u0013\u0001\u0000\u0000"+
		"\u0000\u0015\u0016\u0001\u0000\u0000\u0000\u0016\u0018\u0001\u0000\u0000"+
		"\u0000\u0017\u0015\u0001\u0000\u0000\u0000\u0018\u0019\u0005\u0000\u0000"+
		"\u0001\u0019\u0001\u0001\u0000\u0000\u0000\u001a\u001d\u0003\u0004\u0002"+
		"\u0000\u001b\u001d\u0003\b\u0004\u0000\u001c\u001a\u0001\u0000\u0000\u0000"+
		"\u001c\u001b\u0001\u0000\u0000\u0000\u001d\u0003\u0001\u0000\u0000\u0000"+
		"\u001e\u001f\u0003\u0006\u0003\u0000\u001f \u0005\u0018\u0000\u0000 !"+
		"\u0005\u0014\u0000\u0000!\"\u0003\u0010\b\u0000\"#\u0005\u0015\u0000\u0000"+
		"#\u0005\u0001\u0000\u0000\u0000$%\u0007\u0000\u0000\u0000%\u0007\u0001"+
		"\u0000\u0000\u0000&\'\u0005\u0001\u0000\u0000\'(\u0003\n\u0005\u0000("+
		")\u0005\u0002\u0000\u0000)*\u0003\u000e\u0007\u0000*+\u0005\u0015\u0000"+
		"\u0000+\t\u0001\u0000\u0000\u0000,-\u0005\u0018\u0000\u0000-.\u0003\f"+
		"\u0006\u0000./\u0003\u0010\b\u0000/\u000b\u0001\u0000\u0000\u000001\u0007"+
		"\u0001\u0000\u00001\r\u0001\u0000\u0000\u000023\u0005\b\u0000\u000034"+
		"\u0005\u0016\u0000\u00004E\u0005\u0017\u0000\u000056\u0005\t\u0000\u0000"+
		"67\u0005\u0016\u0000\u00007E\u0005\u0017\u0000\u000089\u0005\n\u0000\u0000"+
		"9:\u0005\u0016\u0000\u0000:E\u0005\u0017\u0000\u0000;<\u0005\u000b\u0000"+
		"\u0000<=\u0005\u0016\u0000\u0000=E\u0005\u0017\u0000\u0000>?\u0005\f\u0000"+
		"\u0000?@\u0005\u0016\u0000\u0000@E\u0005\u0017\u0000\u0000AB\u0005\r\u0000"+
		"\u0000BC\u0005\u0016\u0000\u0000CE\u0005\u0017\u0000\u0000D2\u0001\u0000"+
		"\u0000\u0000D5\u0001\u0000\u0000\u0000D8\u0001\u0000\u0000\u0000D;\u0001"+
		"\u0000\u0000\u0000D>\u0001\u0000\u0000\u0000DA\u0001\u0000\u0000\u0000"+
		"E\u000f\u0001\u0000\u0000\u0000FG\u0007\u0002\u0000\u0000G\u0011\u0001"+
		"\u0000\u0000\u0000\u0003\u0015\u001cD";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}