package com.gugas749.abyssbubbles.data;

import com.gugas749.abyssbubbles.Constants;
import java.util.function.Supplier;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class ModAttachments {
    public static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES =
            DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, Constants.MOD_ID);

    /** Same id and codec as the old NeoForge-only version, so existing worlds keep their settings */
    public static final Supplier<AttachmentType<BubbleStyle>> BUBBLE_CONFIG = ATTACHMENT_TYPES.register(
            "bubble_config",
            () -> AttachmentType.builder(BubbleStyle::createDefault)
                    .serialize(BubbleStyle.CODEC)
                    .copyOnDeath()
                    .build()
    );
}
