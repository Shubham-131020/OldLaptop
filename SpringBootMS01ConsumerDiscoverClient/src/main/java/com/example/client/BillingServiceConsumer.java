package com.example.client;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class BillingServiceConsumer {
    @Autowired
    private DiscoveryClient client;

    public String getBillInfo()
    {
        List<ServiceInstance> instanceList = client.getInstances("SpringBootMS01ProducerDiscoverClient");

        ServiceInstance instance = instanceList.get(0);
        String s = instance.getUri()+"/billing/info";

        RestTemplate template=new RestTemplate();
        String forObject = template.getForObject(s, String.class)+instance.getClass().getName();

        return forObject;

    }

}
