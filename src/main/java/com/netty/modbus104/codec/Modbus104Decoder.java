package com.netty.modbus104.codec;

import com.netty.modbus104.entity.Modbus104Message;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;

import java.util.List;

public class Modbus104Decoder extends ByteToMessageDecoder {
    @Override
    protected void decode(ChannelHandlerContext ctx, ByteBuf in, List<Object> out) {
        if (in.readableBytes() >= 6) {
            byte startFlag = in.readByte();
            byte length = in.readByte();
            byte type = in.readByte();
            byte checkCode = in.readByte();

            byte dataHigh = in.readByte();
            byte dataLow = in.readByte();

            short data = (short) (((dataHigh & 0xFF) << 8) | (dataLow & 0xFF));

            Modbus104Message message = new Modbus104Message(startFlag, length, type, checkCode);
            out.add(message);
        }
    }
}