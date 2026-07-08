package cn.iocoder.yudao.module.person.controller.admin.info;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.person.controller.admin.info.vo.PersonInfoPageReqVO;
import cn.iocoder.yudao.module.person.controller.admin.info.vo.PersonInfoRespVO;
import cn.iocoder.yudao.module.person.controller.admin.info.vo.PersonInfoSaveReqVO;
import cn.iocoder.yudao.module.person.dal.dataobject.info.PersonInfoDO;
import cn.iocoder.yudao.module.person.service.info.PersonInfoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 人员信息")
@RestController
@RequestMapping("/person/info")
@Validated
public class PersonInfoController {

    @Resource
    private PersonInfoService infoService;

    @PostMapping("/create")
    @Operation(summary = "创建人员信息")
    @PreAuthorize("@ss.hasPermission('person:info:create')")
    public CommonResult<Long> createInfo(@Valid @RequestBody PersonInfoSaveReqVO createReqVO) {
        return success(infoService.createInfo(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新人员信息")
    @PreAuthorize("@ss.hasPermission('person:info:update')")
    public CommonResult<Boolean> updateInfo(@Valid @RequestBody PersonInfoSaveReqVO updateReqVO) {
        infoService.updateInfo(updateReqVO);
        return success(true);
    }

    @PostMapping("/delete")
    @Operation(summary = "删除人员信息")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('person:info:delete')")
    public CommonResult<Boolean> deleteInfo(@RequestParam("id") Long id) {
        infoService.deleteInfo(id);
        return success(true);
    }

    @PostMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除人员信息")
    @PreAuthorize("@ss.hasPermission('person:info:delete')")
    public CommonResult<Boolean> deleteInfoList(@RequestParam("ids") List<Long> ids) {
        infoService.deleteInfoListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得人员信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('person:info:query')")
    public CommonResult<PersonInfoRespVO> getInfo(@RequestParam("id") Long id) {
        return success(infoService.getInfo(id));
    }

    @GetMapping("/get-list")
    @Operation(summary = "获得人员信息列表")
    @Parameter(name = "ids", description = "编号", required = true, example = "1024")
    public CommonResult<List<PersonInfoRespVO>> getInfo(@RequestParam("ids") List<Long> ids) {
        List<PersonInfoDO> list = infoService.selectByIds(ids);
        return success(BeanUtils.toBean(list, PersonInfoRespVO.class));
    }


    @GetMapping("/page")
    @Operation(summary = "获得人员信息分页")
    @PreAuthorize("@ss.hasPermission('person:info:query')")
    public CommonResult<PageResult<PersonInfoRespVO>> getInfoPage(@Valid PersonInfoPageReqVO pageReqVO) {
        return success(infoService.getInfoPage(pageReqVO));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出人员信息 Excel")
    @PreAuthorize("@ss.hasPermission('person:info:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportInfoExcel(@Valid PersonInfoPageReqVO pageReqVO,
                                HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<PersonInfoRespVO> list = infoService.getInfoPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "人员信息.xls", "数据", PersonInfoRespVO.class,
                list);
    }

    @GetMapping({"/personinfo-list"})
    @Operation(summary = "获取人员信息列表", description = "包含在职人员基本信息、证书和职称，用于前端下拉选择")
    @PreAuthorize("@ss.hasPermission('person:info:query')")
    public CommonResult<List<PersonInfoRespVO>> getPersonInfoList() {
        List<PersonInfoRespVO> list = infoService.getSimpleInfoList();
        return success(list);
    }

    @GetMapping("/approver-list")
    @Operation(summary = "获取审批人选择列表", description = "绕过数据权限，返回所有人员，用于 BPM 自选审批人")
    @PreAuthorize("@ss.hasPermission('person:info:query')")
    public CommonResult<List<PersonInfoRespVO>> getApproverList() {
        List<PersonInfoRespVO> list = infoService.getApproverInfoList();
        return success(list);
    }

    @PostMapping({"/findUrlListByIds"})
    @Operation(summary = "根据用户ID集合获取签名数据")
    @PreAuthorize("@ss.hasPermission('person:info:query')")
    public CommonResult<Map<Long, String>> findUrlListByIds(@RequestBody List<String> stringIds) {
        List<Long> ids = stringIds.stream().map(Long::parseLong).collect(Collectors.toList());
        return CommonResult.success(infoService.findUrlListByIds(ids));
    }
}
