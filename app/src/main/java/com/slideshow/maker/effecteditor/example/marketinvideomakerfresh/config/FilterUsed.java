package com.slideshow.maker.effecteditor.example.marketinvideomakerfresh.config;
import java.util.ArrayList;
import java.util.List;
public class FilterUsed {
    int filterType;
    long timeEnd;
    long timeStart;

    public FilterUsed(int i, long j, long j2) {
        this.filterType = i;
        this.timeStart = j;
        this.timeEnd = j2;
    }

    public static List<FilterUsed> useSampleFilter() {
        ArrayList arrayList = new ArrayList();
        int i = 1;
        for (long j = 0; j < 40; j += 3) {
            arrayList.add(new FilterUsed(i, j * 1000, (1 + j) * 2000));
            i++;
        }
        return arrayList;
    }

    public int getFilterType() {
        return this.filterType;
    }

    public void setFilterType(int i) {
        this.filterType = i;
    }

    public long getTimeStart() {
        return this.timeStart;
    }

    public void setTimeStart(long j) {
        this.timeStart = j;
    }

    public long getTimeEnd() {
        return this.timeEnd;
    }

    public void setTimeEnd(long j) {
        this.timeEnd = j;
    }
}
