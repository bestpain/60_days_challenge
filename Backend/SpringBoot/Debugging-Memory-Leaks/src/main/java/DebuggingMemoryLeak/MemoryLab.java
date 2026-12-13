package DebuggingMemoryLeak;

public class MemoryLab {

    private static volatile Object sink;

    public static void main(String[] args) {
        System.out.println("Memory Lab Started");

        while (true){
            try {

                for (int i = 0; i < 100_000; i++) {
                    byte[] data = new byte[1024];


                    // Make the allocation observable
                    data[0] = (byte) i;

                    // Previous object becomes unreachable
                    sink = data;
                }

                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
