package com.tuto.youtubvid.service;


import com.tuto.youtubvid.dto.ClientRequestDto;
import com.tuto.youtubvid.dto.ClientResponseDto;

public interface ClientService {
    ClientResponseDto save(ClientRequestDto clientRequestDto);

    ClientResponseDto findById(Integer id);


    ClientResponseDto findByNom(String nom);

    void delete(Integer id);

    ClientResponseDto update(ClientRequestDto clientRequestDto, Integer id);
}
