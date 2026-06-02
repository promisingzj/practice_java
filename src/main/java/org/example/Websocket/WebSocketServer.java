package org.example.Websocket;

import javax.websocket.*;
import javax.websocket.server.ServerEndpoint;
import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

// 定义WebSocket服务器端点
@ServerEndpoint("/websocket")
public class WebSocketServer {
    
    // 存储所有连接的会话
    private static Set<Session> sessions = Collections.synchronizedSet(new HashSet<>());
    
    // 当新连接建立时调用
    @OnOpen
    public void onOpen(Session session) {
        System.out.println("新连接建立: " + session.getId());
        sessions.add(session);
        
        try {
            // 修正方法名拼写错误：getBasicRemoteRemote() -> getBasicRemote()
            session.getBasicRemote().sendText("连接成功！欢迎来到WebSocket服务器");
        } catch (IOException e) {
            System.err.println("发送消息错误: " + e.getMessage());
        }
    }
    
    // 当连接关闭时调用
    @OnClose
    public void onClose(Session session) {
        System.out.println("连接关闭: " + session.getId());
        sessions.remove(session);
    }
    
    // 当接收到客户端消息时调用
    @OnMessage
    public void onMessage(String message, Session session) {
        System.out.println("接收到来自 " + session.getId() + " 的消息: " + message);
        
        // 将消息广播给所有连接的客户端
        for (Session s : sessions) {
            if (s.isOpen() && !s.getId().equals(session.getId())) {
                try {
                    s.getBasicRemote().sendText("用户 " + session.getId() + " 说: " + message);
                } catch (IOException e) {
                    System.err.println("广播消息错误: " + e.getMessage());
                }
            }
        }
    }
    
    // 当发生错误时调用
    @OnError
    public void onError(Session session, Throwable error) {
        System.err.println("WebSocket错误发生: " + error.getMessage());
        error.printStackTrace();
    }
}
