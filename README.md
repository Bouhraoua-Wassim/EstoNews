# EstoNews 📱

EstoNews is an Android news application developed using Java.  
The application retrieves articles from a REST API and displays them in a modern and responsive interface.

## 🚀 Features

- Splash screen
- Fetch data from REST API (JSONPlaceholder)
- JSON parsing using GSON
- Networking with Volley
- Image loading with Glide
- RecyclerView for article list
- Swipe to refresh functionality
- Search articles by title
- Article details displayed in AlertDialog

## 🛠 Technologies Used

- Java
- Android SDK
- RecyclerView
- Volley
- GSON
- Glide
- SwipeRefreshLayout

## 🌐 API Used

https://jsonplaceholder.typicode.com/posts

Images generated from:
https://picsum.photos/

## 📂 Project Structure
com.wassim.estonews
│
├── models
│ └── Article.java
│
├── helpers
│ ├── NetworkManager.java
│ └── JsonParser.java
│
├── adapters
│ └── NewsAdapter.java
│
└── ui
├── SplashActivity.java
└── HomeActivity.java

## 👨‍💻 Author

Wassim  
Android Development Project