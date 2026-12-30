package com.example.racing;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.validation.Valid;

/** ブラウザからのアクセスを受け付けて、表示する画面を決める */
@Controller
public class RaceController {

    private final RaceRepository raceRepository;

    public RaceController(RaceRepository raceRepository) {
        this.raceRepository = raceRepository;
    }

    /** すべての画面で使えるカテゴリーの選択肢 */
    @ModelAttribute("categories")
    public Category[] categories() {
        return Category.values();
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/races";
    }

    /** 日程の一覧 */
    @GetMapping("/races")
    public String list(Model model) {
        model.addAttribute("races", raceRepository.findAllByOrderByStartDateAsc());
        return "races/list";
    }

    /** 登録画面の表示 */
    @GetMapping("/races/new")
    public String newRace(Model model) {
        model.addAttribute("raceForm", new RaceForm());
        return "races/form";
    }

    /** 登録の実行 */
    @PostMapping("/races")
    public String create(@Valid @ModelAttribute("raceForm") RaceForm raceForm, BindingResult result) {
        if (result.hasErrors()) {
            return "races/form";
        }
        raceRepository.save(raceForm.toRace());
        return "redirect:/races";
    }
}
