package com.sqx.modules.legacy.controller.app;

import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.legacy.service.ILegacyCodeService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@Api(value = "传承码-用户端", tags = {"传承码-用户端"})
@RequestMapping("/app/legacy/")
public class AppLegacyCodeController {

    @Autowired
    private ILegacyCodeService legacyCodeService;

    @ApiOperation("生成传承码")
    @Login
    @PostMapping("generateCode")
    public Result generateCode(@RequestAttribute Long userId,
                               @RequestParam Long goodId,
                               @RequestParam(required = false) String story,
                               @RequestParam(required = false) String message) {
        return legacyCodeService.generateCode(goodId, userId, story, message);
    }

    @ApiOperation("通过商品获取传承码")
    @Login
    @GetMapping("getCodeByGoodId")
    public Result getCodeByGoodId(@RequestAttribute Long userId,
                                  @RequestParam Long goodId) {
        return legacyCodeService.getCodeByGoodId(goodId);
    }

    @ApiOperation("通过传承码查看故事")
    @Login
    @GetMapping("checkCode")
    public Result checkCode(@RequestAttribute Long userId,
                            @RequestParam String code) {
        return legacyCodeService.getCodeByCode(code);
    }

    @ApiOperation("输入传承码解锁")
    @Login
    @PostMapping("unlockCode")
    public Result unlockCode(@RequestAttribute Long userId,
                             @RequestParam String code) {
        return legacyCodeService.unlockCode(code, userId);
    }

    @ApiOperation("编辑传承故事")
    @Login
    @PostMapping("updateStory")
    public Result updateStory(@RequestAttribute Long userId,
                              @RequestParam Long id,
                              @RequestParam(required = false) String story,
                              @RequestParam(required = false) String message) {
        return legacyCodeService.updateStory(id, story, message, userId);
    }

    @ApiOperation("找回传承码")
    @Login
    @GetMapping("recoverCode")
    public Result recoverCode(@RequestAttribute Long userId,
                              @RequestParam Long goodId) {
        return legacyCodeService.recoverCode(goodId, userId);
    }

    @ApiOperation("检查锁定状态")
    @Login
    @GetMapping("checkLockStatus")
    public Result checkLockStatus(@RequestAttribute Long userId,
                                  @RequestParam String code) {
        return legacyCodeService.isLocked(userId, code);
    }
}
