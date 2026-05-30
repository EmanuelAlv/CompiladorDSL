**Propietario del código:** Walter Emanuel Alvarez Hernandez  
**Carné:** 0900-16-15355

# DomoticDSL Compiler - Java 26

Compilador académico para un lenguaje específico de dominio orientado a domótica.

Stack técnico:

- Java 26
- Maven 3.9+
- ANTLR 4.13.1
- Gson
- Salida JSON

## 1. Verificar Java

```bash
java -version
```

Debe mostrar Java 26:

```txt
java version "26.x.x"
```

## 2. Verificar Maven

```bash
mvn -version
```

## 3. Compilar el proyecto

Desde la carpeta raíz del proyecto:

```bash
mvn clean compile
```

Este comando genera automáticamente el Lexer y Parser de ANTLR.

## 4. Ejecutar el compilador

```bash
mvn exec:java
```

Por defecto lee:

```txt
examples/valid/test.dom
```

y genera:

```txt
output/salida.json
```

## 5. Ejecutar con archivo personalizado

```bash
mvn exec:java -Dexec.args="examples/valid/test.dom output/salida.json"
```

## 6. Ejemplo de entrada DSL

```txt
entero hora = 18;
booleano movimiento = verdadero;
texto puertaPrincipal = "cerrada";

si hora == 18 entonces encenderLuces();
si movimiento == verdadero entonces activarAlarma();
si puertaPrincipal == "cerrada" entonces cerrarPuerta();
```

## 7. Salida JSON esperada

```json
{
  "variables": [
    {
      "name": "hora",
      "type": "entero",
      "value": 18
    }
  ],
  "rules": [
    {
      "condition": {
        "variable": "hora",
        "operator": "==",
        "value": 18
      },
      "action": "encenderLuces"
    }
  ]
}
```

## 8. Probar errores

Error léxico:

```bash
mvn exec:java -Dexec.args="examples/invalid/error_lexico.dom output/error.json"
```

Error sintáctico:

```bash
mvn exec:java -Dexec.args="examples/invalid/error_sintactico.dom output/error.json"
```

Error semántico:

```bash
mvn exec:java -Dexec.args="examples/invalid/error_semantico.dom output/error.json"
```

## 9. Estructura del proyecto

```txt
DomoticDSL_Java26/
├── pom.xml
├── README.md
├── src/main/antlr4/com/domoticdsl/DomoticDSL.g4
├── src/main/java/com/domoticdsl/Main.java
├── src/main/java/com/domoticdsl/semantic/
├── src/main/java/com/domoticdsl/generator/
├── src/main/java/com/domoticdsl/errors/
├── examples/valid/test.dom
├── examples/invalid/
└── output/
```

## 10. Video explicativo del proyecto

El siguiente video explica el proyecto, su propósito, funcionamiento general y la forma en que se ejecuta el compilador DomoticDSL.

[Ver video explicativo en YouTube](https://youtu.be/Pu46U1G4udw)

<iframe width="560" height="315" src="https://www.youtube.com/embed/Pu46U1G4udw" title="Video explicativo del proyecto DomoticDSL" frameborder="0" allow="accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share" allowfullscreen></iframe>

## 11. Presentación del proyecto

Para ampliar la información del proyecto, también se puede consultar la presentación preparada en Gamma, donde se resumen los objetivos, estructura, funcionamiento y aspectos principales del compilador DomoticDSL.

[Ver presentación del proyecto en Gamma](https://gamma.app/docs/Compilador-DomoticDSL-en-Java-26-7irh3cxxuo9dwtc)

