package com;

import java.util.ArrayList;
import java.util.List;

public class Playlist implements Playable {
	private  int playListId;
	private String playlistName;
	private List<Song>songs;
	private static int idCounter=1;
	public Playlist(String playlistName ) {
		super();
		this.playListId=idCounter++;
		this.playlistName = playlistName;
		this.songs= new ArrayList<>();
	}
	
	public int getPlayListId() {
		return playListId;
	}

	public void setPlayListId(int playListId) {
		this.playListId = playListId;
	}

	public String getPlaylistName() {
		return playlistName;
	}

	public void setPlaylistName(String playlistName) {
		this.playlistName = playlistName;
	}

	public List<Song> getSongs() {
		return songs;
	}

	public void setSongs(List<Song> songs) {
		this.songs = songs;
	}

	public static int getIdCounter() {
		return idCounter;
	}

	public static void setIdCounter(int idCounter) {
		Playlist.idCounter = idCounter;
	}

	@Override
	public String toString() {
		return "Playlist [playListId=" + playListId + ", playlistName=" + playlistName + ", songs=" + songs + "]";
	}
     //Implementation
	public void addSong(Song song) {
		if(songs.contains(song)) {
			System.out.println(song.getTitle()+" already exists in your playlist");;
		}else {
			songs.add(song);
			System.out.println("Added "+song.getTitle()+ "to the playlist"+ playlistName);
		}
	}
//	public void removeSong(String title) {
//		Song toremove=null;
//		for(Song i:songs) {
//			if(i.getTitle().equalsIgnoreCase(title)) {
//				toremove=i;
//				break;
//			}
//		}
//		if(toremove==null) {
//			System.out.println("Song "+title+" not found in the playlist");
//		}else {
//			songs.remove(toremove);
//			System.out.println("Song "+title+" removed from the playlist");
//		}
//	}
	public void removeSong(String title) {
		Song song = songs.stream()
		              .filter(s->s.getTitle().equalsIgnoreCase(title))
		              .findFirst()
		              .orElse(null);
		if(song==null) {
			System.out.println("Song "+title+" not found in the playlist");
		}else {
			songs.remove(song);
			System.out.println("Song "+title+" removed from the playlist");
		}
	}
	public void removeSong(int id) {
		Song song = songs.stream()
		              .filter(s->s.getSongId()==id)
		              .findFirst()
		              .orElse(null);
		if(song==null) {
			System.out.println("Song "+id+" not found in the playlist");
		}else {
			songs.remove(song);
			System.out.println("Song "+id+" removed from the playlist");
		}
	}
	public void displayAllSongs() {
		if(songs.isEmpty()) {
			System.out.println(playlistName+" is Empty");
			return;
		}
		for(int i=0;i<songs.size();i++) {
//			System.out.print(i+1+". ");
//			System.out.println(songs.get(i));
			System.out.println((i + 1) + ". " + songs.get(i));
		}
	}
//	@Override
//	public void play(String title) {
//		for(Song i:songs) {
//			if(i.getTitle().equalsIgnoreCase(title)) {
//				System.out.println(title+" playing from "+playlistName);
//				return;
//			}
//		}
//		System.out.println(title+" not found");
//		
//	}
	public void play(String title) {
	    boolean found = songs.stream()
	                         .anyMatch(s -> s.getTitle().equalsIgnoreCase(title));

	    if (found) {
	        System.out.println(title + " playing from " + playlistName);
	        return ;
	    }
		System.out.println(title+" not found");

	}
	@Override
	public void play(int songId) {
		for(Song i:songs) {
			if(i.getSongId()==songId) {
				System.out.println(songId+" playing from "+playlistName);
				return;
			}
		}
		System.out.println(songId+" not found");
		
	}
	public void pause(String title) {
	    boolean found = songs.stream()
	                         .anyMatch(s -> s.getTitle().equalsIgnoreCase(title));

	    if (found) {
	        System.out.println(title + " paused from " + playlistName);
	        return ;
	    }
		System.out.println(title+" not found");

	}
	@Override
	public void pause(int songId) {
		for(Song i:songs) {
			if(i.getSongId()==songId) {
				System.out.println(songId+" paused from "+playlistName);
				return;
			}
		}
		System.out.println(songId+" not found");
		
	}
	public void stop(String title) {
	    boolean found = songs.stream()
	                         .anyMatch(s -> s.getTitle().equalsIgnoreCase(title));

	    if (found) {
	        System.out.println(title + " stopped from " + playlistName);
	        return ;
	    }
		System.out.println(title+" not found");

	}
	@Override
	public void stop(int songId) {
		for(Song i:songs) {
			if(i.getSongId()==songId) {
				System.out.println(songId+" stopped from "+playlistName);
				return;
			}
		}
		System.out.println(songId+" not found");
		
	}

	
}
