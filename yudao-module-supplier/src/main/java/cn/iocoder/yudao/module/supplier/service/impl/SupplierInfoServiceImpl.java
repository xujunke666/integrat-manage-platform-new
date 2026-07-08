package cn.iocoder.yudao.module.supplier.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.infra.controller.admin.file.vo.file.FileRespVO;
import cn.iocoder.yudao.module.infra.service.file.FileService;
import cn.iocoder.yudao.module.supplier.controller.admin.info.vo.contact.ContactPersonRespVO;
import cn.iocoder.yudao.module.supplier.controller.admin.info.vo.contact.ContactPersonSaveReqVO;
import cn.iocoder.yudao.module.supplier.controller.admin.info.vo.material.MaterialInfoRespVO;
import cn.iocoder.yudao.module.supplier.controller.admin.info.vo.material.MaterialInfoSaveReqVO;
import cn.iocoder.yudao.module.supplier.controller.admin.info.vo.performance.PerformanceInfoRespVO;
import cn.iocoder.yudao.module.supplier.controller.admin.info.vo.performance.PerformanceInfoSaveReqVO;
import cn.iocoder.yudao.module.supplier.controller.admin.info.vo.qualification.QualificationCertificateRespVO;
import cn.iocoder.yudao.module.supplier.controller.admin.info.vo.qualification.QualificationCertificateSaveReqVO;
import cn.iocoder.yudao.module.supplier.controller.admin.info.vo.service.ServiceProvidedRespVO;
import cn.iocoder.yudao.module.supplier.controller.admin.info.vo.service.ServiceProvidedSaveReqVO;
import cn.iocoder.yudao.module.supplier.controller.admin.info.vo.shareholder.ShareholderInfoRespVO;
import cn.iocoder.yudao.module.supplier.controller.admin.info.vo.shareholder.ShareholderInfoSaveReqVO;
import cn.iocoder.yudao.module.supplier.controller.admin.info.vo.supervisor.SupervisorInfoRespVO;
import cn.iocoder.yudao.module.supplier.controller.admin.info.vo.supervisor.SupervisorInfoSaveReqVO;
import cn.iocoder.yudao.module.supplier.controller.admin.info.vo.supplier.SupplierInfoPageReqVO;
import cn.iocoder.yudao.module.supplier.controller.admin.info.vo.supplier.SupplierInfoRespVO;
import cn.iocoder.yudao.module.supplier.controller.admin.info.vo.supplier.SupplierInfoSaveReqVO;
import cn.iocoder.yudao.module.supplier.dal.dataobject.contact.ContactPersonDO;
import cn.iocoder.yudao.module.supplier.dal.dataobject.material.MaterialInfoDO;
import cn.iocoder.yudao.module.supplier.dal.dataobject.performance.PerformanceInfoDO;
import cn.iocoder.yudao.module.supplier.dal.dataobject.qualification.QualificationCertificateDO;
import cn.iocoder.yudao.module.supplier.dal.dataobject.shareholder.ShareholderInfoDO;
import cn.iocoder.yudao.module.supplier.dal.dataobject.supplier.SupplierBasicInfoDO;
import cn.iocoder.yudao.module.supplier.dal.dataobject.supervisor.SupervisorInfoDO;
import cn.iocoder.yudao.module.supplier.dal.dataobject.service.ServiceProvidedDO;
import cn.iocoder.yudao.module.supplier.dal.mysql.contact.ContactPersonMapper;
import cn.iocoder.yudao.module.supplier.dal.mysql.material.MaterialInfoMapper;
import cn.iocoder.yudao.module.supplier.dal.mysql.performance.PerformanceInfoMapper;
import cn.iocoder.yudao.module.supplier.dal.mysql.qualification.QualificationCertificateMapper;
import cn.iocoder.yudao.module.supplier.dal.mysql.shareholder.ShareholderInfoMapper;
import cn.iocoder.yudao.module.supplier.dal.mysql.supplier.SupplierBasicInfoMapper;
import cn.iocoder.yudao.module.supplier.dal.mysql.supervisor.SupervisorInfoMapper;
import cn.iocoder.yudao.module.supplier.dal.mysql.service.ServiceProvidedMapper;
import cn.iocoder.yudao.module.supplier.service.SupplierInfoService;
import com.alibaba.fastjson.JSON;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

@Service
@Validated
public class SupplierInfoServiceImpl implements SupplierInfoService {

    @Resource
    private SupplierBasicInfoMapper supplierBasicInfoMapper;
    @Resource
    private ShareholderInfoMapper shareholderInfoMapper;
    @Resource
    private SupervisorInfoMapper supervisorInfoMapper;
    @Resource
    private ContactPersonMapper contactPersonMapper;
    @Resource
    private MaterialInfoMapper materialInfoMapper;
    @Resource
    private ServiceProvidedMapper serviceProvidedMapper;
    @Resource
    private PerformanceInfoMapper performanceInfoMapper;
    @Resource
    private QualificationCertificateMapper qualificationCertificateMapper;
    @Resource
    private FileService fileService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createInfo(SupplierInfoSaveReqVO createReqVO) {
        SupplierBasicInfoDO bean = BeanUtils.toBean(createReqVO, SupplierBasicInfoDO.class);
        if (createReqVO.getContractNumber() != null && !createReqVO.getContractNumber().isEmpty()) {
            bean.setContractNumber(String.join(",", createReqVO.getContractNumber()));
        } else {
            bean.setContractNumber(null);
        }
        bean.setUserId(SecurityFrameworkUtils.getLoginUserId());
        bean.setDeptId(SecurityFrameworkUtils.getLoginUserDeptId());
        bean.setCreator(SecurityFrameworkUtils.getLoginUserNickname());
        supplierBasicInfoMapper.insert(bean);
        Long id = bean.getId();
        createReqVO.setId(id);
        
        saveShareholder(createReqVO);
        saveSupervisor(createReqVO);
        saveContactPerson(createReqVO);
        saveMaterialInfo(createReqVO);
        saveServiceProvided(createReqVO);
        savePerformanceInfo(createReqVO);
        saveQualificationCertificate(createReqVO);
        
        return id;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateInfo(SupplierInfoSaveReqVO updateReqVO) {
        validateInfoExists(updateReqVO.getId());
        
        SupplierBasicInfoDO bean = BeanUtils.toBean(updateReqVO, SupplierBasicInfoDO.class);
        if (updateReqVO.getContractNumber() != null && !updateReqVO.getContractNumber().isEmpty()) {
            bean.setContractNumber(String.join(",", updateReqVO.getContractNumber()));
        } else {
            bean.setContractNumber(null);
        }
        supplierBasicInfoMapper.updateById(bean);
        
        saveShareholder(updateReqVO);
        saveSupervisor(updateReqVO);
        saveContactPerson(updateReqVO);
        saveMaterialInfo(updateReqVO);
        saveServiceProvided(updateReqVO);
        savePerformanceInfo(updateReqVO);
        saveQualificationCertificate(updateReqVO);
    }

    private void saveShareholder(SupplierInfoSaveReqVO vo) {
        Long supplierId = vo.getId();
        shareholderInfoMapper.deleteBySupplierId(supplierId);
        List<ShareholderInfoSaveReqVO> list = vo.getShareholderInfoList();
        if (CollUtil.isNotEmpty(list)) {
            List<ShareholderInfoDO> doList = BeanUtils.toBean(list, ShareholderInfoDO.class);
            doList.forEach(item -> item.setSupplierId(supplierId));
            shareholderInfoMapper.insertBatch(doList);
        }
    }

    private void saveSupervisor(SupplierInfoSaveReqVO vo) {
        Long supplierId = vo.getId();
        supervisorInfoMapper.deleteBySupplierId(supplierId);
        List<SupervisorInfoSaveReqVO> list = vo.getSupervisorInfoList();
        if (CollUtil.isNotEmpty(list)) {
            List<SupervisorInfoDO> doList = BeanUtils.toBean(list, SupervisorInfoDO.class);
            doList.forEach(item -> item.setSupplierId(supplierId));
            supervisorInfoMapper.insertBatch(doList);
        }
    }

    private void saveContactPerson(SupplierInfoSaveReqVO vo) {
        Long supplierId = vo.getId();
        contactPersonMapper.deleteBySupplierId(supplierId);
        List<ContactPersonSaveReqVO> list = vo.getContactPersonList();
        if (CollUtil.isNotEmpty(list)) {
            List<ContactPersonDO> doList = BeanUtils.toBean(list, ContactPersonDO.class);
            doList.forEach(item -> item.setSupplierId(supplierId));
            contactPersonMapper.insertBatch(doList);
        }
    }

    private void saveMaterialInfo(SupplierInfoSaveReqVO vo) {
        Long supplierId = vo.getId();
        materialInfoMapper.deleteBySupplierId(supplierId);
        List<MaterialInfoSaveReqVO> list = vo.getMaterialInfoList();
        if (CollUtil.isNotEmpty(list)) {
            List<MaterialInfoDO> doList = new ArrayList<>();
            for (int i = 0; i < list.size(); i++) {
                MaterialInfoSaveReqVO reqVO = list.get(i);
                MaterialInfoDO doItem = BeanUtils.toBean(reqVO, MaterialInfoDO.class);
                doItem.setSupplierId(supplierId);
                if (reqVO.getAttachmentNameIds() != null && !reqVO.getAttachmentNameIds().isEmpty()) {
                    doItem.setAttachmentName(JSON.toJSONString(reqVO.getAttachmentNameIds()));
                }
                doList.add(doItem);
            }
            materialInfoMapper.insertBatch(doList);
        }
    }

    private void saveServiceProvided(SupplierInfoSaveReqVO vo) {
        Long supplierId = vo.getId();
        serviceProvidedMapper.deleteBySupplierId(supplierId);
        List<ServiceProvidedSaveReqVO> list = vo.getServiceProvidedList();
        if (CollUtil.isNotEmpty(list)) {
            List<ServiceProvidedDO> doList = BeanUtils.toBean(list, ServiceProvidedDO.class);
            doList.forEach(item -> item.setSupplierId(supplierId));
            serviceProvidedMapper.insertBatch(doList);
        }
    }

    private void savePerformanceInfo(SupplierInfoSaveReqVO vo) {
        Long supplierId = vo.getId();
        performanceInfoMapper.deleteBySupplierId(supplierId);
        List<PerformanceInfoSaveReqVO> list = vo.getPerformanceInfoList();
        if (CollUtil.isNotEmpty(list)) {
            List<PerformanceInfoDO> doList = BeanUtils.toBean(list, PerformanceInfoDO.class);
            doList.forEach(item -> item.setSupplierId(supplierId));
            performanceInfoMapper.insertBatch(doList);
        }
    }

    private void saveQualificationCertificate(SupplierInfoSaveReqVO vo) {
        Long supplierId = vo.getId();
        qualificationCertificateMapper.deleteBySupplierId(supplierId);
        List<QualificationCertificateSaveReqVO> list = vo.getQualificationCertificateList();
        if (CollUtil.isNotEmpty(list)) {
            List<QualificationCertificateDO> doList = new ArrayList<>();
            for (int i = 0; i < list.size(); i++) {
                QualificationCertificateSaveReqVO reqVO = list.get(i);
                QualificationCertificateDO doItem = BeanUtils.toBean(reqVO, QualificationCertificateDO.class);
                doItem.setSupplierId(supplierId);
                if (reqVO.getAttachmentNameIds() != null && !reqVO.getAttachmentNameIds().isEmpty()) {
                    doItem.setAttachmentName(JSON.toJSONString(reqVO.getAttachmentNameIds()));
                }
                doList.add(doItem);
            }
            qualificationCertificateMapper.insertBatch(doList);
        }
    }

    @Override
    public void deleteInfo(Long id) {
        validateInfoExists(id);
        supplierBasicInfoMapper.deleteById(id);
        
        shareholderInfoMapper.deleteBySupplierId(id);
        supervisorInfoMapper.deleteBySupplierId(id);
        contactPersonMapper.deleteBySupplierId(id);
        materialInfoMapper.deleteBySupplierId(id);
        serviceProvidedMapper.deleteBySupplierId(id);
        performanceInfoMapper.deleteBySupplierId(id);
        qualificationCertificateMapper.deleteBySupplierId(id);
    }

    @Override
    public void deleteInfoListByIds(List<Long> ids) {
        supplierBasicInfoMapper.deleteByIds(ids);
        ids.forEach(id -> {
            shareholderInfoMapper.deleteBySupplierId(id);
            supervisorInfoMapper.deleteBySupplierId(id);
            contactPersonMapper.deleteBySupplierId(id);
            materialInfoMapper.deleteBySupplierId(id);
            serviceProvidedMapper.deleteBySupplierId(id);
            performanceInfoMapper.deleteBySupplierId(id);
            qualificationCertificateMapper.deleteBySupplierId(id);
        });
    }

    private void validateInfoExists(Long id) {
        if (supplierBasicInfoMapper.selectById(id) == null) {
            throw new RuntimeException("供应商不存在");
        }
    }

    @Override
    public SupplierInfoRespVO getInfo(Long id) {
        SupplierBasicInfoDO supplierBasicInfoDO = supplierBasicInfoMapper.selectById(id);
        SupplierInfoRespVO vo = BeanUtils.toBean(supplierBasicInfoDO, SupplierInfoRespVO.class);

        if (supplierBasicInfoDO.getContractNumber() != null && !supplierBasicInfoDO.getContractNumber().isEmpty()) {
            vo.setContractNumber(Arrays.asList(supplierBasicInfoDO.getContractNumber().split(",")));
        } else {
            vo.setContractNumber(new ArrayList<>());
        }

        vo.setShareholderInfoList(BeanUtils.toBean(shareholderInfoMapper.selectListBySupplierId(id), ShareholderInfoRespVO.class));
        vo.setSupervisorInfoList(BeanUtils.toBean(supervisorInfoMapper.selectListBySupplierId(id), SupervisorInfoRespVO.class));
        vo.setContactPersonList(BeanUtils.toBean(contactPersonMapper.selectListBySupplierId(id), ContactPersonRespVO.class));
        
        List<MaterialInfoDO> materialInfoDOList = materialInfoMapper.selectListBySupplierId(id);
        List<MaterialInfoRespVO> materialInfoRespVOList = new ArrayList<>();
        for (MaterialInfoDO materialInfoDO : materialInfoDOList) {
            MaterialInfoRespVO respVO = BeanUtils.toBean(materialInfoDO, MaterialInfoRespVO.class);
            if (materialInfoDO.getAttachmentName() != null && !materialInfoDO.getAttachmentName().isEmpty()) {
                List<FileRespVO> files = fileService.getFiles(JSON.parseArray(materialInfoDO.getAttachmentName()));
                if (CollUtil.isEmpty(files)) {
                    respVO.setAttachmentNameList(new ArrayList<>());
                }else {
                    respVO.setAttachmentNameList(files);
                }
            }else {
                respVO.setAttachmentNameList(new ArrayList<>());
            }
            materialInfoRespVOList.add(respVO);
        }
        vo.setMaterialInfoList(materialInfoRespVOList);
        
        vo.setServiceProvidedList(BeanUtils.toBean(serviceProvidedMapper.selectListBySupplierId(id), ServiceProvidedRespVO.class));
        vo.setPerformanceInfoList(BeanUtils.toBean(performanceInfoMapper.selectListBySupplierId(id), PerformanceInfoRespVO.class));
        
        List<QualificationCertificateDO> qualificationCertificateDOList = qualificationCertificateMapper.selectListBySupplierId(id);
        List<QualificationCertificateRespVO> qualificationCertificateRespVOList = new ArrayList<>();
        for (QualificationCertificateDO qualificationCertificateDO : qualificationCertificateDOList) {
            QualificationCertificateRespVO respVO = BeanUtils.toBean(qualificationCertificateDO, QualificationCertificateRespVO.class);
            if (qualificationCertificateDO.getAttachmentName() != null && !qualificationCertificateDO.getAttachmentName().isEmpty()) {
                respVO.setAttachmentNameList(fileService.getFiles(JSON.parseArray(qualificationCertificateDO.getAttachmentName())));
            }else {
                respVO.setAttachmentNameList(new ArrayList<>());
            }
            qualificationCertificateRespVOList.add(respVO);
        }
        vo.setQualificationCertificateList(qualificationCertificateRespVOList);
        
        return vo;
    }

    @Override
    public PageResult<SupplierInfoRespVO> getInfoPage(SupplierInfoPageReqVO pageReqVO) {
        PageResult<SupplierBasicInfoDO> pageResult = supplierBasicInfoMapper.selectPage(pageReqVO);
        List<SupplierInfoRespVO> voList = new ArrayList<>();
        
        for (SupplierBasicInfoDO doItem : pageResult.getList()) {
            SupplierInfoRespVO vo = BeanUtils.toBean(doItem, SupplierInfoRespVO.class);
            if (doItem.getContractNumber() != null && !doItem.getContractNumber().isEmpty()) {
                vo.setContractNumber(Arrays.asList(doItem.getContractNumber().split(",")));
            } else {
                vo.setContractNumber(new ArrayList<>());
            }
            voList.add(vo);
        }
        
        return new PageResult<>(voList, pageResult.getTotal());
    }

}