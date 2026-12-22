package yellowbirb.hypixelchattabs.config;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import org.jspecify.annotations.NonNull;

import static yellowbirb.hypixelchattabs.HypixelChatTabsClient.YACL;

public class ModMenuIntegration implements ModMenuApi {
    @Override
    public @NonNull ConfigScreenFactory<?> getModConfigScreenFactory() {
        if (YACL)
            return parent -> YaclIntegration.HANDLER.generateGui().generateScreen(parent);
        return ModMenuApi.super.getModConfigScreenFactory();
    }
}
