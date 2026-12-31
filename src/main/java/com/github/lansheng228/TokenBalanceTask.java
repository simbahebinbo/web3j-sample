package com.github.lansheng228;

import com.github.lansheng228.model.Token;
import com.github.lansheng228.utils.Environment;
import lombok.extern.slf4j.Slf4j;
import org.web3j.protocol.Web3j;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;


/**
 * 批量查询token余额
 */
@Slf4j
public class TokenBalanceTask {

    /**
     * 要查询的token合约地址
     */
    private static final String TOKEN_CONTRACT_ADDRESS = "0x1ba45da3df0db8d37aeaa22f92f40fa60fbe1a09";

    /**
     * 要查询的钱包地址
     */
    private static final String FROM_ADDRESS = "0xb4352408a1fAa75f49256D7E0665292d164F608c";
    private static final String TO_ADDRESS = "0xB0031507C4800AFFe12AAF070Da60C273b097a3A";

    private static Web3j web3j;
    private static List<Token> tokenList;
    private static List<String> addressList;

    public static void main(String[] args) {
        web3j = Web3j.build(Environment.getService());
        loadData();
        requestDecimals();
        requestName();
        processTask();
    }

    private static void loadData() {
        tokenList = new ArrayList<>();
        Token token = Token.builder().contractAddress(TOKEN_CONTRACT_ADDRESS).build();
        tokenList.add(token);

        addressList = new ArrayList<>();
        addressList.add(FROM_ADDRESS);
        addressList.add(TO_ADDRESS);
    }

    private static void requestDecimals() {
        for (Token token : tokenList) {
            token.setDecimals(TokenClient.getTokenDecimals(web3j, token.getContractAddress()));
            log.info("token decimals: " + token.getDecimals());
        }
    }

    private static void requestName() {
        for (Token token : tokenList) {
            token.setName(TokenClient.getTokenName(web3j, token.getContractAddress()));
            log.info("token name: " + token.getName());
        }
    }

    private static void processTask() {
        for (String address : addressList) {
            for (Token token : tokenList) {
                BigDecimal balance =
                        new BigDecimal(TokenClient.getTokenBalance(web3j, address, token.getContractAddress()));
                balance = balance.divide(BigDecimal.TEN.pow(token.getDecimals()));
                log.info("address:  " + address + " name: " + token.getName() + " balance: " + balance);
            }
        }
    }
}
