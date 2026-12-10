package dev.zenfyr.pulsar.impl.mixins.client.creativetab;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.zenfyr.pulsar.impl.client.creativetab.CreativeModeTabExtensions;
import dev.zenfyr.pulsar.impl.client.creativetab.ItemTabButtonExtensions;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.ItemTabButton;
import net.minecraft.client.gui.components.TabButton;
import net.minecraft.client.gui.components.tabs.Tab;
import net.minecraft.client.gui.components.tabs.TabManager;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ItemTabButton.class)
public abstract class ItemTabButtonMixin extends TabButton implements ItemTabButtonExtensions {

  @Unique private CreativeModeTab pulsar$tab;

  public ItemTabButtonMixin(
      TabManager tabManager, Tab tab, int width, int height, Component label) {
    super(tabManager, tab, width, height, label);
  }

  @Override
  public CreativeModeTab pulsar$getCreativeTab() {
    return this.pulsar$tab;
  }

  @Override
  public ItemTabButton pulsar$setCreativeTab(CreativeModeTab tab) {
    this.pulsar$tab = tab;
    return (ItemTabButton) (Object) this;
  }

  @WrapOperation(
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/gui/GuiGraphicsExtractor;fakeItem(Lnet/minecraft/world/item/ItemStack;II)V",
              ordinal = 0),
      method = "extractWidgetRenderState")
  private void pulsar$extractWidgetRenderState(
      GuiGraphicsExtractor instance, ItemStack itemStack, int x, int y, Operation<Void> original) {
    // the field is only set when there's an animation so this should be Fine
    if (this.pulsar$tab == null) {
      original.call(instance, itemStack, x, y);
      return;
    }

    ((CreativeModeTabExtensions) this.pulsar$tab)
        .pulsar$getIconAnimation()
        .extractAnimation(
            this.pulsar$tab,
            instance,
            x,
            y,
            this.isSelected(),
            this.pulsar$tab.row() == CreativeModeTab.Row.TOP);
  }
}
