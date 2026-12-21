package xox.labvorty.weaversparadise.data.registries.initializers;

import xox.labvorty.weaversparadise.cinit.WeaversParadiseItems;
import xox.labvorty.weaversparadise.data.registries.StencilRegistry;
import xox.labvorty.weaversparadise.data.registries.utilities.WeaversUtilities;

public class BuiltInStencils {
    public static void register() {
        for (String stencil : WeaversUtilities.pomponHatStencils()) {
            StencilRegistry.register(stencil, WeaversParadiseItems.POMPON_HAT.get());
        }

        for (String stencil : WeaversUtilities.ushankaStencils()) {
            StencilRegistry.register(stencil, WeaversParadiseItems.USHANKA.get());
        }

        for (String stencil : WeaversUtilities.capStencils()) {
            StencilRegistry.register(stencil, WeaversParadiseItems.CAP.get());
        }

        for (String stencil : WeaversUtilities.chokerStencils()) {
            StencilRegistry.register(stencil, WeaversParadiseItems.CHOKER.get());
        }

        for (String stencil : WeaversUtilities.shirtStencils()) {
            StencilRegistry.register(stencil, WeaversParadiseItems.COTTON_SHIRT.get());
            StencilRegistry.register(stencil, WeaversParadiseItems.SILK_SHIRT.get());
        }

        for (String stencil : WeaversUtilities.tShirtStencils()) {
            StencilRegistry.register(stencil, WeaversParadiseItems.COTTON_T_SHIRT.get());
            StencilRegistry.register(stencil, WeaversParadiseItems.WOOL_T_SHIRT.get());
        }

        for (String stencil : WeaversUtilities.pulloverStencils()) {
            StencilRegistry.register(stencil, WeaversParadiseItems.COTTON_LONG_SLEEVE.get());
            StencilRegistry.register(stencil, WeaversParadiseItems.SWEATER.get());
        }

        for (String stencil : WeaversUtilities.cropTopLongSleevedStencils()) {
            StencilRegistry.register(stencil, WeaversParadiseItems.COTTON_CROP_TOP_LONG_SLEEVED.get());
            StencilRegistry.register(stencil, WeaversParadiseItems.SILK_CROP_TOP_LONG_SLEEVED.get());
            StencilRegistry.register(stencil, WeaversParadiseItems.WOOL_CROP_TOP_LONG_SLEEVED.get());
        }

        for (String stencil : WeaversUtilities.cropTopShortSleevedStencils()) {
            StencilRegistry.register(stencil, WeaversParadiseItems.COTTON_CROP_TOP_SHORT_SLEEVED.get());
            StencilRegistry.register(stencil, WeaversParadiseItems.SILK_CROP_TOP_SHORT_SLEEVED.get());
            StencilRegistry.register(stencil, WeaversParadiseItems.WOOL_CROP_TOP_SHORT_SLEEVED.get());
        }

        for (String stencil : WeaversUtilities.coldShoulderTopStencils()) {
            StencilRegistry.register(stencil, WeaversParadiseItems.COTTON_COLD_SHOULDER_TOP.get());
            StencilRegistry.register(stencil, WeaversParadiseItems.SILK_COLD_SHOULDER_TOP.get());
            StencilRegistry.register(stencil, WeaversParadiseItems.WOOL_COLD_SHOULDER_TOP.get());
        }

        for (String stencil : WeaversUtilities.ponchoStencils()) {
            StencilRegistry.register(stencil, WeaversParadiseItems.PONCHO.get());
        }

        for (String stencil : WeaversUtilities.hoodieStencils()) {
            StencilRegistry.register(stencil, WeaversParadiseItems.COTTON_HOODIE.get());
            StencilRegistry.register(stencil, WeaversParadiseItems.WOOL_HOODIE.get());
        }

        for (String stencil : WeaversUtilities.topsStencils()) {
            StencilRegistry.register(stencil, WeaversParadiseItems.TANK_TOP.get());
            StencilRegistry.register(stencil, WeaversParadiseItems.WOOL_VEST.get());
        }

        for (String stencil : WeaversUtilities.handWarmersStencils()) {
            StencilRegistry.register(stencil, WeaversParadiseItems.COTTON_HAND_WARMERS.get());
            StencilRegistry.register(stencil, WeaversParadiseItems.SILK_HAND_WARMERS.get());
            StencilRegistry.register(stencil, WeaversParadiseItems.WOOL_HAND_WARMERS.get());
        }

        for (String stencil : WeaversUtilities.capeStencils()) {
            StencilRegistry.register(stencil, WeaversParadiseItems.COTTON_CAPE.get());
            StencilRegistry.register(stencil, WeaversParadiseItems.SILK_CAPE.get());
            StencilRegistry.register(stencil, WeaversParadiseItems.WOOL_CAPE.get());
            StencilRegistry.register(stencil, WeaversParadiseItems.DENIM_CAPE.get());
        }

        for (String stencil : WeaversUtilities.pantsStencils()) {
            StencilRegistry.register(stencil, WeaversParadiseItems.COTTON_PANTS.get());
            StencilRegistry.register(stencil, WeaversParadiseItems.SILK_PANTS.get());
            StencilRegistry.register(stencil, WeaversParadiseItems.WOOL_PANTS.get());
            StencilRegistry.register(stencil, WeaversParadiseItems.DENIM_PANTS.get());
        }

        for (String stencil : WeaversUtilities.shortsStencils()) {
            StencilRegistry.register(stencil, WeaversParadiseItems.COTTON_SHORTS.get());
            StencilRegistry.register(stencil, WeaversParadiseItems.SILK_SHORTS.get());
            StencilRegistry.register(stencil, WeaversParadiseItems.WOOL_SHORTS.get());
            StencilRegistry.register(stencil, WeaversParadiseItems.DENIM_SHORTS.get());
        }

        for (String stencil : WeaversUtilities.overallsStencils()) {
            StencilRegistry.register(stencil, WeaversParadiseItems.OVERALLS.get());
        }

        for (String stencil : WeaversUtilities.thighHighsStencils()) {
            StencilRegistry.register(stencil, WeaversParadiseItems.COTTON_THIGH_HIGHS.get());
            StencilRegistry.register(stencil, WeaversParadiseItems.SILK_THIGH_HIGHS.get());
            StencilRegistry.register(stencil, WeaversParadiseItems.WOOL_THIGH_HIGHS.get());
        }
    }
}
