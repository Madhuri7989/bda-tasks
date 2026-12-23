
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.FileSystem;
import org.apache.hadoop.fs.Path;

import java.io.IOException;

public class DeleteHDFSFile {

    public static void main(String[] args) {

        try {
            Configuration conf = new Configuration();

            // Connect to HDFS
            FileSystem fs = FileSystem.get(conf);

            // HDFS file path
            Path filePath = new Path("/csd-a/6741/input.txt");

            // Delete the file
            if (fs.exists(filePath)) {
                boolean deleted = fs.delete(filePath, false);

                if (deleted) {
                    System.out.println("File deleted successfully!");
                } else {
                    System.out.println("File deletion failed!");
                }
            } else {
                System.out.println("File does not exist!");
            }

            fs.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
