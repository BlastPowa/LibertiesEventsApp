# Liberties Events and Services App

Ubiquitous Computing (COMP H4025) major assignment.
Paul Adelabu, B00160446. Due Sunday 6 December 2026.

An Android app for the Dublin 8 (The Liberties) community. Administrators add local events and services. Users browse them, find what is near them, subscribe for reminders and give feedback after an event.

## Platform

- Android, written in Java with XML layouts (as in Labs 1 to 4).
- Firebase Realtime Database for events, users, subscriptions and surveys (Lecture 6).
- Firebase Authentication for user accounts (Lecture 6).
- Google Maps for the map view (Lecture 6).
- AlarmManager, PendingIntent and notifications for reminders (Lecture 4).
- LocationManager for the near-me filter (Lecture 5).

The code is kept to the approach taught in the labs and lecture notes.

## Features required by the brief

1. Data stored centrally on Firebase and well organised.
2. User accounts through Firebase Authentication.
3. Two perspectives: administrator and end user.
4. Admin interface to add events and services.
5. Event views as a list by category, a map and a calendar.
6. Near-me filter based on the user's location.
7. Subscribe to events, with reminders (notification or calendar entry).
8. Feedback survey for events, composed by the admin.
9. A simple, universal user interface.

Design deliverables: database design and UI design (screens and how they link).

## Plan

| Date | Work |
| --- | --- |
| Mon 30 Nov | Project setup, README and plan |
| Tue 1 Dec | Event list from the sample data, event details screen |
| Wed 2 Dec | Database design, Firebase Realtime Database, login and register |
| Thu 3 Dec | Admin and user roles, admin add-event screen, category filter |
| Fri 4 Dec | Map view, calendar view |
| Sat 5 Dec | Near-me filter, subscribe and reminders |
| Sun 6 Dec | Feedback survey, security rules, final tidy and design notes |

## Setup

1. Open the project in Android Studio.
2. Add the app to a Firebase project and place `google-services.json` in the `app` folder. This file is not in the repository because it holds the project keys.
3. Run the app on an emulator or a phone.
