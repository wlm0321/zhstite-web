/*     */ package WEB.com.insigma.siis.local.module.medicalmgmt.familybedreg;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.CheckRegDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.EgDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.FamilyBedRegBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.FamilyBedRegDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.RetCodeDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc41;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgDTO;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class FamilyBedRegVS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long aaz002;
/*     */   private Long aaz308;
/*     */   
/*     */   public void save(FamilyBedRegDTO fbrDTO) throws Exception {
/*  42 */     HBSession sess = HBUtil.getHBSession();
/*  43 */     String eae024 = "0";
/*  44 */     String eae025 = "I";
/*  45 */     String hql1 = "from Kc41 a where a.aae016 in ('6','0','4','5') and a.aac001 =" + fbrDTO.getAac001();
/*  46 */     Kc41 kc41old = (Kc41)sess.createQuery(hql1).uniqueResult();
/*  47 */     if (kc41old != null) {
/*  48 */       throw new AppException("璇ヤ汉鍛樻湁娌″鏍哥殑淇℃伅锛侊紒");
/*     */     }
/*  50 */     FamilyBedRegBS fbrBS = new FamilyBedRegBS();
/*  51 */     if (fbrDTO.getFlag().equals("2")) {
/*  52 */       fbrBS.goBack1(fbrDTO);
/*  53 */       eae024 = "2";
/*  54 */       eae025 = "D";
/*     */     } else {
/*     */       
/*  57 */       BusinessLogDTO logDto = new BusinessLogDTO();
/*  58 */       logDto.setAaa121("K10012");
/*     */       try {
/*  60 */         this.aaz002 = BusinessLogBS.initializeBusLog("K10012", "2");
/*  61 */         this.aaz308 = BusinessLogBS.initializeBusEvent(this.aaz002, "KC41");
/*  62 */       } catch (Exception e) {
/*  63 */         throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */       } 
/*     */       
/*  66 */       fbrDTO.setAaz002(this.aaz002);
/*  67 */       fbrDTO.setAaz308(this.aaz308);
/*     */       
/*  69 */       if (fbrDTO.getAaz267() != null) {
/*  70 */         fbrBS.goBack2(fbrDTO);
/*  71 */         eae024 = "1";
/*  72 */         eae025 = "U";
/*     */       } else {
/*  74 */         fbrDTO.setEka010("0");
/*     */       } 
/*  76 */       YgBS bs = new YgBS();
/*  77 */       YgDTO ygdto = new YgDTO();
/*  78 */       ygdto.setAaa121("K10012");
/*  79 */       ygdto.setAac001(fbrDTO.getAac001().toString());
/*  80 */       ygdto.setEae024(eae024);
/*  81 */       ygdto.setFunctionid("17a64f522d41e705381a7bcfe52940d1");
/*  82 */       ygdto.setFromdata("0");
/*  83 */       ygdto.setSyncStatus(eae025);
/*  84 */       ygdto.setSystemid("005");
/*  85 */       bs.shouli(ygdto);
/*     */ 
/*     */       
/*  88 */       fbrBS.saveInfo1(fbrDTO);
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
/*     */   public EgDTO checkMsgInfo(Long aac001) throws AppException {
/* 102 */     FamilyBedRegBS fbrBS = new FamilyBedRegBS();
/* 103 */     return fbrBS.isTheBody(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RetCodeDTO checkFamBedRelReg(CheckRegDTO chrDTO) throws AppException {
/* 114 */     FamilyBedRegBS fbrbs = new FamilyBedRegBS();
/* 115 */     return fbrbs.checkFamBedRelReg(chrDTO);
/*     */   }
/*     */ 
/*     */   
/*     */   public FamilyBedRegDTO getFamilyBedRegInfo(Long aac001) throws AppException {
/* 120 */     return (new FamilyBedRegBS()).getFamilyBedRegInfo(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(FamilyBedRegDTO fbrDTO) throws Exception {
/* 126 */     FamilyBedRegBS fbrbs = new FamilyBedRegBS();
/* 127 */     fbrbs.audit(fbrDTO);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\familybedreg\FamilyBedRegVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
