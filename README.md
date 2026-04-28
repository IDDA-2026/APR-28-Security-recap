# Recap on Security (Apr 28)

To test this project you can create a new schema on MySql with the name: `iron_security`
Modify the **application.properties** with your credentials.

## Step 1
[Basic Authentication](https://github.com/IDDA-2026/APR-28-Security-recap/tree/step1)
Adding the dependency in pom.xml is going to enable the security for all endpoints. You can test the basic authentication in postman using this credentials:
![img.png](img.png)
The password is going to be provided by your app when you run it. 

## Step 2
[Basic security configuration](https://github.com/IDDA-2026/APR-28-Security-recap/tree/step2)
This branch starts with the basic configuration class. You can test to modify the endpoints between `/user` and `/videogame` and see what happens.

You can use this query to populate games or ask any LLM to generate one for the games you like:

```SQL
INSERT INTO iron_security.video_games (title, genre, platform, releaseYear, developer, price) VALUES
('The Witcher 3: Wild Hunt', 'RPG', 'PC', 2015, 'CD Projekt Red', 29.99),
('Cyberpunk 2077', 'RPG', 'PC', 2020, 'CD Projekt Red', 49.99),
('Elden Ring', 'Action RPG', 'PC', 2022, 'FromSoftware', 59.99),
('Grand Theft Auto V', 'Action', 'PC', 2015, 'Rockstar North', 19.99),
('Red Dead Redemption 2', 'Action-Adventure', 'PC', 2019, 'Rockstar Games', 59.99),
('Half-Life: Alyx', 'FPS', 'PC', 2020, 'Valve', 59.99),
('Counter-Strike 2', 'FPS', 'PC', 2023, 'Valve', 0.00),
('Doom Eternal', 'FPS', 'PC', 2020, 'id Software', 39.99),
('Minecraft', 'Sandbox', 'PC', 2011, 'Mojang Studios', 26.95),
('Terraria', 'Sandbox', 'PC', 2011, 'Re-Logic', 9.99),
('Stardew Valley', 'Simulation', 'PC', 2016, 'ConcernedApe', 14.99),
('The Sims 4', 'Simulation', 'PC', 2014, 'Maxis', 39.99),
('Civilization VI', 'Strategy', 'PC', 2016, 'Firaxis Games', 29.99),
('Age of Empires IV', 'Strategy', 'PC', 2021, 'Relic Entertainment', 59.99),
('Total War: Warhammer III', 'Strategy', 'PC', 2022, 'Creative Assembly', 59.99),
('Hades', 'Roguelike', 'PC', 2020, 'Supergiant Games', 24.99),
('Dark Souls III', 'Action RPG', 'PC', 2016, 'FromSoftware', 39.99),
('Sekiro: Shadows Die Twice', 'Action-Adventure', 'PC', 2019, 'FromSoftware', 59.99),
('Resident Evil 4', 'Survival Horror', 'PC', 2023, 'Capcom', 59.99),
('Baldur''s Gate 3', 'RPG', 'PC', 2023, 'Larian Studios', 59.99);
```