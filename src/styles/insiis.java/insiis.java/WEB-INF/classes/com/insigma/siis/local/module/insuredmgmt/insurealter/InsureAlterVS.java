/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.insurealter;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveregDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PayBaseControlBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac21;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesCommonBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InsureAlterVS
/*     */   extends VSSupport
/*     */ {
/*     */   public Boolean checkPersonIsRetireOrNot(Long aac001) throws AppException {
/*  46 */     String hql = "from Ac02 a where a.eac070 in ('1','2') and a.aae140 not in ('12','13','14') and a.aac001=" + aac001;
/*  47 */     List<Ac02> ac02Lst = ArchivesCommonBS.getQueryInfoByManulHQL(hql);
/*  48 */     if (ac02Lst.size() > 0) {
/*  49 */       return Boolean.valueOf(false);
/*     */     }
/*  51 */     return Boolean.valueOf(true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<ArchiveregDTO> getPersonInsureInfo(Long aac001) throws AppException {
/*  62 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/*  63 */     return bs.getPersonnelInsuranceInfo(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO> getEab001KeyAndValue(Long aac001) throws AppException {
/*  81 */     OrgInfoPublicBS bs = new OrgInfoPublicBS();
/*  82 */     return bs.getAab001ConveneKeyAndValue(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<ArchiveregDTO> getPersonnelInsuranceInfoByAaz001(Long aac001, String eab001) throws AppException {
/*  94 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/*  95 */     PayBaseControlBS payBs = new PayBaseControlBS();
/*  96 */     OrgInfoPublicBS orgBs = new OrgInfoPublicBS();
/*  97 */     Long aaz001 = orgBs.getOrgId(eab001);
/*     */     
/*  99 */     List<ArchiveregDTO> dtoLst = bs.getAllPersonnelInsuranceInfoByAaz001(aac001, aaz001);
/* 100 */     Double aae180_final_old = null;
/* 101 */     Double aae180_final_medical = null;
/* 102 */     Double aae180_final_jiguan = null;
/* 103 */     Double aae180 = null; int i;
/* 104 */     for (i = 0; i < dtoLst.size(); i++) {
/* 105 */       ArchiveregDTO dto = dtoLst.get(i);
/* 106 */       if (dto.getAae180() != null && ("10".equalsIgnoreCase(dto.getAae140()) || "11".equalsIgnoreCase(dto.getAae140()))) {
/* 107 */         aae180_final_old = Double.valueOf(Double.parseDouble(dto.getAae180()));
/*     */       }
/* 109 */       if (dto.getAae180() != null && "20".equalsIgnoreCase(dto.getAae140())) {
/* 110 */         aae180_final_medical = Double.valueOf(Double.parseDouble(dto.getAae180()));
/*     */       }
/* 112 */       if (dto.getAae180() != null && ("31".equalsIgnoreCase(dto.getAae140()) || "41".equalsIgnoreCase(dto.getAae140()))) {
/* 113 */         aae180_final_jiguan = Double.valueOf(Double.parseDouble(dto.getAae180()));
/*     */       }
/*     */     } 
/* 116 */     for (i = 0; i < dtoLst.size(); i++) {
/* 117 */       ArchiveregDTO dto = dtoLst.get(i);
/* 118 */       if (dto.getAae180() != null && !"".equalsIgnoreCase(dto.getAae180())) {
/* 119 */         aae180 = Double.valueOf(dto.getAae180());
/*     */       }
/* 121 */       aae180 = payBs.getAae180ByPayBaseControl(Double.valueOf(0.0D), Long.valueOf(Long.parseLong(dto.getAaz289())));
/* 122 */       if (aae180_final_old == null && aae180_final_medical == null) {
/* 123 */         aae180 = payBs.getAae180ByPayBaseControl(Double.valueOf(0.0D), Long.valueOf(Long.parseLong(dto.getAaz289())));
/*     */       }
/* 125 */       if (aae180_final_old != null && ("30".equals(dto.getAae140()) || "40".equals(dto.getAae140()) || "50".equals(dto.getAae140()))) {
/* 126 */         aae180 = payBs.getAae180ByPayBaseControl(aae180_final_old, Long.valueOf(Long.parseLong(dto.getAaz289())));
/*     */       }
/* 128 */       if (aae180_final_medical != null && ("22".equals(dto.getAae140()) || "23".equals(dto.getAae140()))) {
/* 129 */         aae180 = payBs.getAae180ByPayBaseControl(aae180_final_medical, Long.valueOf(Long.parseLong(dto.getAaz289())));
/*     */       }
/* 131 */       if (aae180_final_jiguan != null && ("31".equals(dto.getAae140()) || "41".equals(dto.getAae140()))) {
/* 132 */         aae180 = payBs.getAae180ByPayBaseControl(aae180_final_jiguan, Long.valueOf(Long.parseLong(dto.getAaz289())));
/*     */       }
/* 134 */       dto.setAae180(aae180.toString());
/*     */     } 
/* 136 */     return dtoLst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<ArchiveregDTO> getPersonnelInsuranceInfoExceptAaz001(Long aac001, String eab001) throws AppException {
/* 148 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/* 149 */     OrgInfoPublicBS orgBs = new OrgInfoPublicBS();
/* 150 */     Long aaz001 = orgBs.getOrgId(eab001);
/* 151 */     return bs.getPersonnelInsuranceInfoExceptAaz001(aac001, aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(ArchiveregDTO archiveregDto) throws AppException {
/* 180 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 181 */     logDto.setAaa121("A20005");
/* 182 */     Long aaz002 = null;
/*     */     
/*     */     try {
/* 185 */       aaz002 = BusinessLogBS.initializeBusLog("A20005", "1");
/* 186 */     } catch (Exception e) {
/* 187 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 400 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 447 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */ 
/*     */     
/* 451 */     Query query = sess.createQuery("from Ac21 a where a.aaz308 in (select b.aaz308 from Aa50 b where b.aaz002=:aaz002 and b.aaz309='AC21') and a.aae140 in ('20','22','23') order by to_number(a.aae140) desc");
/* 452 */     query.setLong("aaz002", aaz002.longValue());
/* 453 */     List<Ac21> ac21Lst = query.list();
/* 454 */     if (ac21Lst.size() > 0) {
/* 455 */       String akc021 = null;
/* 456 */       Long aac001 = null;
/* 457 */       Long aae030 = null;
/* 458 */       int i = 0; if (i < ac21Lst.size()) {
/* 459 */         Ac21 ac21 = ac21Lst.get(i);
/* 460 */         String aae140 = ac21.getAae140();
/* 461 */         aac001 = ac21.getAac001();
/* 462 */         aae030 = ac21.getAae030();
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 468 */       if (akc021 != null) {
/* 469 */         ArchivesCommonBS.setMediclPersonState(aac001, aae030, akc021);
/* 470 */         akc021 = null;
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 498 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 499 */     } catch (Exception e) {
/* 500 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\insurealter\InsureAlterVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
