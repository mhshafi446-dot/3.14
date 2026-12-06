package com.pi.controller;

import com.pi.model.Book;
import com.pi.model.Lesson;
import com.pi.model.Subject;
import com.pi.repo.BookRepository;
import com.pi.repo.LessonRepository;
import com.pi.repo.SubjectRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class MainController {

    private final SubjectRepository subjectRepo;
    private final LessonRepository lessonRepo;
    private final BookRepository bookRepo;

    public MainController(SubjectRepository subjectRepo, LessonRepository lessonRepo, BookRepository bookRepo) {
        this.subjectRepo = subjectRepo;
        this.lessonRepo = lessonRepo;
        this.bookRepo = bookRepo;
        seed();
    }

    private void seed() {
        if (subjectRepo.count() == 0) {
            Subject math = subjectRepo.save(new Subject("Mathematics", "cyan"));
            Subject physics = subjectRepo.save(new Subject("Physics", "violet"));
            subjectRepo.save(new Subject("Chemistry", "gold"));

            lessonRepo.save(new Lesson("Limits and Continuity", "https://www.youtube.com/watch?v=dQw4w9WgXcQ", "Core calculus lesson.", math.getId()));
            lessonRepo.save(new Lesson("Newton's Laws", "https://www.youtube.com/watch?v=dQw4w9WgXcQ", "Mechanics starter.", physics.getId()));

            bookRepo.save(new Book("General Mathematics", "Personal book library entry"));
        }
    }

    @GetMapping("/")
    public String home() { return "index"; }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("subjects", subjectRepo.findAll());
        model.addAttribute("lessons", lessonRepo.findAll());
        model.addAttribute("books", bookRepo.findAll());
        model.addAttribute("studyTime", "12h 40m");
        model.addAttribute("todayTime", "1h 25m");
        return "dashboard";
    }

    @GetMapping("/subjects")
    public String subjects(Model model) {
        model.addAttribute("subjects", subjectRepo.findAll());
        return "subjects";
    }

    @PostMapping("/subjects/add")
    public String addSubject(@RequestParam String name, @RequestParam(defaultValue = "blue") String color) {
        subjectRepo.save(new Subject(name, color));
        return "redirect:/subjects";
    }

    @PostMapping("/subjects/delete/{id}")
    public String deleteSubject(@PathVariable Long id) {
        subjectRepo.deleteById(id);
        return "redirect:/subjects";
    }

    @GetMapping("/lesson/{id}")
    public String lesson(@PathVariable Long id, Model model) {
        model.addAttribute("lesson", lessonRepo.findById(id).orElse(null));
        model.addAttribute("subjects", subjectRepo.findAll());
        return "lesson";
    }

    @PostMapping("/lessons/add")
    public String addLesson(@RequestParam String title,
                            @RequestParam String youtubeUrl,
                            @RequestParam String notes,
                            @RequestParam Long subjectId) {
        lessonRepo.save(new Lesson(title, youtubeUrl, notes, subjectId));
        return "redirect:/dashboard";
    }

    @GetMapping("/books")
    public String books(Model model) {
        model.addAttribute("books", bookRepo.findAll());
        return "books";
    }

    @PostMapping("/books/add")
    public String addBook(@RequestParam String title, @RequestParam String description) {
        bookRepo.save(new Book(title, description));
        return "redirect:/books";
    }
}
