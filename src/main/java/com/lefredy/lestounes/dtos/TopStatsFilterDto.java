package com.lefredy.lestounes.dtos;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

public class TopStatsFilterDto {
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    Date beforeDate;
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    Date afterDate;
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    Date atDate;
    @Min(0)
    @Max(Integer.MAX_VALUE)
    Integer page = 0;
    @Max(1000)
    @Min(1)
    Integer pageNbLimit = 100;

    public Date getBeforeDate() {
        return beforeDate;
    }

    public void setBeforeDate(Date beforeDate) {
        this.beforeDate = beforeDate;
    }

    public Date getAfterDate() {
        return afterDate;
    }

    public void setAfterDate(Date afterDate) {
        this.afterDate = afterDate;
    }

    public Date getAtDate() {
        return atDate;
    }

    public void setAtDate(Date atDate) {
        this.atDate = atDate;
    }

    public Integer getPage() {
        return page;
    }

    public void setPage(Integer page) {
        this.page = page;
    }

    public Integer getPageNbLimit() {
        return pageNbLimit;
    }

    public void setPageNbLimit(Integer pageNbLimit) {
        this.pageNbLimit = pageNbLimit;
    }
}
