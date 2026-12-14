<div align="center">

<img src=".github/readme/banner.svg" alt="HangOut: tick the days you are free and see when your friends are free too" width="100%" />

<br />
<br />

<img src="https://img.shields.io/badge/Java-18181b?style=for-the-badge&logo=openjdk&logoColor=fafafa" alt="Java" />
<img src="https://img.shields.io/badge/Android-18181b?style=for-the-badge&logo=android&logoColor=fafafa" alt="Android" />
<img src="https://img.shields.io/badge/Firebase%20Auth-18181b?style=for-the-badge&logo=firebase&logoColor=fafafa" alt="Firebase Auth" />
<img src="https://img.shields.io/badge/Cloud%20Firestore-18181b?style=for-the-badge&logo=firebase&logoColor=fafafa" alt="Cloud Firestore" />
<img src="https://img.shields.io/badge/Gradle-18181b?style=for-the-badge&logo=gradle&logoColor=fafafa" alt="Gradle" />

<br />
<br />

<a href="https://www.iruobeakpatason.com"><b>My portfolio</b></a>

</div>

<br />

## What this is

Planning a day out with friends usually turns into a long group chat about who is free when. HangOut tries to cut that short. You tick the days you are free on a calendar, and you can open any friend's calendar to see the days they ticked. Where your days line up, you have a plan.

I built it in spring 2024, in my final year at Nottingham Trent University. It is a native Android app written in Java, with Firebase handling accounts and storing everyone's availability.

<br />

## How it works

```mermaid
%%{init: {'theme':'neutral'}}%%
flowchart LR
    Start(["Open the app"]) --> SignIn["Sign in"]
    Start --> Register["Create an account"]
    Register --> Calendar
    SignIn --> Calendar["Your calendar<br/>tick the days you are free"]
    Calendar --> Friends["Friends list<br/>browse or search by name"]
    Friends --> Theirs["A friend's calendar<br/>their free days highlighted"]
    Calendar <-->|saved to| Store[("Cloud Firestore<br/>HangoutUsers")]
    Friends <-->|read from| Store
```

<table>
  <tr>
    <td width="30%"><b>Accounts</b></td>
    <td>Sign up and sign in with email and password through Firebase Authentication. Signing up also creates your profile in Firestore.</td>
  </tr>
  <tr>
    <td><b>Your calendar</b></td>
    <td>A month view where you tap the days you are free. Each choice is saved to Firestore straight away, up to ten days at a time.</td>
  </tr>
  <tr>
    <td><b>Friends</b></td>
    <td>A list of people on the app, with a search box to find someone by name.</td>
  </tr>
  <tr>
    <td><b>Their calendar</b></td>
    <td>Tap a friend to open a calendar with their free days highlighted, so you can spot the overlap.</td>
  </tr>
</table>

<br />

## Built with

<table>
  <tr><td width="30%"><b>Language</b></td><td>Java</td></tr>
  <tr><td><b>Platform</b></td><td>Android, minimum SDK 22, targeting SDK 34</td></tr>
  <tr><td><b>UI</b></td><td>AndroidX, Material Components and Material CalendarView</td></tr>
  <tr><td><b>Backend</b></td><td>Firebase Authentication and Cloud Firestore</td></tr>
  <tr><td><b>Dates</b></td><td>ThreeTenABP</td></tr>
  <tr><td><b>Build</b></td><td>Gradle with Kotlin build scripts</td></tr>
</table>

<br />

## Where it is now

HangOut is a working prototype, and there are a few things I would do next if I picked it back up:

1. Save availability against the signed in user. Right now it writes to one test profile.
2. Finish the profile page, which is still a placeholder.
3. Let people pick more than ten free days and clear days they no longer want.
4. Replace the template tests with real unit and UI tests for the calendar and friends flows.

<br />

## Running it yourself

<details>
<summary><b>Run it in Android Studio</b></summary>
<br />

You need Android Studio and an emulator or Android phone running Android 5.1 or newer.

```bash
git clone https://github.com/Iruobe/HangOut.git
```

1. Open the project in Android Studio and let Gradle sync.
2. The repo includes a `google-services.json` for the original Firebase project. To use your own, create a Firebase project, turn on Email/Password sign in and Cloud Firestore, and replace `app/google-services.json` with yours.
3. Press Run.

</details>

<br />

## Project layout

```text
app/src/main/java/com/example/hangout/
  MainActivity.java       sign in
  RegistrationPage.java   create an account
  CentralPage.java        your availability calendar
  FriendsListPage.java    friends list, search and their calendars
  PersonalProfile.java    profile (placeholder)
app/src/main/res/layout/  the screens
```

<br />

<div align="center">
<sub>Built by <a href="https://www.iruobeakpatason.com">Iruobe Akpatason</a>.</sub>
</div>
