package com.example.medicalapi.service.impl;

import com.example.medicalapi.dto.common.TokenPageResponse;
import com.example.medicalapi.dto.medecin.CreateMedecinRequest;
import com.example.medicalapi.dto.medecin.MedecinDto;
import com.example.medicalapi.entity.Medecin;
import com.example.medicalapi.exception.BadRequestException;
import com.example.medicalapi.exception.NotFoundException;
import com.example.medicalapi.mapper.MedecinMapper;
import com.example.medicalapi.repository.MedecinRepository;
import com.example.medicalapi.service.MedecinService;
import com.example.medicalapi.util.PageTokenUtil;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

/**
 * Implémentation Médecins.
 */
@Service
public class MedecinServiceImpl implements MedecinService {

  private static final int MAX_SIZE = 100;

  private final MedecinRepository repo;

    // Cette méthode permet d'exécuter la fonction « MedecinServiceImpl » du composant
  public MedecinServiceImpl(MedecinRepository repo) {
    this.repo = repo;
  }

  @Override
    // Cette méthode permet d'exécuter la fonction « list » du composant
  public TokenPageResponse<MedecinDto> list(String search, int size, String pageToken) {
    int pageSize = normalizeSize(size);
    Long afterId = PageTokenUtil.decode(pageToken);

    PageRequest pr = PageRequest.of(0, pageSize + 1, Sort.by("id").ascending());
    List<Medecin> rows = repo.searchAfter(blankToNull(search), afterId, pr);

    boolean hasNext = rows.size() > pageSize;
    List<Medecin> page = hasNext ? rows.subList(0, pageSize) : rows;

    String nextToken = null;
    if (hasNext && !page.isEmpty()) {
      nextToken = PageTokenUtil.encode(page.get(page.size() - 1).getId());
    }

    return new TokenPageResponse<>(
        page.stream().map(MedecinMapper::toDto).collect(Collectors.toList()),
        nextToken,
        pageSize
    );
  }

  @Override
    // Cette méthode permet d'exécuter la fonction « create » du composant
  public MedecinDto create(CreateMedecinRequest request) {
    Medecin m = new Medecin();
    m.setNom(request.nom());
    m.setPrenom(request.prenom());
    m.setMatricule(request.matricule());
    try {
      return MedecinMapper.toDto(repo.save(m));
    } catch (DataIntegrityViolationException ex) {
      throw new BadRequestException("Le matricule existe déjà.");
    }
  }

  @Override
    // Cette méthode permet d'exécuter la fonction « getById » du composant
  public MedecinDto getById(Long id) {
    Medecin m = repo.findById(id)
        .orElseThrow(() -> new NotFoundException("Médecin introuvable: " + id));
    return MedecinMapper.toDto(m);
  }

    // Cette méthode permet d'exécuter la fonction « normalizeSize » du composant
  private static int normalizeSize(int size) {
    if (size <= 0) {
      return 10;
    }
    return Math.min(size, MAX_SIZE);
  }

    // Cette méthode permet d'exécuter la fonction « blankToNull » du composant
  private static String blankToNull(String s) {
    return (s == null || s.isBlank()) ? null : s.trim();
  }
}
