package com.slideshow.video.segment.strategy;

import java.util.List;

import com.slideshow.video.PhotoMovie;
import com.slideshow.video.model.PhotoData;
import com.slideshow.video.segment.MovieSegment;


public interface RetryStrategy {
    List<PhotoData> getAvailableData(PhotoMovie photoMovie, MovieSegment movieSegment);
}
