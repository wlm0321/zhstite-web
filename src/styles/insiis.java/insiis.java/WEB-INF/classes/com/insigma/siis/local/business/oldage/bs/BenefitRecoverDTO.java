/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FixBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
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
/*     */ public class BenefitRecoverDTO
/*     */ {
/*     */   private String aab001;
/*     */   private String aab004;
/*     */   private String params;
/*     */   private Long aac001;
/*     */   private Long aaz159;
/*     */   private Long aaz001;
/*     */   private String eae003;
/*     */   private String eac059;
/*     */   private String eac060;
/*     */   private Long eac061;
/*     */   private String aae013;
/*     */   private Long aaz002;
/*     */   private Long aaz308;
/*     */   private Long aae002;
/*     */   private List<FixBenefitItemDTO> oldLst;
/*     */   private List<OnceBenefitItemDTO> items;
/*     */   private Double tot;
/*     */   private Double eic009;
/*     */   private Long eac062;
/*     */   private Double eac063;
/*     */   
/*     */   public Double getTot() {
/*  58 */     return this.tot;
/*     */   }
/*     */   
/*     */   public void setTot(Double tot) {
/*  62 */     this.tot = tot;
/*     */   }
/*     */   
/*     */   public List<FixBenefitItemDTO> getOldLst() {
/*  66 */     return this.oldLst;
/*     */   }
/*     */   
/*     */   public void setOldLst(List<FixBenefitItemDTO> oldLst) {
/*  70 */     this.oldLst = oldLst;
/*     */   }
/*     */   
/*     */   public Long getAac001() {
/*  74 */     return this.aac001;
/*     */   }
/*     */   
/*     */   public void setAac001(Long aac001) {
/*  78 */     this.aac001 = aac001;
/*     */   }
/*     */   
/*     */   public Long getAaz159() {
/*  82 */     return this.aaz159;
/*     */   }
/*     */   
/*     */   public void setAaz159(Long aaz159) {
/*  86 */     this.aaz159 = aaz159;
/*     */   }
/*     */   
/*     */   public Long getAaz001() {
/*  90 */     return this.aaz001;
/*     */   }
/*     */   
/*     */   public void setAaz001(Long aaz001) {
/*  94 */     this.aaz001 = aaz001;
/*     */   }
/*     */   
/*     */   public String getEae003() {
/*  98 */     return this.eae003;
/*     */   }
/*     */   
/*     */   public void setEae003(String eae003) {
/* 102 */     this.eae003 = eae003;
/*     */   }
/*     */   
/*     */   public String getEac059() {
/* 106 */     return this.eac059;
/*     */   }
/*     */   
/*     */   public void setEac059(String eac059) {
/* 110 */     this.eac059 = eac059;
/*     */   }
/*     */   
/*     */   public String getEac060() {
/* 114 */     return this.eac060;
/*     */   }
/*     */   
/*     */   public void setEac060(String eac060) {
/* 118 */     this.eac060 = eac060;
/*     */   }
/*     */   
/*     */   public Long getEac061() {
/* 122 */     return this.eac061;
/*     */   }
/*     */   
/*     */   public void setEac061(Long eac061) {
/* 126 */     this.eac061 = eac061;
/*     */   }
/*     */   
/*     */   public String getAae013() {
/* 130 */     return this.aae013;
/*     */   }
/*     */   
/*     */   public void setAae013(String aae013) {
/* 134 */     this.aae013 = aae013;
/*     */   }
/*     */   
/*     */   public Long getAaz002() {
/* 138 */     return this.aaz002;
/*     */   }
/*     */   
/*     */   public void setAaz002(Long aaz002) {
/* 142 */     this.aaz002 = aaz002;
/*     */   }
/*     */   
/*     */   public Long getAaz308() {
/* 146 */     return this.aaz308;
/*     */   }
/*     */   
/*     */   public void setAaz308(Long aaz308) {
/* 150 */     this.aaz308 = aaz308;
/*     */   }
/*     */   
/*     */   public Long getAae002() {
/* 154 */     return this.aae002;
/*     */   }
/*     */   
/*     */   public void setAae002(Long aae002) {
/* 158 */     this.aae002 = aae002;
/*     */   }
/*     */   
/*     */   public List<OnceBenefitItemDTO> getItems() {
/* 162 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<OnceBenefitItemDTO> items) {
/* 166 */     this.items = items;
/*     */   }
/*     */   
/*     */   public String getAab001() {
/* 170 */     return this.aab001;
/*     */   }
/*     */   
/*     */   public void setAab001(String aab001) {
/* 174 */     this.aab001 = aab001;
/*     */   }
/*     */   
/*     */   public String getAab004() {
/* 178 */     return this.aab004;
/*     */   }
/*     */   
/*     */   public void setAab004(String aab004) {
/* 182 */     this.aab004 = aab004;
/*     */   }
/*     */   
/*     */   public Double getEic009() {
/* 186 */     return this.eic009;
/*     */   }
/*     */   
/*     */   public void setEic009(Double eic009) {
/* 190 */     this.eic009 = eic009;
/*     */   }
/*     */   
/*     */   public Long getEac062() {
/* 194 */     return this.eac062;
/*     */   }
/*     */   
/*     */   public void setEac062(Long eac062) {
/* 198 */     this.eac062 = eac062;
/*     */   }
/*     */   
/*     */   public Double getEac063() {
/* 202 */     return this.eac063;
/*     */   }
/*     */   
/*     */   public void setEac063(Double eac063) {
/* 206 */     this.eac063 = eac063;
/*     */   }
/*     */   
/*     */   public String getParams() {
/* 210 */     return this.params;
/*     */   }
/*     */   
/*     */   public void setParams(String params) {
/* 214 */     this.params = params;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\BenefitRecoverDTO.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
