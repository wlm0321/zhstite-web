/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.oldage.bs.CalcRuleDTO;
/*     */ import java.sql.PreparedStatement;
/*     */ import java.sql.ResultSet;
/*     */ import java.sql.SQLException;
/*     */ import java.util.ArrayList;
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
/*     */ public class OldAgeBenefitCalcBS
/*     */ {
/*     */   List<CalcRuleDTO> calcRuleList;
/*     */   
/*     */   public OldAgeBenefitCalcBS() {}
/*     */   
/*     */   public OldAgeBenefitCalcBS(List<CalcRuleDTO> calcRuleList) {
/*  28 */     this.calcRuleList = calcRuleList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void calc() throws AppException {
/*  36 */     for (int i = 0; i < this.calcRuleList.size(); i++) {
/*  37 */       CalcRuleDTO cr = this.calcRuleList.get(i);
/*  38 */       String sql = "";
/*  39 */       String eia006 = cr.getEia006();
/*  40 */       if (eia006.equals("0")) {
/*  41 */         if ((cr.getEia008() == null || cr.getEia008().equals("")) && 
/*  42 */           cr.getEia007() != null && !cr.getEia007().equals("")) {
/*  43 */           sql = replaceParam(cr.getEia007());
/*  44 */           if (sql.length() < 6 || !sql.substring(0, 6).equalsIgnoreCase("select")) {
/*  45 */             sql = "select " + sql + " from dual";
/*     */           }
/*     */         }
/*     */       
/*  49 */       } else if (eia006.equals("1")) {
/*  50 */         sql = "select " + replaceParam(cr.getEia007()) + " from dual";
/*  51 */       } else if (eia006.equals("2")) {
/*  52 */         sql = replaceParam(cr.getEia007());
/*     */       } 
/*     */       
/*  55 */       if (!sql.equals("")) {
/*     */         try {
/*  57 */           cr.setEia008(executeSQL(sql));
/*  58 */         } catch (Exception e) {
/*  59 */           throw new AppException("瑙勫垯" + cr.getEia004() + "鎵ц鍑洪敊锛乗nSQL:" + sql, e);
/*     */         } 
/*     */       }
/*     */ 
/*     */       
/*  64 */       if ((cr.getEia008() == null || cr.getEia008().equals("")) && 
/*  65 */         cr.getEia009().equals("2")) {
/*  66 */         cr.setEia008("0");
/*     */       }
/*     */     } 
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
/*     */   private String executeSQL(String sql) throws SQLException {
/*  80 */     String value = "";
/*  81 */     HBSession sess = HBUtil.getHBSession();
/*  82 */     PreparedStatement ps = sess.connection().prepareStatement(sql);
/*  83 */     ResultSet rs = ps.executeQuery();
/*  84 */     if (rs.next())
/*  85 */       value = rs.getString(1); 
/*  86 */     if (rs != null)
/*  87 */       rs.close(); 
/*  88 */     if (ps != null)
/*  89 */       ps.close(); 
/*  90 */     return value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private String replaceParam(String exp) throws AppException {
/* 100 */     String newexp = exp;
/* 101 */     List<String> plist = parseParams(exp);
/* 102 */     for (int i = 0; i < plist.size(); i++) {
/* 103 */       String param = plist.get(i);
/* 104 */       String value = getValue(param);
/* 105 */       if (value == null) value = ""; 
/* 106 */       newexp = newexp.replace(":" + param, value);
/*     */     } 
/*     */     
/* 109 */     return newexp;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private String getValue(String param) throws AppException {
/* 119 */     for (int i = 0; i < this.calcRuleList.size(); i++) {
/* 120 */       CalcRuleDTO dto = this.calcRuleList.get(i);
/* 121 */       if (dto.getEia004().equals(param)) {
/* 122 */         return dto.getEia008();
/*     */       }
/*     */     } 
/* 125 */     throw new AppException("鍙栦笉鍒拌鍙戣鍒? + param + "鐨勫€?);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private List<String> parseParams(String exp) {
/* 136 */     List<String> plist = new ArrayList<String>();
/* 137 */     int status = 0;
/* 138 */     String param = "";
/* 139 */     for (int i = 0; i < exp.length(); i++) {
/* 140 */       if (status == 0) {
/* 141 */         if (exp.charAt(i) == ':') {
/* 142 */           status = 1;
/* 143 */           param = "";
/*     */         } 
/*     */       } else {
/* 146 */         char c = exp.charAt(i);
/* 147 */         if (c == ' ' || c == '\'' || c == '(' || c == ')' || c == '+' || c == '-' || c == '*' || c == '/' || c == '%' || c == ',' || c == '>' || c == '<' || c == '=') {
/* 148 */           if (!plist.contains(param)) {
/* 149 */             plist.add(param);
/*     */           }
/* 151 */           status = 0;
/*     */         } else {
/* 153 */           param = String.valueOf(param) + c;
/*     */         } 
/*     */       } 
/*     */     } 
/* 157 */     if (!param.equals("") && 
/* 158 */       !plist.contains(param)) {
/* 159 */       plist.add(param);
/*     */     }
/*     */     
/* 162 */     return plist;
/*     */   }
/*     */   
/*     */   public List<CalcRuleDTO> getCalcRuleList() {
/* 166 */     return this.calcRuleList;
/*     */   }
/*     */   
/*     */   public void setCalcRuleList(List<CalcRuleDTO> calcRuleList) {
/* 170 */     this.calcRuleList = calcRuleList;
/*     */   }
/*     */   
/*     */   public static void main(String[] args) {
/* 174 */     com.insigma.siis.local.business.oldage.bs.OldAgeBenefitCalcBS bs = new com.insigma.siis.local.business.oldage.bs.OldAgeBenefitCalcBS();
/* 175 */     String exp = "a=:0100 and b=:0100 and c=':0101' and (c=:0102) and d=:0103";
/* 176 */     List<String> l = bs.parseParams(exp);
/* 177 */     System.out.println(l);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\OldAgeBenefitCalcBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
