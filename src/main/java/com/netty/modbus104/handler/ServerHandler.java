package com.netty.modbus104.handler;

import com.netty.modbus104.entity.Modbus104Message;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;

public class ServerHandler extends SimpleChannelInboundHandler<Modbus104Message> {
    private static final byte STANDARD_START_FLAG = (byte) 0x68;
    private static final byte STANDARD_LENGTH = (byte) 0x00;
    private static final byte STANDARD_TYPE = (byte) 0x01;
    private static final byte STANDARD_CHECK_CODE = (byte) 0x99;

    @Override
    protected void channelRead0(ChannelHandlerContext ctx, Modbus104Message msg) {
        System.out.println("====================服务端接收到Modbus104标识消息====================");
        System.out.println("消息原始内容：" + msg.toString());
        parseAndVerify(msg);
        System.out.println("====================================================================\n");
    }

    private void parseAndVerify(Modbus104Message msg) {
        boolean isLegal = true;
        if (msg.getStartFlag() != STANDARD_START_FLAG) {
            System.out.println("【解析失败】起始符错误，标准值：0x68，实际值：0x" + Integer.toHexString(msg.getStartFlag() & 0xFF));
            isLegal = false;
        }
        if (msg.getLength() != STANDARD_LENGTH) {
            System.out.println("【解析失败】长度域错误，标准值：0x00，实际值：0x" + Integer.toHexString(msg.getLength() & 0xFF));
            isLegal = false;
        }
        if (msg.getType() != STANDARD_TYPE) {
            System.out.println("【解析失败】类型标识错误，标准值：0x01，实际值：0x" + Integer.toHexString(msg.getType() & 0xFF));
            isLegal = false;
        }
        if (msg.getCheckCode() != STANDARD_CHECK_CODE) {
            System.out.println("【解析失败】校验符错误，标准值：0x99，实际值：0x" + Integer.toHexString(msg.getCheckCode() & 0xFF));
            isLegal = false;
        }
        if (isLegal) {
            System.out.println("【解析成功】Modbus104标识消息符合协议规范，为客户端连接标识消息！");
        } else {
            System.out.println("【解析失败】Modbus104标识消息不符合协议规范！");
        }
    }

    @Override
    public void channelActive(ChannelHandlerContext ctx) {
        System.out.println("客户端[" + ctx.channel().remoteAddress() + "]已连接服务端！");
    }

    @Override
    public void channelInactive(ChannelHandlerContext ctx) {
        System.out.println("客户端[" + ctx.channel().remoteAddress() + "]已断开连接！");
    }

    @Override
    public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) {
        System.out.println("服务端发生异常：" + cause.getMessage());
        ctx.close();
    }
}