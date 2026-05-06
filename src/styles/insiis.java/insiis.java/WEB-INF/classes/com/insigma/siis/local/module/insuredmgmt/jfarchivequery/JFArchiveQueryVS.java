/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.jfarchivequery;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AccoutPublicBS;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.Ica5DTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveQueryDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelShuXingDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PropertyAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PropertyAlterDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalquery.Ac58DTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalquery.MedicalQueryBS;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import java.util.List;
/*     */ 
/*     */ public class JFArchiveQueryVS
/*     */   extends VSSupport {
/*     */   public Ac58DTO getAccountSum(Long aac001) throws AppException {
/*  25 */     return (new MedicalQueryBS()).getAccountSum(aac001);
/*     */   }
/*     */   
/*     */   public String getAaa005() throws AppException {
/*  29 */     PersonPublicBS bs = new PersonPublicBS();
/*  30 */     return bs.getAaa005();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO> getAae140KeyAndValue(Long aac001) throws AppException {
/*  41 */     PersonPublicBS bs = new PersonPublicBS();
/*  42 */     return bs.getAae140KeyAndValue(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<PersonnelInsuranceDTO> getAc02Ac20Info(Long aac001, String aae140, String aae030, String aae031, String aac008, String aac031) throws AppException {
/*  52 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/*  53 */     Long aae030_begin = null;
/*  54 */     Long aae031_end = null;
/*  55 */     if (aae030 != null && !aae030.equalsIgnoreCase("")) {
/*  56 */       aae030_begin = DateUtil.strDateToNum(aae030);
/*     */     }
/*  58 */     if (aae031 != null && !aae031.equalsIgnoreCase("")) {
/*  59 */       aae031_end = DateUtil.strDateToNum(aae031);
/*     */     }
/*  61 */     return bs.getInsureInfo(aac001, aae140, aae030_begin, aae031_end, aac008, aac031);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ica5DTO> getIca5Info(Long aac001, String aae140) throws AppException {
/*  71 */     UnitsPublicBS bs = new UnitsPublicBS();
/*  72 */     return bs.getIca5Info(aac001, aae140);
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
/*     */   public ArchiveQueryDTO getInsureCollectInfonos(Long aac001, String aae140, String aae003beg, String aae003end) throws AppException {
/*  84 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/*  85 */     Long aae003begin = null;
/*  86 */     Long aae003en = null;
/*  87 */     if (aae003beg != null && !aae003beg.equalsIgnoreCase("")) {
/*  88 */       aae003begin = DateUtil.strDateToNum(aae003beg);
/*     */     }
/*  90 */     if (aae003end != null && !aae003end.equalsIgnoreCase("")) {
/*  91 */       aae003en = DateUtil.strDateToNum(aae003end);
/*     */     }
/*  93 */     return bs.getInsureCollectInfonos(aac001, aae140, aae003begin, aae003en);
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
/*     */   public ArchiveQueryDTO getInsureCollectInfo(Long aac001, String aae140, String aae003beg, String aae003end, String aae078, String aac008, String aae017) throws AppException {
/* 107 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/* 108 */     Long aae003begin = null;
/* 109 */     Long aae003en = null;
/* 110 */     if (aae003beg != null && !aae003beg.equalsIgnoreCase("")) {
/* 111 */       aae003begin = DateUtil.strDateToNum(aae003beg);
/*     */     }
/* 113 */     if (aae003end != null && !aae003end.equalsIgnoreCase("")) {
/* 114 */       aae003en = DateUtil.strDateToNum(aae003end);
/*     */     }
/* 116 */     return bs.getInsureCollectInfotwo(aac001, aae140, aae003begin, aae003en, aae078, aac008, aae017);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ArchiveQueryDTO getOldAgeAccountInfo(Long aac001, String aae140) throws AppException {
/* 126 */     AccoutPublicBS bs = new AccoutPublicBS();
/* 127 */     return bs.getOldAgeAccountInfo(aac001, aae140);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PropertyAlterDTO getPersonnelBasicInfo(Long aac001) throws AppException {
/* 138 */     PropertyAlterBS bs = new PropertyAlterBS();
/* 139 */     PropertyAlterDTO dto = bs.getPersonInfo(aac001);
/* 140 */     return dto;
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
/*     */   public List<PersonnelInsuranceDTO> getPersonnelInsuranceInfo(Long aac001, String eac070, String queryFlag) throws AppException {
/* 153 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/* 154 */     return bs.getPersonnelInsuranceInfoFromAc02AndAc20(aac001, eac070, queryFlag);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PersonnelShuXingDTO getPersonnelProperty(Long aac001) throws AppException {
/* 164 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 165 */     return bs.getPersonnelShuXing1(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ArchiveQueryDTO getPersonArchiveQuery(Long aac001) throws AppException {
/* 174 */     PersonPublicBS bs = new PersonPublicBS();
/* 175 */     return bs.getPersonArchiveQuery(aac001, "change");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\jfarchivequery\JFArchiveQueryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
