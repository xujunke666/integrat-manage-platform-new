package cn.iocoder.yudao.module.contract.controller.admin.contractTree;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.contract.controller.admin.contractTree.vo.ContractTreeVo;
import cn.iocoder.yudao.module.contract.dal.dataobject.contractTree.ContractTreeDo;
import cn.iocoder.yudao.module.contract.service.contractTree.ContractTreeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.Comparator;
import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

/**
 * 合同键值
 */
@Tag(name = "合同键值")
@RestController
@RequestMapping("/project/contract-menu")
@Validated
public class ContractTreeController {

    @Resource
    private ContractTreeService contractTreeService;


    @PostMapping("/createDictType")
    @Operation(summary = "创建菜单")
   @PreAuthorize("@ss.hasPermission('project:contract-menu:create')")
    public CommonResult<Long> createDictType(@Valid @RequestBody ContractTreeVo createReqVO) {
        Long menuId = contractTreeService.createDictType(createReqVO);
        return success(menuId);
    }


    @PostMapping("/create")
    @Operation(summary = "创建目录")
   @PreAuthorize("@ss.hasPermission('project:contract-menu:create')")
    public CommonResult<Long> createMenu(@Valid @RequestBody ContractTreeVo createReqVO) {
        Long menuId = contractTreeService.createMenu(createReqVO);
        return success(menuId);
    }

    @PostMapping("/update")
    @Operation(summary = "修改菜单")
   @PreAuthorize("@ss.hasPermission('project:contract-menu:update')")
    public CommonResult<Boolean> updateMenu(@Valid @RequestBody ContractTreeVo updateReqVO) {
        contractTreeService.updateMenu(updateReqVO);
        return success(true);
    }

    @PostMapping("/delete")
    @Operation(summary = "删除菜单")
    @Parameter(name = "id", description = "菜单编号", required = true, example = "1024")
   @PreAuthorize("@ss.hasPermission('project:contract-menu:delete')")
    public CommonResult<Boolean> deleteMenu(@RequestParam("id") Long id) {
        contractTreeService.deleteMenu(id);
        return success(true);
    }

    @GetMapping("/list")
    @Operation(summary = "获取菜单列表", description = "用于【菜单管理】界面")
   @PreAuthorize("@ss.hasPermission('project:contract-menu:query')")
    public CommonResult<List<ContractTreeVo>> getDictTypeMenuList(ContractTreeVo reqVO) {
        List<ContractTreeDo> list = contractTreeService.getMenuList(reqVO);
        list.sort(Comparator.comparing(ContractTreeDo::getSort));
        return success(BeanUtils.toBean(list, ContractTreeVo.class));
    }

    @GetMapping("/dictTypeList")
    @Operation(summary = "获取菜单列表", description = "用于【菜单管理】界面")
   @PreAuthorize("@ss.hasPermission('project:contract-menu:list')")
    public CommonResult<List<ContractTreeVo>> getMenuList(ContractTreeVo reqVO) {
        List<ContractTreeDo> list = contractTreeService.getDictTypeMenuList(reqVO);
        list.sort(Comparator.comparing(ContractTreeDo::getSort));
        return success(BeanUtils.toBean(list, ContractTreeVo.class));
    }


    @GetMapping("/get")
    @Operation(summary = "获取菜单信息")
    @PreAuthorize("@ss.hasPermission('project:contract-menu:query')")
    public CommonResult<ContractTreeVo> getMenu(Long id) {
        ContractTreeDo menu = contractTreeService.getMenu(id);
        return success(BeanUtils.toBean(menu, ContractTreeVo.class));
    }

}
