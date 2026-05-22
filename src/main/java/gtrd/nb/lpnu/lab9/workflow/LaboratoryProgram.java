package gtrd.nb.lpnu.lab9.workflow;

import gtrd.nb.lpnu.common.io.ConsoleIo;
import gtrd.nb.lpnu.lab9.physics.FormulaCatalog;
import gtrd.nb.lpnu.lab9.physics.FormulaKey;
import gtrd.nb.lpnu.lab9.webui.WebServer;

import java.io.IOException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Objects;

public final class LaboratoryProgram {

    private final ConsoleIo io;
    private final FormulaCatalog catalog;

    public LaboratoryProgram(ConsoleIo io) {
        this.io = Objects.requireNonNull(io, "io");
        this.catalog = new FormulaCatalog();
    }

    public void runServer(int port) {
        new WebServer(catalog).start(port);
    }

    public void runCommandScenario() throws IOException {
        new CommandProcessor(io, catalog).run();
    }

    public void runCalculationScenario(String[] args) {
        if (args.length < 3) {
            throw new IllegalArgumentException("Usage: calculate <FORMULA_KEY> name=value ...");
        }

        var key = FormulaKey.fromToken(args[1]);
        var values = new HashMap<String, Double>();

        for (var index = 2; index < args.length; index++) {
            var parts = args[index].split("=", 2);
            if (parts.length != 2) {
                throw new IllegalArgumentException("Argument must have name=value format: " + args[index]);
            }
            values.put(parts[0], Double.parseDouble(parts[1]));
        }

        writeResult(key, values);
    }

    void writeResult(FormulaKey key, HashMap<String, Double> values) {
        var result = catalog.calculate(key, values);
        io.line("formula=" + result.formula().key());
        io.line("title=" + result.formula().title());
        io.format(Locale.ROOT, "result.value=%.6f%n", result.value());
        io.line("result.unit=" + result.formula().resultUnit());
        io.line("result.text=" + result.text());
    }
}
