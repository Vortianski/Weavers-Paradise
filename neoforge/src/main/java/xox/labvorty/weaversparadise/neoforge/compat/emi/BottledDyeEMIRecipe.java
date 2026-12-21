package xox.labvorty.weaversparadise.neoforge.compat.emi;

import dev.emi.emi.api.recipe.EmiRecipe;
import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.api.widget.WidgetHolder;
import net.minecraft.resources.ResourceLocation;
import xox.labvorty.weaversparadise.data.recipes.BottledDyeDisplay;

import java.util.List;

public class BottledDyeEMIRecipe implements EmiRecipe {
    private final BottledDyeDisplay display;
    private final List<EmiIngredient> inputs;
    private final List<EmiStack> outputs;

    public BottledDyeEMIRecipe(BottledDyeDisplay display) {
        this.display = display;
        inputs = display.withCore()
                ? List.of(EmiStack.of(display.water()), EmiStack.of(display.core()), EmiStack.of(display.dye()))
                : List.of(EmiStack.of(display.water()), EmiStack.of(display.dye()));
        outputs = List.of(EmiStack.of(display.output()));
    }

    @Override
    public EmiRecipeCategory getCategory() {
        return EmiCompat.BOTTLED_DYE_RECIPE_CATEGORY;
    }

    @Override
    public ResourceLocation getId() {
        return ResourceLocation.fromNamespaceAndPath("weaversparadise",
                display.withCore() ? "/bottled_dye/with_core" : "/bottled_dye/basic");
    }

    @Override
    public boolean supportsRecipeTree() {
        return false;
    }

    @Override
    public List<EmiIngredient> getInputs() {
        return inputs;
    }

    @Override
    public List<EmiStack> getOutputs() {
        return outputs;
    }

    @Override
    public int getDisplayWidth() {
        return 121;
    }

    @Override
    public int getDisplayHeight() {
        return 24;
    }

    @Override
    public void addWidgets(WidgetHolder widgets) {
        int start = display.withCore() ? 2 : 12;
        for (int i = 0; i < inputs.size(); i++) {
            widgets.addSlot(inputs.get(i), start + i * 20, 3);
        }
        widgets.addTexture(
                ResourceLocation.fromNamespaceAndPath("weaversparadise", "textures/screens/arrow_full.png"),
                65, 2, 31, 20, 0, 0, 31, 20, 31, 20
        );
        widgets.addSlot(outputs.getFirst(), 101, 3).recipeContext(this);
    }
}
