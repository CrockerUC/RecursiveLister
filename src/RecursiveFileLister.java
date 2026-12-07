import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

public class RecursiveFileLister
{
    public static void listFiles(Path directory, StringBuilder output, int depth)
    {
        if (!Files.isDirectory(directory))
        {
            return;
        }

        String indentation = "    ".repeat(depth);

        output.append(indentation).append("[").append(directory.getFileName()).append("]").append("\n");

        try (Stream<Path> paths = Files.list(directory))
        {
            java.util.Iterator<Path> iterator = paths.iterator();

            while (iterator.hasNext())
            {
                Path path = iterator.next();

                if (Files.isDirectory(path))
                {
                    listFiles(path, output, depth + 1);
                }
                else
                {
                    output.append("    ".repeat(depth + 1)).append(path.getFileName()).append("\n");
                }
            }
        }
        catch (IOException e)
        {
            output.append(indentation).append("Error accessing directory: ").append(e.getMessage()).append("\n");
        }
    }
}