package com.netty.modbus104.codec;

import com.netty.modbus104.entity.Modbus104Message;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;

public class Modbus104Encoder extends MessageToByteEncoder<Modbus104Message> {
    @Override
    protected void encode(ChannelHandlerContext ctx, Modbus104Message msg, ByteBuf out) {
        out.writeByte(msg.getStartFlag());
        out.writeByte(msg.getLength());
        out.writeByte(msg.getType());
        out.writeByte(msg.getCheckCode());
    }
}