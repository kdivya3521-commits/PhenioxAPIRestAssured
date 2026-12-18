package com.database.dao;

import java.util.ArrayList;
import java.util.List;

import com.api.request.models.CreateJobPayload;
import com.api.utils.CreateJobBeanMapper;
import com.dataproviders.api.bean.CreateJobBean;

public class DataDaoRunner {

	public static void main(String[] args) {
		List<CreateJobBean> createJobbeanList = CreateJobPayloadDataDao.getCreateJobPayload();
		List<CreateJobPayload> payloadList = new ArrayList<CreateJobPayload>();
		for (CreateJobBean createJobbean : createJobbeanList) {
			CreateJobPayload payload = CreateJobBeanMapper.mapper(createJobbean);
			payloadList.add(payload);
		}

		for (CreateJobPayload payload : payloadList) {
			System.out.println(payload);
		}

	}

}
