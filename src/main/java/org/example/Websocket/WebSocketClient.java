package org.example.Websocket;

import javax.websocket.*;
import java.io.IOException;
import java.net.URI;
import java.util.Scanner;

@ClientEndpoint
public class WebSocketClient {
    
    private Session session;
    
    public WebSocketClient(URI uri) {
        try {
            // 连接到WebSocket服务器
            WebSocketContainer container = ContainerProvider.getWebSocketContainer();
            container.connectToServer(this, uri);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    
    // 当连接建立时调用
    @OnOpen
    public void onOpen(Session session) {
        System.out.println("与服务器连接成功！");
        this.session = session;
        
        // 启动一个线程用于输入并发送消息
        new Thread(() -> {
            Scanner scanner = new Scanner(System.in);
            while (true) {
                System.out.print("请输入消息(输入exit退出): ");
                String message = scanner.nextLine();
                
                if ("exit".equalsIgnoreCase(message)) {
                    try {
                        session.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    scanner.close();
                    break;
                }
                
                sendMessage(message);
            }
        }).start();
    }
    
    // 当接收到服务器消息时调用
    @OnMessage
    public void onMessage(String message) {
        System.out.println("\n收到服务器消息: " + message);
        System.out.print("请输入消息(输入exit退出): ");
    }
    
    // 当连接关闭时调用
    @OnClose
    public void onClose() {
        System.out.println("与服务器的连接已关闭");
        System.exit(0);
    }
    
    // 当发生错误时调用
    @OnError
    public void onError(Throwable error) {
        System.err.println("WebSocket错误: " + error.getMessage());
    }
    
    // 发送消息到服务器
    public void sendMessage(String message) {
        try {
            this.session.getBasicRemote().sendText(message);
        } catch (IOException e) {
            System.err.println("发送消息失败: " + e.getMessage());
        }
    }
    
    public static void main(String[] args) {
        try {
            // 连接到本地WebSocket服务器
            new WebSocketClient(new URI("ws://localhost:8080/websocket"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
