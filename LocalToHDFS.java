
import java.io.IOException;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.FileSystem;
import org.apache.hadoop.fs.Path;

public class LocalToHDFS {

    public static void main(String[] args) throws IOException {

        // Windows local file path
        String localsrc = "C:\\hadoop\\6741\\input.txt";

        // HDFS destination path
        String hdfsdest = "/csd-a/6741";

        // Hadoop configuration
        Configuration conf = new Configuration();

        conf.set("fs.defaultFS", "hdfs://localhost:9000");

        // Connect to HDFS
        FileSystem fs = FileSystem.get(conf);

        // Create source and destination paths
        Path localPath = new Path(localsrc);
        Path hdfsPath = new Path(hdfsdest);

        // Copy local file to HDFS
        fs.copyFromLocalFile(localPath, hdfsPath);

        System.out.println("File copied successfully from Windows to HDFS!");

        fs.close();
    }
}
