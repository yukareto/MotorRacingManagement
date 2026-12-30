package com.example.racing;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.hamcrest.Matchers;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

// テストでは実際のデータを汚さないように、メモリ上のデータベースを使う
@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:test")
@AutoConfigureMockMvc
class MotorRacingManagementApplicationTests {

    @Autowired
    MockMvc mockMvc;

    @Autowired
    RaceRepository raceRepository;

    @BeforeEach
    void clear() {
        raceRepository.deleteAll();
    }

    @Test
    void 登録した日程が一覧に表示される() throws Exception {
        mockMvc.perform(post("/races")
                .param("category", "F1")
                .param("season", "2027")
                .param("name", "テストGP")
                .param("venue", "鈴鹿サーキット")
                .param("startDate", "2027-04-02")
                .param("endDate", "2027-04-04"))
                .andExpect(redirectedUrl("/races"));

        mockMvc.perform(get("/races"))
                .andExpect(status().isOk())
                .andExpect(content().string(Matchers.containsString("テストGP")));
    }

    @Test
    void 終了日が開始日より前なら登録しない() throws Exception {
        mockMvc.perform(post("/races")
                .param("category", "F1")
                .param("season", "2027")
                .param("name", "テストGP")
                .param("venue", "鈴鹿サーキット")
                .param("startDate", "2027-04-04")
                .param("endDate", "2027-04-02"))
                .andExpect(status().isOk())
                .andExpect(model().attributeHasFieldErrors("raceForm", "periodValid"));

        assertThat(raceRepository.count()).isZero();
    }

    @Test
    void 登録画面を開ける() throws Exception {
        mockMvc.perform(get("/races/new"))
                .andExpect(status().isOk())
                .andExpect(content().string(Matchers.containsString("SUPER FORMULA")));
    }
}
