package com.example.cachingtest.model;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
@RequiredArgsConstructor
public class NewsService {
    private final StringRedisTemplate redisTemplate; // 기본 <String, String>타입이고,  <key, value>의 value에 문자열, 리스트(기본정렬), 셋, 정렬셋, 해시를 쓸 수 있음
                                                     // 다른값 쓸거면 RedisConfig 작성해야
    // ttl(duration)은 모두 지정 가능
    public void setValue() {
        String key = "키 테스트";

        // 저장 (push)
        //redisTemplate.opsForList().rightPush(key, "5");
        // 빼기 (pop)
        //redisTemplate.opsForList().leftPop(key);

        // 조회
        System.out.println(redisTemplate.opsForList().range(key, 0, -1)); // .index(key, 0);

        // 삭제
        redisTemplate.delete(key);
    }

    public void setValue2() {
        String key = "key1";
        // Hash Map<>자료형 으로도 넣을 수 있음

        // 저장
        redisTemplate.opsForHash().put(key, "hobby", "soccer");
        // 읽기
        System.out.println(redisTemplate.opsForHash().get(key, "name"));
        // 읽기 (전체필드 조회)
        System.out.println(redisTemplate.opsForHash().entries(key));
    }

    public void setValue1() {
        // 쓰기
        //String value = "안녕하세요";
        String key = "key2";
//        int value = 1;
//        redisTemplate.opsForValue().set(key, String.valueOf(value));

        // 숫자 증가
        redisTemplate.opsForValue().increment(key, 5);
        // 숫자 감소
        redisTemplate.opsForValue().decrement(key);

        // 읽기
        System.out.println(redisTemplate.opsForValue().get(key)); // 또는 "key1" 해도 결과 같음

        // 삭제
        redisTemplate.delete(key);

        // 존재 여부 확인
        boolean isExist = redisTemplate.hasKey("key1");
        System.out.println(isExist);

        // 만료시간 설정
        redisTemplate.expire("key1", Duration.ofSeconds(10));
    }
}
