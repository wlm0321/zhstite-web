/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.OldageAccountBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BankAccountInfoBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPublicBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FixBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd7;
/*     */ import com.insigma.siis.local.business.common.entity.Ae02;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitTerminateDTO;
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
/*     */ 
/*     */ 
/*     */ public class BenefitTerminateEventBS
/*     */   extends BenefitChangeEventBS
/*     */ {
/*     */   private BenefitTerminateDTO benefitTerminateDTO;
/*     */   
/*     */   public void isInHospital(Long aac001) throws AppException {}
/*     */   
/*     */   public BenefitTerminateDTO canChange(Long aac001, String param1) throws AppException {
/*  51 */     HBSession sess = HBUtil.getHBSession();
/*  52 */     this.benefitTerminateDTO = new BenefitTerminateDTO();
/*  53 */     String hql = null;
/*     */     
/*  55 */     if (param1.equals("RTTRMT_CALC_CORP")) {
/*  56 */       hql = "from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in ('10','13','16')";
/*  57 */     } else if (param1.equals("RTTRMT_CALC_GOV")) {
/*  58 */       hql = "from Ac60 t where t.id.aac001=:aac001 and t.id.eae003='11'";
/*     */     } else {
/*  60 */       throw new AppException("缁堟涓氬姟绫诲瀷璁剧疆涓嶆纭紒");
/*     */     } 
/*     */     
/*  63 */     Query query = sess.createQuery(hql);
/*  64 */     query.setLong("aac001", aac001.longValue());
/*  65 */     List<Ac60> Ac60List = query.list();
/*     */     
/*  67 */     if (Ac60List.isEmpty()) {
/*  68 */       throw new AppException("璇ヤ汉鍛樹笉浜彈璇ュ吇鑰侀€€浼戝緟閬囷紒");
/*     */     }
/*  70 */     if (((Ac60)Ac60List.get(0)).getAae116().equals("2")) {
/*  71 */       throw new AppException("璇ヤ汉鍛樺浜庣粓姝㈢姸鎬侊紒");
/*     */     }
/*  73 */     this.benefitTerminateDTO.setAaz159(((Ac60)Ac60List.get(0)).getAaz159());
/*     */ 
/*     */     
/*  76 */     if (param1.equals("RTTRMT_CALC_CORP")) {
/*  77 */       if (!BenefitPublicBS.isUserArea(((Ac60)Ac60List.get(0)).getAaz001())) {
/*  78 */         throw new AppException("鎮ㄦ病鏈夎鍗曚綅鐨勬搷浣滄潈闄愶紒");
/*     */       }
/*  80 */     } else if (param1.equals("RTTRMT_CALC_GOV") && 
/*  81 */       !BenefitPublicBS.isUserArea(((Ac60)Ac60List.get(0)).getAaz001())) {
/*  82 */       throw new AppException("鎮ㄦ病鏈夎鍗曚綅鐨勬搷浣滄潈闄愶紒");
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/*  87 */     String hql_acd7 = "from Acd7 a where a.aac001=:aac001 and a.eae003=:eae003 and a.eac059='1003' order by a.aaz308 desc";
/*  88 */     Query query_acd7 = sess.createQuery(hql_acd7);
/*  89 */     query_acd7.setLong("aac001", aac001.longValue());
/*  90 */     query_acd7.setString("eae003", ((Ac60)Ac60List.get(0)).getId().getEae003());
/*  91 */     List<Acd7> Acd7List = query_acd7.list();
/*     */     
/*  93 */     if (Acd7List.size() > 0) {
/*  94 */       Long aaz002 = ((Acd7)Acd7List.get(0)).getAaz002();
/*  95 */       Ae02 ae02 = (Ae02)sess.load(Ae02.class, aaz002);
/*  96 */       if (ae02.getAae016().equals("0")) {
/*  97 */         throw new AppException("璇ヤ汉鍛橀€€浼戝緟閬囧凡缁忕粓姝紝浣嗚繕鏈鏍革紝璇峰姞蹇鏍歌繘搴︼紒");
/*     */       }
/*     */     } 
/*     */     
/* 101 */     this.benefitTerminateDTO.setEae003(((Ac60)Ac60List.get(0)).getId().getEae003());
/* 102 */     this.benefitTerminateDTO.setAaz001(((Ac60)Ac60List.get(0)).getAaz001());
/* 103 */     this.benefitTerminateDTO.setEac059("1003");
/* 104 */     List<FixBenefitItemDTO> oldLst = BenefitPayBS.retrieveFixBenefitItems(aac001, ((Ac60)Ac60List.get(0)).getId().getEae003());
/* 105 */     for (int i = 0; i < oldLst.size(); i++) {
/* 106 */       String aaa036 = ((FixBenefitItemDTO)oldLst.get(i)).getAaa036();
/* 107 */       Query aa17Query = HBUtil.getHBSession().createQuery("select t.aaa037 from Aa17 t where t.aaa036=:aaa036");
/* 108 */       aa17Query.setString("aaa036", aaa036);
/* 109 */       String aaa037 = aa17Query.list().get(0);
/* 110 */       ((FixBenefitItemDTO)oldLst.get(i)).setAaa037(aaa037);
/*     */     } 
/*     */     
/* 113 */     this.benefitTerminateDTO.setOldLst(oldLst);
/* 114 */     return this.benefitTerminateDTO;
/*     */   }
/*     */   
/*     */   public void audit() throws AppException {
/* 118 */     super.audit();
/*     */     
/* 120 */     BenefitChangeDTO benefitChangeDTO = getBenefitChangeDTO();
/*     */     
/* 122 */     OldageAccountBS.calculatertOldAgeAccount(benefitChangeDTO.getAaz159(), benefitChangeDTO.getEac061(), "4");
/*     */ 
/*     */     
/* 125 */     BankAccountInfoBS.setInsureStateIsTerminate(benefitChangeDTO.getAaz159(), benefitChangeDTO.getAaz308());
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\BenefitTerminateEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
