### Liberties Events and Services App: Design
Paul Adelabu, B00160446  
Ubiquitous Computing (COMP H4025)

### 1. Overview
This app is for advertising community events and services in Dublin 8 (The Liberties). There are two types of users. Admins add events and create feedback surveys. Normal users can look at events in a list or on a map, filter them by category or by what is near them, subscribe to get a reminder, and fill in a survey after the event.
The app is an Android app written in Java. Firebase Authentication is used for user accounts and the Firebase Realtime Database is used to store all the data.

### 2. Database Design
The Firebase Realtime Database saves data as a JSON tree. The tree is kept flat, so each type of data has its own top-level node and each screen only downloads what it needs. Figure 1 shows the seven nodes and how they link by their keys.

![](database-diagram.png)
*Figure 1: Database structure*

The users node stores the name, email and role of each account under the uid from Firebase Authentication. The role is admin or user.

The events node stores each event or service from the sample data, with the date and location saved straight onto the event so it fits one Java class. Dates are saved as text like 2026-11-24T10:30:00Z so they sort in order, and lat and lng are used for the map and near me.

The partners node stores each organisation once, and each event links to it by partnerId.

The subscriptions node lists the events each user is subscribed to, and eventSubscribers lists the users going to each event.

The surveys node stores the questions the admin writes for an event. The surveyResponses node saves each user's answers under the event and their uid, so a user can only answer once.

Only signed in users can read data. Only admins can change events, partners and surveys, and users can only write their own entries.

### 3. UI Design
The app has eight activities. Six are for all users and two are only for admins.
LoginActivity and RegisterActivity are for signing in and making an account. After logging in the user goes to MainActivity, which shows the list of events with a category filter and a near me switch. Picking a category from the dropdown shows only that type of event. From there the user can also go to MapActivity, which shows each event as a marker on a Google Map.
Tapping an event on either of these screens opens DetailsActivity. Here the user can subscribe, add the event to their phone calendar as a reminder, or open SurveyActivity to give feedback.
Admins see an Add event button on the main screen that opens AddEventActivity, and a Write survey button on the details screen that opens AddSurveyActivity. Figure 2 shows how all the activities connect.

![](screen-flow.png)
*Figure 2: Screen flow*

To keep the app simple to use, the list and map screens have the same tabs at the top so the user can switch between them in one tap. Each screen has one main action, the text is short and easy to read, and accessibility info like step free access is shown on every event. The admin screens look the same as the rest of the app so admins do not have to learn anything new. Figure 3 shows basic wireframes of each screen.

![](wireframes.png)
*Figure 3: Wireframes*
