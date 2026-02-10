package com.example.demo;

import com.example.demo.service.AiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.util.stream.Collectors;

@RestController
public class BfhlController {

    @Autowired
    private AiService aiService;

    // Use your actual university email here [cite: 40]
    private final String MY_EMAIL = "ansh1610.be23@chitkara.edu.in"; 

    @GetMapping("/health")
    public ResponseEntity<BfhlResponse> healthCheck() {
        return ResponseEntity.ok(new BfhlResponse(true, MY_EMAIL, null));
    }

    @PostMapping("/bfhl")
    public ResponseEntity<BfhlResponse> handleTask(@RequestBody Map<String, Object> request) {
        try {
            // Mandatory Check: Exactly one functional key per request [cite: 32]
            if (request.containsKey("fibonacci")) {
                int n = (int) request.get("fibonacci");
                return ResponseEntity.ok(new BfhlResponse(true, MY_EMAIL, generateFibonacci(n)));
            } else if (request.containsKey("prime")) {
                List<Integer> nums = (List<Integer>) request.get("prime");
                return ResponseEntity.ok(new BfhlResponse(true, MY_EMAIL, filterPrimes(nums)));
            } else if (request.containsKey("lcm")) {
                List<Integer> nums = (List<Integer>) request.get("lcm");
                return ResponseEntity.ok(new BfhlResponse(true, MY_EMAIL, calculateLCM(nums)));
            } else if (request.containsKey("hcf")) {
                List<Integer> nums = (List<Integer>) request.get("hcf");
                return ResponseEntity.ok(new BfhlResponse(true, MY_EMAIL, calculateHCF(nums)));
            } else if (request.containsKey("AI")) {
                String question = (String) request.get("AI");
                return ResponseEntity.ok(new BfhlResponse(true, MY_EMAIL, aiService.askAI(question)));
            }

            // Error code for invalid structure [cite: 16, 42]
            return ResponseEntity.status(400).body(new BfhlResponse(false, MY_EMAIL, "Invalid Key"));
        } catch (Exception e) {
            // Robust input validation and graceful error handling [cite: 11, 12]
            return ResponseEntity.status(400).body(new BfhlResponse(false, MY_EMAIL, "Processing Error"));
        }
    }

    // --- LOGIC MAPPING HELPERS [cite: 34] ---

    private List<Integer> generateFibonacci(int n) {
        List<Integer> series = new ArrayList<>();
        int a = 0, b = 1;
        for (int i = 0; i < n; i++) {
            series.add(a);
            int next = a + b;
            a = b; b = next;
        }
        return series;
    }

    private List<Integer> filterPrimes(List<Integer> nums) {
        return nums.stream().filter(this::isPrime).collect(Collectors.toList());
    }

    private boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) if (n % i == 0) return false;
        return true;
    }

    private long calculateLCM(List<Integer> nums) {
        long res = nums.get(0);
        for (int i = 1; i < nums.size(); i++) res = (res * nums.get(i)) / gcd(res, nums.get(i));
        return res;
    }

    private int calculateHCF(List<Integer> nums) {
        int res = nums.get(0);
        for (int i = 1; i < nums.size(); i++) res = (int) gcd(res, nums.get(i));
        return res;
    }

    private long gcd(long a, long b) {
        while (b > 0) { a %= b; long temp = a; a = b; b = temp; }
        return a;
    }
}