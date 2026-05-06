/*     */ package WEB.com.insigma.siis.local.module.unemploymentmgmt.unempolymentins;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelShuXingDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20ac25;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.CollectArrearageDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.unemployment.bs.TotalMonthsDTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentReg1DTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentRegEventBS;
/*     */ import com.insigma.siis.local.module.unemploymentmgmt.unempolymentins.UnemploymentInsDTO;
/*     */ import com.insigma.siis.local.module.unemploymentmgmt.unempolymentins.UnempolymentinsBS;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class UnempolymentinsVS
/*     */   extends VSSupport
/*     */ {
/*     */   public PersonnelShuXingDTO shuxingDao(Long aac001) throws AppException {
/*  28 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  29 */     return bs.getshuxingDao(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public UnemploymentReg1DTO checkCanIns(Long aac001) throws AppException {
/*  39 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/*  40 */     PeopleInsuranceDTO personelDto = personnelCollectBS.getPersonInsureInfo(aac001, "50");
/*     */     
/*  42 */     String ajc090 = "";
/*  43 */     String aac031 = ((Ac20ac25)personelDto.getAc20List().get(0)).getAac031();
/*  44 */     if (aac031.equals("1")) {
/*     */       
/*  46 */       ajc090 = DateUtil.formatDate((new SysCal()).getSysdate());
/*     */     } else {
/*  48 */       long aae030 = ((Ac20ac25)personelDto.getAc20List().get(0)).getAae030().longValue();
/*  49 */       if (aae030 > 1000000L) {
/*  50 */         ajc090 = String.valueOf(aae030 / 10000L) + "-";
/*  51 */         long month = aae030 % 10000L / 100L;
/*  52 */         if (month < 10L) {
/*  53 */           ajc090 = String.valueOf(ajc090) + "0" + month + "-";
/*     */         } else {
/*  55 */           ajc090 = String.valueOf(ajc090) + month + "-";
/*     */         } 
/*     */         
/*  58 */         long day = aae030 % 100L;
/*  59 */         if (day < 10L) {
/*  60 */           ajc090 = String.valueOf(ajc090) + "0" + day;
/*     */         } else {
/*  62 */           ajc090 = String.valueOf(ajc090) + day;
/*     */         } 
/*     */       } else {
/*  65 */         ajc090 = String.valueOf(aae030 / 100L) + "-";
/*  66 */         long month = aae030 % 100L;
/*  67 */         if (month < 10L) {
/*  68 */           ajc090 = String.valueOf(ajc090) + "0" + month + "-01";
/*     */         } else {
/*  70 */           ajc090 = String.valueOf(ajc090) + month + "-01";
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/*  76 */     UnemploymentRegEventBS regBS = new UnemploymentRegEventBS();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  82 */     UnemploymentReg1DTO dto1 = new UnemploymentReg1DTO();
/*  83 */     dto1.setAae013(regBS.checkaae013(aac001));
/*  84 */     dto1.setAjc090(ajc090);
/*     */ 
/*     */     
/*  87 */     return dto1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(UnemploymentInsDTO unemploymentInsDTO) throws AppException {
/*  94 */     UnempolymentinsBS unempolymentinsBS = new UnempolymentinsBS();
/*  95 */     unempolymentinsBS.save(unemploymentInsDTO);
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
/*     */   public TotalMonthsDTO calcTotalMonthsIns(Long aac001) throws AppException {
/* 115 */     return (new UnemploymentRegEventBS()).calcTotalMonth(aac001);
/*     */   }
/*     */ 
/*     */   
/*     */   public List<CollectArrearageDTO> retrieveOweIns(Long aac001) throws AppException {
/* 120 */     String aae140 = "50";
/* 121 */     List<CollectArrearageDTO> oweList = (new PersonnelCollectBS())
/* 122 */       .getCollectArrearage(aac001.longValue(), aae140);
/* 123 */     return oweList;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\modul\\unemploymentmgm\\unempolymentins\UnempolymentinsVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
