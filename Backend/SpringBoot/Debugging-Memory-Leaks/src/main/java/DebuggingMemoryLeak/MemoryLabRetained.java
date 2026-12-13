package DebuggingMemoryLeak;

import java.util.ArrayList;
import java.util.List;

public class MemoryLabRetained {
    private static final List<byte[]> retained = new ArrayList<>();

    public static void main(String[] args) throws Exception {

        System.out.println("Memory Lab Started");

        while (true) {

            for (int i = 0; i < 100; i++) {

                byte[] data = new byte[4096];

                data[0] = (byte) i;

                retained.add(data);
            }

            Thread.sleep(100);
        }
    }
}
