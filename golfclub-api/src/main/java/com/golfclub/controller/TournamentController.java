package com.golfclub.controller;

import com.golfclub.entity.Tournament;
import com.golfclub.service.TournamentService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/tournaments")
public class TournamentController {

    private final TournamentService tournamentService;

    // ✅ Manually add constructor
    public TournamentController(TournamentService tournamentService) {
        this.tournamentService = tournamentService;
    }

    @PostMapping
    public ResponseEntity<Tournament> createTournament(@Valid @RequestBody Tournament tournament) {
        return ResponseEntity.ok(tournamentService.createTournament(tournament));
    }

    @GetMapping
    public ResponseEntity<List<Tournament>> getAllTournaments() {
        return ResponseEntity.ok(tournamentService.getAllTournaments());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Tournament> getTournamentById(@PathVariable Long id) {
        return ResponseEntity.ok(tournamentService.getTournamentById(id));
    }

    @GetMapping("/search/start-date")
    public ResponseEntity<List<Tournament>> searchByStartDate(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate) {
        return ResponseEntity.ok(tournamentService.searchByStartDate(startDate));
    }

    @GetMapping("/search/location")
    public ResponseEntity<List<Tournament>> searchByLocation(@RequestParam String location) {
        return ResponseEntity.ok(tournamentService.searchByLocation(location));
    }

    @PostMapping("/{tournamentId}/add-member/{memberId}")
    public ResponseEntity<Tournament> addMemberToTournament(@PathVariable Long tournamentId,
                                                            @PathVariable Long memberId) {
        return ResponseEntity.ok(tournamentService.addMemberToTournament(tournamentId, memberId));
    }

    @GetMapping("/{id}/members")
    public ResponseEntity<List<String>> getMembersInTournament(@PathVariable Long id) {
        return ResponseEntity.ok(tournamentService.getMembersInTournament(id));
    }
}
