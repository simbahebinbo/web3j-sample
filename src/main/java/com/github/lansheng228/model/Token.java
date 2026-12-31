package com.github.lansheng228.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Token {

    /**
     * 合约地址
     */
    private String contractAddress;

    /**
     * 精度
     */
    private int decimals;

    /**
     * 名称
     */
    private String name;
}
