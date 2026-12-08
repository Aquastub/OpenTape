# Screen flow

```mermaid
flowchart TD
  L[Launcher / widget] --> S[SplashActivity]
  S -->|first run| O[OnboardingActivity]
  S --> P[TedPermissionActivity: permissions]
  O --> M[MainActivity: camera]
  S -->|returning user, via o4| M
  M -->|via fn0| T[SettingsActivity]
  I --> M
  X[Share / open / edit image or video] --> I[ImportMediaActivity]
```

- SplashActivity checks the onboarding_done preference.
- ImportMediaActivity can start SplashActivity; one part of it was not cleanly decompiled.
- Splash opens MainActivity from o4; MainActivity's Settings launch is in fn0.
