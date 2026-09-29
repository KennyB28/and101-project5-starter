# Project 5 - Pokédex API

Submitted by: **Kenny Benton Jr.**

Time spent: **4** hours spent in total

## Summary

**Pokédex** is an Android app that displays Pokémon data including name, type, and height. Users can browse through different Pokémon by clicking the "Next Pokémon" button or searching by Pokémon number. The app demonstrates API integration and JSON parsing fundamentals.

If I had to describe this project in three (3) emojis, they would be: **🔴 ⚪ 🎮**

## Application Features

The following REQUIRED features are completed:

- [x] Make an API call to retrieve Pokémon data
- [x] Display at least three (3) pieces of data for each Pokémon:
  - [x] Pokémon name
  - [x] Pokémon type(s)
  - [x] Pokémon height
  - [x] Pokémon image
- [x] A working Button that requests new Pokémon data and updates the display

The following STRETCH features are implemented:

- [x] Add a query to the API request (search by Pokémon number 1-5)
- [x] Build a UI to allow users to add that query (EditText + Search button)

## Video Walkthrough

Here's a video walkthrough showing the app in action:

[Video Walkthrough](https://drive.google.com/file/d/1rwDQ4qcrpONiuePl2n8YV9V0Wz-ANAR7/view?usp=sharing)

## Notes

- Used OkHttp for HTTP requests and Gson for JSON parsing
- Implemented Glide library for efficient image loading
- Mock Pokémon data used for demonstration
- Button cycles through 5 different Pokémon
- Search feature allows users to jump to any Pokémon by number
- Clean UI with ConstraintLayout design

## License

Copyright 2026 Kenny Benton Jr.

Licensed under the Apache License, Version 2.0 (the "License");
you may not use this file except in compliance with the License.
You may obtain a copy of the License at

    http://www.apache.org/licenses/LICENSE-2.0

Unless required by applicable law or agreed to in writing, software
distributed under the License is distributed on an "AS IS" BASIS,
WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
See the License for the specific language governing permissions and
limitations under the License.
