package dev.zenfyr.pulsar.impl.client.creativetab;

import net.minecraft.client.gui.components.ItemTabButton;
import net.minecraft.world.item.CreativeModeTab;

public interface ItemTabButtonExtensions {

  default ItemTabButton pulsar$setCreativeTab(CreativeModeTab tab) {
    throw new IllegalStateException("Interface not implemented");
  }

  default CreativeModeTab pulsar$getCreativeTab() {
    throw new IllegalStateException("Interface not implemented");
  }
}
