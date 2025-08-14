@echo off
echo Running SimpleBooks API Tests with Allure Reporting...
echo.

echo Step 1: Running tests...
call mvn clean test
if %errorlevel% neq 0 (
    echo Tests failed!
    pause
    exit /b %errorlevel%
)

echo.
echo Step 2: Generating Allure report...
call mvn allure:report
if %errorlevel% neq 0 (
    echo Allure report generation failed!
    pause
    exit /b %errorlevel%
)

echo.
echo Step 3: Opening Allure report...
if exist "target\allure-report\index.html" (
    start "" "target\allure-report\index.html"
    echo Allure report opened in browser!
) else (
    echo Allure report not found at target\allure-report\index.html
)

echo.
echo Test execution completed successfully!
pause 