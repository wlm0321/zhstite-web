/*     */ package WEB.com.insigma.siis.local.business.common.search;
/*     */ 
/*     */ import com.insigma.siis.local.business.common.search.JoinCorpDTO;
/*     */ import com.insigma.siis.local.business.common.search.PersonInsuranceDTO;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PersonDetailsDTO
/*     */ {
/*     */   private Long aac001;
/*     */   private String eac001;
/*     */   private String aaa029;
/*     */   private String aaa029Name;
/*     */   private String aae135;
/*     */   private String aac003;
/*     */   private String aac004;
/*     */   private String aac004Name;
/*     */   private Long aac006;
/*     */   private String aac006s;
/*     */   private Long aac007;
/*     */   private String aac007s;
/*     */   private String aac012;
/*     */   private String aac012Name;
/*     */   private String aae005;
/*     */   private String eac101;
/*     */   private String aae006;
/*     */   private List<PersonInsuranceDTO> insurances;
/*     */   private List<JoinCorpDTO> corps;
/*     */   
/*     */   public List<PersonInsuranceDTO> getInsurances() {
/*  92 */     return this.insurances;
/*     */   }
/*     */   public void setInsurances(List<PersonInsuranceDTO> insurances) {
/*  95 */     this.insurances = insurances;
/*     */   }
/*     */   public Long getAac001() {
/*  98 */     return this.aac001;
/*     */   }
/*     */   public void setAac001(Long aac001) {
/* 101 */     this.aac001 = aac001;
/*     */   }
/*     */   public String getEac001() {
/* 104 */     return this.eac001;
/*     */   }
/*     */   public void setEac001(String eac001) {
/* 107 */     this.eac001 = eac001;
/*     */   }
/*     */   public String getAaa029() {
/* 110 */     return this.aaa029;
/*     */   }
/*     */   public void setAaa029(String aaa029) {
/* 113 */     this.aaa029 = aaa029;
/*     */   }
/*     */   public String getAaa029Name() {
/* 116 */     return this.aaa029Name;
/*     */   }
/*     */   public void setAaa029Name(String aaa029Name) {
/* 119 */     this.aaa029Name = aaa029Name;
/*     */   }
/*     */   public String getAae135() {
/* 122 */     return this.aae135;
/*     */   }
/*     */   public void setAae135(String aae135) {
/* 125 */     this.aae135 = aae135;
/*     */   }
/*     */   public String getAac003() {
/* 128 */     return this.aac003;
/*     */   }
/*     */   public void setAac003(String aac003) {
/* 131 */     this.aac003 = aac003;
/*     */   }
/*     */   public String getAac004() {
/* 134 */     return this.aac004;
/*     */   }
/*     */   public void setAac004(String aac004) {
/* 137 */     this.aac004 = aac004;
/*     */   }
/*     */   public String getAac004Name() {
/* 140 */     return this.aac004Name;
/*     */   }
/*     */   public void setAac004Name(String aac004Name) {
/* 143 */     this.aac004Name = aac004Name;
/*     */   }
/*     */   public String getAac006s() {
/* 146 */     return this.aac006s;
/*     */   }
/*     */   public void setAac006s(String aac006s) {
/* 149 */     this.aac006s = aac006s;
/*     */   }
/*     */   public Long getAac006() {
/* 152 */     return this.aac006;
/*     */   }
/*     */   public void setAac006(Long aac006) {
/* 155 */     this.aac006 = aac006;
/*     */   }
/*     */   public Long getAac007() {
/* 158 */     return this.aac007;
/*     */   }
/*     */   public void setAac007(Long aac007) {
/* 161 */     this.aac007 = aac007;
/*     */   }
/*     */   public String getAac007s() {
/* 164 */     return this.aac007s;
/*     */   }
/*     */   public void setAac007s(String aac007s) {
/* 167 */     this.aac007s = aac007s;
/*     */   }
/*     */   public String getAac012() {
/* 170 */     return this.aac012;
/*     */   }
/*     */   public void setAac012(String aac012) {
/* 173 */     this.aac012 = aac012;
/*     */   }
/*     */   public String getAac012Name() {
/* 176 */     return this.aac012Name;
/*     */   }
/*     */   public void setAac012Name(String aac012Name) {
/* 179 */     this.aac012Name = aac012Name;
/*     */   }
/*     */   public List<JoinCorpDTO> getCorps() {
/* 182 */     return this.corps;
/*     */   }
/*     */   public void setCorps(List<JoinCorpDTO> corps) {
/* 185 */     this.corps = corps;
/*     */   }
/*     */   public String getAae005() {
/* 188 */     return this.aae005;
/*     */   }
/*     */   public void setAae005(String aae005) {
/* 191 */     this.aae005 = aae005;
/*     */   }
/*     */   public String getEac101() {
/* 194 */     return this.eac101;
/*     */   }
/*     */   public void setEac101(String eac101) {
/* 197 */     this.eac101 = eac101;
/*     */   }
/*     */   public String getAae006() {
/* 200 */     return this.aae006;
/*     */   }
/*     */   public void setAae006(String aae006) {
/* 203 */     this.aae006 = aae006;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\common\search\PersonDetailsDTO.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
