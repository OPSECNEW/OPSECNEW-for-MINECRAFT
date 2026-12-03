package aurick.opsec.mod.mixin.client;

//? if >=1.20.5 {
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import aurick.opsec.mod.detection.PacketContext;
import net.minecraft.network.PacketDecoder;
import net.minecraft.network.codec.StreamCodec;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(PacketDecoder.class)
public class PacketDecoderMixin {

    @WrapOperation(
        method = "decode",
        at = @At(value = "INVOKE",
            target = "Lnet/minecraft/network/codec/StreamCodec;decode(Ljava/lang/Object;)Ljava/lang/Object;")
    )
    private Object opsec$wrapDecode(StreamCodec instance, Object buffer, Operation<Object> original) {
        PacketContext.setProcessingPacket(true);
        PacketContext.setDecodingPayload(true);
        try {
            return original.call(instance, buffer);
        } finally {
            PacketContext.setDecodingPayload(false);
            PacketContext.setProcessingPacket(false);
        }
    }
}
//?} else if >=1.20.3 {
/*import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import aurick.opsec.mod.detection.PacketContext;
import net.minecraft.network.ConnectionProtocol;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.PacketDecoder;
import net.minecraft.network.protocol.Packet;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

// 1.20.3-1.20.4: no StreamCodec yet, but components are decoded through ComponentSerialization.CODEC
// inside ConnectionProtocol$CodecData.createPacket on the netty thread. Mark that span as packet
// processing so OpsecComponentCodec tags server-sent components (same as StreamCodec.decode on 1.20.5+).
@Mixin(PacketDecoder.class)
public class PacketDecoderMixin {

    @WrapOperation(
        method = "decode",
        at = @At(value = "INVOKE",
            target = "Lnet/minecraft/network/ConnectionProtocol$CodecData;createPacket(ILnet/minecraft/network/FriendlyByteBuf;)Lnet/minecraft/network/protocol/Packet;")
    )
    private Packet<?> opsec$wrapCreatePacket(ConnectionProtocol.CodecData<?> instance, int id, FriendlyByteBuf buf,
            Operation<Packet<?>> original) {
        PacketContext.setProcessingPacket(true);
        PacketContext.setDecodingPayload(true);
        try {
            return original.call(instance, id, buf);
        } finally {
            PacketContext.setDecodingPayload(false);
            PacketContext.setProcessingPacket(false);
        }
    }
}
*/
//?} else {
/*
import net.minecraft.network.protocol.PacketUtils;
import org.spongepowered.asm.mixin.Mixin;

// 1.20.2 and below: StreamCodec doesn't exist (introduced in 1.20.5 with the codec rewrite).
// Empty mixin into a stable class — packet decode flag is set via PacketProcessorMixin /
// PacketUtilsMixin on the message-handle path instead.
@Mixin(PacketUtils.class)
public class PacketDecoderMixin {
}
*///?}
