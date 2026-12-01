# Spotify Music Manager

Opens a popup that allows you to pause/play Spotify without having to open the website.

## The Problem

The Spotify website can be distracting if you're trying to work. Therefore, this program opens a minimalist tab that has only the most necessary features so that you can listen to music without getting distracted. 

The original vision for this project was to create a program that can tracks when Spotify is playing a song and when a YouTube video is playing, then pauses Spotify when the video is playing. However, while doing the project, I realized that there was no way to track if a YouTube video is playing using Java. Because I had already started working with the Spotify API, I decided to not use YouTube in my project. 

## How It Works

A Java program that creates a Window that allows you to control certain Spotify features, such as Play and Pause. This program uses the Spotify Web API to connect to the user's Spotify account. First, the program requests authorization from the server, which is shown to the user as a webpage. Once the user logs in and allows access to their account, they are taken to a webpage containing a code. This code must be given back to the program, which is then sent to the server to request an access token. Finally, the access token is stored, and whenever the Spotify feature buttons are pressed, the program uses the access token to communicate with the Spotify website. 

![Sequence diagram](cs193_sequence_diagram.drawio.png)

## Tech Stack

- **Language:** Java
- **Libraries:** Spotify Web API Java (https://github.com/spotify-web-api-java/spotify-web-api-java)
- **External tools:** Spotify Web API

## Setup

Download the repository to your files. Navigate to the file, go to the "out" folder, then "artifacts", then "spotify_music_manager_jar", and open the folder in your terminal. Run the file "spotify-music-manager.jar".

## Usage

A Spotify Premium account is required to use this program, but Spotify offers a free trial of Premium that can be easily obtained. Additionally, you are required to provide me with the email connected to the Spotify account so that I can allow you access to my Spotify app.

When the program is first run, a tab should pop up on the screen titled "Spotify Music Manager". Additionally, a message will be printed to the terminal saying "URI: ..." with a link. Open the link in your browser, and Spotify will ask you to allow access to your account. Click yes. You will then be taken to a website with "code=....." in the address. Copy this code into the "input code" box (don't forget to delete the existing text" and click "Submit code". Open Spotify on your browser, and you can now use the Pause, Play, and Get Current Song buttons. For example, if you start playing a song on Spotify, then click the Pause button on the program, the song will stop playing. 

If the program is not responding to any buttons, you may have to reload the website and start playing a song. The program will not recognize an instance of Spotify if the website is merely open, so you must start playing a song first.

If the code from the "code=" is invalid, try running the program again and generating a new code. 

Demo: https://youtu.be/UI9fPpqpttY

## Roadmap

- [ ] Settings Menu where you can change the default volume of music
- [ ] Ability to pick whether you want to pause or lower the volume of your music
- [x] Skip button

## Author

Sabrina Tang, https://github.com/cherryshrimp999
