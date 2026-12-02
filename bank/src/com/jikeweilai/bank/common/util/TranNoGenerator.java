package com.jikeweilai.bank.common.util;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.atomic.AtomicLong;

public class TranNoGenerator {
    private static final AtomicLong counter = new AtomicLong(0);

    public static synchronized String generate() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmssSSS");
        String timePart = sdf.format(new Date());
        long count = counter.incrementAndGet() % 10000;
        return timePart + String.format("%04d", count);
}}
