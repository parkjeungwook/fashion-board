package com.fashion;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.view.RedirectView;

@Controller
public class BoardController {
    private static final List<String> CATEGORIES = List.of("데일리", "스트리트", "미니멀", "포멀");
    private final ConcurrentSkipListMap<Long, Post> posts = new ConcurrentSkipListMap<>();
    private final AtomicLong nextId = new AtomicLong();

    public BoardController() {
        addPost("화이트 셔츠에 데님으로 가볍게", "데일리", "흰 셔츠에 스트레이트 데님을 입었어요. 갈색 벨트로 포인트를 줬습니다.");
        addPost("회색과 검정 두 가지로 만든 출근 코디", "미니멀", "회색 니트와 검정 슬랙스를 맞추고 로퍼로 마무리했어요.");
    }

    @GetMapping({"/", "/board", "/board/"})
    public String list(Model model) {
        model.addAttribute("posts", new ArrayList<>(posts.descendingMap().values()));
        return "list";
    }

    @GetMapping("/board/{id}")
    public String detail(@PathVariable String id, Model model) {
        Post post;
        try {
            post = posts.get(Long.parseLong(id));
        } catch (NumberFormatException exception) {
            post = null;
        }
        if (post == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "게시글을 찾을 수 없습니다.");
        }
        model.addAttribute("post", post);
        return "detail";
    }

    @GetMapping("/board/new")
    public String form(Model model) {
        model.addAttribute("categories", CATEGORIES);
        return "form";
    }

    @PostMapping("/board/new")
    public ModelAndView create(
            @RequestParam(defaultValue = "") String title,
            @RequestParam(defaultValue = "") String category,
            @RequestParam(defaultValue = "") String body) {
        if (title.isBlank() || title.length() > 80 || !CATEGORIES.contains(category)
                || body.isBlank() || body.length() > 3000) {
            ModelAndView form = new ModelAndView("form");
            form.setStatus(HttpStatus.BAD_REQUEST);
            form.addObject("categories", CATEGORIES);
            form.addObject("title", title);
            form.addObject("category", category);
            form.addObject("body", body);
            form.addObject("error", "카테고리를 선택하고 제목(80자 이내)과 내용(3,000자 이내)을 입력해 주세요.");
            return form;
        }
        long id = addPost(title.strip(), category, body.strip());
        RedirectView redirect = new RedirectView("/board/" + id, true);
        redirect.setStatusCode(HttpStatus.SEE_OTHER);
        return new ModelAndView(redirect);
    }

    private long addPost(String title, String category, String body) {
        long id = nextId.incrementAndGet();
        posts.put(id, new Post(id, title, category, body));
        return id;
    }

    public record Post(long id, String title, String category, String body) {}
}
