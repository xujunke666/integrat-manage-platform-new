package cn.iocoder.yudao.module.system.service.dict;

import cn.hutool.core.bean.BeanUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.system.controller.admin.dict.vo.data.DictDataPageReqVO;
import cn.iocoder.yudao.module.system.controller.admin.dict.vo.data.TreeDictDataCreateReqVO;
import cn.iocoder.yudao.module.system.controller.admin.dict.vo.data.TreeDictDataRespVO;
import cn.iocoder.yudao.module.system.controller.admin.dict.vo.data.TreeDictDataUpdateReqVO;
import cn.iocoder.yudao.module.system.dal.dataobject.dict.TreeDictDataDO;
import cn.iocoder.yudao.module.system.dal.mysql.dict.TreeDictDataMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.system.enums.ErrorCodeConstants.DICT_DATA_NOT_EXISTS;
import static cn.iocoder.yudao.module.system.enums.ErrorCodeConstants.DICT_DATA_VALUE_DUPLICATE;

/**
 * @author shiyi
 * 构建树形字典树
 */
@Service
@Slf4j
public class TreeDictDataServiceImpl implements TreeDictDataService {


    @Resource
    private TreeDictDataMapper treeDictDataMapper;

    @Override
    public List<TreeDictDataRespVO> getTreeDictData(String dictType) {
        // 1. 查询该 dictType 下所有的扁平数据 (按 sort 排序)
        LambdaQueryWrapperX<TreeDictDataDO> lambdaQueryWrapper = new LambdaQueryWrapperX<>();
        lambdaQueryWrapper.eq(TreeDictDataDO::getDictType, dictType);
        lambdaQueryWrapper.orderByAsc(TreeDictDataDO::getSort);
        List<TreeDictDataDO> list = treeDictDataMapper.selectList(lambdaQueryWrapper);
        if (list.isEmpty()) {
            return new ArrayList<>();
        }
        // 2. DO -> VO(直接返回 label/sort 等原字段,不要 Hutool 的 name/weight 包装)
        List<TreeDictDataRespVO> voList = list.stream()
                .map(do_ -> BeanUtils.toBean(do_, TreeDictDataRespVO.class))
                .collect(Collectors.toList());
        // 3. 递归构建树(根节点 parentId=0)
        return buildTree(voList, 0L);
    }

    /**
     * 递归构建树
     */
    private List<TreeDictDataRespVO> buildTree(List<TreeDictDataRespVO> all, Long parentId) {
        List<TreeDictDataRespVO> result = new ArrayList<>();
        for (TreeDictDataRespVO vo : all) {
            if (Objects.equals(vo.getParentId(), parentId)) {
                vo.setChildren(buildTree(all, vo.getId()));
                result.add(vo);
            }
        }
        return result;
    }

    @Override
    public PageResult<TreeDictDataRespVO> getTreeDictDataPage(DictDataPageReqVO pageVO) {
        // TODO 1. 获取数据(查询所有树的根节点数据)
        LambdaQueryWrapperX<TreeDictDataDO> queryWrapperX = new LambdaQueryWrapperX<>();
        queryWrapperX.eq(TreeDictDataDO::getParentId, 0L);
        queryWrapperX.eq(TreeDictDataDO::getDictType, pageVO.getDictType());
        PageResult<TreeDictDataDO> list = treeDictDataMapper.selectPage(pageVO, queryWrapperX);
        List<TreeDictDataDO> dos = list.getList();
        // TODO 2. 将数据遍历组转成VO
        List<TreeDictDataRespVO> vo = dos.stream().map(item -> {
            TreeDictDataRespVO treeDictDataRespVO = new TreeDictDataRespVO();
            BeanUtil.copyProperties(item, treeDictDataRespVO);
            return treeDictDataRespVO;
        }).collect(Collectors.toList());
        // TODO 3. 返回分页结果数据
        return new PageResult<>(vo, list.getTotal());
    }

    @Override
    public Long createTreeDictData(TreeDictDataCreateReqVO createReqVO) {
        //TODO 1.参数校验，一个字典类型下，不能有重复的键值对
        validateDictDataValueUnique(null, createReqVO.getDictType(), createReqVO.getValue());
        //TODO 2. 如果 parentId 不为 0，可以视情况校验 parentId 对应的父节点是否存在
        if (!createReqVO.getParentId().equals(0L)) {
            TreeDictDataDO parent = treeDictDataMapper.selectById(createReqVO.getParentId());
            if (parent == null) {
                // 用你定义的错误码
                throw exception( DICT_DATA_VALUE_DUPLICATE);
            }
        }
        //TODO 3.插入数据
        TreeDictDataDO treeDictDataDO = BeanUtils.toBean(createReqVO, TreeDictDataDO.class);
        treeDictDataMapper.insert(treeDictDataDO);
        //TODO 3.回显对应的字典id
        return treeDictDataDO.getId();
    }

    @Override
    public void updateTreeDictData(TreeDictDataUpdateReqVO updateReqVO) {
        // 1. 校验存在
        validateTreeDictDataExists(updateReqVO.getId());
        // 2. 校验值唯一(同 dictType 下 value 不能与其它记录重复)
        validateDictDataValueUnique(updateReqVO.getId(), updateReqVO.getDictType(), updateReqVO.getValue());
        // 3. 更新(BeanUtils.toBean 自动 copy 同名字段)
        TreeDictDataDO updateObj = BeanUtils.toBean(updateReqVO, TreeDictDataDO.class);
        treeDictDataMapper.updateById(updateObj);
    }

    @Override
    public void deleteTreeDictData(Long id) {
        // 1. 校验存在
        validateTreeDictDataExists(id);
        // 2. 校验是否有子节点(避免误删导致孤儿)
        Long childCount = treeDictDataMapper.selectCount(new LambdaQueryWrapperX<TreeDictDataDO>()
                .eq(TreeDictDataDO::getParentId, id));
        if (childCount > 0) {
            // 复用普通字典的错误码;后续可改为专门的"存在子节点"错误码
            throw exception(DICT_DATA_VALUE_DUPLICATE);
        }
        // 3. 逻辑删除(MyBatis-Plus @TableLogic 自动处理)
        treeDictDataMapper.deleteById(id);
    }

    @Override
    public void deleteTreeDictDataList(List<Long> ids) {
        // 批量删除:每个都校验存在 + 无子节点
        ids.forEach(this::deleteTreeDictData);
    }

    /**
     * 校验树形字典数据存在
     */
    private void validateTreeDictDataExists(Long id) {
        TreeDictDataDO dictData = treeDictDataMapper.selectById(id);
        if (dictData == null) {
            throw exception(DICT_DATA_NOT_EXISTS);
        }
    }

    /**
     * 校验同一类型下字典键值是否唯一
     */
    private void validateDictDataValueUnique(Long id, String dictType, String value) {
        TreeDictDataDO dictData = treeDictDataMapper.selectOne(new LambdaQueryWrapper<TreeDictDataDO>()
                .eq(TreeDictDataDO::getDictType, dictType)
                .eq(TreeDictDataDO::getValue, value));
        if (dictData == null) {
            return;
        }
        // 如果是更新操作，排除自己
        if (!dictData.getId().equals(id)) {
            throw exception(DICT_DATA_VALUE_DUPLICATE);
        }
    }

}
