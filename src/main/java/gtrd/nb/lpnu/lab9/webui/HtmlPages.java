package gtrd.nb.lpnu.lab9.webui;

import gtrd.nb.lpnu.lab9.physics.CalculationResult;
import gtrd.nb.lpnu.lab9.physics.FormulaDefinition;
import gtrd.nb.lpnu.lab9.physics.FormulaKey;

import java.util.List;
import java.util.Objects;

public final class HtmlPages {

    private HtmlPages() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static String index(List<FormulaDefinition> formulas, FormulaDefinition selected) {
        Objects.requireNonNull(formulas, "formulas");
        Objects.requireNonNull(selected, "selected");

        return """
                <!doctype html>
                <html lang="uk" data-theme="light">
                <head>
                    <meta charset="utf-8">
                    <meta name="viewport" content="width=device-width, initial-scale=1">
                    <meta name="color-scheme" content="light dark">
                    <title>ООП · WebUI обчислень</title>
                    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/@picocss/pico@2/css/pico.min.css">
                    <script src="https://cdn.jsdelivr.net/npm/htmx.org@2.0.10/dist/htmx.min.js"></script>
                    <style>
                        .formula-grid { display: grid; grid-template-columns: repeat(auto-fit, minmax(16rem, 1fr)); gap: 1rem; }
                        .muted { opacity: 0.75; }
                        code { white-space: normal; }
                    </style>
                </head>
                <body>
                    <main class="container">
                        <nav>
                            <ul><li><strong>Лабораторна робота · ООП</strong></li></ul>
                            <ul><li><a href="/health">health</a></li></ul>
                        </nav>
                        <header>
                            <h1>Javalin + htmx + Pico CSS</h1>
                            <p>Оберіть формулу, введіть параметри й отримайте результат без перезавантаження сторінки.</p>
                        </header>
                        <article>
                            <label for="variant">Варіант задачі</label>
                            <select id="variant" name="variant" hx-get="/form" hx-target="#calculation-form" hx-trigger="change" hx-include="this">
                                %s
                            </select>
                        </article>
                        <section id="calculation-form">%s</section>
                    </main>
                </body>
                </html>
                """.formatted(options(formulas, selected.key()), form(selected));
    }

    public static String form(FormulaDefinition formula) {
        Objects.requireNonNull(formula, "formula");
        var fields = new StringBuilder();

        for (var parameter : formula.parameters()) {
            fields.append("""
                    <label>
                        %s <small class="muted">%s</small>
                        <input type="number" step="any" name="%s" value="%s" required>
                    </label>
                    """.formatted(escape(parameter.label()), escape(parameter.unit()), escape(parameter.name()), escape(parameter.defaultValue())));
        }

        return """
                <article>
                    <h2>%s</h2>
                    <p><code>%s</code></p>
                    <form hx-post="/calculate" hx-target="#result" hx-swap="innerHTML">
                        <input type="hidden" name="variant" value="%s">
                        <div class="formula-grid">%s</div>
                        <button type="submit">Обчислити</button>
                    </form>
                    <div id="result"><p class="muted">Результат з'явиться після натискання кнопки.</p></div>
                </article>
                """.formatted(escape(formula.title()), escape(formula.formulaText()), formula.key(), fields);
    }

    public static String result(CalculationResult result) {
        Objects.requireNonNull(result, "result");
        return """
                <article>
                    <header><strong>Результат</strong></header>
                    <p><code>%s</code></p>
                    <p><strong>%s</strong></p>
                </article>
                """.formatted(escape(result.formula().formulaText()), escape(result.text()));
    }

    public static String error(String message) {
        return """
                <article>
                    <header><strong>Помилка</strong></header>
                    <p>%s</p>
                </article>
                """.formatted(escape(message));
    }

    private static String options(List<FormulaDefinition> formulas, FormulaKey selected) {
        var builder = new StringBuilder();

        for (var formula : formulas) {
            var selectedAttribute = formula.key() == selected ? " selected" : "";
            builder.append("""
                    <option value="%s"%s>%s — %s</option>
                    """.formatted(formula.key(), selectedAttribute, formula.key(), escape(formula.title())));
        }

        return builder.toString();
    }

    private static String escape(String value) {
        return Objects.requireNonNull(value, "value")
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;");
    }
}
