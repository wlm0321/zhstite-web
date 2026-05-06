/*     */ package WEB.com.insigma.siis.local.webservice.dto.getrefundinfo;
/*     */ 
/*     */ import com.insigma.siis.local.webservice.dto.alluse.ParamDTO;
/*     */ import com.insigma.siis.local.webservice.dto.getrefundinfo.RootRequestDTO;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class GetReFundInfoDTO
/*     */ {
/*     */   private String NOTICENO;
/*     */   private String CHANNELNO;
/*     */   private String ORIGINALNOTICENO;
/*     */   private String PAYLISTNO;
/*     */   private String PAYNO;
/*     */   private String CERTIFICATENO;
/*     */   private String YWCODE;
/*     */   private String TRADECODE;
/*     */   private String TRADENAME;
/*     */   private String WAYCODE;
/*     */   private String WAYNAME;
/*     */   private String TRADENO;
/*     */   private String TRADEDATE;
/*     */   private String CHECKCODE;
/*     */   private String PAYMONEY;
/*     */   private String PAYDATE;
/*     */   private String PAYTIME;
/*     */   
/*     */   public GetReFundInfoDTO() {}
/*     */   
/*     */   public GetReFundInfoDTO(RootRequestDTO send) {
/*  32 */     List<ParamDTO> params = send.getREQUEST().getPARAM();
/*  33 */     for (int i = 0; i < params.size(); i++) {
/*  34 */       if ("NOTICENO".equals(((ParamDTO)params.get(i)).getNAME())) {
/*  35 */         this.NOTICENO = (((ParamDTO)params.get(i)).getVALUE() == null) ? "" : (
/*  36 */           (ParamDTO)params.get(i)).getVALUE();
/*  37 */       } else if ("CHANNELNO".equals(((ParamDTO)params.get(i)).getNAME())) {
/*  38 */         this.CHANNELNO = (((ParamDTO)params.get(i)).getVALUE() == null) ? "" : (
/*  39 */           (ParamDTO)params.get(i)).getVALUE();
/*  40 */       } else if ("ORIGINALNOTICENO".equals(((ParamDTO)params.get(i)).getNAME())) {
/*  41 */         this.ORIGINALNOTICENO = (((ParamDTO)params.get(i)).getVALUE() == null) ? "" : (
/*  42 */           (ParamDTO)params.get(i)).getVALUE();
/*  43 */       } else if ("PAYLISTNO".equals(((ParamDTO)params.get(i)).getNAME())) {
/*  44 */         this.PAYLISTNO = (((ParamDTO)params.get(i)).getVALUE() == null) ? "" : (
/*  45 */           (ParamDTO)params.get(i)).getVALUE();
/*  46 */       } else if ("PAYNO".equals(((ParamDTO)params.get(i)).getNAME())) {
/*  47 */         this.PAYNO = (((ParamDTO)params.get(i)).getVALUE() == null) ? "" : (
/*  48 */           (ParamDTO)params.get(i)).getVALUE();
/*  49 */       } else if ("CERTIFICATENO".equals(((ParamDTO)params.get(i)).getNAME())) {
/*  50 */         this.CERTIFICATENO = (((ParamDTO)params.get(i)).getVALUE() == null) ? "" : (
/*  51 */           (ParamDTO)params.get(i)).getVALUE();
/*  52 */       } else if ("YWCODE".equals(((ParamDTO)params.get(i)).getNAME())) {
/*  53 */         this.YWCODE = (((ParamDTO)params.get(i)).getVALUE() == null) ? "" : (
/*  54 */           (ParamDTO)params.get(i)).getVALUE();
/*  55 */       } else if ("TRADECODE".equals(((ParamDTO)params.get(i)).getNAME())) {
/*  56 */         this.TRADECODE = (((ParamDTO)params.get(i)).getVALUE() == null) ? "" : (
/*  57 */           (ParamDTO)params.get(i)).getVALUE();
/*  58 */       } else if ("TRADENAME".equals(((ParamDTO)params.get(i)).getNAME())) {
/*  59 */         this.TRADENAME = (((ParamDTO)params.get(i)).getVALUE() == null) ? "" : (
/*  60 */           (ParamDTO)params.get(i)).getVALUE();
/*  61 */       } else if ("WAYCODE".equals(((ParamDTO)params.get(i)).getNAME())) {
/*  62 */         this.WAYCODE = (((ParamDTO)params.get(i)).getVALUE() == null) ? "" : (
/*  63 */           (ParamDTO)params.get(i)).getVALUE();
/*  64 */       } else if ("WAYNAME".equals(((ParamDTO)params.get(i)).getNAME())) {
/*  65 */         this.WAYNAME = (((ParamDTO)params.get(i)).getVALUE() == null) ? "" : (
/*  66 */           (ParamDTO)params.get(i)).getVALUE();
/*  67 */       } else if ("TRADENO".equals(((ParamDTO)params.get(i)).getNAME())) {
/*  68 */         this.TRADENO = (((ParamDTO)params.get(i)).getVALUE() == null) ? "" : (
/*  69 */           (ParamDTO)params.get(i)).getVALUE();
/*  70 */       } else if ("TRADEDATE".equals(((ParamDTO)params.get(i)).getNAME())) {
/*  71 */         this.TRADEDATE = (((ParamDTO)params.get(i)).getVALUE() == null) ? "" : (
/*  72 */           (ParamDTO)params.get(i)).getVALUE();
/*  73 */       } else if ("CHECKCODE".equals(((ParamDTO)params.get(i)).getNAME())) {
/*  74 */         this.CHECKCODE = (((ParamDTO)params.get(i)).getVALUE() == null) ? "" : (
/*  75 */           (ParamDTO)params.get(i)).getVALUE();
/*  76 */       } else if ("PAYMONEY".equals(((ParamDTO)params.get(i)).getNAME())) {
/*  77 */         this.PAYMONEY = (((ParamDTO)params.get(i)).getVALUE() == null) ? "" : (
/*  78 */           (ParamDTO)params.get(i)).getVALUE();
/*  79 */       } else if ("PAYDATE".equals(((ParamDTO)params.get(i)).getNAME())) {
/*  80 */         this.PAYDATE = (((ParamDTO)params.get(i)).getVALUE() == null) ? "" : (
/*  81 */           (ParamDTO)params.get(i)).getVALUE();
/*  82 */       } else if ("PAYTIME".equals(((ParamDTO)params.get(i)).getNAME())) {
/*  83 */         this.PAYTIME = (((ParamDTO)params.get(i)).getVALUE() == null) ? "" : (
/*  84 */           (ParamDTO)params.get(i)).getVALUE();
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public String getNOTICENO() {
/*  90 */     return this.NOTICENO;
/*     */   }
/*     */   
/*     */   public void setNOTICENO(String nOTICENO) {
/*  94 */     this.NOTICENO = nOTICENO;
/*     */   }
/*     */   
/*     */   public String getCHANNELNO() {
/*  98 */     return this.CHANNELNO;
/*     */   }
/*     */   
/*     */   public void setCHANNELNO(String cHANNELNO) {
/* 102 */     this.CHANNELNO = cHANNELNO;
/*     */   }
/*     */   
/*     */   public String getORIGINALNOTICENO() {
/* 106 */     return this.ORIGINALNOTICENO;
/*     */   }
/*     */   
/*     */   public void setORIGINALNOTICENO(String oRIGINALNOTICENO) {
/* 110 */     this.ORIGINALNOTICENO = oRIGINALNOTICENO;
/*     */   }
/*     */   
/*     */   public String getPAYLISTNO() {
/* 114 */     return this.PAYLISTNO;
/*     */   }
/*     */   
/*     */   public void setPAYLISTNO(String pAYLISTNO) {
/* 118 */     this.PAYLISTNO = pAYLISTNO;
/*     */   }
/*     */   
/*     */   public String getPAYNO() {
/* 122 */     return this.PAYNO;
/*     */   }
/*     */   
/*     */   public void setPAYNO(String pAYNO) {
/* 126 */     this.PAYNO = pAYNO;
/*     */   }
/*     */   
/*     */   public String getCERTIFICATENO() {
/* 130 */     return this.CERTIFICATENO;
/*     */   }
/*     */   
/*     */   public void setCERTIFICATENO(String cERTIFICATENO) {
/* 134 */     this.CERTIFICATENO = cERTIFICATENO;
/*     */   }
/*     */   
/*     */   public String getYWCODE() {
/* 138 */     return this.YWCODE;
/*     */   }
/*     */   
/*     */   public void setYWCODE(String yWCODE) {
/* 142 */     this.YWCODE = yWCODE;
/*     */   }
/*     */   
/*     */   public String getTRADECODE() {
/* 146 */     return this.TRADECODE;
/*     */   }
/*     */   
/*     */   public void setTRADECODE(String tRADECODE) {
/* 150 */     this.TRADECODE = tRADECODE;
/*     */   }
/*     */   
/*     */   public String getTRADENAME() {
/* 154 */     return this.TRADENAME;
/*     */   }
/*     */   
/*     */   public void setTRADENAME(String tRADENAME) {
/* 158 */     this.TRADENAME = tRADENAME;
/*     */   }
/*     */   
/*     */   public String getWAYCODE() {
/* 162 */     return this.WAYCODE;
/*     */   }
/*     */   
/*     */   public void setWAYCODE(String wAYCODE) {
/* 166 */     this.WAYCODE = wAYCODE;
/*     */   }
/*     */   
/*     */   public String getWAYNAME() {
/* 170 */     return this.WAYNAME;
/*     */   }
/*     */   
/*     */   public void setWAYNAME(String wAYNAME) {
/* 174 */     this.WAYNAME = wAYNAME;
/*     */   }
/*     */   
/*     */   public String getTRADENO() {
/* 178 */     return this.TRADENO;
/*     */   }
/*     */   
/*     */   public void setTRADENO(String tRADENO) {
/* 182 */     this.TRADENO = tRADENO;
/*     */   }
/*     */   
/*     */   public String getTRADEDATE() {
/* 186 */     return this.TRADEDATE;
/*     */   }
/*     */   
/*     */   public void setTRADEDATE(String tRADEDATE) {
/* 190 */     this.TRADEDATE = tRADEDATE;
/*     */   }
/*     */   
/*     */   public String getCHECKCODE() {
/* 194 */     return this.CHECKCODE;
/*     */   }
/*     */   
/*     */   public void setCHECKCODE(String cHECKCODE) {
/* 198 */     this.CHECKCODE = cHECKCODE;
/*     */   }
/*     */   
/*     */   public String getPAYMONEY() {
/* 202 */     return this.PAYMONEY;
/*     */   }
/*     */   
/*     */   public void setPAYMONEY(String pAYMONEY) {
/* 206 */     this.PAYMONEY = pAYMONEY;
/*     */   }
/*     */   
/*     */   public String getPAYDATE() {
/* 210 */     return this.PAYDATE;
/*     */   }
/*     */   
/*     */   public void setPAYDATE(String pAYDATE) {
/* 214 */     this.PAYDATE = pAYDATE;
/*     */   }
/*     */   
/*     */   public String getPAYTIME() {
/* 218 */     return this.PAYTIME;
/*     */   }
/*     */   
/*     */   public void setPAYTIME(String pAYTIME) {
/* 222 */     this.PAYTIME = pAYTIME;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\webservice\dto\getrefundinfo\GetReFundInfoDTO.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
