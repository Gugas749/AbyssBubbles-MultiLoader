package com.gugas749.abyssbubbles.network;

import com.gugas749.abysscore.api.network.AbyssPacketCodec;
import com.gugas749.abyssbubbles.data.BubbleStyle;
import com.gugas749.abyssbubbles.util.Color;

import java.util.UUID;

public record BubbleConfigSyncPacket(UUID playerUUID, BubbleStyle config) {
    // Always the full style: only six small values, sending just the changed ones isn't worth the extra code
    public static final AbyssPacketCodec<BubbleConfigSyncPacket> CODEC = AbyssPacketCodec.of(
            (buf, pkt) -> {
                BubbleStyle c = pkt.config();
                buf.writeUUID(pkt.playerUUID());
                Color.write(buf, c.getBgColor());
                Color.write(buf, c.getBorderColor());
                buf.writeInt(c.getTextColor());
                buf.writeBoolean(c.isHideNametag());
                buf.writeDouble(c.getOffset());
                buf.writeDouble(c.getSpacing());
            },
            buf -> {
                UUID id = buf.readUUID();
                BubbleStyle c = new BubbleStyle(
                        Color.read(buf),     // bg
                        Color.read(buf),     // border
                        buf.readInt(),       // text color
                        buf.readBoolean(),   // hide nametag
                        buf.readDouble(),    // offset
                        buf.readDouble()     // spacing
                );
                return new BubbleConfigSyncPacket(id, c);
            }
    );
}
