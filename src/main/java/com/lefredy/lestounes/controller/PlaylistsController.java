package com.lefredy.lestounes.controller;

import com.lefredy.lestounes.dtos.user.PlaylistsDto;
import com.lefredy.lestounes.schemas.Playlists;
import com.lefredy.lestounes.service.PlaylistsService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(value = "/api/v{version}/library/playlist",version = "1")
public class PlaylistsController {

    @Autowired
    private PlaylistsService playlistsService;

    @GetMapping("")
    public ResponseEntity<List<Playlists>> getPlaylist() {
        return ResponseEntity.ok(playlistsService.getPlaylist());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Playlists> getPlaylistById(@PathVariable UUID id){
        return ResponseEntity.ok(playlistsService.getPlaylistsById(id));
    }

    @PostMapping("/user/post")
    public ResponseEntity<Playlists> postPlaylist(@AuthenticationPrincipal String username, @Valid @RequestBody PlaylistsDto playlistsDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(playlistsService.createPlaylist(playlistsDto, username));
    }

    @PatchMapping("/user/{id}")
    public ResponseEntity<Playlists> patchPlaylistById(@AuthenticationPrincipal String username, @PathVariable UUID id, @Valid @RequestBody PlaylistsDto playlistsDto ) {
        return ResponseEntity.ok(playlistsService.updatePlaylistById(id, playlistsDto, username));
    }

    @DeleteMapping("/user/delete/{id}")
    public ResponseEntity<Void> deletePlaylistById(@PathVariable UUID id, @AuthenticationPrincipal String username) {
        playlistsService.deletePlaylistsById(id, username);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/admin/delete/{id}")
    public ResponseEntity<Void> adminDeletePlaylistById(@PathVariable UUID id){
        playlistsService.adminDeletePlaylistsById(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/admin/update/{id}")
    public ResponseEntity<Playlists> adminPatchPlaylistById(@PathVariable UUID id, @Valid @RequestBody PlaylistsDto playlistsDto) {
        return ResponseEntity.ok(playlistsService.adminUpdatePlaylistsById(id, playlistsDto));
    }


}
