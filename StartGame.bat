cd /d C:\Users\User\IdeaProjects\Space Courier V3\src\main\java
reg add HKCU\Console /v VirtualTerminalLevel /t REG_DWORD /d 1 /f
javac org\example\*.java org\example\minigames\*.java
cls
java org.example.Main
