package net.jadenxgamer.elysium_api.impl.core.datadriven.block.properties_transformer;

import javax.annotation.Nullable;

public interface TransformerCache {

    @Nullable
    Entry elysium_api$getCachedTransformer();

    void elysium_api$setCachedTransformer(Entry entry);

    record Entry(int generation, @Nullable BlockPropertiesTransformer transformer) {
    }
}
