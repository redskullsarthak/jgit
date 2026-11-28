package JGitConfig;

import FileUtils.FileUtils;

public class JGitConfig {
        public static final String WORKTREE = System.getProperty("user.dir");
        public static final String GIT_PATH = WORKTREE + "/.jgit";
        public static final String GIT_OBJ_PATH = GIT_PATH + "/objects";
        public static  final FileUtils fileUtils  = new FileUtils();
}
