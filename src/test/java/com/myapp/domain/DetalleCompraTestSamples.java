package com.myapp.domain;

import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class DetalleCompraTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + 2 * Short.MAX_VALUE);

    public static DetalleCompra getDetalleCompraSample1() {
        return new DetalleCompra().id(1L).cantidad(1);
    }

    public static DetalleCompra getDetalleCompraSample2() {
        return new DetalleCompra().id(2L).cantidad(2);
    }

    public static DetalleCompra getDetalleCompraRandomSampleGenerator() {
        return new DetalleCompra().id(longCount.incrementAndGet()).cantidad(intCount.incrementAndGet());
    }
}
