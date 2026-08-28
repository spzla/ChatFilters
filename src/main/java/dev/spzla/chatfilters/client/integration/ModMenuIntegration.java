package dev.spzla.chatfilters.client.integration;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import dev.spzla.chatfilters.client.ChatFiltersClient;

public class ModMenuIntegration implements ModMenuApi {
    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return parent -> ChatFiltersClient.getConfig().makeScreen(parent);
    }
}
