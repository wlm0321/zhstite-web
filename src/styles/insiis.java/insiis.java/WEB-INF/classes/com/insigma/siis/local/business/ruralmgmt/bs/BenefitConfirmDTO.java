/*     */ package WEB.com.insigma.siis.local.business.ruralmgmt.bs;
/*     */ 
/*     */ import com.insigma.siis.local.business.ruralmgmt.bs.RuralAccountDetailDTO;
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
/*     */ public class BenefitConfirmDTO
/*     */ {
/*     */   private String flag;
/*     */   private Long aac001;
/*     */   private Long aaz159;
/*     */   private String aic162;
/*     */   private Long eae007;
/*     */   private Double aic165;
/*     */   private Double eic009;
/*     */   private Long eac062;
/*     */   private Long aaz001;
/*     */   private Double eac063;
/*     */   private Long aae042;
/*     */   private Long aac006;
/*     */   private String aab001;
/*     */   private String aab004;
/*     */   private Double eac046;
/*     */   private String enc110;
/*     */   private Long eae007s;
/*     */   private List<RuralAccountDetailDTO> item;
/*     */   private String aae008;
/*     */   private String aae010;
/*     */   private Double eac0632;
/*     */   
/*     */   public Double getEac0632() {
/*  48 */     return this.eac0632;
/*     */   }
/*     */   
/*     */   public void setEac0632(Double eac0632) {
/*  52 */     this.eac0632 = eac0632;
/*     */   }
/*     */   
/*     */   public String getAae008() {
/*  56 */     return this.aae008;
/*     */   }
/*     */   
/*     */   public void setAae008(String aae008) {
/*  60 */     this.aae008 = aae008;
/*     */   }
/*     */   
/*     */   public String getAae010() {
/*  64 */     return this.aae010;
/*     */   }
/*     */   
/*     */   public void setAae010(String aae010) {
/*  68 */     this.aae010 = aae010;
/*     */   }
/*     */   
/*     */   public List<RuralAccountDetailDTO> getItem() {
/*  72 */     return this.item;
/*     */   }
/*     */   
/*     */   public void setItem(List<RuralAccountDetailDTO> item) {
/*  76 */     this.item = item;
/*     */   }
/*     */   
/*     */   public Long getAae042() {
/*  80 */     return this.aae042;
/*     */   }
/*     */   
/*     */   public void setAae042(Long aae042) {
/*  84 */     this.aae042 = aae042;
/*     */   }
/*     */   
/*     */   public Long getAac001() {
/*  88 */     return this.aac001;
/*     */   }
/*     */   
/*     */   public void setAac001(Long aac001) {
/*  92 */     this.aac001 = aac001;
/*     */   }
/*     */   
/*     */   public Long getAaz159() {
/*  96 */     return this.aaz159;
/*     */   }
/*     */   
/*     */   public void setAaz159(Long aaz159) {
/* 100 */     this.aaz159 = aaz159;
/*     */   }
/*     */   
/*     */   public String getAic162() {
/* 104 */     return this.aic162;
/*     */   }
/*     */   
/*     */   public void setAic162(String aic162) {
/* 108 */     this.aic162 = aic162;
/*     */   }
/*     */   
/*     */   public Long getEae007() {
/* 112 */     return this.eae007;
/*     */   }
/*     */   
/*     */   public void setEae007(Long eae007) {
/* 116 */     this.eae007 = eae007;
/*     */   }
/*     */   
/*     */   public Double getAic165() {
/* 120 */     return this.aic165;
/*     */   }
/*     */   
/*     */   public void setAic165(Double aic165) {
/* 124 */     this.aic165 = aic165;
/*     */   }
/*     */   
/*     */   public Double getEic009() {
/* 128 */     return this.eic009;
/*     */   }
/*     */   
/*     */   public void setEic009(Double eic009) {
/* 132 */     this.eic009 = eic009;
/*     */   }
/*     */   
/*     */   public Long getEac062() {
/* 136 */     return this.eac062;
/*     */   }
/*     */   
/*     */   public void setEac062(Long eac062) {
/* 140 */     this.eac062 = eac062;
/*     */   }
/*     */   
/*     */   public Double getEac063() {
/* 144 */     return this.eac063;
/*     */   }
/*     */   
/*     */   public void setEac063(Double eac063) {
/* 148 */     this.eac063 = eac063;
/*     */   }
/*     */   
/*     */   public String getAab001() {
/* 152 */     return this.aab001;
/*     */   }
/*     */   
/*     */   public void setAab001(String aab001) {
/* 156 */     this.aab001 = aab001;
/*     */   }
/*     */   
/*     */   public String getAab004() {
/* 160 */     return this.aab004;
/*     */   }
/*     */   
/*     */   public void setAab004(String aab004) {
/* 164 */     this.aab004 = aab004;
/*     */   }
/*     */   
/*     */   public String getEnc110() {
/* 168 */     return this.enc110;
/*     */   }
/*     */   
/*     */   public void setEnc110(String enc110) {
/* 172 */     this.enc110 = enc110;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 177 */     int prime = 31;
/* 178 */     int result = 1;
/* 179 */     result = 31 * result + ((this.aab001 == null) ? 0 : this.aab001.hashCode());
/* 180 */     result = 31 * result + ((this.aab004 == null) ? 0 : this.aab004.hashCode());
/* 181 */     result = 31 * result + ((this.aac001 == null) ? 0 : this.aac001.hashCode());
/* 182 */     result = 31 * result + ((this.aae042 == null) ? 0 : this.aae042.hashCode());
/* 183 */     result = 31 * result + ((this.aaz159 == null) ? 0 : this.aaz159.hashCode());
/* 184 */     result = 31 * result + ((this.aic162 == null) ? 0 : this.aic162.hashCode());
/* 185 */     result = 31 * result + ((this.aic165 == null) ? 0 : this.aic165.hashCode());
/* 186 */     result = 31 * result + ((this.eac046 == null) ? 0 : this.eac046.hashCode());
/* 187 */     result = 31 * result + ((this.eac062 == null) ? 0 : this.eac062.hashCode());
/* 188 */     result = 31 * result + ((this.eac063 == null) ? 0 : this.eac063.hashCode());
/* 189 */     result = 31 * result + ((this.eae007 == null) ? 0 : this.eae007.hashCode());
/* 190 */     result = 31 * result + ((this.eic009 == null) ? 0 : this.eic009.hashCode());
/* 191 */     result = 31 * result + ((this.enc110 == null) ? 0 : this.enc110.hashCode());
/* 192 */     result = 31 * result + ((this.item == null) ? 0 : this.item.hashCode());
/* 193 */     return result;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean equals(Object obj) {
/* 198 */     if (this == obj)
/* 199 */       return true; 
/* 200 */     if (obj == null)
/* 201 */       return false; 
/* 202 */     if (getClass() != obj.getClass())
/* 203 */       return false; 
/* 204 */     com.insigma.siis.local.business.ruralmgmt.bs.BenefitConfirmDTO other = (com.insigma.siis.local.business.ruralmgmt.bs.BenefitConfirmDTO)obj;
/* 205 */     if (this.aab001 == null) {
/* 206 */       if (other.aab001 != null)
/* 207 */         return false; 
/* 208 */     } else if (!this.aab001.equals(other.aab001)) {
/* 209 */       return false;
/* 210 */     }  if (this.aab004 == null) {
/* 211 */       if (other.aab004 != null)
/* 212 */         return false; 
/* 213 */     } else if (!this.aab004.equals(other.aab004)) {
/* 214 */       return false;
/* 215 */     }  if (this.aac001 == null) {
/* 216 */       if (other.aac001 != null)
/* 217 */         return false; 
/* 218 */     } else if (!this.aac001.equals(other.aac001)) {
/* 219 */       return false;
/* 220 */     }  if (this.aae042 == null) {
/* 221 */       if (other.aae042 != null)
/* 222 */         return false; 
/* 223 */     } else if (!this.aae042.equals(other.aae042)) {
/* 224 */       return false;
/* 225 */     }  if (this.aaz159 == null) {
/* 226 */       if (other.aaz159 != null)
/* 227 */         return false; 
/* 228 */     } else if (!this.aaz159.equals(other.aaz159)) {
/* 229 */       return false;
/* 230 */     }  if (this.aic162 == null) {
/* 231 */       if (other.aic162 != null)
/* 232 */         return false; 
/* 233 */     } else if (!this.aic162.equals(other.aic162)) {
/* 234 */       return false;
/* 235 */     }  if (this.aic165 == null) {
/* 236 */       if (other.aic165 != null)
/* 237 */         return false; 
/* 238 */     } else if (!this.aic165.equals(other.aic165)) {
/* 239 */       return false;
/* 240 */     }  if (this.eac046 == null) {
/* 241 */       if (other.eac046 != null)
/* 242 */         return false; 
/* 243 */     } else if (!this.eac046.equals(other.eac046)) {
/* 244 */       return false;
/* 245 */     }  if (this.eac062 == null) {
/* 246 */       if (other.eac062 != null)
/* 247 */         return false; 
/* 248 */     } else if (!this.eac062.equals(other.eac062)) {
/* 249 */       return false;
/* 250 */     }  if (this.eac063 == null) {
/* 251 */       if (other.eac063 != null)
/* 252 */         return false; 
/* 253 */     } else if (!this.eac063.equals(other.eac063)) {
/* 254 */       return false;
/* 255 */     }  if (this.eae007 == null) {
/* 256 */       if (other.eae007 != null)
/* 257 */         return false; 
/* 258 */     } else if (!this.eae007.equals(other.eae007)) {
/* 259 */       return false;
/* 260 */     }  if (this.eic009 == null) {
/* 261 */       if (other.eic009 != null)
/* 262 */         return false; 
/* 263 */     } else if (!this.eic009.equals(other.eic009)) {
/* 264 */       return false;
/* 265 */     }  if (this.enc110 == null) {
/* 266 */       if (other.enc110 != null)
/* 267 */         return false; 
/* 268 */     } else if (!this.enc110.equals(other.enc110)) {
/* 269 */       return false;
/* 270 */     }  if (this.item == null) {
/* 271 */       if (other.item != null)
/* 272 */         return false; 
/* 273 */     } else if (!this.item.equals(other.item)) {
/* 274 */       return false;
/* 275 */     }  return true;
/*     */   }
/*     */   
/*     */   public Double getEac046() {
/* 279 */     return this.eac046;
/*     */   }
/*     */   
/*     */   public void setEac046(Double eac046) {
/* 283 */     this.eac046 = eac046;
/*     */   }
/*     */   
/*     */   public Long getEae007s() {
/* 287 */     return this.eae007s;
/*     */   }
/*     */   
/*     */   public void setEae007s(Long eae007s) {
/* 291 */     this.eae007s = eae007s;
/*     */   }
/*     */   
/*     */   public Long getAac006() {
/* 295 */     return this.aac006;
/*     */   }
/*     */   
/*     */   public void setAac006(Long aac006) {
/* 299 */     this.aac006 = aac006;
/*     */   }
/*     */   
/*     */   public String getFlag() {
/* 303 */     return this.flag;
/*     */   }
/*     */   
/*     */   public void setFlag(String flag) {
/* 307 */     this.flag = flag;
/*     */   }
/*     */   
/*     */   public Long getAaz001() {
/* 311 */     return this.aaz001;
/*     */   }
/*     */   
/*     */   public void setAaz001(Long aaz001) {
/* 315 */     this.aaz001 = aaz001;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ruralmgmt\bs\BenefitConfirmDTO.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
