### Liberties Events and Services App: Design
Paul Adelabu, B00160446  
Ubiquitous Computing (COMP H4025)

### 1. Overview
This app is for advertising community events and services in Dublin 8 (The Liberties). There are two types of users. Admins add events and create feedback surveys. Normal users can look at events in a list or on a map, filter them by category or by what is near them, subscribe to get a reminder, and fill in a survey after the event.
The app is an Android app written in Java. Firebase Authentication is used for user accounts and the Firebase Realtime Database is used to store all the data.

### 2. Database Design
The Firebase Realtime Database saves data as a JSON tree. The tree is kept flat, so each type of data has its own top-level node and each screen only downloads what it needs. Figure 1 shows the five nodes and how they link by their keys.

![](database-diagram.png)
*Figure 1: Database structure*

The users node stores the name, email and role of each account under the uid from Firebase Authentication. The role is admin or user.

The events node stores each event or service with only the details the app shows: title, description, category, organiser, times, venue and location. Dates are saved as text like 2026-11-24T10:30:00Z so they sort in order, and lat and lng are used for the map and near me.

The subscriptions node lists the events each user is subscribed to.

The surveys node stores the questions the admin writes for an event. The surveyResponses node saves each user's answers under the event and their uid, so each user has one set of answers.

Only signed in users can read data. Only admins can change events and surveys, and users can only write their own entries.

### 3. UI Design
The app has seven activities and two fragments. Most screens are for all users and two are only for admins.
LoginActivity and RegisterActivity are for signing in and making an account. After logging in the user goes to MainActivity, which has List and Map buttons at the top that swap between two fragments on the same screen. EventListFragment shows the list of events with a category filter, and picking a category from the dropdown shows only that type of event. EventMapFragment shows each event as a marker on a Google Map, with a near me switch that only shows events within 3 km of the phone.
Tapping an event in the list, or the name on a map marker, opens DetailsActivity. Here the user can subscribe, add the event to their phone calendar as a reminder, or open SurveyActivity to give feedback.
Admins see an Add event button on the main screen that opens AddEventActivity, and a Write survey button on the details screen that opens AddSurveyActivity. Figure 2 shows how all the screens connect.

![](screen-flow.png)
*Figure 2: Screen flow*

To keep the app simple to use, the List and Map buttons stay at the top of the main screen, so the user can switch between the two views in one tap without leaving the screen. Each screen has one main action, the text is short and easy to read, and all the details for an event are shown together on one screen. The admin screens look the same as the rest of the app so admins do not have to learn anything new. Figure 3 shows basic wireframes of each screen.

![](wireframes.png)
*Figure 3: Wireframes*
