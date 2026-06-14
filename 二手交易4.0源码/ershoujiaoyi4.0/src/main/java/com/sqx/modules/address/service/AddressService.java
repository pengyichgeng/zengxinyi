package com.sqx.modules.address.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.sqx.modules.address.entity.Address;

/**
 * @description：TODO
 * @author： qiao
 * @create： 2024/10/15 11:03
 */
public interface AddressService extends IService<Address> {


    Result addAddress(Address address);

    Result deleteAddress(Long userId,Long addressId);

    Result getAddressList(Integer page, Integer limit, Address address);

    Result selectByAddressId(Long addressId);
}
