package com.slideshow.video.segment.strategy;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

import com.slideshow.video.PhotoMovie;
import com.slideshow.video.model.PhotoData;
import com.slideshow.video.segment.MovieSegment;


public class ReallocStrategy implements RetryStrategy {
    @Override
    public List<PhotoData> getAvailableData(PhotoMovie photoMovie, MovieSegment movieSegment) {
        if (movieSegment == null) {
            return null;
        }
        if (photoMovie == null || photoMovie.getPhotoSource() == null) {
            return movieSegment.getAllocatedPhotos();
        }

        int required = movieSegment.getRequiredPhotoNum();
        List<PhotoData> segmentDatas = new LinkedList<PhotoData>(movieSegment.getAllocatedPhotos());
        for (int i = segmentDatas.size() - 1; i >= 0; i--) {
            PhotoData photoData = segmentDatas.get(i);

            if (photoData.getState() < PhotoData.STATE_LOCAL) {
                segmentDatas.remove(i);
            }
        }

        int need = required - segmentDatas.size();
        List<PhotoData> source = photoMovie.getPhotoSource().getSourceData();
        List<PhotoData> availableList = new ArrayList<PhotoData>();
        for (PhotoData photoData : source) {

            if (photoData.getState() < PhotoData.STATE_LOCAL || segmentDatas.contains(photoData)) {
                continue;
            }
            if (need <= 0) {
                return segmentDatas;
            }
            availableList.add(photoData);
        }

        while(need > 0 && availableList.size()>0){
            int ran = (int) (Math.random() * availableList.size());
            segmentDatas.add(availableList.get(ran));
            need--;
        }


        int size = segmentDatas.size();
        for(int i=0;i<size;i++){
            if(need <=0){
                break;
            }
            PhotoData photoData = segmentDatas.get(i);
            segmentDatas.add(photoData);
            need--;
        }
        return segmentDatas;
    }
}
