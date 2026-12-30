package com.example.racing;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/** 入力画面の値を受け取り、入力チェックをする */
public class RaceForm {

    @NotNull(message = "カテゴリーを選んでください")
    private Category category;

    @NotNull(message = "シーズンを入力してください")
    @Min(value = 1950, message = "1950以上で入力してください")
    @Max(value = 2100, message = "2100以下で入力してください")
    private Integer season;

    @NotBlank(message = "大会名を入力してください")
    @Size(max = 100, message = "100文字以内で入力してください")
    private String name;

    @NotBlank(message = "開催地を入力してください")
    @Size(max = 100, message = "100文字以内で入力してください")
    private String venue;

    @NotNull(message = "開始日を入力してください")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate startDate;

    @NotNull(message = "終了日を入力してください")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate endDate;

    @AssertTrue(message = "終了日は開始日以降にしてください")
    public boolean isPeriodValid() {
        return startDate == null || endDate == null || !endDate.isBefore(startDate);
    }

    public Race toRace() {
        return new Race(category, season, name, venue, startDate, endDate);
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public Integer getSeason() {
        return season;
    }

    public void setSeason(Integer season) {
        this.season = season;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getVenue() {
        return venue;
    }

    public void setVenue(String venue) {
        this.venue = venue;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }
}
