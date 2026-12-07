package com.lefredy.lestounes.controller;

import com.lefredy.lestounes.dtos.user.PlaylistsDto;
import com.lefredy.lestounes.dtos.user.PlaylistsFilterDto;
import com.lefredy.lestounes.dtos.user.PlaylistsResponseDto;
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

    @GetMapping("/all")
    public ResponseEntity<List<PlaylistsResponseDto>> getPlaylist() {
        return ResponseEntity.ok(playlistsService.getPlaylist().stream().map(PlaylistsResponseDto::new).toList());
    }
    @GetMapping("")
    public ResponseEntity<List<PlaylistsResponseDto>> getPlaylistFilter(@Valid @ModelAttribute PlaylistsFilterDto playlistsFilterDto) {
        return ResponseEntity.ok(playlistsService.getPlaylistsFiltered(playlistsFilterDto).stream().map(PlaylistsResponseDto::new).toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PlaylistsResponseDto> getPlaylistById(@PathVariable UUID id){
        return ResponseEntity.ok(new PlaylistsResponseDto(playlistsService.getPlaylistsById(id)));
    }

    @PostMapping("/user")
    public ResponseEntity<PlaylistsResponseDto> postPlaylist(@AuthenticationPrincipal String username, @Valid @RequestBody PlaylistsDto playlistsDto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new PlaylistsResponseDto(playlistsService.createPlaylist(playlistsDto, username)));
    }

    @PatchMapping("/user/{id}")
    public ResponseEntity<PlaylistsResponseDto> patchPlaylistById(@AuthenticationPrincipal String username, @PathVariable UUID id, @Valid @RequestBody PlaylistsDto playlistsDto) {
        return ResponseEntity.ok(new PlaylistsResponseDto(playlistsService.updatePlaylistById(id, playlistsDto, username)));
    }

    @DeleteMapping("/user/{id}")
    public ResponseEntity<Void> deletePlaylistById(@PathVariable UUID id, @AuthenticationPrincipal String username) {
        playlistsService.deletePlaylistsById(id, username);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/admin/{id}")
    public ResponseEntity<Void> adminDeletePlaylistById(@PathVariable UUID id){
        playlistsService.adminDeletePlaylistsById(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/admin/{id}")
    public ResponseEntity<PlaylistsResponseDto> adminPatchPlaylistById(@PathVariable UUID id, @Valid @RequestBody PlaylistsDto playlistsDto) {
        return ResponseEntity.ok(new PlaylistsResponseDto(playlistsService.adminUpdatePlaylistsById(id, playlistsDto)));
    }
}