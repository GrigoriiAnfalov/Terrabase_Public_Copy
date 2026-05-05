<p>
  <img src="src/main/resources/imageIcons/TerrabaseLogo.png" width="300">
</p>

## Description
This application provides a way for multiple users to save, view, edit, and remove their Terraria
characters in a “cloud” (currently local) database. It has a login screen, sign up screen, and view,
add, edit, screens for the characters, and the characters’ inventories. The app’s goal is to simplify
the way one can store, transfer, and view character save files between devices.

## Contributors
- Grigorii Anfalov
- Adrian Calvillo
- Shaun Hernandez
- Mahasvin Puli

## Instructions for Running App
- JavaFX 25 and 26 are known to work.
- SQLite driver needs to be added to the project libraries. In IntelliJ, it is Cog in top right corner > Project Structure(Ctrl+Alt+Shift+S) > Libraries > + (New Project Library) > add the file located at "Path_To_Project"/Terrabase/database/sqlite-jdbc-3.53.0.0.jar
- Since all of the data is stored in an .sqlite file, at startup, the app will print existing users and their passwords to console, which was done for both testing and as QOL.
- There is an admin user (username: admin, password: admin), which can see the characters for all users, as well as manage them.
- All other users can only manage characters that belong to them.

## Issues
- Some of the item icons are missing, due to them being a gif in the game.
- User is assumed to have put integers in some fields that expect integers, as no input validation has been implemented.
