@echo off
REM Helper script to compile and run the SpringDI example (Windows cmd.exe)
setlocal
set PROJECT=D:\SKILL\SpringDI
set SRC=%PROJECT%\src\main\java
set RES=%PROJECT%\src\main\resources
set BIN=%PROJECT%\bin
set LIB=%PROJECT%\lib

echo Checking for jars in %LIB%...
if exist "%LIB%\*.jar" (
  echo JAR files detected in %LIB%.
) else (
  echo.
  echo ERROR: No jars found in %LIB%.
  echo Please either:
  echo  1) Put the required Spring jars into %LIB% (spring-context, spring-beans, spring-core, spring-expression, commons-logging), or
  echo  2) Use Maven (see pom.xml) to download dependencies automatically: run "mvn -f %PROJECT%\pom.xml compile"
  echo.
  echo Recommended minimal jars for Spring 5.x examples:
  echo  - spring-context-5.x.x.RELEASE.jar
  echo  - spring-beans-5.x.x.RELEASE.jar
  echo  - spring-core-5.x.x.RELEASE.jar
  echo  - spring-expression-5.x.x.RELEASE.jar
  echo  - commons-logging-1.2.jar
  echo.
  exit /b 1
)

echo Creating sources file...
(for /r "%SRC%" %%f in (*.java) do @echo %%f) > "%PROJECT%\sources.txt"

echo Compiling sources to %BIN%...
javac -d "%BIN%" -cp "%LIB%\*" @"%PROJECT%\sources.txt"
if errorlevel 1 (
  echo Compilation failed. See errors above.
  exit /b 1
)

echo Running Annotation-based demo...
java -cp "%BIN%;%RES%;%LIB%\*" com.studentdi.annotation.MainAnnotation
if errorlevel 1 echo Annotation demo failed.

echo.
echo Running XML-based demo...
java -cp "%BIN%;%RES%;%LIB%\*" com.studentdi.xml.MainXML
if errorlevel 1 echo XML demo failed.

echo All done.
endlocal