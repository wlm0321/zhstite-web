/*     */ package WEB.com.insigma.siis.local.webservice.dto.getapppayinfo;
/*     */ 
/*     */ import com.insigma.siis.local.webservice.dto.alluse.ParamDTO;
/*     */ import com.insigma.siis.local.webservice.dto.getapppayinfo.RootRequestDTO;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class GetAppPayInfosDTO
/*     */ {
/*     */   String PAYERSFZ;
/*     */   String PAYERMOBILE;
/*     */   String PAYEREMAIL;
/*     */   String PAYERDEFINE1;
/*     */   String PAYERDEFINE2;
/*     */   String ENTERCODE;
/*     */   String REGICODE;
/*     */   Long aaz223;
/*     */   
/*     */   public GetAppPayInfosDTO() {}
/*     */   
/*     */   public GetAppPayInfosDTO(RootRequestDTO send) {
/*  24 */     List<ParamDTO> params = send.getREQUEST().getPARAM();
/*  25 */     for (int i = 0; i < params.size(); i++) {
/*  26 */       if ("PAYERSFZ".equals(((ParamDTO)params.get(i)).getNAME())) {
/*  27 */         this.PAYERSFZ = (((ParamDTO)params.get(i)).getVALUE() == null) ? "" : (
/*  28 */           (ParamDTO)params.get(i)).getVALUE();
/*  29 */       } else if ("PAYERMOBILE".equals(((ParamDTO)params.get(i)).getNAME())) {
/*  30 */         this.PAYERMOBILE = (((ParamDTO)params.get(i)).getVALUE() == null) ? "" : (
/*  31 */           (ParamDTO)params.get(i)).getVALUE();
/*  32 */       } else if ("PAYEREMAIL".equals(((ParamDTO)params.get(i)).getNAME())) {
/*  33 */         this.PAYEREMAIL = (((ParamDTO)params.get(i)).getVALUE() == null) ? "" : (
/*  34 */           (ParamDTO)params.get(i)).getVALUE();
/*  35 */       } else if ("PAYERDEFINE1".equals(((ParamDTO)params.get(i)).getNAME())) {
/*  36 */         this.PAYERDEFINE1 = (((ParamDTO)params.get(i)).getVALUE() == null) ? "" : (
/*  37 */           (ParamDTO)params.get(i)).getVALUE();
/*  38 */       } else if ("PAYERDEFINE2".equals(((ParamDTO)params.get(i)).getNAME())) {
/*  39 */         this.PAYERDEFINE2 = (((ParamDTO)params.get(i)).getVALUE() == null) ? "" : (
/*  40 */           (ParamDTO)params.get(i)).getVALUE();
/*  41 */       } else if ("ENTERCODE".equals(((ParamDTO)params.get(i)).getNAME())) {
/*  42 */         this.ENTERCODE = (((ParamDTO)params.get(i)).getVALUE() == null) ? "" : (
/*  43 */           (ParamDTO)params.get(i)).getVALUE();
/*  44 */       } else if ("REGICODE".equals(((ParamDTO)params.get(i)).getNAME())) {
/*  45 */         this.REGICODE = (((ParamDTO)params.get(i)).getVALUE() == null) ? "" : (
/*  46 */           (ParamDTO)params.get(i)).getVALUE();
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public String getPAYERSFZ() {
/*  52 */     return this.PAYERSFZ;
/*     */   }
/*     */   
/*     */   public void setPAYERSFZ(String pAYERSFZ) {
/*  56 */     this.PAYERSFZ = pAYERSFZ;
/*     */   }
/*     */   
/*     */   public String getPAYERMOBILE() {
/*  60 */     return this.PAYERMOBILE;
/*     */   }
/*     */   
/*     */   public void setPAYERMOBILE(String pAYERMOBILE) {
/*  64 */     this.PAYERMOBILE = pAYERMOBILE;
/*     */   }
/*     */   
/*     */   public String getPAYEREMAIL() {
/*  68 */     return this.PAYEREMAIL;
/*     */   }
/*     */   
/*     */   public void setPAYEREMAIL(String pAYEREMAIL) {
/*  72 */     this.PAYEREMAIL = pAYEREMAIL;
/*     */   }
/*     */   
/*     */   public String getPAYERDEFINE1() {
/*  76 */     return this.PAYERDEFINE1;
/*     */   }
/*     */   
/*     */   public void setPAYERDEFINE1(String pAYERDEFINE1) {
/*  80 */     this.PAYERDEFINE1 = pAYERDEFINE1;
/*     */   }
/*     */   
/*     */   public String getPAYERDEFINE2() {
/*  84 */     return this.PAYERDEFINE2;
/*     */   }
/*     */   
/*     */   public void setPAYERDEFINE2(String pAYERDEFINE2) {
/*  88 */     this.PAYERDEFINE2 = pAYERDEFINE2;
/*     */   }
/*     */   
/*     */   public String getENTERCODE() {
/*  92 */     return this.ENTERCODE;
/*     */   }
/*     */   
/*     */   public void setENTERCODE(String eNTERCODE) {
/*  96 */     this.ENTERCODE = eNTERCODE;
/*     */   }
/*     */   
/*     */   public String getREGICODE() {
/* 100 */     return this.REGICODE;
/*     */   }
/*     */   
/*     */   public void setREGICODE(String rEGICODE) {
/* 104 */     this.REGICODE = rEGICODE;
/*     */   }
/*     */   
/*     */   public Long getAaz223() {
/* 108 */     return this.aaz223;
/*     */   }
/*     */   
/*     */   public void setAaz223(Long aaz223) {
/* 112 */     this.aaz223 = aaz223;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\webservice\dto\getapppayinfo\GetAppPayInfosDTO.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
