package one.util.streamex;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamEx<T> {
    private final Stream<T> stream;

    private StreamEx(Stream<T> stream) {
        this.stream = stream;
    }

    @SafeVarargs
    public static <T> StreamEx<T> of(T... elements) {
        return new StreamEx<>(Arrays.stream(elements));
    }

    public static <T> StreamEx<T> of(List<T> list) {
        return new StreamEx<>(list.stream());
    }

    public StreamEx<T> filter(Predicate<? super T> predicate) {
        return new StreamEx<>(stream.filter(predicate));
    }

    public <K> Map<K, List<T>> groupingBy(Function<? super T, ? extends K> classifier) {
        return stream.collect(Collectors.groupingBy(classifier));
    }
}
