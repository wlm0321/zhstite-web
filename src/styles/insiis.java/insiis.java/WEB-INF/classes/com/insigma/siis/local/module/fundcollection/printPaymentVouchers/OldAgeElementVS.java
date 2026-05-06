/*     */ package WEB.com.insigma.siis.local.module.fundcollection.printPaymentVouchers;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AccountBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ic03;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Kc05;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPublicBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeElementBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeElementDTO;
/*     */ import com.insigma.siis.local.module.fundcollection.printPaymentVouchers.PrintOldAgeElementDTO;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class OldAgeElementVS
/*     */   extends VSSupport
/*     */ {
/*     */   public KeyAndValueDTO<String, String> personHjandState(Long aac001) throws AppException {
/*  36 */     return (new OldAgeElementBS()).personHjandState(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<OldAgeElementDTO> retriveElementsInfo(Long aac001) throws AppException {
/*  45 */     return (new OldAgeElementBS()).retriveElementsInfo(aac001);
/*     */   }
/*     */   public String checkChargeOrNot(Long aac001) throws AppException {
/*  48 */     return (new OldAgeElementBS()).checkChargeOrNot(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(PrintOldAgeElementDTO oaedto) throws AppException {
/*  56 */     Long aaz002 = null;
/*     */     try {
/*  58 */       aaz002 = BusinessLogBS.initializeBusLog("I10013", "1");
/*  59 */     } catch (Exception e) {
/*  60 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/*     */     
/*  63 */     Long aac001 = Long.valueOf(oaedto.getAac001());
/*  64 */     Long aae035 = (new SysCal()).getOpym();
/*  65 */     (new BenefitPublicBS()).createElementInfo(aac001, aaz002, aae035);
/*  66 */     PeopleInsuranceDTO dto = (new PersonnelCollectBS()).getPersonInsureInfo(aac001, "10");
/*  67 */     Long aaz159 = dto.getAaz159();
/*  68 */     AccountBS.accountBalanceacCrual(aaz159, aae035, "1");
/*  69 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */   public String checkAae140(Long aac001) throws AppException {
/*  72 */     HBSession sess = HBUtil.getHBSession();
/*  73 */     String aae140 = "";
/*  74 */     List<Ac20> li1 = sess.createQuery("from Ac20 where aae140='10' and aac001=" + aac001).list();
/*  75 */     if (li1.size() == 0 || li1.isEmpty())
/*     */     {
/*  77 */       aae140 = "璇ヤ汉鍛樻棤浼佷笟鍙備繚";
/*     */     }
/*  79 */     List<Ic03> li2 = sess.createQuery("from Ic03 where eac071 in('3','2','7','8') and aac001=" + aac001 + 
/*  80 */         " and aaz159=" + ((Ac20)li1.get(0)).getAaz159()).list();
/*  81 */     if (li2.size() != 0)
/*     */     {
/*  83 */       aae140 = "璇ヤ汉鍛樹紒涓氬吇鑰佸凡鍋氳繃杞Щ";
/*     */     }
/*  85 */     return aae140;
/*     */   }
/*     */   public String checkAe140_20(Long aac001) throws AppException {
/*  88 */     HBSession sess = HBUtil.getHBSession();
/*  89 */     String aae140 = "";
/*  90 */     List<Ac20> li1 = sess.createQuery("from Ac20 where aae140='20' and aac001=" + aac001).list();
/*  91 */     if (li1.size() == 0 || li1.isEmpty())
/*     */     {
/*  93 */       aae140 = "璇ヤ汉鍛樻棤鍖荤枟鍙備繚";
/*     */     }
/*  95 */     List<Kc05> li2 = sess.createQuery("from Kc05 where eac071 in('3','2','7','8') and aac001=" + aac001 + 
/*  96 */         " and aaz159=" + ((Ac20)li1.get(0)).getAaz159()).list();
/*  97 */     if (li2.size() != 0)
/*     */     {
/*  99 */       aae140 = "璇ヤ汉鍛樺尰鐤椾繚闄╁凡鍋氳繃杞Щ";
/*     */     }
/* 101 */     return aae140;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\printPaymentVouchers\OldAgeElementVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
