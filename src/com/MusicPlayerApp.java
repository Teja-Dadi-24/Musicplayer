package com;

import java.util.Scanner;

public class MusicPlayerApp {
	public static void main(String[] args) {
		MusicPlayer musicplayer=new MusicPlayer();
		Scanner sc=new Scanner(System.in);	
		System.out.println("Welcome to Music Player");
		boolean running =true;
		while(running) {
			displayMenu();
			System.out.println("Enter choice: ");
			int choice=-1;
			try {
				choice=sc.nextInt();
				sc.nextLine();
			}catch(Exception e) {
				sc.nextLine();
				System.out.println("Invalid input! please select choice from menu");
				continue;
			}
			switch(choice) {
			case 1:
				addNewSong(musicplayer,sc);
				break;
			case 2:
				updateExistingSong(musicplayer,sc);
				break;
			case 3:
				deleteSong(musicplayer,sc);
				break;
			case 4:
				musicplayer.displayAllSongs();
				break;
			case 5:
				createNewplaylist(musicplayer,sc);
				break;
			case 6:
				addSongToPlaylist(musicplayer,sc);
				break;
			case 7:
				musicplayer.displayAllPlaylist();
				break;
			case 8:
				playSongInAPlaylist(musicplayer,sc);
				break;
			case 9:
				stopSongInAPlaylist(musicplayer,sc);
				break;
			case 10:
				pauseSongInAPlaylist(musicplayer,sc);
				break;
			case 11:
				running=false;
				System.out.println("Thank you for using playlist");
				break;
			default:
				System.out.println("Invalid option");
			}
			
				

		}
	}


	public static void displayMenu() {
		System.out.println("Music Player Menu");
		System.out.println("1.Add New Song ");
		System.out.println("2.Update Existing Song");
		System.out.println("3.Delete Song");
		System.out.println("4.Display All Songs");
		System.out.println("5.Create New Playlist ");
		System.out.println("6.Add Song to Playlist");
		System.out.println("7.Display All Playlists");
		System.out.println("8.Play Song in Playlist");
		System.out.println("9.Stop Song in Playlist");
		System.out.println("10.Pause Song in Playlist");
		System.out.println("11.Exit");
	}
	
	public static void addNewSong(MusicPlayer musicplayer, Scanner sc) {
		System.out.println("Enter title:");
		String title=sc.nextLine();
		System.out.println("Enter artist:");
		String artist=sc.nextLine();
		System.out.println("Enter duration:");
		double duration=sc.nextDouble();
		sc.nextLine();
		Song song=new Song(title,artist,duration);
		musicplayer.addSong(song);
		
	}
	public static void updateExistingSong(MusicPlayer musicplayer, Scanner sc) {
		System.out.println("Enter new title:");
		String oldTitle=sc.nextLine();
		System.out.println("Enter new title:");
		String newTitle=sc.nextLine();
		System.out.println("Enter new artist:");
		String newArtist=sc.nextLine();
		System.out.println("Enter new duration:");
		double newDuration=sc.nextDouble();
		sc.nextLine();
		Song updatedSong=new Song(newTitle,newArtist,newDuration);
		musicplayer.updateSong(oldTitle,updatedSong);
		
	}
	private static void deleteSong(MusicPlayer musicplayer, Scanner sc) {
		System.out.println("Enter the song title to delete:");
		String title=sc.nextLine();
		musicplayer.deleteSong(title);
	}
	private static void createNewplaylist(MusicPlayer musicplayer, Scanner sc) {
		System.out.println("Enter plalyist name:");
		String name=sc.nextLine();
		musicplayer.createPlaylist(name);
		
	}
	private static void addSongToPlaylist(MusicPlayer musicplayer, Scanner sc) {
		System.out.println("Enter playlist name:");
		String playlistname=sc.nextLine();
		System.out.println("Enter song title to add:");
		String title=sc.nextLine();
		musicplayer.addSongToPlaylistByTitle(playlistname, title);
		
		
	}


	private static void playSongInAPlaylist(MusicPlayer musicplayer, Scanner sc) {
		System.out.println("Enter playlist name:");
		String playlistname=sc.nextLine();
		Playlist playlist=musicplayer.getPlaylist(playlistname);
		if(playlist!=null) {
			System.out.println("1.By Title");
			System.out.println("2.By Id");
			System.out.println("Pick your option:");
			String ch=sc.nextLine();
			if(ch.equals("1")) {
				System.out.println("Enter song title to play:");
				String title=sc.nextLine();
				playlist.play(title);
			}else if(ch.equals("2")) {
				System.out.println("Enter id:");
				int id=sc.nextInt();
				sc.nextLine();
				playlist.play(id);
			}else {
				System.out.println("Invalid option");
			}
		}
		
	}
	private static void stopSongInAPlaylist(MusicPlayer musicplayer, Scanner sc) {
		System.out.println("Enter playlist name:");
		String playlistname=sc.nextLine();
		Playlist playlist=musicplayer.getPlaylist(playlistname);
		if(playlist!=null) {
			System.out.println("1.By Title");
			System.out.println("2.By Id");
			System.out.println("Pick your option:");
			String ch=sc.nextLine();
			if(ch.equals("1")) {
				System.out.println("Enter song title to stop:");
				String title=sc.nextLine();
				playlist.stop(title);
			}else if(ch.equals("2")) {
				System.out.println("Enter id:");
				int id=sc.nextInt();
				sc.nextLine();
				playlist.stop(id);
			}else {
				System.out.println("Invalid option");
			}
		}
		
	}
	private static void pauseSongInAPlaylist(MusicPlayer musicplayer, Scanner sc) {
		System.out.println("Enter playlist name:");
		String playlistname=sc.nextLine();
		Playlist playlist=musicplayer.getPlaylist(playlistname);
		if(playlist!=null) {
			System.out.println("1.By Title");
			System.out.println("2.By Id");
			System.out.println("Pick your option:");
			String ch=sc.nextLine();
			if(ch.equals("1")) {
				System.out.println("Enter song title to pause:");
				String title=sc.nextLine();
				playlist.pause(title);
			}else if(ch.equals("2")) {
				System.out.println("Enter id:");
				int id=sc.nextInt();
				sc.nextLine();
				playlist.pause(id);
			}else {
				System.out.println("Invalid option");
			}
		}
		
	}








}
