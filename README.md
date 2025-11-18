# java-artist-manager

A simple Java project that demonstrates basic artist management operations using `ArrayList` and `JOptionPane`.  
It provides separate classes to add, update, remove, search, verify, and view artists.

## Overview

This project is intended for learning and practice purposes.  
It focuses on:

- Using `ArrayList` to store and manage data
- Performing basic CRUD-style operations on a list of artists
- Getting input and showing output using `JOptionPane`
- Practising basic object-oriented programming concepts in Java

## Features

- **AddArtist**  
  Prompts the user for artist details and adds a new [Artist](cci:2://file:///c:/Users/CASH/Documents/vscode%20web/OOP/AddArtist.java:23:4-40:5) object to an `ArrayList`.

- **UpdateArtist**  
  Displays index range and allows the user to update an existing artist’s name in the list.

- **RemoveArtist**  
  Checks if the list is empty and then clears all artists from the `ArrayList`.

- **SearchArtist**  
  Prompts for an artist name and searches the list (case-insensitive), showing whether it is found and at which index.

- **VerifyAndAddArtist**  
  Checks if an artist name already exists in the list.  
  If it does not exist, the name is added.

- **ViewArtists**  
  Displays all artist names currently stored in the `ArrayList` using a single `JOptionPane` dialog.

## Project Structure

```text
src/
  AddArtist.java
  UpdateArtist.java
  RemoveArtist.java
  SearchArtist.java
  VerifyAndAddArtist.java
  ViewArtists.java