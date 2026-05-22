package gtrd.nb.lpnu.lab9.webui;

import gtrd.nb.lpnu.lab9.physics.FormulaCatalog;
import gtrd.nb.lpnu.lab9.physics.FormulaKey;
import io.javalin.Javalin;

import java.util.HashMap;
import java.util.Locale;
import java.util.Objects;

public final class WebServer {

    private final FormulaCatalog catalog;

    public WebServer(FormulaCatalog catalog) {
        this.catalog = Objects.requireNonNull(catalog, "catalog");
    }

    public void start(int port) {
        var app = Javalin.create(config -> {
            config.routes.get("/health", context -> context.result("ok"));

            config.routes.get("/", context -> {
                context.contentType("text/html; charset=utf-8");
                var selected = catalog.get(FormulaKey.OHMS_LAW);
                context.html(HtmlPages.index(catalog.all(), selected));
            });

            config.routes.get("/form", context -> {
                context.contentType("text/html; charset=utf-8");
                var key = FormulaKey.fromToken(context.queryParam("variant"));
                context.html(HtmlPages.form(catalog.get(key)));
            });

            config.routes.post("/calculate", context -> {
                context.contentType("text/html; charset=utf-8");

                try {
                    var key = FormulaKey.fromToken(context.formParam("variant"));
                    var formula = catalog.get(key);
                    var values = new HashMap<String, Double>();

                    for (var parameter : formula.parameters()) {
                        var raw = context.formParam(parameter.name());

                        if (raw == null || raw.isBlank()) {
                            throw new IllegalArgumentException("Не задано параметр: " + parameter.name());
                        }

                        values.put(parameter.name(), Double.parseDouble(raw));
                    }

                    context.html(HtmlPages.result(catalog.calculate(key, values)));
                } catch (RuntimeException exception) {
                    context.status(400).html(HtmlPages.error(exception.getMessage()));
                }
            });
        });

        app.start(port);
        System.out.printf(Locale.ROOT, "server.started.port=%d%n", port);
    }
}
