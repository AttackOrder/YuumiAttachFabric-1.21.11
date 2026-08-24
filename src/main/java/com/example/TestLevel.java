package com.example;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;

public class TestLevel {
    public static void test(Entity entity) {
        Level level = entity.level();
        // Just checking if getEntity exists? No, in 1.20+ it's not in Level.
        // Let's use gradle compile to see.
    }
}
