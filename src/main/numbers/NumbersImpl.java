package numbers;

import java.util.ArrayList;
import java.util.HashSet;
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
        if (numbers == null) {
            throw new IllegalArgumentException("illegal argument: null");
        }
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == x) {
                return i;
            }
        }
        return -1;
    }

    @Override
    public int findLast(int[] numbers, int x) {
        if (numbers == null) {
            throw new IllegalArgumentException("illegal argument: null");
        }
        for (int i = numbers.length - 1; i >= 0; i--) {
            if (numbers[i] == x) {
                return i;
            }
        }
        return -1;
    }

    @Override
    public List<Integer> findAll(int[] numbers, int x) {
        if (numbers == null) {
            throw new IllegalArgumentException("illegal argument: null");
        }
        List<Integer> indices = new ArrayList<>();
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == x) {
                indices.add(i);
            }
        }
        return indices;
    }

    @Override
    public Set<Pair> findSums(int[] numbers, int sum) {
        if (numbers == null) {
            throw new IllegalArgumentException("illegal argument: null");
        }
        Set<Pair> result = new HashSet<>();
        Set<Long> seen = new HashSet<>();
        for (int n : numbers) {
            long complement = (long) sum - n;
            if (seen.contains(complement)) {
                int c = (int) complement;
                result.add(new Pair(Math.min(n, c), Math.max(n, c)));
            }
            seen.add((long) n);
        }
        return result;
    }

    @Override
    public Set<Set<Integer>> findAllSums(int[] numbers, int sum) {
        return Set.of();
    }
}
