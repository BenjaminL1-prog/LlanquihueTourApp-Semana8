# Llanquihue Tour

Aplicación Java de escritorio para una agencia turística ficticia de la
Región de Los Lagos, Chile. Proyecto académico de Desarrollo Orientado a
Objetos I, Duoc UC, reorganizado para portafolio.

**Java 21 · Swing/JOptionPane · Maven · JUnit 5**

## Funcionalidades

- Lectura de un catálogo de seis tours ficticios desde un archivo de texto UTF-8
  empaquetado como recurso, con validación de filas.
- Búsqueda por tipo o nombre, y filtro de tours por precio.
- Ejemplos polimórficos de servicios turísticos: ruta gastronómica, paseo
  lacustre y excursión cultural.
- Registro en memoria de guías turísticos, vehículos y colaboradores
  externos mediante formularios Swing, y visualización de sus resúmenes.
- Las entidades de dos jerarquías de herencia implementan una interfaz común
  (`Registrable`) y se gestionan en una colección genérica.

## Arquitectura

- `model`: clases del dominio, herencia, composición e interfaces.
- `data`: lectura y búsqueda de tours, listas de servicios y de entidades.
- `ui`: arranque y menú gráfico.
- `src/main/resources/tours.txt`: catálogo de demostración.
- `src/test/java`: pruebas de lectura, filtrado y polimorfismo.

## Ejecutar

Requisitos: JDK 21 y Maven 3.9+. Para usar el menú Swing se requiere un
entorno gráfico.

```bash
git clone https://github.com/BenjaminL1-prog/LlanquihueTourApp-Semana8.git
cd LlanquihueTourApp-Semana8
mvn clean verify
mvn exec:java
```

Para ejecutar solo el catálogo y los servicios por consola:

```bash
mvn exec:java -Dexec.args=--catalogo
```

Los datos del catálogo y los precios son demostrativos, no ofertas
turísticas reales. Los identificadores de las personas y vehículos
precargados son ficticios. Las entidades registradas solo existen en memoria;
no hay persistencia de registros ni base de datos en esta aplicación.

La CI verifica la apertura del menú y la visualización de las entidades en una
pantalla virtual (Xvfb), con capturas disponibles en el archivo de la ejecución.
No sustituye una prueba completa de interacción en un equipo real.

## Historial académico

Esta es la versión correspondiente a la semana 8 (5.0), que amplía los
ejercicios previos. El ZIP original se conserva en el historial de Git. Las otras entregas son
versiones históricas y no deben confundirse con proyectos distintos.

## Autor

Benjamín Lizama — estudiante de Analista Programador, Duoc UC (Chile).
