# API Usage Quota Tracker

This is a beginner backend project built using Java Spring Boot, PostgreSQL, and Redis.
The goal of this project is to understand how API rate limiting works in real-world systems.


## Features

* API key-based request handling
* Tracks number of requests per user using Redis
* Blocks requests when daily limit is exceeded
* Uses interceptor to check requests before reaching controller


## How It Works

* Client sends a request with an API key in the header
* Interceptor checks the API key
* Redis stores and increments request count
* If the request count exceeds the limit, the request is blocked with HTTP 429
* Otherwise, the request is allowed


## Tech Stack

* Java
* Spring Boot
* PostgreSQL
* Redis
  

## What I Learned

* Basics of Spring Boot project structure
* How interceptors work in backend systems
* How Redis can be used for counting and caching
* Implementing a simple rate limiting logic


## Limitations

* Uses basic fixed daily limit (not sliding window)
* No authentication system (only API key check)
* Minimal validation and error handling


## Future Improvements

* Add different plans (free / pro)
* Implement advanced rate limiting (sliding window)
* Add better error handling and logging
