package com.netty.modbus104.handler;

import com.netty.modbus104.entity.Modbus104Message;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;

public class ClientHandler extends SimpleChannelInboundHandler<Object> {
    @Override
    public void channelActive(ChannelHandlerContext ctx) {
        System.out.println("客户端已成功连接服务端，开始发送Modbus104标识消息...");
        Modbus104Message message = new Modbus104Message(
                (byte) 0x68,
                (byte) 0x00,
                (byte) 0x01,
                (byte) 0x99
        );
        ctx.writeAndFlush(message);
        System.out.println("Modbus104标识消息发送完成！");
    }

    @Override
    protected void channelRead0(ChannelHandlerContext ctx, Object msg) {}

    @Override
    public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) {
        System.out.println("客户端发生异常：" + cause.getMessage());
        ctx.close();
    }
}