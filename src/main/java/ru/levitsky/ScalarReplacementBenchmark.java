package ru.levitsky;

import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.BenchmarkMode;
import org.openjdk.jmh.annotations.Fork;
import org.openjdk.jmh.annotations.Measurement;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.annotations.OutputTimeUnit;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.annotations.Warmup;

import java.util.concurrent.TimeUnit;

@Warmup(iterations = 5, time = 1)
@Measurement(iterations = 5, time = 1)
@Fork(1)
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.NANOSECONDS)
@State(Scope.Thread)
public class ScalarReplacementBenchmark {

    int x = 42;


    @Benchmark
    public int scalarReplacement() {
        Point p = new Point(x, 10);
        return p.y + p.x;
    }

    @Benchmark
    public int allocationWithoutEscape() {
        Point p = new Point(x, 10);
        return System.identityHashCode(p);
    }

    @Benchmark
    public Point allocationWithEscape() {
        return new Point(x, 10);
    }

    static class Point {
        int x;
        int y;

        Point(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }
}
