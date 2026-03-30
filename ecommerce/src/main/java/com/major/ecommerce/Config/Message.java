package com.major.ecommerce.Config;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Message {

    private String content;

    private messageType type=messageType.success;
}
