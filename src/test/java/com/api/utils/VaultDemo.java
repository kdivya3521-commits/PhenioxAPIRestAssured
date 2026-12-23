package com.api.utils;

import java.util.Map;

import com.bettercloud.vault.Vault;
import com.bettercloud.vault.VaultConfig;
import com.bettercloud.vault.VaultException;
import com.bettercloud.vault.response.LogicalResponse;

public class VaultDemo {

	public static void main(String[] args) {
		
		try {
			VaultConfig vaultConfig = new VaultConfig()
					                .address("http://34.201.28.137:8200/")
					                .token("root")
					                .build();
			Vault vault = new Vault(vaultConfig);
			LogicalResponse rs= vault.logical().read("secret/phoenix/qa/database");
			Map<String ,String> dataMap = rs.getData();
			
			System.out.println(dataMap.get("DB_URL"));
		} catch (VaultException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
