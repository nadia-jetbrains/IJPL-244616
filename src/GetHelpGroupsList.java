import one.util.streamex.StreamEx;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GetHelpGroupsList {

    private List<RunAnythingHelpGroup> getHelpGroups() {
        RunAnythingProvider.EP_NAME.getExtensionList();

        List<RunAnythingHelpGroup> list = new ArrayList<>();
        for (Map.Entry<String, List<RunAnythingProvider>> entry : StreamEx.of(RunAnythingProvider.EP_NAME.extensions())
                .filter(provider -> provider.getHelpGroupTitle() != null)
                .groupingBy(RunAnythingProvider::getHelpGroupTitle)
                .entrySet()) {
            RunAnythingHelpGroup runAnythingHelpGroup = new RunAnythingHelpGroup(entry.getKey(), entry.getValue());
            list.add(runAnythingHelpGroup);
        }
        return list;
    }

    public static void main(String[] args) {
    }
}
