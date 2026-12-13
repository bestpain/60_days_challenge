package DebuggingMemoryLeak;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DebuggingMemoryLeak {
    public static void main(String[] args) {
        SpringApplication.run(DebuggingMemoryLeak.class, args);
    }
}


// -Xmx256m
// jps - finds Java process
// jcmd <PID> GC.heap_info  - inspect JVM heap size/metaspace size/region size/young size
// jcmd <PID> GC.class_histogram - inspect objects currently alive - their size in bytes - ranking
// jcmd 24364 GC.run -  manually trigger GC - users goes from young to survivor to old