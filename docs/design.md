# Liberties Events and Services App: Design
Paul Adelabu, B00160446  
Ubiquitous Computing (COMP H4025)

## 1. Overview
This app is for advertising community events and services in Dublin 8 (The Liberties). There are two types of users. Admins add events and create feedback surveys. Normal users can look at events in a list, on a map or on a calendar, filter by category or by what is near them, subscribe to get a reminder, and fill in a survey after the event.
The app is an Android app written in Java. Firebase Authentication is used for user accounts and the Firebase Realtime Database is used to store all the data.

## 2. Database Design
The Firebase Realtime Database saves data as a JSON tree. The tree is kept flat, so each type of data has its own top-level node instead of everything being nested inside each other. This means each screen only downloads the data it needs, and security rules can be set for each node on its own. Figure 1 shows the seven nodes and how they connect using their keys.

![](database-diagram.png)
*Figure 1: Database structure*

The users node stores the name, email and role of each account. The key is the uid that Firebase Authentication gives each user. The role is either admin or user, and this decides which screens the person can see.

The events node stores one entry for each event or service. The fields come from the sample data given with the assignment. In the sample file the date and location are nested objects, but here they are saved straight onto the event. This way each event fits into one Java class and the app can sort and filter by category and start date. Dates are saved as text like 2026-11-24T10:30:00Z because this sorts in the right order. The lat and lng fields are used for the map markers and the near me filter.

The partners node stores each organisation once. Each event links to its partner using partnerId, so the same name and email are not repeated on every event.

A subscription is saved in two nodes. The subscriptions node lists the events each user is subscribed to, and the eventSubscribers node lists the users going to each event. Saving it both ways means the user's list and the number of people going can be read straight away without going through every user. The reminder is set on the phone when the user subscribes, so it does not need to be saved in the database.

The surveys node stores one survey per event, made by the admin. Each question is either a rating from 1 to 5 or a text answer. The surveyResponses node saves the answers under the event and then the user, so each user can only answer once and the admin can see all the answers for an event in one place.

For the security rules, only users who are signed in can read data. Only admins can add or change events, partners and surveys. Users can only write to their own entries in users, subscriptions and surveyResponses.

## 3. UI Design
The app has nine activities. Seven are for all users and two are only for admins.
LoginActivity and RegisterActivity are for signing in and making an account. After logging in the user goes to MainActivity, which shows the list of events with a category filter and a near me switch. From there the user can go to MapActivity, which shows each event as a marker on a Google Map, or CalendarActivity, which shows the events on a chosen day.
Tapping an event on any of these screens opens DetailsActivity. Here the user can subscribe and set a reminder, add the event to their phone calendar, or open SurveyActivity to give feedback. Tapping a reminder notification also opens the details screen for that event.
Admins see an Add event button on the main screen that opens AddEventActivity, and a Write survey button on the details screen that opens AddSurveyActivity. Figure 2 shows how all the activities connect.

![](screen-flow.png)
*Figure 2: Screen flow*

To keep the app simple to use, the list, map and calendar screens all have the same tabs at the top so the user can switch between them in one tap. Each screen has one main action, the text is short and easy to read, and accessibility info like step free access is shown on every event. The admin screens look the same as the rest of the app so admins do not have to learn anything new. Figure 3 shows basic wireframes of each screen.

![](wireframes.png)
*Figure 3: Wireframes*
