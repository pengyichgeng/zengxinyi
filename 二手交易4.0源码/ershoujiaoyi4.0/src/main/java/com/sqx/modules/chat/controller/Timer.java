package com.sqx.modules.chat.controller;

import com.sqx.modules.app.entity.UserEntity;
import com.sqx.modules.app.service.UserService;
import com.sqx.modules.chat.dao.ChatContentDao;
import com.sqx.modules.chat.dao.ChatConversationDao;
import com.sqx.modules.chat.entity.ChatConversation;
import com.sqx.modules.chat.service.ChatContentService;
import com.sqx.modules.common.service.CommonInfoService;
import com.sqx.modules.utils.SenInfoCheckUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Component
public class Timer {

    @Autowired
    private UserService userService;
    @Autowired
    private ChatContentDao chatContentDao;
    @Autowired
    private ChatConversationDao chatConversationDao;
    @Autowired
    private CommonInfoService commonInfoService;


    /*@Scheduled(fixedRate = 5000)
    public void sendMsg() {
        //获取超过一分钟未读的消息 进行小程序推送
        //获取小程序未读消息通知时间(秒)
        String wxTZ = commonInfoService.findOne(827).getValue();
        int wxTZ1 = Integer.parseInt(wxTZ);
        // 获取多少条消息后进行推送
        String dxTZ = commonInfoService.findOne(828).getValue();
        int dxTZ1 = Integer.parseInt(dxTZ);
        List<Map<String, Object>> maps = chatContentDao.selectChatContentCountByWx(wxTZ1, dxTZ1);
        String value = commonInfoService.findOne(517).getValue();
        for (Map<String, Object> map : maps) {
            String chatConversationId = String.valueOf(map.get("chatConversationId"));
            String userId = String.valueOf(map.get("userId"));
            String ccUserId = String.valueOf(map.get("ccUserId"));
            String ccFocusedUserId = String.valueOf(map.get("ccFocusedUserId"));
            String counts = String.valueOf(map.get("counts"));
            if (userId.equals(ccUserId)) {
                userId = ccFocusedUserId;
            } else {
                userId = ccUserId;
            }
            if (StringUtils.isNotEmpty(userId) && !"null".equals(userId)) {
                UserEntity userEntity = userService.selectUserById(Long.parseLong(userId));
                if (userEntity != null && (userEntity.getIsSendMsg() == null || userEntity.getIsSendMsg() == 1)) {
                    if (StringUtils.isNotEmpty(chatConversationId) && !"null".equals(chatConversationId)) {
                        ChatConversation chatConversation = chatConversationDao.selectById(Long.parseLong(chatConversationId));
                        if (chatConversation != null) {
                            chatConversation.setIsWxMsg(Integer.parseInt(userId));
                            chatConversationDao.updateById(chatConversation);
                        }
                    }
                    List<String> msgList = new ArrayList<>();
                    msgList.add("未读消息通知");
                    msgList.add("您有" + counts + "条未读消息，赶快上线查看吧！");
                    SenInfoCheckUtil.sendMsg(userEntity.getOpenId(), value, msgList, 3);
                    if (userEntity.getClientid() != null){
                        userService.pushToSingle("未读消息通知", "您有" + counts + "条未读消息，赶快上线查看吧！", userEntity.getClientid());
                    }
                }
            }
        }
        String msg = commonInfoService.findOne(88).getValue();
        String count = commonInfoService.findOne(89).getValue();
        String value2 = commonInfoService.findOne(79).getValue();
        List<Map<String, Object>> mapList = chatContentDao.selectChatContentCountByDx(Integer.parseInt(msg), Integer.parseInt(count));
        String value1 = commonInfoService.findOne(85).getValue();
        for (Map<String, Object> map : mapList) {
            String chatConversationId = String.valueOf(map.get("chatConversationId"));
            String userId = String.valueOf(map.get("userId"));
            String ccUserId = String.valueOf(map.get("ccUserId"));
            String ccFocusedUserId = String.valueOf(map.get("ccFocusedUserId"));
            String counts = String.valueOf(map.get("counts"));
            if (userId.equals(ccUserId)) {
                userId = ccFocusedUserId;
            } else {
                userId = ccUserId;
            }
            if (StringUtils.isNotEmpty(userId) && !"null".equals(userId)) {
                UserEntity userEntity = userService.selectUserById(Long.parseLong(userId));
                if (userEntity != null && (userEntity.getIsSendMsg() == null || userEntity.getIsSendMsg() == 1)) {
                    if (StringUtils.isNotEmpty(chatConversationId) && !"null".equals(chatConversationId)) {
                        ChatConversation chatConversation = chatConversationDao.selectById(Long.parseLong(chatConversationId));
                        if (chatConversation != null) {
                            chatConversation.setIsSendMsg(Integer.parseInt(userId));
                            chatConversationDao.updateById(chatConversation);
                        }
                    }
                    if (value2 == null || "1".equals(value2)) {
                        userService.sendMsgTencent(userEntity.getPhone(), "1", Integer.parseInt(counts));
                    } else if ("2".equals(value2)) {
                        userService.sendMsgAlibabaByIntegerValue(userEntity.getPhone(), Integer.parseInt(counts), value1);
                    } else {
                        userService.sendMsg(userEntity.getPhone(), "1", Integer.parseInt(counts));
                    }
                }
            }
        }
    }*/


}
