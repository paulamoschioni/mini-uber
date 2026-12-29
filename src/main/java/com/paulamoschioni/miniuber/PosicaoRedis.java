package com.paulamoschioni.miniuber;

import java.time.Duration;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class PosicaoRedis implements PosicaoRepository {
    private StringRedisTemplate redis;

    public PosicaoRedis(StringRedisTemplate r){
        redis = r;
    }

    public void salvar(Long id, double lat, double lon){
        redis.opsForValue().set("motorista:" + id, lat + "," + lon, Duration.ofSeconds(10));
    }

    public String buscar(Long id){
        return redis.opsForValue().get("motorista:" + id);
    }
}