/*     */ package WEB.com.insigma.siis.local.module.cooperativemedicalcare.renewalofinsurance;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.FindJBPeopleDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.HZYLBackDTO;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.HZYLSaveDTO;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.HZYLnewpeopleBS;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.RenewalOfInsuranceBS;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.ZhenAndCunDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.JBnewpeopleBS;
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
/*     */ public class RenewalOfInsuranceVS
/*     */   extends VSSupport
/*     */ {
/*     */   public ZhenAndCunDTO zhenAndCunByAaz001(Long aaz001) throws AppException {
/*  38 */     return (new HZYLnewpeopleBS()).zhenAndCunByAaz001(aaz001);
/*     */   }
/*     */   
/*     */   public Ac01 aac001_find(String eac001) throws AppException {
/*  42 */     HBSession sess = HBUtil.getHBSession();
/*  43 */     Query queryAc01 = sess.createQuery("from Ac01 where eac001=:eac001");
/*  44 */     queryAc01.setString("eac001", eac001);
/*  45 */     List<Ac01> ac01List = queryAc01.list();
/*  46 */     if (ac01List.size() > 0) {
/*  47 */       return ac01List.get(0);
/*     */     }
/*  49 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HZYLBackDTO getACN2(Long aac001) throws AppException {
/*  60 */     HBSession sess = HBUtil.getHBSession();
/*  61 */     Query queryAc20 = sess.createQuery("from Ac20 where aae140='25' and aac001=:aac001 and aac031='1'");
/*  62 */     queryAc20.setLong("aac001", aac001.longValue());
/*  63 */     List<Ac20> ac20List = queryAc20.list();
/*  64 */     if (ac20List.size() <= 0)
/*     */     {
/*     */       
/*  67 */       throw new AppException("璇ヤ汉鍛樻病鏈夊弬淇濆眳姘戝尰淇濓紝濡傝鍙備繚璇峰埌鏂板弬淇濅腑鍋氫笟鍔?);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*  72 */     return (new HZYLnewpeopleBS()).getACN2(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean opinionHZYL(Long aaz001) throws AppException {
/*  80 */     return (new HZYLnewpeopleBS()).opinionHZYL(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getJBdjcx(Long aac001) throws AppException {
/*  91 */     JBnewpeopleBS bs = new JBnewpeopleBS();
/*  92 */     List<FindJBPeopleDTO> dtoLst = bs.getJBdjcx(aac001);
/*  93 */     if (dtoLst != null && !dtoLst.isEmpty()) {
/*  94 */       return false;
/*     */     }
/*  96 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(HZYLSaveDTO dto) throws AppException {
/* 105 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 106 */     Long aaz002 = null;
/*     */     try {
/* 108 */       aaz002 = BusinessLogBS.initializeBusLog("N20001", "1");
/* 109 */     } catch (Exception e) {
/* 110 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 112 */     dto.setAaz002(aaz002);
/*     */     
/* 114 */     RenewalOfInsuranceBS bs = new RenewalOfInsuranceBS();
/* 115 */     bs.save(dto);
/*     */     
/* 117 */     AuditManager.addAudit(aaz002);
/* 118 */     return aaz002;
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
/*     */   public void audit(Long aaz002) throws AppException {
/* 133 */     RenewalOfInsuranceBS bs = new RenewalOfInsuranceBS();
/* 134 */     bs.audit(aaz002);
/* 135 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cooperativemedicalcare\renewalofinsurance\RenewalOfInsuranceVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
