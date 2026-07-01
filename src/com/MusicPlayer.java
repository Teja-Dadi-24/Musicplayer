package com;

import java.util.ArrayList;
import java.util.List;

public class MusicPlayer {
	private List<Song>songs;
	private List<Playlist>playlists;
	public MusicPlayer() {
		this.songs=new ArrayList<Song>();
		this.playlists=new ArrayList<Playlist>();
	}
	
	public List<Song> getSongs() {
		return songs;
	}

	public void setSongs(List<Song> songs) {
		this.songs = songs;
	}

	public List<Playlist> getPlaylists() {
		return playlists;
	}
	
	public Playlist getPlaylist(String name) {
		for(Playlist i:playlists) {
			if(i.getPlaylistName().equalsIgnoreCase(name)) {
				return i;
			}
		}
		return null;
	}

	public void setPlaylists(List<Playlist> playlists) {
		this.playlists = playlists;
	}

	public void addSong(Song song) {
		songs.add(song);
		System.out.println("Song Added...");
	}
	
	public void updateSong(String oldTitle,Song newSong) {
		Song song=findSongByTitle(oldTitle);
		if(song!=null) {
			song.setSongId(newSong.getSongId());
			song.setArtist(newSong.getArtist());
			song.setDuration(newSong.getDuration());
			System.out.println("Song updated Successfully");
		}
		else {
			System.out.println("song is not found");
		}
	}
	public Song findSongByTitle(String oldTitle) {
		for(Song i:songs) {
			if(i.getTitle().equalsIgnoreCase(oldTitle)) {
				return i;
			}
			
		}
		return null;
	}
	public Song findSongById(int id) {
		for(Song i:songs) {
			if(i.getSongId()==id) {
				return i;
			}
			
		}
		return null;
	}
	public void deleteSong(String title) {
		Song song=findSongByTitle(title);
		if(song!=null) {
			songs.remove(song);
			System.out.println("Song deleted successfully");
		}else {
			System.out.println(title+" is not present in the list");
		}
	}
	public void displayAllSongs() {
		if(songs.isEmpty()) {
			System.out.println("No Songs available");
			return;
		}
		System.out.println("=======================");
			for(int i=0;i<songs.size();i++) {
				System.out.println((i + 1) + ". " + songs.get(i));			
				}
			System.out.println("=======================");

		
	}
	public void createPlaylist(String name) {
		Playlist newPlaylist=new Playlist(name);
		playlists.add(newPlaylist);
		System.out.println("Playlist has been created");
	}
	
	public void addSongToPlaylist(String playlistName,Song s) {
		Playlist newPlaylist=null;
		for(Playlist i:playlists) {
			if(i.getPlaylistName().equalsIgnoreCase(playlistName)) {
				newPlaylist=i;
			}
		}
		if(s!=null && newPlaylist!=null) {
			newPlaylist.addSong(s);
		}
		else {
			if(s==null) {
				System.out.println("Song is not found");
			}else if(newPlaylist==null){
				System.out.println("Playlist is not found");
				
			}
		}
	}
	public void addSongToPlaylistByTitle(String playlistName,String title) {
		Song s=findSongByTitle(title);
		addSongToPlaylist(playlistName, s);
	}
	public void deletePlaylist(String playlistName) {
		Playlist newPlaylist=null;
		for(Playlist i:playlists) {
			if(i.getPlaylistName().equalsIgnoreCase(playlistName)) {
				newPlaylist=i;
			}
		}
		if(newPlaylist!=null) {
			playlists.remove(playlistName);
			System.out.println("Playlist is deleted");
		}else {
			System.out.println("playlist not found");
		}
		
	}
	public void displayAllPlaylist() {
		if(playlists.isEmpty()) {
			System.out.println("No playlists found");
			return;
		}
		System.out.println("============================");
		for(int i=0;i<playlists.size();i++) {
			System.out.println((i+1)+". "+playlists.get(i).toString());
		}System.out.println("============================");
	}
	public void playPlaylist(String playlistName) {
		Playlist newPlaylist=null;
		for(Playlist i:playlists) {
			if(i.getPlaylistName().equalsIgnoreCase(playlistName)) {
				newPlaylist=i;
			}
		}
		if(newPlaylist!=null) {
			if(newPlaylist.getSongs().isEmpty()) {
				System.out.println("No songs available in playlist");
				return;
			}
			for(Song i:newPlaylist.getSongs()) {
				System.out.println("Now playing: "+i.getTitle());
			}
		}
		else {
			System.out.println("Playlist not found");
		}
	}

}
