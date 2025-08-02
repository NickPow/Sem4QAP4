package com.golfclub.service.impl;

import com.golfclub.entity.Member;
import com.golfclub.entity.Tournament;
import com.golfclub.repository.MemberRepository;
import com.golfclub.repository.TournamentRepository;
import com.golfclub.service.TournamentService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Validated
public class TournamentServiceImpl implements TournamentService {

    private final TournamentRepository tournamentRepository;
    private final MemberRepository memberRepository;

    // ✅ Manual constructor
    public TournamentServiceImpl(TournamentRepository tournamentRepository, MemberRepository memberRepository) {
        this.tournamentRepository = tournamentRepository;
        this.memberRepository = memberRepository;
    }

    @Override
    public Tournament createTournament(@Valid Tournament tournament) {
        return tournamentRepository.save(tournament);
    }

    @Override
    public List<Tournament> getAllTournaments() {
        return tournamentRepository.findAll();
    }

    @Override
    public Tournament getTournamentById(Long id) {
        return tournamentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tournament not found with ID: " + id));
    }

    @Override
    public List<Tournament> searchByStartDate(LocalDate startDate) {
        return tournamentRepository.findByStartDate(startDate);
    }

    @Override
    public List<Tournament> searchByLocation(String location) {
        return tournamentRepository.findByLocationContainingIgnoreCase(location);
    }

    @Override
    public List<String> getMembersInTournament(Long tournamentId) {
        Tournament tournament = getTournamentById(tournamentId);
        return tournament.getParticipants()
                .stream()
                .map(Member::getMemberName)
                .collect(Collectors.toList());
    }

    @Override
    public Tournament addMemberToTournament(Long tournamentId, Long memberId) {
        Tournament tournament = getTournamentById(tournamentId);
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new RuntimeException("Member not found with ID: " + memberId));

        tournament.getParticipants().add(member);
        return tournamentRepository.save(tournament);
    }
}
