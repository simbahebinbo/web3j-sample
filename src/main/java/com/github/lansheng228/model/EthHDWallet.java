package com.github.lansheng228.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EthHDWallet {

    /**
     * 私钥
     */
    private String privateKey;

    /**
     * 公钥
     */
    private String publicKey;

    /**
     * 助记词
     */
    private List<String> mnemonic;

    /**
     * 助记词路径
     */
    private String mnemonicPath;

    /**
     * 地址
     */
    private String address;

    /**
     * keystore json串
     */
    private String keystore;
}
