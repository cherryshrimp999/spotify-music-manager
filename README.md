# Spotify Music Manager

Opens a popup that allows you to pause/play Spotify without having to open the website.

## The Problem

The Spotify website can be distracting if you're trying to work. Therefore, this program opens a minimalist tab that has only the most necessary features so that you can listen to music without getting distracted. 

The original vision for this project was to create a program that can tracks when Spotify is playing a song and when a YouTube video is playing, then pauses Spotify when the video is playing. However, while doing the project, I realized that there was no way to track if a YouTube video is playing using Java. Because I had already started working with the Spotify API, I decided to not use YouTube in my project. 

## How It Works

A Java program that creates a Window that allows you to control certain Spotify features, such as Play and Pause. This program uses the Spotify Web API to connect to the user's Spotify account.

![System diagram](cs193.drawio.png)

## Tech Stack

- **Language:** Java
- **Libraries:** Spotify Web API Java (https://github.com/spotify-web-api-java/spotify-web-api-java)
- **External tools:** Spotify Web API

## Setup

(TBA)

## Usage

A Spotify Premium account is required to use this program, but Spotify offers a free trial of Premium that can be easily obtained.

## Roadmap

- Settings Menu where you can change the default volume of music
- Ability to pick whether you want to pause or lower the volume of your music
- Skip button

## Author

Sabrina Tang, https://github.com/cherryshrimp999
