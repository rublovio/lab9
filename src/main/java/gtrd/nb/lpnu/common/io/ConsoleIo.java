package gtrd.nb.lpnu.common.io;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Objects;
import java.util.Optional;

public final class ConsoleIo {

    private final BufferedReader reader;
    private final PrintStream output;

    public ConsoleIo(InputStream input, PrintStream output) {
        this.reader = new BufferedReader(new InputStreamReader(
                Objects.requireNonNull(input, "input"),
                StandardCharsets.UTF_8
        ));
        this.output = Objects.requireNonNull(output, "output");
    }

    public static ConsoleIo system() {
        return new ConsoleIo(System.in, System.out);
    }

    public Optional<String> readLine() throws IOException {
        return Optional.ofNullable(reader.readLine());
    }

    public void line() {
        output.println();
    }

    public void line(String value) {
        output.println(value);
    }

    public void format(Locale locale, String format, Object... arguments) {
        output.printf(locale, format, arguments);
    }
}
