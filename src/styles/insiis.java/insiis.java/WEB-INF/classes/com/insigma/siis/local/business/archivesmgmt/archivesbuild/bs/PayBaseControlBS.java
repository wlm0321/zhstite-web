/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.CollectRuleDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa05;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Aa06;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.math.BigDecimal;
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
/*     */ public class PayBaseControlBS
/*     */   extends BSSupport
/*     */ {
/*     */   public Double getAae180ByPayBaseControl(Double aae180, Long aaz289) throws AppException {
/*  42 */     HBSession sess = HBUtil.getHBSession();
/*  43 */     Query query = sess.createQuery("from Aa05 a where a.aaz289=:aaz289 and a.aae100='1'");
/*  44 */     if (aaz289 == null || aaz289.toString().equalsIgnoreCase("")) {
/*  45 */       throw new AppException("寰佹敹璐圭巼涓嶈兘涓虹┖");
/*     */     }
/*  47 */     query.setLong("aaz289", aaz289.longValue());
/*  48 */     List<Aa05> aa05Lst = query.list();
/*     */     
/*  50 */     Aa05 aa05 = null;
/*  51 */     if (aa05Lst.size() > 0) {
/*  52 */       aa05 = aa05Lst.get(0);
/*     */     }
/*  54 */     if (aa05 == null) {
/*  55 */       throw new AppException("鍙栧熀鏁版牳瀹氳鍒欏弬鏁癐D澶辫触");
/*     */     }
/*  57 */     Aa06 aa06 = (Aa06)sess.load(Aa06.class, aa05.getAaz136());
/*  58 */     if (aa06.getEaa015() == null || aa06.getEaa016() == null) {
/*  59 */       throw new AppException("鍙栦笂涓嬮檺鍊煎弬鑰冪被鍨嬪け璐?);
/*     */     }
/*  61 */     YearPolicyParaBS bs = new YearPolicyParaBS();
/*  62 */     SysCal syscal = new SysCal();
/*  63 */     Long aae003 = syscal.getOpym();
/*  64 */     Double aae180_upper = Double.valueOf(bs.getYearPolicyPara(aa06.getEaa015().toString(), 
/*  65 */           aae003));
/*  66 */     Double aae180_lower = Double.valueOf(bs.getYearPolicyPara(aa06.getEaa016().toString(), 
/*  67 */           aae003));
/*  68 */     BigDecimal upper = new BigDecimal(Double.toString(aae180_upper.doubleValue()));
/*  69 */     BigDecimal lower = new BigDecimal(Double.toString(aae180_lower.doubleValue()));
/*  70 */     BigDecimal aae180_initial = new BigDecimal(
/*  71 */         Double.toString(aae180.doubleValue()));
/*  72 */     if (aae180_initial.subtract(upper).doubleValue() > 0.0D) {
/*  73 */       aae180 = aae180_upper;
/*     */     }
/*  75 */     if (aae180_initial.subtract(lower).doubleValue() < 0.0D) {
/*  76 */       aae180 = aae180_lower;
/*     */     }
/*  78 */     return aae180;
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
/*     */   public CollectRuleDTO getAae180ByPayBaseControl(Long aaz289) throws AppException {
/*  90 */     HBSession sess = HBUtil.getHBSession();
/*  91 */     Query query = sess
/*  92 */       .createQuery("from Aa05 a where a.aaz289=:aaz289 and a.aae100='1'");
/*  93 */     if (aaz289 == null || aaz289.toString().equalsIgnoreCase("")) {
/*  94 */       throw new AppException("寰佹敹璐圭巼涓嶈兘涓虹┖");
/*     */     }
/*  96 */     query.setLong("aaz289", aaz289.longValue());
/*  97 */     List<Aa05> aa05Lst = query.list();
/*  98 */     Aa05 aa05 = null;
/*  99 */     if (aa05Lst.size() > 0) {
/* 100 */       aa05 = aa05Lst.get(0);
/*     */     }
/* 102 */     if (aa05 == null) {
/* 103 */       throw new AppException("鍙栧熀鏁版牳瀹氳鍒欏弬鏁癐D澶辫触");
/*     */     }
/* 105 */     Aa06 aa06 = (Aa06)sess.load(Aa06.class, aa05.getAaz136());
/* 106 */     if (aa06.getEaa015() == null || aa06.getEaa016() == null) {
/* 107 */       throw new AppException("鍙栦笂涓嬮檺鍊煎弬鑰冪被鍨嬪け璐?);
/*     */     }
/* 109 */     YearPolicyParaBS bs = new YearPolicyParaBS();
/* 110 */     SysCal syscal = new SysCal();
/* 111 */     Long aae003 = syscal.getOpym();
/* 112 */     Double aae180_upper = Double.valueOf(bs.getYearPolicyPara(aa06.getEaa015().toString(), 
/* 113 */           aae003));
/* 114 */     Double aae180_lower = Double.valueOf(bs.getYearPolicyPara(aa06.getEaa016().toString(), 
/* 115 */           aae003));
/* 116 */     CollectRuleDTO dto = new CollectRuleDTO();
/* 117 */     dto.setAae180_upper(aae180_upper);
/* 118 */     dto.setAae180_lower(aae180_lower);
/* 119 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Double getAae180ByPayBaseControl_toBuildInjury(Long aaz289, Long aae003) throws AppException {
/* 128 */     HBSession sess = HBUtil.getHBSession();
/* 129 */     Query query = sess.createQuery("from Aa05 a where a.aaz289=:aaz289 and a.aae100='1'");
/* 130 */     if (aaz289 == null || aaz289.toString().equalsIgnoreCase("")) {
/* 131 */       throw new AppException("寰佹敹璐圭巼涓嶈兘涓虹┖");
/*     */     }
/* 133 */     query.setLong("aaz289", aaz289.longValue());
/* 134 */     List<Aa05> aa05Lst = query.list();
/* 135 */     Aa05 aa05 = null;
/* 136 */     if (aa05Lst.size() > 0) {
/* 137 */       aa05 = aa05Lst.get(0);
/*     */     }
/* 139 */     if (aa05 == null) {
/* 140 */       throw new AppException("鍙栧熀鏁版牳瀹氳鍒欏弬鏁癐D澶辫触");
/*     */     }
/* 142 */     Aa06 aa06 = (Aa06)sess.load(Aa06.class, aa05.getAaz136());
/* 143 */     if (aa06.getEaa015() == null || aa06.getEaa016() == null) {
/* 144 */       throw new AppException("鍙栦笂涓嬮檺鍊煎弬鑰冪被鍨嬪け璐?);
/*     */     }
/* 146 */     YearPolicyParaBS bs = new YearPolicyParaBS();
/*     */     
/* 148 */     Double aae180_lower = Double.valueOf(bs.getYearPolicyPara(aa06.getEaa016().toString(), 
/* 149 */           aae003));
/*     */     
/* 151 */     return aae180_lower;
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
/*     */   public CollectRuleDTO getCollectRuleInfo(String aae140, Long aae003) throws AppException {
/* 164 */     HBSession sess = HBUtil.getHBSession();
/* 165 */     Query query = sess.createQuery("from Aa05 a where a.aae140=:aae140 and a.aae042>=:aae003 and a.aae041<=:aae003");
/* 166 */     query.setString("aae140", aae140);
/* 167 */     query.setLong("aae003", aae003.longValue());
/* 168 */     List<Aa05> aa05Lst = query.list();
/* 169 */     Aa05 aa05 = null;
/* 170 */     if (aa05Lst.size() > 0) {
/* 171 */       aa05 = aa05Lst.get(0);
/* 172 */       CollectRuleDTO dto = new CollectRuleDTO();
/* 173 */       CopyIgnoreProperty.copy(aa05, dto);
/* 174 */       return dto;
/*     */     } 
/* 176 */     throw new AppException("鍙栦笉鍒扮浉搴旂殑寰佹敹瑙勫垯淇℃伅锛?);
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
/*     */   public static Double getAae180ByPayBaseFlag(Long aac001, Double aae180, String payBaseFlag) throws AppException {
/* 191 */     HBSession sess = HBUtil.getHBSession();
/* 192 */     Query query = null;
/* 193 */     List<Ac20> ac20Lst = null;
/* 194 */     Double aae180_final = null;
/* 195 */     if ("old".equals(payBaseFlag)) {
/* 196 */       query = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aae140 in ('10','11') and a.aac031 in ('1','4')");
/* 197 */       query.setLong("aac001", aac001.longValue());
/* 198 */       ac20Lst = query.list();
/* 199 */       if (ac20Lst.size() > 0) {
/* 200 */         Ac20 ac20 = ac20Lst.get(0);
/* 201 */         aae180_final = ac20.getAic020();
/*     */       } else {
/* 203 */         aae180_final = aae180;
/*     */       } 
/* 205 */     } else if ("medical".equals(payBaseFlag)) {
/* 206 */       query = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aae140 ='20' and a.aac031 in ('1','4')");
/* 207 */       query.setLong("aac001", aac001.longValue());
/* 208 */       ac20Lst = query.list();
/* 209 */       if (ac20Lst.size() > 0) {
/* 210 */         Ac20 ac20 = ac20Lst.get(0);
/* 211 */         aae180_final = ac20.getAic020();
/*     */       } else {
/* 213 */         aae180_final = aae180;
/*     */       } 
/*     */     } else {
/* 216 */       aae180_final = aae180;
/*     */     } 
/* 218 */     return aae180_final;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesbuild\bs\PayBaseControlBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
