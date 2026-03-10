package com.pedromolon.movieflix.controller;

import com.pedromolon.movieflix.dto.request.StreamingRequest;
import com.pedromolon.movieflix.dto.response.StreamingResponse;
import com.pedromolon.movieflix.service.StreamingService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/streaming")
public class StreamingController {

    private final StreamingService streamingService;

    public StreamingController(StreamingService streamingService) {
        this.streamingService = streamingService;
    }

    @GetMapping
    public ResponseEntity<List<StreamingResponse>> getAllStreaming() {
        return ResponseEntity.status(HttpStatus.OK).body(streamingService.getAllStreaming());
    }

    @GetMapping("/{id}")
    public ResponseEntity<StreamingResponse> getStreamingById(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK).body(streamingService.getStreamingById(id));
    }

    @PostMapping
    public ResponseEntity<StreamingResponse> saveStreaming(@RequestBody @Valid StreamingRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(streamingService.saveStreaming(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<StreamingResponse> updateStreaming(@PathVariable Long id, @RequestBody @Valid StreamingRequest request) {
        return ResponseEntity.status(HttpStatus.OK).body(streamingService.updateStreaming(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStreaming(@PathVariable Long id) {
        streamingService.deleteStreaming(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

}
