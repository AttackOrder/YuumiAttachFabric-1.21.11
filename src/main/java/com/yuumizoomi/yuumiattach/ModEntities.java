package com.yuumizoomi.yuumiattach;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class ModEntities {

    public static final EntityType<YuumiBookEntity> YUUMI_BOOK = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(YuumiAttachMod.MOD_ID, "yuumi_book"),
            EntityType.Builder.<YuumiBookEntity>of(YuumiBookEntity::new, MobCategory.MISC)
                    .sized(0.5f, 0.5f)
                    .clientTrackingRange(10)
                    .updateInterval(1)
                    .build(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(YuumiAttachMod.MOD_ID, "yuumi_book")))
    );

    public static void register() {
        // Just calling this class to trigger static field initialization
    }
}
