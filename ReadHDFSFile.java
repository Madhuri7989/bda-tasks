
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.FileSystem;
import org.apache.hadoop.fs.Path;

public class ReadHDFSFile {

    public static void main(String[] args) throws IOException {

        Configuration conf = new Configuration();

        conf.set("fs.defaultFS", "hdfs://localhost:9000");

        FileSystem fs = FileSystem.get(conf);

        // Actual HDFS file location
        Path path = new Path("/csd-a/6741/sample1.txt");

        BufferedReader br = new BufferedReader(
            new InputStreamReader(fs.open(path))
        );

        String line;

        System.out.println("Contents of HDFS file:");

        while ((line = br.readLine()) != null) {
            System.out.println(line);
        }

        br.close();
        fs.close();
    }
}
