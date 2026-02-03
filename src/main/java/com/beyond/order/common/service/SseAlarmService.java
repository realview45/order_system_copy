package com.beyond.order.common.service;

import com.beyond.order.common.dtos.SseMessageDto;
import com.beyond.order.common.repository.SseEmitterRegistry;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

@Component
public class SseAlarmService {
    private final SseEmitterRegistry sseEmitterRegistry;
    private final ObjectMapper objectMapper;

    public SseAlarmService(SseEmitterRegistry sseEmitterRegistry, ObjectMapper objectMapper) {
        this.sseEmitterRegistry = sseEmitterRegistry;
        this.objectMapper = objectMapper;
    }

    public void sendMessage(SseMessageDto dto){
        SseEmitter sseEmitter = sseEmitterRegistry.getEmitter(dto.getReceiver());
        try{
            //dto 직렬화 후 sse로 메시지보내기
            String data = objectMapper.writeValueAsString(dto);
            sseEmitter.send(SseEmitter.event().name("ordered").data(data));
        }catch (Exception e){//checked를 unchecked로
            throw new RuntimeException(e);
        }
    }
}
