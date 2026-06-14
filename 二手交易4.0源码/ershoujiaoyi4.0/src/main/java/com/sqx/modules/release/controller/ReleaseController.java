package com.sqx.modules.release.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.release.entity.TbReleaseUnused;
import com.sqx.modules.release.service.ReleaseService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @description：TODO
 * @author： qiao
 * @create： 2024/7/8 16:46
 */
@RestController
@RequestMapping("/app/release")
@Api(value = "闲置物品-用户端", tags = {"闲置物品-用户端"})
public class ReleaseController {

    @Autowired
    private ReleaseService releaseService;

    @Login
    @ApiOperation("发布闲置物品")
    @PostMapping(value = "/saveRelease")
    public Result saveRelease(@ApiParam("闲置物品实体")@RequestBody TbReleaseUnused tbReleaseUnused,
                              @ApiParam("用户id")@RequestAttribute("userId") Long userId) {
        tbReleaseUnused.setUserId(userId);
        return releaseService.saveRelease(tbReleaseUnused);
    }

    @Login
    @ApiOperation("修改闲置物品")
    @PutMapping(value = "/updateRelease")
    public Result updateRelease(@ApiParam("闲置物品实体")@RequestBody TbReleaseUnused tbReleaseUnused,
                                @ApiParam("用户id")@RequestAttribute("userId") Long userId) {
        tbReleaseUnused.setUserId(userId);
        return releaseService.updateRelease(tbReleaseUnused);
    }

    @Login
    @ApiOperation("删除闲置物品")
    @DeleteMapping(value = "/deleteRelease")
    public Result deleteRelease(@ApiParam("用户id")@RequestAttribute("userId") Long userId,
                                @ApiParam("闲置物品id")@RequestParam("id") Long id) {
        return releaseService.deleteRelease(userId,id);
    }

    @ApiOperation("查看闲置物品详情")
    @GetMapping(value = "/getReleaseById")
    public Result getReleaseById(@ApiParam("闲置物品id")@RequestParam("id") Long id) {
        return releaseService.getReleaseById(id);
    }

    @ApiOperation("查看闲置物品列表")
    @GetMapping(value = "/getReleaseList")
    public Result getReleaseList(@ApiParam("页码")@RequestParam(value = "pageNum") Integer pageNum,
                                 @ApiParam("条数")@RequestParam(value = "pageSize") Integer pageSize) {
        return releaseService.getReleaseList(pageNum,pageSize);
    }

    @ApiOperation("根据品牌名称模糊搜索类别")
    @GetMapping(value = "/selectBrandByName")
    public Result selectBrandByName(@ApiParam("品牌名称")String brandName) {
        return releaseService.selectBrandByName(brandName);
    }

}
