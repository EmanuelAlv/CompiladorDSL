grammar DomoticDSL;

programa
    : instruccion* EOF
    ;

instruccion
    : declaracion
    | regla
    ;

declaracion
    : tipo ID ASIGNACION valor PUNTO_COMA
    ;

tipo
    : ENTERO
    | BOOLEANO
    | TEXTO_TIPO
    ;

regla
    : SI condicion ENTONCES accion PUNTO_COMA
    ;

condicion
    : ID operador valor
    ;

operador
    : IGUAL
    | DIFERENTE
    | MAYOR_IGUAL
    | MENOR_IGUAL
    | MAYOR
    | MENOR
    ;

accion
    : ENCENDER_LUCES PAREN_ABRE PAREN_CIERRA
    | APAGAR_LUCES PAREN_ABRE PAREN_CIERRA
    | ABRIR_PUERTA PAREN_ABRE PAREN_CIERRA
    | CERRAR_PUERTA PAREN_ABRE PAREN_CIERRA
    | ACTIVAR_ALARMA PAREN_ABRE PAREN_CIERRA
    | DESACTIVAR_ALARMA PAREN_ABRE PAREN_CIERRA
    ;

valor
    : NUMERO
    | STRING
    | VERDADERO
    | FALSO
    ;

SI                  : 'si';
ENTONCES            : 'entonces';

ENTERO              : 'entero';
BOOLEANO            : 'booleano';
TEXTO_TIPO          : 'texto';

VERDADERO           : 'verdadero';
FALSO               : 'falso';

ENCENDER_LUCES      : 'encenderLuces';
APAGAR_LUCES        : 'apagarLuces';
ABRIR_PUERTA        : 'abrirPuerta';
CERRAR_PUERTA       : 'cerrarPuerta';
ACTIVAR_ALARMA      : 'activarAlarma';
DESACTIVAR_ALARMA   : 'desactivarAlarma';

IGUAL               : '==';
DIFERENTE           : '!=';
MAYOR_IGUAL         : '>=';
MENOR_IGUAL         : '<=';
MAYOR               : '>';
MENOR               : '<';

ASIGNACION          : '=';
PUNTO_COMA          : ';';
PAREN_ABRE          : '(';
PAREN_CIERRA        : ')';

ID                  : [a-zA-Z_][a-zA-Z0-9_]*;
NUMERO              : [0-9]+;
STRING              : '"' (~["\\] | '\\' .)* '"';

WS                  : [ \t\r\n]+ -> skip;
ERROR_CHAR          : . ;
