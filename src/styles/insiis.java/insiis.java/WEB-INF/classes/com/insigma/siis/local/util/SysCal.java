/*     */ package WEB.com.insigma.siis.local.util;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.entity.Ea04;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.util.Calendar;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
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
/*     */ public class SysCal
/*     */ {
/*     */   Date sysdate;
/*     */   Long opym;
/*     */   Long pyym;
/*     */   Long pjym;
/*     */   Long bjym;
/*     */   int opFlag;
/*     */   int pyFlag;
/*     */   int payMode;
/*     */   int colMode;
/*     */   String isFlag;
/*     */   
/*     */   public SysCal() throws AppException {
/*  36 */     HBSession sess = HBUtil.getHBSession();
/*  37 */     this.sysdate = DateUtil.parseDate(DateUtil.formatDate(HBUtil.getSysdate()));
/*     */ 
/*     */     
/*  40 */     Query ea04Query = sess.createQuery("from Ea04 a where a.eaz062<=:date1 and :date2<a.eaz064+1");
/*  41 */     ea04Query.setDate("date1", this.sysdate);
/*  42 */     ea04Query.setDate("date2", this.sysdate);
/*  43 */     List<Ea04> ea04List = ea04Query.list();
/*  44 */     if (ea04List.size() != 1) {
/*  45 */       throw new AppException("绯荤粺鏃ュ巻寰佺即鍙傛暟璁剧疆閿欒");
/*     */     }
/*  47 */     Ea04 ea04 = ea04List.get(0);
/*  48 */     this.isFlag = ea04.getFlag();
/*  49 */     this.opym = ea04.getAae002();
/*  50 */     if (this.sysdate.getTime() <= ea04.getEaz064().getTime()) {
/*     */       
/*  52 */       this.opFlag = 1;
/*     */     } else {
/*     */       
/*  55 */       this.opFlag = 0;
/*     */     } 
/*     */ 
/*     */     
/*  59 */     ea04Query = sess.createQuery("from Ea04 a where a.eaz065<=:date1 and :date2<a.eaz067+1");
/*  60 */     ea04Query.setDate("date1", this.sysdate);
/*  61 */     ea04Query.setDate("date2", this.sysdate);
/*  62 */     ea04List = ea04Query.list();
/*  63 */     if (ea04List.size() != 1) {
/*  64 */       throw new AppException("绯荤粺鏃ュ巻鏀粯鍙傛暟璁剧疆閿欒");
/*     */     }
/*  66 */     ea04 = ea04List.get(0);
/*  67 */     this.pyym = ea04.getAae002();
/*  68 */     if (this.sysdate.getTime() <= ea04.getEaz066().getTime()) {
/*     */       
/*  70 */       this.pyFlag = 1;
/*     */     } else {
/*     */       
/*  73 */       this.pyFlag = 0;
/*     */     } 
/*     */ 
/*     */     
/*  77 */     String strPayMode = HBUtil.getValueFromTab("aaa005", "aa01", "aaa001='RULE_PAY'");
/*  78 */     if (strPayMode == null || strPayMode.equals("")) {
/*  79 */       throw new AppException("缁煎悎涓氬姟鍙傛暟琛ㄤ腑鏈缃熀閲戞敮浠樹笟鍔″懆鏈熸柟寮忥紝璇蜂笌绯荤粺绠＄悊鍛樿仈绯?);
/*     */     }
/*  81 */     this.payMode = Integer.parseInt(strPayMode);
/*  82 */     this.pjym = new Long(DateUtil.addMonths(this.pyym.intValue(), this.payMode - 1));
/*     */ 
/*     */ 
/*     */     
/*  86 */     String strColMode = HBUtil.getValueFromTab("aaa005", "aa01", "aaa001='RULE_COLLECTION'");
/*  87 */     if (strColMode == null || strColMode.equals("")) {
/*  88 */       throw new AppException("缁煎悎涓氬姟鍙傛暟琛ㄤ腑鏈缃熀閲戝緛缂翠笟鍔″懆鏈熸柟寮忥紝璇蜂笌绯荤粺绠＄悊鍛樿仈绯?);
/*     */     }
/*  90 */     this.colMode = Integer.parseInt(strColMode);
/*  91 */     this.bjym = new Long(DateUtil.addMonths(this.opym.intValue(), this.colMode - 1));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Date getSysdate() {
/*  97 */     return this.sysdate;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setSysdate(Date sysdate) {
/* 103 */     this.sysdate = sysdate;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getOpym() {
/* 109 */     return this.opym;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setOpym(Long opym) {
/* 115 */     this.opym = opym;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getPyym() {
/* 121 */     return this.pyym;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPyym(Long pyym) {
/* 127 */     this.pyym = pyym;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getPjym() {
/* 133 */     return this.pjym;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPjym(Long pjym) {
/* 139 */     this.pjym = pjym;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getBjym() {
/* 145 */     return this.bjym;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setBjym(Long bjym) {
/* 151 */     this.bjym = bjym;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getOpFlag() {
/* 157 */     return this.opFlag;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setOpFlag(int opFlag) {
/* 163 */     this.opFlag = opFlag;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getPyFlag() {
/* 169 */     return this.pyFlag;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPyFlag(int pyFlag) {
/* 175 */     this.pyFlag = pyFlag;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getPayMode() {
/* 181 */     return this.payMode;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPayMode(int payMode) {
/* 187 */     this.payMode = payMode;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getColMode() {
/* 193 */     return this.colMode;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setColMode(int colMode) {
/* 199 */     this.colMode = colMode;
/*     */   }
/*     */   
/*     */   public static void main(String[] args) {
/*     */     try {
/* 204 */       com.insigma.siis.local.util.SysCal syscal = new com.insigma.siis.local.util.SysCal();
/* 205 */       System.out.println(syscal.getSysdate());
/* 206 */       System.out.println(syscal.getOpym());
/* 207 */       System.out.println(syscal.getPyym());
/* 208 */       System.out.println(syscal.getBjym());
/* 209 */       System.out.println(syscal.getPjym());
/* 210 */       System.out.println(syscal.getOpFlag());
/* 211 */       System.out.println(syscal.getPyFlag());
/* 212 */       System.out.println(syscal.getPayMode());
/* 213 */       System.out.println(syscal.getColMode());
/* 214 */     } catch (Exception e) {
/* 215 */       System.out.println(e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getChineseDate(Calendar cal) {
/* 226 */     int year = cal.get(1);
/* 227 */     int month = cal.get(2);
/* 228 */     int day = cal.get(5);
/*     */     
/* 230 */     StringBuffer sb = new StringBuffer();
/* 231 */     sb.append(year);
/* 232 */     sb.append("骞?);
/* 233 */     sb.append(month + 1);
/* 234 */     sb.append("鏈?);
/* 235 */     sb.append(day);
/* 236 */     sb.append("鏃?);
/*     */     
/* 238 */     return sb.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getChineseWeekday(Calendar cal) {
/* 247 */     switch (cal.get(7)) { case 2:
/* 248 */         return "鏄熸湡涓€";
/* 249 */       case 3: return "鏄熸湡浜?;
/* 250 */       case 4: return "鏄熸湡涓?;
/* 251 */       case 5: return "鏄熸湡鍥?;
/* 252 */       case 6: return "鏄熸湡浜?;
/* 253 */       case 7: return "鏄熸湡鍏?;
/* 254 */       case 1: return "鏄熸湡鏃?; }
/* 255 */      return "鏈煡";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getIsFlag() {
/* 262 */     return this.isFlag;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\loca\\util\SysCal.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
