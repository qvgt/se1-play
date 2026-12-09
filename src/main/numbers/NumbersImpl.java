package numbers;

import java.util.List;
import java.util.Set;

class NumbersImpl implements Numbers {

    @Override
    public long sum(int[] numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException("illegal argument: null");
        }
        long total = 0;
        for (int n : numbers) {
            total += n;
        }
        return total;
    }

    @Override
    public long sumPositiveEvenNumbers(int[] numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException("illegal argument: null");
        }
        long total = 0;
        for (int n : numbers) {
            if (n > 0 && n % 2 == 0) {
                total += n;
            }
        }
        return total;
    }

    @Override
    public long sumRecursive(int[] numbers, int i) {
        if (numbers == null) {
            throw new IllegalArgumentException("illegal argument: null");
        }
        if (i < 0 || i >= numbers.length) {
            return 0;
        }
        return (long) numbers[i] + sumRecursive(numbers, i + 1);
    }

    @Override
    public int findFirst(int[] numbers, int x) {
        return -1;
    }

    @Override
    public int findLast(int[] numbers, int x) {
        return -1;
    }

    @Override
    public List<Integer> findAll(int[] numbers, int x) {
        return List.of();
    }

    @Override
    public Set<Pair> findSums(int[] numbers, int sum) {
        return Set.of();
    }

    @Override
    public Set<Set<Integer>> findAllSums(int[] numbers, int sum) {
        return Set.of();
    }
}
