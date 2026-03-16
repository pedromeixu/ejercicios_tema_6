package com.example.platilla.Service.video;

import java.util.List;
import com.example.platilla.Model.video.Video;

public interface VideoService {
    List<Video> getVideosByCurso(Long cursoId);

    Video getVideoById(Long id);

    void guardarVideo(Video video);

    void eliminarVideo(Long id);
}