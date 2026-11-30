package net.mcreator.omnichef;

import java.util.ArrayList;
import java.util.List;

import com.mojang.datafixers.util.Either;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.ItemStack;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterClientTooltipComponentFactoriesEvent;
import net.neoforged.neoforge.client.event.RenderTooltipEvent;

@EventBusSubscriber(modid = "omnichef", value = Dist.CLIENT)
public final class FoodVariantTooltipRenderer {

    private static final int COLUMNS = 8;
    private static final int MAX_ITEMS = 24;
    private static final int CELL_SIZE = 18;

    @SubscribeEvent
    public static void registerComponents(
            RegisterClientTooltipComponentFactoriesEvent event) {
        event.register(VariantGrid.class, grid -> grid);
    }

    @SubscribeEvent
    public static void gatherComponents(
            RenderTooltipEvent.GatherComponents event) {

        if (!Screen.hasShiftDown()) return;

        ItemStack stack = event.getItemStack();

        if (stack.isEmpty()) return;

        String foodId = BuiltInRegistries.ITEM
                .getKey(stack.getItem()).toString();

        List<String> variants =
                FoodRoleClientCache.getVariants(foodId);

        if (variants.size() <= 1) return;

        List<ItemStack> icons = new ArrayList<>();

        for (String variantId : variants) {

            if (icons.size() >= MAX_ITEMS) break;

            ResourceLocation id =
                    ResourceLocation.tryParse(variantId);

            if (id == null) continue;

            ItemStack variant = BuiltInRegistries.ITEM
                    .getOptional(id)
                    .map(ItemStack::new)
                    .orElse(ItemStack.EMPTY);

            if (!variant.isEmpty()) {
                icons.add(variant);
            }
        }

        if (icons.isEmpty()) return;

        var tooltip = event.getTooltipElements();

        tooltip.add(Either.right(
                new VariantGrid(List.copyOf(icons))));

        int remaining = variants.size() - icons.size();

        if (remaining > 0) {
            tooltip.add(Either.left(Component.literal(
                    "§8+ " + remaining + " more")));
        }

        if (FoodRoleClientCache.canServe(foodId)) {
            tooltip.add(Either.left(Component.literal(
                    "§8Restaurant use only; recipes may differ")));
        } else {
            tooltip.add(Either.left(Component.literal(
                    "§8Shared unlock; recipe requirements may differ")));
        }
    }

    private record VariantGrid(List<ItemStack> items)
            implements TooltipComponent, ClientTooltipComponent {

        @Override
        public int getHeight() {
            return ((items.size() + COLUMNS - 1)
                    / COLUMNS) * CELL_SIZE;
        }

        @Override
        public int getWidth(Font font) {
            return Math.min(items.size(), COLUMNS)
                    * CELL_SIZE;
        }

        @Override
        public void renderImage(
                Font font, int x, int y, GuiGraphics graphics) {

            for (int i = 0; i < items.size(); i++) {

                int itemX = x + (i % COLUMNS) * CELL_SIZE;
                int itemY = y + (i / COLUMNS) * CELL_SIZE;

                graphics.renderItem(items.get(i), itemX, itemY);
            }
        }
    }
}