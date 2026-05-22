package gtrd.nb.lpnu.lab9.workflow;

import gtrd.nb.lpnu.common.io.ConsoleIo;
import gtrd.nb.lpnu.lab9.physics.FormulaCatalog;
import gtrd.nb.lpnu.lab9.physics.FormulaKey;

import java.io.IOException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Objects;

public final class CommandProcessor {

    private final ConsoleIo io;
    private final FormulaCatalog catalog;

    public CommandProcessor(ConsoleIo io, FormulaCatalog catalog) {
        this.io = Objects.requireNonNull(io, "io");
        this.catalog = Objects.requireNonNull(catalog, "catalog");
    }

    public void run() throws IOException {
        io.line("STDIN mode");

        while (true) {
            var line = io.readLine();
            if (line.isEmpty()) {
                io.line("done");
                return;
            }
            if (process(line.orElseThrow())) {
                return;
            }
        }
    }

    private boolean process(String rawLine) {
        var line = rawLine.strip();
        if (line.isEmpty() || line.startsWith("#")) {
            return false;
        }

        var tokens = line.split("\\s+");
        var command = Command.fromToken(tokens[0]);

        switch (command) {
            case CALCULATE -> calculate(tokens);
            case END -> {
                io.line("done");
                return true;
            }
        }

        return false;
    }

    private void calculate(String[] tokens) {
        if (tokens.length < 3) {
            throw new IllegalArgumentException("Очікується: CALCULATE <FORMULA_KEY> name=value ...");
        }

        var key = FormulaKey.fromToken(tokens[1]);
        var values = new HashMap<String, Double>();

        for (var index = 2; index < tokens.length; index++) {
            var parts = tokens[index].split("=", 2);
            if (parts.length != 2) {
                throw new IllegalArgumentException("Аргумент має формат name=value: " + tokens[index]);
            }
            values.put(parts[0], Double.parseDouble(parts[1]));
        }

        var result = catalog.calculate(key, values);
        io.line("formula=" + result.formula().key());
        io.line("title=" + result.formula().title());
        io.format(Locale.ROOT, "result.value=%.6f%n", result.value());
        io.line("result.unit=" + result.formula().resultUnit());
        io.line("result.text=" + result.text());
    }

    private enum Command {
        CALCULATE,
        END;

        static Command fromToken(String token) {
            return valueOf(token.toUpperCase(Locale.ROOT));
        }
    }
}
