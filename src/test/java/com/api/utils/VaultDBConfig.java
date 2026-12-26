package com.api.utils;

import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.bettercloud.vault.Vault;
import com.bettercloud.vault.VaultConfig;
import com.bettercloud.vault.VaultException;
import com.bettercloud.vault.response.LogicalResponse;

import io.qameta.allure.Step;

public class VaultDBConfig {
	
	
	private static VaultConfig vaultConfig;
	private static Vault vault;
	private static final Logger LOGGER = LogManager.getLogger(VaultDBConfig.class);

	
	private VaultDBConfig() {
		
	}
	static {
		try {
			/*
			 * To avoid harding coding of server address and token
			 * we can store them system variables of laptop 
			 * and access them with
			 * 
			 * 
			 * 
			 * System.getenv("VAULT_SERV")
			 * System.getenv("VAULT_TOKEN")
			 * 
			 * 
			 */
			vaultConfig = new VaultConfig().address("http://34.201.28.137:8200/")
					            .token("root").build();
			vault = new Vault(vaultConfig);
		} catch (VaultException e) {
			// TODO Auto-generated catch block
			LOGGER.error("Couldnot connect value due to {}",e);
			e.printStackTrace();
		}
	}
	@Step("Rettriving the secrets from the Vault")
	public static String getSecret(String key) {
		LogicalResponse response = null;
		try {
		response =vault.logical().read("secret/phoenix/qa/database");
		} catch (VaultException e) {
			// TODO Auto-generated catch block
			LOGGER.error("Couldnot connect value due to {}",e);
			e.printStackTrace();
			return null;

		}
		Map<String ,String >dataMap = response.getData();
		String secretKey = dataMap.get(key);
		return secretKey;
	}

}
