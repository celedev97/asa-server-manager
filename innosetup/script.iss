; Installer of ASA Server Manager.
; It packs the app image built by .github/scripts/package-app.sh (jpackage): "ASA Server Manager.exe",
; the app jar and a trimmed Java runtime, so no Java installation is needed.

#define MyAppName "ASA Server Manager"
#define MyAppVersion "0.0.0-dev"
#define MyAppPublisher "celedev97"
#define MyAppURL "https://github.com/celedev97/asa-server-manager"
#define MyAppExeName "ASA Server Manager.exe"
#define AppImageDir "..\target\app-image\ASA Server Manager"

[Setup]
; NOTE: The value of AppId uniquely identifies this application. Do not use the same AppId value in installers for other applications.
AppId={{5D6B8F8F-F894-4161-84A2-25586F1E3B3E}
AppName={#MyAppName}
AppVersion={#MyAppVersion}
AppPublisher={#MyAppPublisher}
AppPublisherURL={#MyAppURL}
AppSupportURL={#MyAppURL}
AppUpdatesURL={#MyAppURL}
; same folder as the previous versions: the profiles, servers and steamcmd in it are kept
DefaultDirName={userappdata}\{#MyAppName}
DisableProgramGroupPage=yes
SetupIconFile=.\icon.ico
UninstallDisplayIcon={app}\{#MyAppExeName}
; per user install, no admin rights needed
PrivilegesRequired=lowest
; the bundled Java runtime is 64 bit
ArchitecturesAllowed=x64compatible
ArchitecturesInstallIn64BitMode=x64compatible
OutputBaseFilename=asa_sm_setup
Compression=lzma2/max
SolidCompression=yes
WizardStyle=modern
; the app is closed before the update (the auto updater runs this setup with /SILENT /FORCECLOSEAPPLICATIONS)
CloseApplications=force

[Languages]
Name: "english"; MessagesFile: "compiler:Default.isl"

[Tasks]
Name: "desktopicon"; Description: "{cm:CreateDesktopIcon}"; GroupDescription: "{cm:AdditionalIcons}"; Flags: unchecked

[InstallDelete]
; files of the old launcher (go-java-launcher, before v0.0.26)
Type: files; Name: "{app}\go-java-launcher.exe"
Type: files; Name: "{app}\go-java.json"
Type: files; Name: "{app}\asa_sm.jar"
; the Java runtime and the app are replaced as a whole, no leftovers of the previous version
Type: filesandordirs; Name: "{app}\runtime"
Type: filesandordirs; Name: "{app}\app"

[Files]
Source: "{#AppImageDir}\*"; DestDir: "{app}"; Flags: ignoreversion recursesubdirs createallsubdirs

[Icons]
Name: "{autoprograms}\{#MyAppName}"; Filename: "{app}\{#MyAppExeName}"; WorkingDir: "{app}"
Name: "{autodesktop}\{#MyAppName}"; Filename: "{app}\{#MyAppExeName}"; WorkingDir: "{app}"; Tasks: desktopicon

[Run]
; no skipifsilent: after a silent update (auto updater) the app is started again
Filename: "{app}\{#MyAppExeName}"; WorkingDir: "{app}"; Description: "{cm:LaunchProgram,{#StringChange(MyAppName, '&', '&&')}}"; Flags: nowait postinstall

[UninstallDelete]
Type: filesandordirs; Name: "{app}\steamcmd"
