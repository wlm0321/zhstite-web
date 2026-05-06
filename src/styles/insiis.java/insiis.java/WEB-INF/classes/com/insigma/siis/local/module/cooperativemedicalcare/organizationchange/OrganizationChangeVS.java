/*     */ package WEB.com.insigma.siis.local.module.cooperativemedicalcare.organizationchange;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.HZYLnewpeopleBS;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.OrganizationChangeBS;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.OrganizationChangeDTO;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.PersonHZYLDTO;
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
/*     */ public class OrganizationChangeVS
/*     */   extends VSSupport
/*     */ {
/*     */   public String getAab004(String aab001) throws AppException {
/*  32 */     HBSession sess = HBUtil.getHBSession();
/*  33 */     Query queryAb01 = sess.createQuery("from Ab01 where aab001=:aab001");
/*  34 */     queryAb01.setString("aab001", aab001);
/*  35 */     List<Ab01> ab01List = queryAb01.list();
/*  36 */     if (ab01List.size() > 0) {
/*  37 */       Query queryAe10 = sess.createQuery("from Ae10 where aaz001=:aaz001");
/*  38 */       queryAe10.setLong("aaz001", ((Ab01)ab01List.get(0)).getAaz001().longValue());
/*  39 */       List<Ae10> ae10List = queryAe10.list();
/*  40 */       if (ae10List.size() > 0) {
/*  41 */         return ((Ae10)ae10List.get(0)).getAab004();
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/*  46 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getAaz001ByAac001(Long aac001) throws AppException {
/*  56 */     HBSession sess = HBUtil.getHBSession();
/*  57 */     Query queryAc20 = sess.createQuery("from Ac20 where aae140='25' and aac001=:aac001");
/*  58 */     queryAc20.setLong("aac001", aac001.longValue());
/*  59 */     List<Ac20> ac20List = queryAc20.list();
/*  60 */     if (ac20List.size() > 0) {
/*  61 */       return ((Ac20)ac20List.get(0)).getAaz001();
/*     */     }
/*  63 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAab001ByAaz001(Long aaz001) throws AppException {
/*  74 */     HBSession sess = HBUtil.getHBSession();
/*  75 */     Query queryAb01 = sess.createQuery("from Ab01 where aaz001=:aaz001");
/*  76 */     queryAb01.setLong("aaz001", aaz001.longValue());
/*  77 */     List<Ab01> ab01List = queryAb01.list();
/*  78 */     if (ab01List.size() > 0) {
/*  79 */       return ((Ab01)ab01List.get(0)).getAab001();
/*     */     }
/*  81 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean opinionOrganization(Long aaz001) throws AppException {
/*  86 */     return (new HZYLnewpeopleBS()).opinionOrganization(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PersonHZYLDTO getAcn2ByAcc001(Long aac001) throws AppException {
/*  97 */     return (new HZYLnewpeopleBS()).getAcn2ByAcc001(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<PersonHZYLDTO> getAcn2sByAaz001(Long aaz001) throws AppException {
/* 107 */     return (new OrganizationChangeBS()).getAcn2sByAaz001(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<PersonHZYLDTO> getAcn2s(Long aac001, Long aaz001) throws AppException {
/* 117 */     return (new OrganizationChangeBS()).getAcn2s(aac001, aaz001);
/*     */   }
/*     */ 
/*     */   
/*     */   public Long save(OrganizationChangeDTO dto) throws AppException {
/* 122 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 123 */     Long aaz002 = null;
/*     */     try {
/* 125 */       aaz002 = BusinessLogBS.initializeBusLog("N20006", "1");
/* 126 */     } catch (Exception e) {
/* 127 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 129 */     OrganizationChangeBS bs = new OrganizationChangeBS();
/* 130 */     bs.save(dto, aaz002);
/* 131 */     AuditManager.addAudit(aaz002);
/* 132 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 140 */     OrganizationChangeBS bs = new OrganizationChangeBS();
/* 141 */     bs.audit(aaz002);
/* 142 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cooperativemedicalcare\organizationchange\OrganizationChangeVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
