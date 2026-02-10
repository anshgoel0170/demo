package com.example.demo.service;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@Service
public class BfhlService {

    // Fibonacci series
    public List<Integer> fibonacci(int n) {
        List<Integer> result = new ArrayList<>();
        if (n <= 0) return result;

        result.add(0);
        if (n == 1) return result;

        result.add(1);
        for (int i = 2; i < n; i++) {
            result.add(result.get(i - 1) + result.get(i - 2));
        }
        return result;
    }

    // Prime numbers from array
    public List<Integer> primeNumbers(Iterable<Integer> nums) {
        List<Integer> primes = new ArrayList<>();
        for (Integer n : nums) {
            if (isPrime(n)) {
                primes.add(n);
            }
        }
        return primes;
    }

    private boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    // LCM of array
    public int lcm(Iterable<Integer> nums) {
        Iterator<Integer> it = nums.iterator();
        int result = it.next();
        while (it.hasNext()) {
            result = lcmTwo(result, it.next());
        }
        return result;
    }

    private int lcmTwo(int a, int b) {
        return a * (b / hcfTwo(a, b));
    }

    // HCF of array
    public int hcf(Iterable<Integer> nums) {
        Iterator<Integer> it = nums.iterator();
        int result = it.next();
        while (it.hasNext()) {
            result = hcfTwo(result, it.next());
        }
        return result;
    }

    private int hcfTwo(int a, int b) {
        return b == 0 ? a : hcfTwo(b, a % b);
    }
}
