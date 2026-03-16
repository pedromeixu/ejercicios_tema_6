package com.example.platilla.Repository.video;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.platilla.Model.video.Video;

public interface VideoRepository extends JpaRepository<Video, Long> {
    List<Video> findByCursoId(Long cursoId);
}