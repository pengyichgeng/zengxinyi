package com.sqx.modules.search.factory.strategy;

import com.alibaba.fastjson.JSONObject;
import com.sqx.common.utils.Result;

/**
 * @description：TODO 搜索策略接口
 * @author： qiao
 * @create： 2024/5/8 10:43
 */
public interface SearchStrategy {

    Result searchFunction(JSONObject params);
}
