@echo off
gradle build
if errorlevel 1 (
  echo Build failed. Check Java 21 and Gradle installation.
  pause
  exit /b 1
)
echo.
echo Build complete. Check build\libs\LozenClient-0.2.0.jar
pause
