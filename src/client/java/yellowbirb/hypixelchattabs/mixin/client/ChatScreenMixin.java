package yellowbirb.hypixelchattabs.mixin.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import yellowbirb.hypixelchattabs.HypixelChatTabsClient;
import yellowbirb.hypixelchattabs.HypixelChatTabsClient.Tab;
import yellowbirb.hypixelchattabs.config.Config;

@Mixin(ChatScreen.class)
public abstract class ChatScreenMixin extends Screen {

    @Shadow protected EditBox input;

    protected ChatScreenMixin(Component title) {
        super(title);
    }

    @Inject(at = @At("TAIL"), method = "init")
    private void onInit(CallbackInfo ci) {
        final int size = 20;
        final int spacing = 2;

        Tab[] tabs = Tab.values();
        Config config = Config.INSTANCE.get();

        int dist = size + spacing;
        int totalWidth = tabs.length * dist - spacing;

        int x = (int) ((this.width - totalWidth) * (config.horizontalOffset / 100.0));
        int y = (int) ((this.height - size) * (1.0 - config.verticalOffset / 100.0));
        if (!config.absolutePosition)
            y -= ChatComponent.getHeight(minecraft.options.chatHeightFocused().get());

        Minecraft client = Minecraft.getInstance();
        ChatComponent hud = client.gui.hud.getChat();
        for (Tab chatTab : tabs) {
            String message = switch (chatTab) {
                case ALL -> "A";
                case PARTY -> "P";
                case GUILD -> "G";
                case PRIVATE -> "PM";
                case COOP -> "CC";
            };
            Button tabButton = Button.builder(Component.literal(message), (_) -> {
                HypixelChatTabsClient.tab = chatTab;
                hud.rescaleChat();
                client.schedule(() -> setFocused(input));
            }).bounds(x + chatTab.ordinal() * dist, y, size, size).build();

            addRenderableWidget(tabButton);
        }
    }

    @Inject(at = @At("HEAD"), method = "keyPressed")
    private void onKeyPressed(KeyEvent event, CallbackInfoReturnable<Boolean> cir) {
        setFocused(this.input);
    }
}
