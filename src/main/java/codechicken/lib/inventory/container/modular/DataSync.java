package codechicken.lib.inventory.container.modular;

import net.minecraft.network.RegistryFriendlyByteBuf;

/** A value synchronized by its owning modular container. */
public abstract class DataSync<T> {
    public abstract T get();
    public abstract void detectAndSend();
    public abstract void handleSyncPacket(RegistryFriendlyByteBuf buffer);
}
