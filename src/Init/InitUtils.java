package Init;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import FileUtils.FileUtils;

public class InitUtils {



    public static boolean reqCheck(String caller, String... args) {
        if (Objects.equals(caller, "init")) {
            return args.length >= 2 && args[0] != null && args[1] != null;
        }
        return true;
    }

    public static boolean init(FileUtils fu, String... args) {
        String initString = "init";
        String iniFileContent = "jGit.ver 0";
        String iniFileContentFromFile = "";

        if (!reqCheck(initString, args)) {
            return false;
        }

        if (initString.equals(args[0])) {
            String userPath = args[1];
            String fullPath = fu.jgit(userPath, null);
            String configsPath = fullPath + "/configs";


            if (fu.isFile(configsPath)) {
                byte[] content = fu.readFileContent(configsPath);
                if (content.length != 0) {
                    iniFileContentFromFile = new String(content, StandardCharsets.UTF_8).trim();
                }
            }

            if (iniFileContentFromFile.isEmpty()) {
                fu.createFile(configsPath);
                try {
                    iniFileContentFromFile = fu.writeToFile(configsPath, iniFileContent);
                } catch (IOException e) {
                    return false;
                }
            }
        }

        return Objects.equals(iniFileContentFromFile, iniFileContent);
    }
}