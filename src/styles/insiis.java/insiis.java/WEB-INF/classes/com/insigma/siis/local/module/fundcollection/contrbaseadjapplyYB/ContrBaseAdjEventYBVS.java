/*     */ package WEB.com.insigma.siis.local.module.fundcollection.contrbaseadjapplyYB;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.ContrBaseAdjEventYBBS;
/*     */ import com.insigma.siis.local.module.fundcollection.contrbaseadjapply.Ac20DataDTO;
/*     */ import com.insigma.siis.local.module.fundcollection.contrbaseadjapply.ContrBaseAdjDTO;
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
/*     */ public class ContrBaseAdjEventYBVS
/*     */   extends VSSupport
/*     */ {
/*     */   public void savePerson(ContrBaseAdjDTO dto) throws AppException {
/*  39 */     ContrBaseAdjEventYBBS eventbs = new ContrBaseAdjEventYBBS();
/*  40 */     Long aaz002 = null;
/*     */     try {
/*  42 */       aaz002 = BusinessLogBS.initializeBusLog("A20013", "1");
/*  43 */     } catch (Exception e) {
/*  44 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/*  46 */     dto.setAaz002(aaz002);
/*  47 */     eventbs.save(dto);
/*  48 */     AuditManager.addAudit(aaz002);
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
/*     */   public void audit(Long aaz002) throws AppException {
/*  65 */     HBSession session = HBUtil.getHBSession();
/*  66 */     ContrBaseAdjEventYBBS eventbs = new ContrBaseAdjEventYBBS();
/*  67 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/*  68 */     query.setLong("aaz002", aaz002.longValue());
/*  69 */     List<Aa50> listAa50 = query.list();
/*  70 */     if (listAa50.size() <= 0) {
/*  71 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/*  73 */     for (int i = 0; i < listAa50.size(); i++) {
/*  74 */       Aa50 aa50 = listAa50.get(i);
/*  75 */       if ("AC36".equalsIgnoreCase(aa50.getAaz309())) {
/*  76 */         eventbs.audit(aa50.getAaz308());
/*     */       }
/*     */     } 
/*     */     
/*  80 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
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
/*     */   public List<KeyAndValueDTO<Long, String>> getOrg(Long aac001) throws AppException {
/*  93 */     List<KeyAndValueDTO<Long, String>> list = (new PersonnelInsuranceBS()).getPersonnelInsuranceCompany(aac001.longValue());
/*  94 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ac20DataDTO> searchInsure(Long aac001, Long aaz001) throws AppException {
/* 105 */     return (new PersonnelInsuranceBS()).getPersonnelInsuranceInfoByAaz001yb(aac001, aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Double getEaa023() throws AppException {
/* 115 */     UnitsPublicBS payBs = new UnitsPublicBS();
/* 116 */     Double eaa023 = payBs.findEaa023();
/* 117 */     return eaa023;
/*     */   }
/*     */   public String aab001Info(Long aaz001) {
/* 120 */     HBSession sess = HBUtil.getHBSession();
/* 121 */     List<Ab01> li = sess.createQuery("from Ab01 where aaz001=" + aaz001).list();
/* 122 */     if (li.size() > 0) {
/* 123 */       return ((Ab01)li.get(0)).getAab001();
/*     */     }
/* 125 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\contrbaseadjapplyYB\ContrBaseAdjEventYBVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
