package com.example.platilla.Service.video;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.platilla.Model.video.Video;
import com.example.platilla.Repository.video.VideoRepository;

@Service
public class VideoServiceImpl implements VideoService {
    @Autowired
    private VideoRepository videoRepository;

    @Override
    public List<Video> getVideosByCurso(Long cursoId) {
        return videoRepository.findByCursoId(cursoId);
    }

    @Override
    public Video getVideoById(Long id) {
        return videoRepository.findById(id).orElse(null);
    }

    @Override
    public void guardarVideo(Video video) {
        videoRepository.save(video);
    }

    @Override
    public void eliminarVideo(Long id) {
        videoRepository.deleteById(id);
    }
}