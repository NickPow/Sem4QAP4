package com.golfclub.service;

import com.golfclub.entity.Tournament;

import java.time.LocalDate;
import java.util.List;

public interface TournamentService {
    Tournament createTournament(Tournament tournament);
    List<Tournament> getAllTournaments();
    Tournament getTournamentById(Long id);
    List<Tournament> searchByStartDate(LocalDate startDate);
    List<Tournament> searchByLocation(String location);
    List<String> getMembersInTournament(Long tournamentId);
    Tournament addMemberToTournament(Long tournamentId, Long memberId);
}
