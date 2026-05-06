/*     */ package WEB.com.insigma.siis.local.module.accoutmgmt.yearendaccount;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.OldageAccountBS;
/*     */ import com.insigma.siis.local.module.accoutmgmt.yearendaccount.YearEndAccountDTO;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class YearEndAccountVS
/*     */   extends VSSupport
/*     */ {
/*     */   public void save(YearEndAccountDTO dto) throws AppException {
/*  20 */     String insure = "";
/*  21 */     if (dto.getOld10_v() != null && !"".equals(dto.getOld10_v())) {
/*  22 */       insure = "'10'";
/*     */     }
/*  24 */     if (dto.getOld11_v() != null && !"".equals(dto.getOld11_v())) {
/*  25 */       if (!"".equals(insure)) {
/*  26 */         insure = String.valueOf(insure) + ",'11'";
/*     */       } else {
/*  28 */         insure = "'11'";
/*     */       } 
/*     */     }
/*  31 */     if (dto.getOld12_v() != null && !"".equals(dto.getOld12_v())) {
/*  32 */       if (!"".equals(insure)) {
/*  33 */         insure = String.valueOf(insure) + ",'12'";
/*     */       } else {
/*  35 */         insure = "'12'";
/*     */       } 
/*     */     }
/*  38 */     if (dto.getOld13_v() != null && !"".equals(dto.getOld13_v())) {
/*  39 */       if (!"".equals(insure)) {
/*  40 */         insure = String.valueOf(insure) + ",'13'";
/*     */       } else {
/*  42 */         insure = "'13'";
/*     */       } 
/*     */     }
/*  45 */     if (dto.getOld14_v() != null && !"".equals(dto.getOld14_v())) {
/*  46 */       if (!"".equals(insure)) {
/*  47 */         insure = String.valueOf(insure) + ",'14'";
/*     */       } else {
/*  49 */         insure = "'14'";
/*     */       } 
/*     */     }
/*  52 */     if (dto.getOld15_v() != null && !"".equals(dto.getOld15_v())) {
/*  53 */       if (!"".equals(insure)) {
/*  54 */         insure = String.valueOf(insure) + ",'15'";
/*     */       } else {
/*  56 */         insure = "'15'";
/*     */       } 
/*     */     }
/*  59 */     if ("".equals(insure)) {
/*  60 */       insure = "''";
/*     */     }
/*  62 */     if (!"''".equalsIgnoreCase(insure)) {
/*  63 */       OldageAccountBS.yearAccountCarryForward(dto.getAae002(), insure);
/*     */     }
/*     */     
/*  66 */     String retireInsure = "";
/*  67 */     if (dto.getOld10_rv() != null && !"".equals(dto.getOld10_rv())) {
/*  68 */       retireInsure = "'10'";
/*     */     }
/*  70 */     if (dto.getOld11_rv() != null && !"".equals(dto.getOld11_rv())) {
/*  71 */       if (!"".equals(retireInsure)) {
/*  72 */         retireInsure = String.valueOf(retireInsure) + ",'11'";
/*     */       } else {
/*  74 */         retireInsure = "'11'";
/*     */       } 
/*     */     }
/*  77 */     if (dto.getOld12_rv() != null && !"".equals(dto.getOld12_rv())) {
/*  78 */       if (!"".equals(retireInsure)) {
/*  79 */         retireInsure = String.valueOf(retireInsure) + ",'12'";
/*     */       } else {
/*  81 */         retireInsure = "'12'";
/*     */       } 
/*     */     }
/*  84 */     if (dto.getOld13_rv() != null && !"".equals(dto.getOld13_rv())) {
/*  85 */       if (!"".equals(retireInsure)) {
/*  86 */         retireInsure = String.valueOf(retireInsure) + ",'13'";
/*     */       } else {
/*  88 */         retireInsure = "'13'";
/*     */       } 
/*     */     }
/*  91 */     if (dto.getOld14_rv() != null && !"".equals(dto.getOld14_rv())) {
/*  92 */       if (!"".equals(retireInsure)) {
/*  93 */         retireInsure = String.valueOf(retireInsure) + ",'14'";
/*     */       } else {
/*  95 */         retireInsure = "'14'";
/*     */       } 
/*     */     }
/*  98 */     if (dto.getOld15_rv() != null && !"".equals(dto.getOld15_rv())) {
/*  99 */       if (!"".equals(retireInsure)) {
/* 100 */         retireInsure = String.valueOf(retireInsure) + ",'15'";
/*     */       } else {
/* 102 */         retireInsure = "'15'";
/*     */       } 
/*     */     }
/* 105 */     if ("".equals(retireInsure)) {
/* 106 */       retireInsure = "''";
/*     */     }
/* 108 */     if (!"''".equalsIgnoreCase(retireInsure))
/* 109 */       OldageAccountBS.yearRetireAccCarryForward(dto.getAae002(), retireInsure); 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\accoutmgmt\yearendaccount\YearEndAccountVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
