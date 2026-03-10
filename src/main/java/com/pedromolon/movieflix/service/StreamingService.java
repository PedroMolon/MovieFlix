package com.pedromolon.movieflix.service;

import com.pedromolon.movieflix.dto.request.StreamingRequest;
import com.pedromolon.movieflix.dto.response.StreamingResponse;
import com.pedromolon.movieflix.exception.ResourceNotFoundException;
import com.pedromolon.movieflix.mapper.StreamingMapper;
import com.pedromolon.movieflix.repository.StreamingRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class StreamingService {

    private final StreamingRepository streamingRepository;
    private final StreamingMapper streamingMapper;

    public StreamingService(StreamingRepository streamingRepository, StreamingMapper streamingMapper) {
        this.streamingRepository = streamingRepository;
        this.streamingMapper = streamingMapper;
    }

    @Transactional(readOnly = true)
    public List<StreamingResponse> getAllStreaming() {
        return streamingRepository.findAll()
                .stream()
                .map(streamingMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public StreamingResponse getStreamingById(Long id) {
        return streamingMapper.toResponse(
                streamingRepository.findById(id)
                        .orElseThrow(() -> new ResourceNotFoundException("Streaming not found"))
        );
    }

    @Transactional
    public StreamingResponse saveStreaming(StreamingRequest request) {
        return streamingMapper.toResponse(
                streamingRepository.save(streamingMapper.toEntity(request))
        );
    }

    @Transactional
    public StreamingResponse updateStreaming(Long id, StreamingRequest request) {
        return streamingRepository.findById(id)
                .stream()
                .map(streaming -> {
                    streaming.setName(request.name());
                    return streamingRepository.save(streaming);
                })
                .map(streamingMapper::toResponse)
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Streaming not found"));
    }

    @Transactional
    public void deleteStreaming(Long id) {
        if (streamingRepository.existsById(id)) {
            streamingRepository.deleteById(id);
        } else {
            throw new ResourceNotFoundException("Streaming not found");
        }
    }

}
