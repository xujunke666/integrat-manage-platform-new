package cn.iocoder.yudao.module.system.controller.admin.dict;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.system.controller.admin.dict.vo.data.DictDataPageReqVO;
import cn.iocoder.yudao.module.system.controller.admin.dict.vo.data.TreeDictDataCreateReqVO;
import cn.iocoder.yudao.module.system.controller.admin.dict.vo.data.TreeDictDataRespVO;
import cn.iocoder.yudao.module.system.controller.admin.dict.vo.data.TreeDictDataUpdateReqVO;
import cn.iocoder.yudao.module.system.service.dict.TreeDictDataService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.List;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

/**
 * @author shiyi
 */
@Tag(name = "管理后台 - 树形字典数据")
@RestController
@RequestMapping("/system/tree-dict-data")
public class TreeDictDataController {

    @Resource
    private TreeDictDataService treeDictDataService;

    @PostMapping("/create")
    @Operation(summary = "创建树形字典数据")
    @PreAuthorize("@ss.hasPermission('system:dict:create')")
    public CommonResult<Long> createTreeDictData(@Valid @RequestBody TreeDictDataCreateReqVO createReqVO) {
        Long id = treeDictDataService.createTreeDictData(createReqVO);
        return success(id);
    }

    @GetMapping("/page")
    @Operation(summary = "获得树形字典数据分页(只查根节点)")
    @PreAuthorize("@ss.hasPermission('system:dict:query')")
    public CommonResult<PageResult<TreeDictDataRespVO>> getTreeDictDataPage(@Valid DictDataPageReqVO pageVO) {
        PageResult<TreeDictDataRespVO> pageResult = treeDictDataService.getTreeDictDataPage(pageVO);
        // 使用 MapStruct 或者 BeanUtils 将 DO 转换为 VO 返回
        return success(pageResult);
    }

    @GetMapping("/tree")
    @Operation(summary = "获得树形字典数据(查具体的某一棵树)", description = "返回包含 children 的嵌套结构")
    @Parameter(name = "dictType", description = "字典类型", required = true)
    @PreAuthorize("@ss.hasPermission('system:dict:query')")
    public CommonResult<List<TreeDictDataRespVO>> getTreeDictData(@RequestParam("dictType") String dictType) {
        List<TreeDictDataRespVO> tree = treeDictDataService.getTreeDictData(dictType);
        return success(tree);
    }

    @PostMapping("/update")
    @Operation(summary = "修改树形字典数据")
    @PreAuthorize("@ss.hasPermission('system:dict:update')")
    public CommonResult<Boolean> updateTreeDictData(@Valid @RequestBody TreeDictDataUpdateReqVO updateReqVO) {
        treeDictDataService.updateTreeDictData(updateReqVO);
        return success(true);
    }

    @PostMapping("/delete")
    @Operation(summary = "删除树形字典数据")
    @Parameter(name = "id", description = "编号", required = true, example = "1")
    @PreAuthorize("@ss.hasPermission('system:dict:delete')")
    public CommonResult<Boolean> deleteTreeDictData(@RequestParam("id") Long id) {
        treeDictDataService.deleteTreeDictData(id);
        return success(true);
    }

    @PostMapping("/delete-list")
    @Operation(summary = "批量删除树形字典数据")
    @Parameter(name = "ids", description = "编号列表", required = true)
    @PreAuthorize("@ss.hasPermission('system:dict:delete')")
    public CommonResult<Boolean> deleteTreeDictDataList(@RequestParam("ids") List<Long> ids) {
        treeDictDataService.deleteTreeDictDataList(ids);
        return success(true);
    }

}