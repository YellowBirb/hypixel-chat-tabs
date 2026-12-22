package yellowbirb.hypixelchattabs.config;

import com.google.common.base.Suppliers;
import dev.isxander.yacl3.config.v2.api.SerialEntry;
import dev.isxander.yacl3.config.v2.api.autogen.AutoGen;
import dev.isxander.yacl3.config.v2.api.autogen.DoubleSlider;
import dev.isxander.yacl3.config.v2.api.autogen.TickBox;

import java.util.function.Supplier;

public class Config {
    public static Supplier<Config> INSTANCE = Suppliers.memoize(Config::new);

    @AutoGen(category = "position")
    @DoubleSlider(min = 0.0, max = 100.0, step = 0.01)
    @SerialEntry(comment = "Horizontal distance from the screen edge")
    public double horizontalOffset = 0.2;

    @AutoGen(category = "position")
    @DoubleSlider(min = -100.0, max = 100.0, step = 0.01)
    @SerialEntry(comment = "Vertical distance from the screen edge")
    public double verticalOffset = 6.8;

    @AutoGen(category = "position")
    @TickBox
    @SerialEntry(comment = "Whether the position should be absolute, or relative to the chat box")
    public boolean absolutePosition = false;
}
