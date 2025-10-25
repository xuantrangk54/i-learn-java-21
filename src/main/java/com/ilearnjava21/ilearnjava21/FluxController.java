package com.ilearnjava21.ilearnjava21;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import java.time.Duration;

@RestController
public class FluxController {

    @GetMapping("/numbers")
    public Flux<Integer> streamNumbers() {
        // Trả về stream số từ 1–10, mỗi số cách nhau 1 giây
        return Flux.range(1, 10)
                   .delayElements(Duration.ofSeconds(1))
                   .map(i -> {
                       System.out.println("Processing number: " + i + " in thread " + Thread.currentThread().getName());
                       return i;
                   });
    }
}
