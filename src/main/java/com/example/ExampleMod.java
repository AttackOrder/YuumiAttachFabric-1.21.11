package com.example;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.minecraft.resources.Identifier;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.pig.Pig;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.scores.Team;
import net.minecraft.world.scores.PlayerTeam;
import net.minecraft.world.scores.Scoreboard;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ExampleMod implements ModInitializer {
    public static final String MOD_ID = "modid";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    private static final double BLOCKS_TO_RIGHT = 0.70;
    private static final double BLOCKS_BEHIND = 0.75;
    private static final double BLOCKS_ABOVE = 2.0;

    @Override
    public void onInitialize() {
        UseEntityCallback.EVENT.register((player, world, hand, entity, hitResult) -> {
            if (entity instanceof Player targetPlayer) {
                Player sourcePlayer = player;

                if (hand == InteractionHand.MAIN_HAND) {
                    if (!world.isClientSide() && sourcePlayer.getVehicle() == null) {
                        Pig proxy = new Pig(EntityType.PIG, world);
                        float yawRad = targetPlayer.getYRot() * ((float) Math.PI / 180F);
                        double offsetX = BLOCKS_TO_RIGHT * Math.sin(yawRad) - BLOCKS_BEHIND * Math.cos(yawRad);
                        double offsetZ = -BLOCKS_TO_RIGHT * Math.cos(yawRad) - BLOCKS_BEHIND * Math.sin(yawRad);
                        proxy.setPos(targetPlayer.getX() + offsetX, targetPlayer.getY() + BLOCKS_ABOVE,
                                targetPlayer.getZ() + offsetZ);
                        proxy.setInvisible(true);
                        proxy.setInvulnerable(true);
                        proxy.setNoAi(true);
                        proxy.setSilent(true);
                        proxy.setNoGravity(true);
                        proxy.noPhysics = true;

                        if (proxy.getAttribute(Attributes.SCALE) != null) {
                            proxy.getAttribute(Attributes.SCALE).setBaseValue(0.001);
                        }
                        proxy.addEffect(new MobEffectInstance(MobEffects.INVISIBILITY, -1, 0, false, false));

                        ((IYuumiProxy) proxy).setHostPlayer(targetPlayer.getUUID());
                        ((IYuumiProxy) proxy).setRiderPlayer(sourcePlayer.getUUID());

                        if (sourcePlayer.getAttribute(Attributes.SCALE) != null) {
                            sourcePlayer.getAttribute(Attributes.SCALE).setBaseValue(0.4);
                        }

                        world.addFreshEntity(proxy);

                        Scoreboard scoreboard = world.getScoreboard();
                        PlayerTeam yuumiTeam = scoreboard.getPlayerTeam("yuumi_ghost");
                        if (yuumiTeam == null) {
                            yuumiTeam = scoreboard.addPlayerTeam("yuumi_ghost");
                            yuumiTeam.setCollisionRule(Team.CollisionRule.NEVER);
                        }
                        scoreboard.addPlayerToTeam(targetPlayer.getScoreboardName(), yuumiTeam);
                        scoreboard.addPlayerToTeam(sourcePlayer.getScoreboardName(), yuumiTeam);
                        scoreboard.addPlayerToTeam(proxy.getScoreboardName(), yuumiTeam);

                        sourcePlayer.startRiding(proxy, true, false);
                    }
                    return InteractionResult.SUCCESS;
                }
            }
            return InteractionResult.PASS;
        });
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }
}
