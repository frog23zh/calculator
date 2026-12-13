package com.example.demo.service;

import com.example.demo.dto.CalculatorResponse;
import com.example.demo.repository.CalculatorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CalculatorService {

    private final CalculatorRepository repository;

    private long ipToLong(String ip) {
        String[] oktets = ip.split("\\.");
        if (oktets.length != 4) {
            throw new IllegalArgumentException("Invalid IP");
        }

        long result = 0;

        for (int i = 0; i < 4; i++) {
            int oktet = Integer.parseInt(oktets[i]);
            if (oktet < 0 || oktet > 255) {
                throw new IllegalArgumentException("Invalid IP");
            }
            result = (result << 8) | oktet;
        }

        return result;
    }

    private String longToIp(long ip) {

        return ((ip >> 24) & 255) + "." +
                ((ip >> 16) & 255) + "." +
                ((ip >> 8) & 255) + "." +
                (ip & 255);
    }

    private long createMask(int prefix) {

        if (prefix < 0 || prefix > 32) {
            throw new IllegalArgumentException("Invalid prefix");
        }

        return prefix == 0 ? 0 :
                (0xFFFFFFFFL << (32 - prefix)) & 0xFFFFFFFFL;
    }

    public CalculatorResponse calculate(String ip, int prefix) {

        long ipNumber = ipToLong(ip);
        long mask = createMask(prefix);

        long network = ipNumber & mask;
        long broadcast = network | (~mask & 0xFFFFFFFFL);

        CalculatorResponse response = CalculatorResponse.builder()
                .ip(ip)
                .mask(longToIp(mask))
                .network(longToIp(network))
                .broadcast(longToIp(broadcast))
                .firstHost(longToIp(prefix <= 30 ? network + 1 : network))
                .lastHost(longToIp(prefix <= 30 ? broadcast - 1 : broadcast))
                .build();

        repository.save(response);

        return response;
    }

    public List<String> findSameSubnet(
            String mainIp, int prefix, List<String> ips) {

        long mask = createMask(prefix);
        long network = ipToLong(mainIp) & mask;

        return ips.stream()
                .filter(ip -> (ipToLong(ip) & mask) == network)
                .collect(Collectors.toList());
    }

    public List<CalculatorResponse> findAll() {
        return repository.findAll();
    }
}

