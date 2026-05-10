package com.secure.notes.controllers;

import com.secure.notes.models.Note;
import com.secure.notes.services.NoteService;
import com.secure.notes.servicesImpl.NoteServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notes")
@RequiredArgsConstructor
public class NoteController {

    private final NoteService noteService;



    @GetMapping
    public List<Note> getUserNotes(@AuthenticationPrincipal UserDetails userDetails){
        String username = userDetails.getUsername();
        return noteService.getNotesForUser(username);
    }

    @PostMapping
    public Note createNote(@AuthenticationPrincipal UserDetails userDetails,
                           @RequestBody String content){
        String username = userDetails.getUsername();
        System.out.println("USER_DETAILS : " + username);
        return noteService.createNoteForUser(username, content);
    }

    @PutMapping("/{noteId}")
    public Note updateNote(@AuthenticationPrincipal UserDetails userDetails,
                            @PathVariable Long noteId,
                           @RequestBody String content){
        String username = userDetails.getUsername();
        return noteService.updateNoteForUser(noteId, username, content);
    }

    @DeleteMapping("/{noteId}")
    public void deleteNote(@AuthenticationPrincipal UserDetails userDetails,
                           @PathVariable Long noteId){
        String username = userDetails.getUsername();
        noteService.deleteNoteForUser(noteId, username);
    }


}
