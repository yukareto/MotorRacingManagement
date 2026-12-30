package com.example.racing;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

/** race テーブルの読み書き。実装はSpringが自動で作る */
public interface RaceRepository extends JpaRepository<Race, Long> {

    /** 開催日の早い順にすべて取得する(メソッド名からSQLが作られる) */
    List<Race> findAllByOrderByStartDateAsc();
}
