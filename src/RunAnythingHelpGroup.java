import java.util.List;

public class RunAnythingHelpGroup {
    private final String title;
    private final List<RunAnythingProvider> providers;

    public RunAnythingHelpGroup(String title, List<RunAnythingProvider> providers) {
        this.title = title;
        this.providers = providers;
    }

    public String getTitle() {
        return title;
    }

    public List<RunAnythingProvider> getProviders() {
        return providers;
    }
}
