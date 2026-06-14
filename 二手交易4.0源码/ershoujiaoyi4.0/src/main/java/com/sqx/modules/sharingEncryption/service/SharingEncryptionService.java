package com.sqx.modules.sharingEncryption.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.sqx.modules.sharingEncryption.entity.SharingEncryption;

/**
* @author Admin
* @description 针对表【sharing_encryption(分享加密表)】的数据库操作Service
* @createDate 2024-12-12 15:56:32
*/
public interface SharingEncryptionService extends IService<SharingEncryption> {

    Result addSharingEncryption(SharingEncryption sharingEncryption);

    Result selectByEncryptLink(String encryptLink);

}
