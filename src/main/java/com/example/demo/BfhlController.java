@RestController
public class BfhlController {

    private final String MY_EMAIL = "your_id@chitkara.edu.in"; // Replace with your email [cite: 129]

    @GetMapping("/health")
    public ResponseEntity<BfhlResponse> healthCheck() {
        return ResponseEntity.ok(new BfhlResponse(true, MY_EMAIL, null));
    }

    @PostMapping("/bfhl")
    public ResponseEntity<BfhlResponse> handleTask(@RequestBody Map<String, Object> request) {
        try {
            if (request.containsKey("fibonacci")) {
                int n = (int) request.get("fibonacci");
                return ResponseEntity.ok(new BfhlResponse(true, MY_EMAIL, generateFibonacci(n)));
            } 
            // Add similar if-else blocks for prime, lcm, hcf, and AI [cite: 123]
            
            return ResponseEntity.status(400).body(new BfhlResponse(false, MY_EMAIL, "Invalid Key"));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new BfhlResponse(false, MY_EMAIL, e.getMessage()));
        }
    }
    
    // Example logic for Primes [cite: 123]
    private List<Integer> filterPrimes(List<Integer> nums) {
        return nums.stream().filter(this::isPrime).collect(Collectors.toList());
    }
}