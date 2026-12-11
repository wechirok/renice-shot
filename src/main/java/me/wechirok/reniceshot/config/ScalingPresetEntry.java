/*
 * This file is licensed under the MIT License, part of Roughly Enough Items.
 * Copyright (c) 2018, 2019, 2020, 2021, 2022, 2023 shedaniel
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all
 * copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 * SOFTWARE.
 */

package me.wechirok.reniceshot.config;

import me.shedaniel.clothconfig2.api.AbstractConfigListEntry;
import me.shedaniel.clothconfig2.gui.entries.IntegerListEntry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.narration.NarratableEntry;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Unit;

import java.util.List;
import java.util.Optional;
import java.util.stream.IntStream;

public class ScalingPresetEntry extends AbstractConfigListEntry<Unit> {

    private final List<Button> children;

    public ScalingPresetEntry(IntegerListEntry widthConfig, IntegerListEntry heightConfig) {
        super(Component.empty(), false);
        this.children = IntStream.rangeClosed(1, 4)
                .mapToObj(scale -> Button.builder(Component.literal(scale + "x"), button -> {
                    var window = Minecraft.getInstance().getWindow();
                    widthConfig.setValue(Integer.toString(window.getWidth() * scale));
                    heightConfig.setValue(Integer.toString(window.getHeight() * scale));
                }).build())
                .toList();
    }

    @Override
    public Unit getValue() {
        return Unit.INSTANCE;
    }

    @Override
    public Optional<Unit> getDefaultValue() {
        return Optional.of(Unit.INSTANCE);
    }

    @Override
    public void save() {
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int index, int y, int x, int entryWidth, int entryHeight, boolean isHovered) {
        super.extractRenderState(graphics, index, y, x, entryWidth, entryHeight, isHovered);

        int width = Math.min(220, entryWidth);
        int left = x + (entryWidth - width) / 2;
        int childWidth = (width - 4 * (children.size() - 1)) / children.size();
        for (int i = 0; i < children.size(); i++) {
            Button child = children.get(i);
            child.active = isEditable();
            child.setRectangle(childWidth, 20, left + i * (childWidth + 4), y);
            child.extractRenderState(graphics);
        }
    }

    @Override
    public List<? extends GuiEventListener> children() {
        return children;
    }

    @Override
    public List<? extends NarratableEntry> narratables() {
        return children;
    }
}
