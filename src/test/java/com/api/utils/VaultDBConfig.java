package com.api.utils;

import java.util.Map;

import com.bettercloud.vault.Vault;
import com.bettercloud.vault.VaultConfig;
import com.bettercloud.vault.VaultException;
import com.bettercloud.vault.response.LogicalResponse;

public class VaultDBConfig {
	
	
	private static VaultConfig vaultConfig;
	private static Vault vault;
	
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
			e.printStackTrace();
		}
	}
	
	public static String getSecret(String key) {
		LogicalResponse response = null;
		try {
		response =vault.logical().read("secret/phoenix/qa/database");
		} catch (VaultException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return null;

		}
		Map<String ,String >dataMap = response.getData();
		String secretKey = dataMap.get(key);
		return secretKey;
	}

}
