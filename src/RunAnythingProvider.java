import java.util.ArrayList;
import java.util.List;

public interface RunAnythingProvider {
    ExtensionPointName EP_NAME = new ExtensionPointName();

    String getHelpGroupTitle();

    class ExtensionPointName {
        private final List<RunAnythingProvider> providers = new ArrayList<>();

        public List<RunAnythingProvider> getExtensionList() {
            return providers;
        }

        public List<RunAnythingProvider> extensions() {
            return providers;
        }
    }
}
