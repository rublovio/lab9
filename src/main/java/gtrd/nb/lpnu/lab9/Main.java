package gtrd.nb.lpnu.lab9;

import gtrd.nb.lpnu.common.io.ConsoleIo;
import gtrd.nb.lpnu.lab9.workflow.LaboratoryProgram;

import java.io.IOException;
import java.util.List;

public final class Main {

    private Main() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static void main(String[] args) throws IOException {
        var io = ConsoleIo.system();
        var program = new LaboratoryProgram(io);

        if (List.of(args).contains("--stdin")) {
            program.runCommandScenario();
            return;
        }

        if (args.length >= 1 && args[0].equalsIgnoreCase("calculate")) {
            program.runCalculationScenario(args);
            return;
        }

        program.runServer(readPort(args));
    }

    private static int readPort(String[] args) {
        for (var index = 0; index < args.length - 1; index++) {
            if (args[index].equals("--port")) {
                return Integer.parseInt(args[index + 1]);
            }
        }
        return 7070;
    }
}
