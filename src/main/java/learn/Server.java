package learn;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Server {
    public static void main(String[] args) throws IOException {
        //使用nio来理解阻塞模式
        //创建服务器
        Selector selector = Selector.open();
        ServerSocketChannel ssc = ServerSocketChannel.open();
        ssc.configureBlocking(false);

//        ByteBuffer buf = ByteBuffer.allocate(16);
        //绑定监听端

        SelectionKey key = ssc.register(selector, 0, null);
        //只关注accept
        key.interestOps(SelectionKey.OP_ACCEPT);


        ssc.bind(new InetSocketAddress(8888));

        //List<SocketChannel> channels = new ArrayList<SocketChannel>();
        while (true) {
            selector.select();
            Iterator<SelectionKey> iter = selector.selectedKeys().iterator();
            while(iter.hasNext()) {
                SelectionKey sk = iter.next();
                ServerSocketChannel ssc1 = (ServerSocketChannel) sk.channel();
                SocketChannel sc = ssc1.accept();

            }
        }

//            SocketChannel sc = ssc.accept();
//            channels.add(sc);
//            //接收客户端发送数据
//            for (SocketChannel channel : channels) {
//                channel.read(buf);
//                buf.flip();
//                debugRead(buf);
//                buf.clear();
//            }
//        }


    }

    private static void debugRead(ByteBuffer buf) {
        // 1. 先打印缓冲区核心状态：position(当前位置)、limit(读取上限)、capacity(总容量)
        System.out.printf("缓冲区状态：pos=%d, lim=%d, cap=%d | 读取到的内容：",
                buf.position(), buf.limit(), buf.capacity());

        // 2. 遍历缓冲区中有效数据（0 ~ limit-1），打印原始字节
        for (int i = 0; i < buf.limit(); i++) {
            System.out.print((char) buf.get(i)); // 转成字符打印（适配文本数据）
            // 如果想打印原始字节值，替换成：System.out.print(buf.get(i) + " ");
        }

        // 3. 换行分隔，让日志更整洁
        System.out.println();
    }


}
