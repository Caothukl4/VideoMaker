package com.slideshow.video;

import java.util.LinkedList;
import java.util.List;

import com.slideshow.video.model.PhotoData;
import com.slideshow.video.model.PhotoSource;
import com.slideshow.video.render.MovieRenderer;
import com.slideshow.video.segment.MovieSegment;
import com.slideshow.video.util._MLog;


public class PhotoMovie<T> {
    private static final String TAG = "PhotoMovie";
    private final PhotoSource prewedding_mPhotoSource;
    private final List<MovieSegment<T>> prewedding_mMovieSegments = new LinkedList<MovieSegment<T>>();
    private final prewedding_SegmentPicker<T> prewedding_mSegmentPicker;
    private final PhotoAllocator prewedding_mPhotoAllocator;

    private int prewedding_mMovieDuration;

    private MovieRenderer prewedding_mMovieRenderer;

    public PhotoMovie(PhotoSource photoSource, List<MovieSegment<T>> movieSegments) {
        prewedding_mPhotoSource = photoSource;
        prewedding_mMovieSegments.addAll(movieSegments);
        prewedding_mPhotoAllocator = new PhotoAllocator();
        prewedding_reAllocPhoto();

        prewedding_calcuDuration();

        prewedding_mSegmentPicker = new prewedding_SegmentPicker<T>(this);
    }


    protected void prewedding_reAllocPhoto() {
        prewedding_mPhotoAllocator.prewedding_allocatePhoto();
    }

    public void setMovieRenderer(MovieRenderer movieRenderer) {
        prewedding_mMovieRenderer = movieRenderer;
    }

    public List<MovieSegment<T>> prewedding_getMovieSegments() {
        return prewedding_mMovieSegments;
    }

    public int prewedding_getDuration() {
        return prewedding_mMovieDuration;
    }

    public int prewedding_calcuDuration() {
        int duration = 0;
        for (MovieSegment<T> segment : prewedding_mMovieSegments) {
            segment.setPhotoMovie(this);
            duration += segment.getDuration();
        }
        prewedding_mMovieDuration = duration;
        return prewedding_mMovieDuration;
    }

    public PhotoSource getPhotoSource() {
        return prewedding_mPhotoSource;
    }

    public void updateProgress(int elapsedTime) {
        if (prewedding_mMovieRenderer != null) {
            prewedding_mMovieRenderer.drawFrame(elapsedTime);
        }
    }



    public prewedding_SegmentPicker getSegmentPicker() {
        return prewedding_mSegmentPicker;
    }

    protected MovieRenderer getMovieRender() {
        return prewedding_mMovieRenderer;
    }

    public static class prewedding_SegmentPicker<T> {

        private MovieSegment<T> prewedding_mNextSegment;

        private MovieSegment<T> prewedding_mCurSegment;

        private final List<MovieSegment<T>> prewedding_mMovieSegments;
        private final PhotoMovie<T> prewedding_mPhotoMovie;

        public prewedding_SegmentPicker(PhotoMovie<T> photoMovie) {
            prewedding_mMovieSegments = photoMovie.prewedding_getMovieSegments();
            prewedding_mPhotoMovie = photoMovie;
        }


        public MovieSegment pickCurrentSegment(int elapsedTime) {
            if (prewedding_mMovieSegments == null || prewedding_mMovieSegments.size() == 0) {
                return null;
            }
            if (elapsedTime == 0) {
                prewedding_mCurSegment = null;
                prewedding_mNextSegment = null;
            }
            MovieSegment<T> segment = prewedding_getCurrentSegment(elapsedTime);

            if (segment != prewedding_mCurSegment) {
                if (prewedding_mCurSegment != null) {
                    prewedding_mCurSegment.prewedding_onSegmentEnd();
                    prewedding_mCurSegment.release();
                }
                prewedding_mCurSegment = segment;
                _MLog.i(TAG, "pick segment " + ":" + segment.toString());
            }

            MovieSegment<T> nextSegment = getNextSegment(elapsedTime);
            if (nextSegment != prewedding_mNextSegment) {
                _MLog.i(TAG, "onPrepare next segment " + ":" + nextSegment.toString());
                nextSegment.prepare();
                prewedding_mNextSegment = nextSegment;
            }
            return segment;
        }

        public MovieSegment<T> prewedding_getCurrentSegment(int elapsedTime) {
            int duration = prewedding_mPhotoMovie.prewedding_getDuration();
            if (duration <= 0) {
                throw new RuntimeException("Segment duration must >0!");
            }
            int size = prewedding_mMovieSegments.size();
            if (elapsedTime >= duration) {
                return prewedding_mMovieSegments.get(size - 1);
            }

            int totalDuration = 0;
            for (MovieSegment<T> segment : prewedding_mMovieSegments) {
                int segmentDuration = segment.getDuration();
                if (elapsedTime >= totalDuration && elapsedTime < totalDuration + segmentDuration) {
                    return segment;
                }
                totalDuration += segmentDuration;
            }
            _MLog.e(TAG, "getCurrentSegment 出错,elapsedTime:" + elapsedTime + " 返回第一个片段");
            return prewedding_mMovieSegments.get(0);
        }

        public MovieSegment<T> getNextSegment(int elapsedTime) {
            int duration = prewedding_mPhotoMovie.prewedding_getDuration();
            int size = prewedding_mMovieSegments.size();
            if (elapsedTime >= duration) {
                return prewedding_mMovieSegments.get(0);
            }
            int totalDuration = 0;
            for (int i = 0; i < size; i++) {
                MovieSegment<T> segment = prewedding_mMovieSegments.get(i);
                int segmentDuration = segment.getDuration();
                if (elapsedTime >= totalDuration && elapsedTime < totalDuration + segmentDuration) {
                    if (i < size - 1) {
                        return prewedding_mMovieSegments.get(i + 1);
                    } else {
                        return prewedding_mMovieSegments.get(0);
                    }
                }
                totalDuration += segmentDuration;
            }
            _MLog.e(TAG, "getNextSegment 出错,elapsedTime:" + elapsedTime + " 返回第一个片段");
            return prewedding_mMovieSegments.get(0);
        }

        public MovieSegment<T> getLastSegment() {
            return prewedding_mMovieSegments.get(prewedding_mMovieSegments.size() - 1);
        }

        public float prewedding_getSegmentProgress(MovieSegment<T> movieSegment, int elapsedTime) {
            float rtn = 0;
            int duration = 0;
            for (MovieSegment<T> segment : prewedding_mMovieSegments) {
                if (segment == movieSegment) {
                    rtn = (elapsedTime - duration) / (float) segment.getDuration();
                    rtn = rtn > 1 ? 1 : rtn;
                    break;
                } else {
                    duration += segment.getDuration();
                }
            }
            rtn = rtn >= 0 && rtn <= 1 ? rtn : 0;
            return rtn;
        }

        public MovieSegment<T> prewedding_getPreSegment(MovieSegment<T> movieSegment) {
            int i = prewedding_mMovieSegments.indexOf(movieSegment);
            MovieSegment<T> preSegment = null;
            if (i > 0) {
                preSegment = prewedding_mMovieSegments.get(i - 1);
            } else if (i == 0) {
                preSegment = prewedding_mMovieSegments.get(prewedding_mMovieSegments.size() - 1);
            }
            return preSegment != null && preSegment != movieSegment ? preSegment : null;
        }
    }

    protected class PhotoAllocator {
        public void prewedding_allocatePhoto() {
            if (prewedding_mPhotoSource == null || prewedding_mPhotoSource.size() == 0 || prewedding_mMovieSegments.size() == 0) {
                return;
            }
            int index = 0;
            for (MovieSegment<T> segment : prewedding_mMovieSegments) {
                int required = segment.getRequiredPhotoNum();
                List<PhotoData> photoDatas = new LinkedList<PhotoData>();
                while (required > 0) {
                    if (index >= prewedding_mPhotoSource.size()) {
                        index = 0;
                    }
                    photoDatas.add(prewedding_mPhotoSource.get(index));
                    --required;
                    ++index;
                }
                segment.allocPhotos(photoDatas);
            }
        }
    }
}