/*     */ package WEB.com.insigma.siis.demo.entity;
/*     */ 
/*     */ import com.insigma.siis.demo.entity.Employee;
/*     */ import java.io.Serializable;
/*     */ import java.util.Date;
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
/*     */ public abstract class AbstractEmployee
/*     */   implements Serializable
/*     */ {
/*  21 */   private int hashValue = 0;
/*     */ 
/*     */ 
/*     */   
/*     */   private String aac001;
/*     */ 
/*     */ 
/*     */   
/*     */   private String aac002;
/*     */ 
/*     */ 
/*     */   
/*     */   private String aac003;
/*     */ 
/*     */ 
/*     */   
/*     */   private String aac004;
/*     */ 
/*     */ 
/*     */   
/*     */   private Date aac006;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AbstractEmployee() {}
/*     */ 
/*     */ 
/*     */   
/*     */   public AbstractEmployee(String aac001) {
/*  51 */     setAac001(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAac001() {
/*  60 */     return this.aac001;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAac001(String aac001) {
/*  69 */     this.hashValue = 0;
/*  70 */     this.aac001 = aac001;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAac002() {
/*  79 */     return this.aac002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAac002(String aac002) {
/*  88 */     this.aac002 = aac002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAac003() {
/*  97 */     return this.aac003;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAac003(String aac003) {
/* 106 */     this.aac003 = aac003;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAac004() {
/* 115 */     return this.aac004;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAac004(String aac004) {
/* 124 */     this.aac004 = aac004;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Date getAac006() {
/* 133 */     return this.aac006;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAac006(Date aac006) {
/* 142 */     this.aac006 = aac006;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object rhs) {
/* 152 */     if (rhs == null)
/* 153 */       return false; 
/* 154 */     if (!(rhs instanceof Employee))
/* 155 */       return false; 
/* 156 */     Employee that = (Employee)rhs;
/* 157 */     if (getAac001() == null || that.getAac001() == null)
/* 158 */       return false; 
/* 159 */     return getAac001().equals(that.getAac001());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 169 */     if (this.hashValue == 0) {
/*     */       
/* 171 */       int result = 17;
/* 172 */       int aac001Value = (getAac001() == null) ? 0 : getAac001().hashCode();
/* 173 */       result = result * 37 + aac001Value;
/* 174 */       this.hashValue = result;
/*     */     } 
/* 176 */     return this.hashValue;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\demo\entity\AbstractEmployee.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
