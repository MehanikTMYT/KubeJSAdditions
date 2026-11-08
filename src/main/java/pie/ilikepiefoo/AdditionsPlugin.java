package pie.ilikepiefoo;

import dev.latvian.mods.kubejs.event.EventGroupRegistry;
import dev.latvian.mods.kubejs.level.BlockContainerJS;
import dev.latvian.mods.kubejs.plugin.KubeJSPlugin;
import dev.latvian.mods.kubejs.script.ScriptType;
import dev.latvian.mods.kubejs.script.TypeWrapperRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.ChunkPos;
import pie.ilikepiefoo.compat.jade.JadeEvents;
import pie.ilikepiefoo.events.AdditionalEvents;

public class AdditionsPlugin implements KubeJSPlugin {

    @Override
    public void initStartup() {
    }

    @Override
    public void registerEvents(EventGroupRegistry registry) {
        AdditionalEvents.register(registry);
        JadeEvents.register(registry);
    }

    @Override
    public void registerTypeWrappers(TypeWrapperRegistry registry) {
        registry.register(ChunkPos.class, o -> {
            if (o instanceof ChunkPos chunkPos) {
                return chunkPos;
            } else if (o instanceof BlockPos blockPos) {
                return new ChunkPos(blockPos);
            } else if (o instanceof Long pos) {
                return new ChunkPos(pos);
            } else if (o instanceof BlockContainerJS containerJS) {
                return new ChunkPos(containerJS.getPos());
            } else if (o instanceof Entity entity) {
                return entity.chunkPosition();
            }
            return ChunkPos.ZERO;
        });
    }

    public interface EmptyHandler {
        void handle();

    }

}
