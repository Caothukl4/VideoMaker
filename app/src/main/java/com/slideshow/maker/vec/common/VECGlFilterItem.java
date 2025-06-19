package com.slideshow.maker.vec.common;

import com.daasuu.mp4compose.filter.GlFilter;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class VECGlFilterItem {

    private int drawableId;
    private GlFilter filter;
    private String name;
    private float value;
    private float value2;
    private List<String> valueTitleList;

    public VECGlFilterItem(int drawableId, GlFilter filter, String name, float value) {
        this.drawableId = drawableId;
        this.filter = filter;
        this.name = name;
        this.value = value;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null) {
            return false;
        }
        VECGlFilterItem that = (VECGlFilterItem) o;
        return name.equalsIgnoreCase(that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(drawableId, filter, name, value);
    }

    public int getDrawableId() {
        return drawableId;
    }

    public void setDrawableId(int drawableId) {
        this.drawableId = drawableId;
    }

    public GlFilter getFilter() {
        return filter;
    }

    public void setFilter(GlFilter filter) {
        this.filter = filter;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public float getValue() {
        return value;
    }

    public void setValue(float value) {
        this.value = value;
    }

    public float getValue2() {
        return value2;
    }

    public void setValue2(float value2) {
        this.value2 = value2;
    }

    public List<String> getValueTitleList() {
        if (valueTitleList == null) {
            valueTitleList = new ArrayList<>();
        }
        return valueTitleList;
    }

    public void setValueTitleList(List<String> valueTitleList) {
        this.valueTitleList = valueTitleList;
    }
}
