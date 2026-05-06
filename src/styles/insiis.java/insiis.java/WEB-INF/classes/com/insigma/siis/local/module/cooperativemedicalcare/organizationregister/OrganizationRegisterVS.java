/*     */ package WEB.com.insigma.siis.local.module.cooperativemedicalcare.organizationregister;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgArchiveRegisterCardEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgArchiveregEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoUpdataBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.SaveOrgInsDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab31;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ae51;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.bs.InsureRulesDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.OrganizationRegisterBS;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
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
/*     */ public class OrganizationRegisterVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<InsureRulesDTO> getEa33Info(String eab014, String aab019, String eab031) throws AppException {
/*  42 */     OrgInfoPublicBS bs = new OrgInfoPublicBS();
/*  43 */     return bs.getEa33Info(eab014, aab019, eab031, "");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkAab001(String aab001) throws AppException {
/*  51 */     return (new OrganizationRegisterBS()).checkAab001(aab001);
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
/*     */   public SaveOrgInsDTO save(SaveOrgInsDTO soidto) throws AppException {
/*  64 */     BusinessLogDTO logDto = new BusinessLogDTO();
/*  65 */     logDto.setAaa121("A10003");
/*  66 */     Long aaz002 = BusinessLogBS.initializeBusLog("A10003", "1");
/*  67 */     Long aaz001 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ001")));
/*  68 */     OrgArchiveregEventBS bs = new OrgArchiveregEventBS();
/*  69 */     soidto.setAaz001(aaz001);
/*  70 */     soidto.setAaz002(aaz002);
/*  71 */     String aae005 = soidto.getAae005();
/*  72 */     String aae005_ = soidto.getAae005_();
/*  73 */     String eac153_ = soidto.getEac153_();
/*  74 */     String eac153 = soidto.getEac153();
/*  75 */     String aab003 = soidto.getAab003();
/*  76 */     String aab003_ = soidto.getAab003_();
/*  77 */     if (!"".equalsIgnoreCase(aae005_) && !"".equalsIgnoreCase(aae005) && aae005_ != null && aae005 != null) {
/*  78 */       soidto.setAae005(String.valueOf(aae005_) + "-" + aae005);
/*     */     }
/*  80 */     else if (aae005 != null || !"".equalsIgnoreCase(aae005)) {
/*  81 */       soidto.setAae005(aae005);
/*  82 */     }  if (!"".equalsIgnoreCase(eac153_) && !"".equalsIgnoreCase(eac153) && eac153_ != null && eac153 != null) {
/*  83 */       soidto.setEac153(String.valueOf(eac153_) + "-" + eac153);
/*     */     }
/*  85 */     else if (eac153 != null || !"".equalsIgnoreCase(eac153)) {
/*  86 */       soidto.setEac153(eac153);
/*  87 */     }  if (!"".equalsIgnoreCase(aab003_) && !"".equalsIgnoreCase(aab003) && aab003_ != null && aab003 != null) {
/*  88 */       soidto.setAab003(String.valueOf(aab003_) + aab003);
/*     */     }
/*  90 */     else if (aab003 != null || !"".equalsIgnoreCase(aab003)) {
/*  91 */       soidto.setAab003(aab003);
/*     */     } 
/*  93 */     soidto.setAab019("00");
/*  94 */     soidto.setAab301(soidto.getAab001().trim().substring(0, 6));
/*     */     
/*  96 */     bs.save(soidto);
/*  97 */     AuditManager.addAudit(aaz002);
/*  98 */     return soidto;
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
/*     */   public void audit(Long aaz002) throws AppException {
/* 112 */     HBSession session = HBUtil.getHBSession();
/* 113 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 114 */     query.setLong("aaz002", aaz002.longValue());
/* 115 */     List<Aa50> listAa50 = query.list();
/* 116 */     List<Ab02> list_ab02 = new ArrayList<Ab02>();
/* 117 */     List<Ae51> list_ae51 = new ArrayList<Ae51>();
/* 118 */     Long time = Long.valueOf(0L);
/* 119 */     Long aaz001 = null;
/* 120 */     if (listAa50.size() <= 0) {
/* 121 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 123 */     for (int i = 0; i < listAa50.size(); i++) {
/* 124 */       Aa50 aa50 = listAa50.get(i);
/*     */ 
/*     */ 
/*     */       
/* 128 */       if ("AE17".equalsIgnoreCase(aa50.getAaz309())) {
/* 129 */         OrgArchiveregEventBS bs = new OrgArchiveregEventBS();
/*     */         try {
/* 131 */           aaz001 = bs.audit(aa50.getAaz308());
/* 132 */         } catch (Exception e) {
/* 133 */           throw new AppException("淇濆瓨浜嬩欢鍑洪敊", e);
/*     */         
/*     */         }
/*     */ 
/*     */       
/*     */       }
/* 139 */       else if ("AB31".equalsIgnoreCase(aa50.getAaz309())) {
/* 140 */         Ab31 ab31 = (Ab31)session.load(Ab31.class, aa50.getAaz308());
/* 141 */         Ab02 ab02 = new Ab02();
/* 142 */         CopyEventBeanExtends.copy(ab31, ab02);
/* 143 */         ab02.setAae030(ab02.getAab050());
/* 144 */         ab02.setAab051("1");
/* 145 */         ab02.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 146 */         ab02.setAae036(HBUtil.getSysdate());
/* 147 */         ab02.setAaz040(Long.valueOf(HBUtil.getSequence("SQ_AAZ040")));
/* 148 */         list_ab02.add(ab02);
/* 149 */         time = ab02.getAab050();
/*     */ 
/*     */ 
/*     */       
/*     */       }
/* 154 */       else if ("AE51".equalsIgnoreCase(aa50.getAaz309())) {
/*     */         
/*     */         try {
/* 157 */           Ae51 ae51 = (Ae51)session.load(Ae51.class, aa50.getAaz308());
/* 158 */           list_ae51.add(ae51);
/* 159 */         } catch (Exception e) {
/* 160 */           throw new AppException("鑾峰彇浜嬩欢鏄庣粏鍑洪敊", e);
/*     */         
/*     */         }
/*     */ 
/*     */       
/*     */       }
/* 166 */       else if ("AB59".equalsIgnoreCase(aa50.getAaz309())) {
/* 167 */         OrgArchiveRegisterCardEventBS bs = new OrgArchiveRegisterCardEventBS();
/*     */         try {
/* 169 */           bs.load(aa50.getAaz308());
/* 170 */         } catch (Exception e) {
/* 171 */           throw new AppException("鑾峰彇浜嬩欢鏄庣粏鍑洪敊", e);
/*     */         } 
/*     */         try {
/* 174 */           bs.audit();
/* 175 */         } catch (Exception e) {
/* 176 */           throw new AppException("淇濆瓨浜嬩欢鍑洪敊", e);
/*     */         } 
/*     */       } 
/*     */     } 
/* 180 */     (new OrgInfoUpdataBS()).UpdateBankInfo(list_ae51);
/* 181 */     (new ArchivesPublicBS()).unitInsuredRelationMaintain(list_ab02, time.longValue());
/*     */     try {
/* 183 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 184 */     } catch (Exception e) {
/* 185 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/* 187 */     PrintManager.addBillPrint("JX01010006", "", "AAZ001 " + aaz001, true, 1);
/* 188 */     PrintManager.addBillPrint("JX01010005", "", "AAZ001 " + aaz001, true, 1);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cooperativemedicalcare\organizationregister\OrganizationRegisterVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
