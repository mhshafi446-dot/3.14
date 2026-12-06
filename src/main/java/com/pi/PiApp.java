package com.pi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@SpringBootApplication
@Controller
public class PiApp {

    public static void main(String[] args) {
        SpringApplication.run(PiApp.class, args);
    }

    @GetMapping("/")
    @ResponseBody
    public String home() {
        return page("3.1416",
                hero("3.1416", "Personal Learning Platform",
                        "A premium academic workspace for lessons, notes, books, graphing, calculator, and study tracking.",
                        "/dashboard", "Enter Dashboard"));
    }

    @GetMapping("/dashboard")
    @ResponseBody
    public String dashboard() {
        return page("Dashboard | 3.1416",
                nav() +
                "<main class='wrap'>" +
                statsCard("Total Study Time", "12h 40m", "Overall progress across all subjects") +
                statsCard("Today", "1h 25m", "Active study session time") +
                statsCard("Lessons", "24", "Completed and in progress") +
                statsCard("Books", "8", "Personal academic library") +
                section("Recent Lessons",
                        row("Limits and Continuity", "Mathematics", "/lesson") +
                        row("Newton's Laws", "Physics", "/lesson") +
                        row("Acids and Bases", "Chemistry", "/lesson")) +
                section("Subjects",
                        chips("Mathematics", "Physics", "Chemistry", "Languages", "Other")) +
                section("World Clock", "<div class='clock' id='msk'></div>") +
                "</main>" +
                script());
    }

    @GetMapping("/subjects")
    @ResponseBody
    public String subjects() {
        return page("Subjects | 3.1416",
                nav() +
                "<main class='wrap'>" +
                panel("Add Subject",
                        form("Subject name", "Color theme", "Add Subject")) +
                grid(
                        card("Mathematics", "cyan", "Topic-based learning area"),
                        card("Physics", "violet", "Mechanics, fields, waves"),
                        card("Chemistry", "gold", "Reactions and structure")
                ) +
                "</main>" +
                script());
    }

    @GetMapping("/lesson")
    @ResponseBody
    public String lesson() {
        return page("Lesson | 3.1416",
                nav() +
                "<main class='wrap'>" +
                panel("Lesson Workspace",
                        "<h2 class='title'>Limits and Continuity</h2>" +
                        "<p class='muted'>Subject: Mathematics • Topic: Calculus • Status: In progress</p>" +
                        "<div class='video'><iframe src='https://www.youtube.com/embed/dQw4w9WgXcQ' allowfullscreen></iframe></div>" +
                        "<h3>Notes</h3>" +
                        "<textarea rows='8'>Write lesson notes here...</textarea>" +
                        "<div class='btnrow'><a class='btn' href='/dashboard'>Save Notes</a><a class='btn ghost' href='/books'>Attach PDF</a></div>"
                ) +
                "</main>" +
                script());
    }

    @GetMapping("/books")
    @ResponseBody
    public String books() {
        return page("Books | 3.1416",
                nav() +
                "<main class='wrap'>" +
                panel("Book Library",
                        form("Book title", "Description", "Add Book")) +
                grid(
                        card("General Mathematics", "pdf", "Functions, algebra, calculus"),
                        card("Physics Notes", "pdf", "Mechanics and modern physics"),
                        card("Language Study", "pdf", "Grammar and vocabulary")
                ) +
                "</main>" +
                script());
    }

    @GetMapping("/graphing")
    @ResponseBody
    public String graphing() {
        return page("Graphing Lab | 3.1416",
                nav() +
                "<main class='wrap'>" +
                panel("Mathematics Graphing Laboratory",
                        "<div class='graphbox'>Graphing area placeholder</div>" +
                        "<p class='muted'>Embed Desmos here later for live plotting.</p>") +
                "</main>" +
                script());
    }

    @GetMapping("/calculator")
    @ResponseBody
    public String calculator() {
        return page("Scientific Calculator | 3.1416",
                nav() +
                "<main class='wrap'>" +
                panel("Scientific Calculator",
                        "<div class='calc'>" +
                        btn("7") + btn("8") + btn("9") + btn("÷") +
                        btn("4") + btn("5") + btn("6") + btn("×") +
                        btn("1") + btn("2") + btn("3") + btn("−") +
                        btn("0") + btn(".") + btn("=") + btn("+") +
                        "</div>") +
                "</main>" +
                script());
    }

    private String page(String title, String body) {
        return """
        <!doctype html>
        <html lang="en">
        <head>
            <meta charset="UTF-8">
            <meta name="viewport" content="width=device-width, initial-scale=1.0">
            <title>%s</title>
            <style>
                :root{
                    --bg:#050816; --panel:rgba(14,19,39,.78); --line:rgba(255,255,255,.08);
                    --text:#edf3ff; --muted:#9aa7c7; --accent:#7c5cff; --accent2:#00d4ff;
                }
                *{box-sizing:border-box;font-family:Inter,system-ui,sans-serif}
                body{
                    margin:0;color:var(--text);min-height:100vh;
                    background:
                        radial-gradient(circle at top left, rgba(124,92,255,.22), transparent 30%%),
                        radial-gradient(circle at bottom right, rgba(0,212,255,.18), transparent 25%%),
                        linear-gradient(135deg,#04050c,#071022 55%%,#03040a);
                }
                a{text-decoration:none;color:inherit}
                .nav{
                    display:flex;justify-content:space-between;align-items:center;gap:18px;
                    padding:18px 28px;position:sticky;top:0;backdrop-filter:blur(16px);
                    background:rgba(4,8,22,.55);border-bottom:1px solid var(--line);z-index:10;
                }
                .brand{font-weight:900;letter-spacing:.18em;text-transform:uppercase}
                .links a{margin-left:16px;color:var(--muted)}
                .wrap{max-width:1200px;margin:0 auto;padding:28px}
                .hero{max-width:900px;margin:12vh auto;text-align:center;padding:40px}
                h1,h2,h3,p{margin-top:0}
                p{color:var(--muted);line-height:1.6}
                .grid{display:grid;grid-template-columns:repeat(auto-fit,minmax(230px,1fr));gap:18px}
                .card,.panel{
                    background:var(--panel);border:1px solid var(--line);border-radius:20px;
                    padding:22px;box-shadow:0 20px 50px rgba(0,0,0,.24)
                }
                .card{transition:.25s transform,.25s border-color}
                .card:hover{transform:translateY(-4px);border-color:rgba(124,92,255,.5)}
                .stats{display:grid;grid-template-columns:repeat(auto-fit,minmax(220px,1fr));gap:18px;margin-bottom:18px}
                .accent{background:linear-gradient(135deg,rgba(124,92,255,.28),rgba(0,212,255,.14))}
                .btn,.ghost{
                    display:inline-block;border:none;border-radius:14px;padding:12px 18px;cursor:pointer;
                    font-weight:700;margin-top:12px
                }
                .btn{background:linear-gradient(135deg,var(--accent),var(--accent2));color:white}
                .ghost{background:#17213f}
                .row{display:flex;justify-content:space-between;align-items:center;padding:12px 0;border-bottom:1px solid var(--line)}
                .muted{color:var(--muted)}
                .chips{display:flex;flex-wrap:wrap;gap:10px}
                .chip{
                    padding:10px 14px;border-radius:999px;background:rgba(255,255,255,.06);
                    border:1px solid var(--line)
                }
                .form{display:grid;grid-template-columns:1fr 1fr auto;gap:12px}
                input,textarea{
                    width:100%;background:#091126;color:var(--text);border:1px solid var(--line);
                    border-radius:14px;padding:14px;outline:none
                }
                .video{margin:16px 0;border-radius:18px;overflow:hidden;border:1px solid var(--line);aspect-ratio:16/9}
                .video iframe{width:100%;height:100%;border:0}
                .clock,.graphbox{
                    padding:18px;border-radius:16px;background:rgba(255,255,255,.05);
                    border:1px solid var(--line);font-size:1.15rem
                }
                .calc{display:grid;grid-template-columns:repeat(4,1fr);gap:10px;max-width:360px}
                .key{
                    padding:16px;border-radius:14px;text-align:center;background:rgba(255,255,255,.06);
                    border:1px solid var(--line);font-weight:700
                }
                .btnrow{display:flex;gap:12px;flex-wrap:wrap}
                .title{font-size:2rem}
                @media (max-width:700px){
                    .nav,.form{display:grid;grid-template-columns:1fr;gap:12px}
                    .links a{margin:0 12px 0 0}
                }
            </style>
        </head>
        <body>
        %s
        <script>
            function moscowTime(){
                const el=document.getElementById('msk');
                if(!el) return;
                el.textContent='Moscow: ' + new Intl.DateTimeFormat('en-GB',{
                    timeZone:'Europe/Moscow', dateStyle:'full', timeStyle:'medium'
                }).format(new Date());
            }
            moscowTime();
            setInterval(moscowTime,1000);
        </script>
        </body>
        </html>
        """.formatted(title, body);
    }

    private String nav() {
        return """
        <nav class="nav">
            <div class="brand">3.1416</div>
            <div class="links">
                <a href="/dashboard">Dashboard</a>
                <a href="/subjects">Subjects</a>
                <a href="/lesson">Lesson</a>
                <a href="/books">Books</a>
                <a href="/graphing">Graphing</a>
                <a href="/calculator">Calculator</a>
            </div>
        </nav>
        """;
    }

    private String hero(String brand, String title, String text, String href, String label) {
        return """
        <div class="hero">
            <div class="brand">%s</div>
            <h1>%s</h1>
            <p>%s</p>
            <a class="btn" href="%s">%s</a>
        </div>
        """.formatted(brand, title, text, href, label);
    }

    private String section(String title, String content) {
        return "<section class='panel' style='margin-bottom:18px'><h2>" + title + "</h2>" + content + "</section>";
    }

    private String panel(String title, String content) {
        return "<div class='panel'><h2>" + title + "</h2>" + content + "</div>";
    }

    private String statsCard(String title, String value, String note) {
        return "<div class='card accent'><h3>" + title + "</h3><h1>" + value + "</h1><p>" + note + "</p></div>";
    }

    private String card(String title, String tag, String desc) {
        return "<div class='card'><h3>" + title + "</h3><p class='muted'>" + tag + "</p><p>" + desc + "</p></div>";
    }

    private String row(String left, String right, String href) {
        return "<div class='row'><div><strong>" + left + "</strong><div class='muted'>" + right + "</div></div><a class='ghost' href='" + href + "'>Open</a></div>";
    }

    private String chips(String... items) {
        StringBuilder sb = new StringBuilder("<div class='chips'>");
        for (String s : items) sb.append("<span class='chip'>").append(s).append("</span>");
        sb.append("</div>");
        return sb.toString();
    }

    private String form(String a, String b, String c) {
        return "<form class='form'><input placeholder='" + a + "'><input placeholder='" + b + "'><button class='btn'>" + c + "</button></form>";
    }

    private String grid(String... cards) {
        StringBuilder sb = new StringBuilder("<div class='grid'>");
        for (String c : cards) sb.append(c);
        sb.append("</div>");
        return sb.toString();
    }

    private String btn(String t) {
        return "<div class='key'>" + t + "</div>";
    }

    private String script() {
        return """
        <script>
            const nav=document.querySelector('.nav');
            if(nav){
              let y=0;
              window.addEventListener('scroll',()=>{
                const p=Math.min(window.scrollY/400,1);
                nav.style.background='rgba(4,8,22,' + (0.55 + p*0.25) + ')';
              });
            }
        </script>
        """;
    }
}
