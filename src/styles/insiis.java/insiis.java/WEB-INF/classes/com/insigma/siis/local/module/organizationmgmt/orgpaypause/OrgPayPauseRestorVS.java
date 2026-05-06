/*     */ package WEB.com.insigma.siis.local.module.organizationmgmt.orgpaypause;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.InsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.SaveOrgInsDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.InsureAlterDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrgInsureChangeEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrgInsureInfoDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrgPayPauseRestoreBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.AuditingBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelation;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelationInterFace;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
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
/*     */ public class OrgPayPauseRestorVS
/*     */   extends VSSupport
/*     */ {
/*     */   public SaveOrgInsDTO findOrgInfo(Long aaz001) throws AppException {
/*  44 */     if (!AuditingBS.checkOrgAuditingIsDoneOrNot(aaz001, "ab65", "A10040").booleanValue()) {
/*  45 */       throw new AppException("璇ュ崟浣嶅凡缁忓仛杩囧崟浣嶇即璐规殏鍋滄垨鎭㈠锛屼絾鏈鏍革紝璇峰幓瀹℃牳绐楀彛锛?);
/*     */     }
/*  47 */     OrgInfoPublicBS bs = new OrgInfoPublicBS();
/*  48 */     return bs.getInfoByAaz001(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<InsureDTO> getOrgInsureInfo(Long aaz001, String aab051) throws AppException {
/*  59 */     OrgPayPauseRestoreBS bs = new OrgPayPauseRestoreBS();
/*  60 */     return bs.getOrgInsureInfo(aaz001, aab051);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(OrgInsureInfoDTO dto) throws AppException {
/*     */     Long aaz002;
/*     */     try {
/*  68 */       if (dto.getFlag().intValue() == 1)
/*  69 */       { aaz002 = BusinessLogBS.initializeBusLog("A10040", "1"); }
/*     */       else
/*  71 */       { aaz002 = BusinessLogBS.initializeBusLog("A10041", "1"); } 
/*  72 */     } catch (Exception e) {
/*  73 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/*  75 */     OrgPayPauseRestoreBS bs = new OrgPayPauseRestoreBS();
/*  76 */     dto.setAaz002(aaz002);
/*  77 */     if (dto.getFlag().intValue() == 1) {
/*  78 */       bs.save(dto, "2");
/*     */     } else {
/*  80 */       bs.save(dto, "1");
/*  81 */     }  AuditManager.addAudit(aaz002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/*  90 */     HBSession session = HBUtil.getHBSession();
/*  91 */     Query query_aa50 = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/*  92 */     query_aa50.setLong("aaz002", aaz002.longValue());
/*  93 */     List<Aa50> listAa50 = query_aa50.list();
/*  94 */     List<Ab02> list_ab02 = new ArrayList<Ab02>();
/*  95 */     List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>();
/*  96 */     OrgInsureChangeEventBS bs = new OrgInsureChangeEventBS();
/*  97 */     List<Ab02> list_del = new ArrayList<Ab02>();
/*  98 */     for (int i = 0; i < listAa50.size(); i++) {
/*  99 */       Aa50 aa50 = listAa50.get(i);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 104 */       if ("AB32".equalsIgnoreCase(aa50.getAaz309())) {
/* 105 */         InsureAlterDTO dto = bs.terminateInsure(aa50.getAaz308());
/*     */ 
/*     */         
/* 108 */         dto.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 109 */         dto.setAae036(HBUtil.getSysdate());
/* 110 */         list_ab02.add(dto);
/* 111 */         list_del.add(dto);
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 116 */       if ("AC05".equalsIgnoreCase(aa50.getAaz309())) {
/* 117 */         Ac20DTO dto = bs.changeStaffInsured(aa50.getAaz308());
/* 118 */         dto.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 119 */         dto.setAae036(HBUtil.getSysdate());
/* 120 */         list_ac20.add(dto);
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
/* 132 */     (new ArchivesPublicBS()).entrustRelationMaintain(list_ac20, "", (InsuranceRelationInterFace)new InsuranceRelation());
/* 133 */     (new ArchivesPublicBS()).unitInsuredRelationMaintain(list_ab02, ((Ab02)list_ab02.get(0)).getAae030().longValue());
/*     */     
/*     */     try {
/* 136 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 137 */     } catch (Exception e) {
/* 138 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\organizationmgmt\orgpaypause\OrgPayPauseRestorVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
