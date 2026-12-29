# MovieFlix

**Name:** Lujain Azzouqa  
**ID:** 202310312

Software Development and Documentation Lab: Software Design Patterns

## Design pattern

The project uses the **Observer** pattern. `MovieFlix` is the subject and each `User` is an observer.
Users subscribe to their favorite genres and can change them at any time.
When a movie is uploaded, only the users subscribed to its genre receive a notification with its name and genre.

## UML diagram

![UML class diagram](docs/uml.png)

## Run

```
javac -d out src/movieflix/*.java
java -cp out movieflix.Main
```
