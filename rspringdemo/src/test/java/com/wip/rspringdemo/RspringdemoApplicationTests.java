package com.wip.rspringdemo;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@SpringBootTest
class RspringdemoApplicationTests {

	@Test
	public void testMono() {
		Mono<String>monoString = Mono.just("Naveen").log();
		monoString.subscribe(System.out::println);
		
		Mono<?>monoString2= Mono.just("Sasi").then(Mono.error(new RuntimeException("Exception Occured")))
				.log();
		monoString2.subscribe(System.out::println,e->System.out.println(e.getMessage()));
		
	}
	
	@Test
	public void testFlux() {
		Flux<String>fluxString = Flux.just("one","two","three","four").concatWithValues("five").log();
		fluxString.subscribe(System.out::println);
		
		Flux<String>fluxString2 = Flux.just("one","two","three","four").concatWithValues("five")
				.concatWith(Flux.error(new RuntimeException("Exception Occured"))).log();
		fluxString2.subscribe(System.out::println,e->System.out.println(e.getMessage()));
		
	}

}
