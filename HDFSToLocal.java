
import java.io.IOException;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.FileSystem;
import org.apache.hadoop.fs.Path;

public class HDFSToLocal {

    public static void main(String[] args) throws IOException {

        // HDFS source file
        String hdfsSrc = "/csd-a/6741/input.txt";

        // Windows local destination
        String localDest = "C:\\hadoop\\6741\\downloaded.txt";

        // Hadoop configuration
        Configuration conf = new Configuration();

        conf.set("fs.defaultFS", "hdfs://localhost:9000");

        // Connect to HDFS
        FileSystem fs = FileSystem.get(conf);

        // Source and destination paths
        Path hdfsPath = new Path(hdfsSrc);
        Path localPath = new Path(localDest);

        // Copy file from HDFS to local system
        fs.copyToLocalFile(hdfsPath, localPath);

        System.out.println("File copied successfully from HDFS to Windows!");

        fs.close();
    }
}
