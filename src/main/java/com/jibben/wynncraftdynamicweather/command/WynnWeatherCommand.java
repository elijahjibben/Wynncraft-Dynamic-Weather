package com.jibben.wynncraftdynamicweather.command;

import com.jibben.wynncraftdynamicweather.WynncraftDynamicWeather;
import com.jibben.wynncraftdynamicweather.config.WeatherType;
import net.fabricmc.fabric.api.client.command.v2.ClientCommands;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.minecraft.network.chat.Component;

public class WynnWeatherCommand {
    public static void register() {
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {

            dispatcher.register(ClientCommands.literal("wynnweather").then(ClientCommands.literal("clear")
                    .executes(context -> {

                        if (!WynncraftDynamicWeather.config.enableMod) {
                            context.getSource().sendFeedback(Component.translatable("command.wynnweather.modDisabled"));
                        } else {
                            WynncraftDynamicWeather.setWeatherType(WeatherType.CLEAR);
                            context.getSource().sendFeedback(Component.translatable("command.wynnweather.clear"));
                        }
                        return 0;
                    }))
            );

            dispatcher.register(ClientCommands.literal("wynnweather").then(ClientCommands.literal("rain")
                    .executes(context -> {
                        if (!WynncraftDynamicWeather.config.enableMod) {
                            context.getSource().sendFeedback(Component.translatable("command.wynnweather.modDisabled"));
                        } else {
                            WynncraftDynamicWeather.setWeatherType(WeatherType.RAIN);
                            context.getSource().sendFeedback(Component.translatable("command.wynnweather.rain"));
                        }
                        return 0;
                    }))
            );

            dispatcher.register(ClientCommands.literal("wynnweather").then(ClientCommands.literal("thunder")
                    .executes(context -> {
                        if (!WynncraftDynamicWeather.config.enableMod) {
                            context.getSource().sendFeedback(Component.translatable("command.wynnweather.modDisabled"));
                        } else {
                            WynncraftDynamicWeather.setWeatherType(WeatherType.THUNDER);
                            context.getSource().sendFeedback(Component.translatable("command.wynnweather.thunder"));
                        }
                        return 0;
                    }))
            );

            if (WynncraftDynamicWeather.config.advanced.enableDebugCommand) {
                dispatcher.register(ClientCommands.literal("wynnweather").then(ClientCommands.literal("status")
                        .executes(context -> {
                            context.getSource().sendFeedback(Component.literal("Daily Probability: " + (WynncraftDynamicWeather.getDailyProbability() * 100) + "%" + " Current Mode: " + WynncraftDynamicWeather.getWeatherType()));
                            return 0;
                        }))
                );
            }

        });
    }
}
