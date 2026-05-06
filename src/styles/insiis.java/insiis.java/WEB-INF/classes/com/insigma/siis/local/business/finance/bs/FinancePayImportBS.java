/*     */ package WEB.com.insigma.siis.local.business.finance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad11;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad52;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad53;
/*     */ import com.insigma.siis.local.business.finance.entity.Adf7;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.util.List;
/*     */ 
/*     */ public class FinancePayImportBS
/*     */   extends BSSupport
/*     */ {
/*     */   public void save(Long aaz002, List<Ad11> list, Long ead131) throws AppException {
/*  21 */     HBSession sess = HBUtil.getHBSession();
/*  22 */     for (Ad11 ad11 : list) {
/*  23 */       Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "AD52");
/*  24 */       Ad52 ad52 = new Ad52();
/*  25 */       ad52.setAaz308(aaz308);
/*  26 */       System.out.println(ad11.getEad001() + ":" + ad11.getAaa121());
/*  27 */       if (ad11.getAaa121().equals("N10001") || ad11.getAaa121().equals("N20007") || ad11.getAaa121().equals("A20068") || ad11.getAaa121().equals("K10017")) {
/*  28 */         ad52.setAaa121("D10028");
/*  29 */         ad52.setEad014(Long.valueOf(681L));
/*  30 */       } else if (ad11.getAaa121().equals("K10003")) {
/*  31 */         ad52.setAaa121(ad11.getAaa121());
/*     */         
/*  33 */         ad52.setEad014(Long.valueOf(561L));
/*  34 */       } else if (ad11.getAaa121().equals("T30015")) {
/*  35 */         ad52.setAaa121(ad11.getAaa121());
/*  36 */         ad52.setEad014(Long.valueOf(781L));
/*  37 */       } else if (ad11.getAaa121().equals("N10081") || ad11.getAaa121().equals("K10081") || ad11.getAaa121().equals("K10086")) {
/*  38 */         ad52.setAaa121(ad11.getAaa121());
/*  39 */         ad52.setEad014(Long.valueOf(355L));
/*  40 */       } else if (ad11.getAaa121().equals("N10082") || ad11.getAaa121().equals("K10082")) {
/*  41 */         ad52.setAaa121(ad11.getAaa121());
/*  42 */         ad52.setEad014(Long.valueOf(356L));
/*  43 */       } else if (ad11.getAaa121().equals("N10083") || ad11.getAaa121().equals("K10083")) {
/*  44 */         ad52.setAaa121(ad11.getAaa121());
/*  45 */         ad52.setEad014(Long.valueOf(357L));
/*  46 */       } else if (ad11.getAaa121().equals("M10001") || ad11.getAaa121().equals("M10003") || ad11.getAaa121().equals("M10010") || ad11.getAaa121().equals("M10011") || ad11.getAaa121().equals("M10012")) {
/*  47 */         ad52.setAaa121("D10023");
/*  48 */         ad52.setEad014(Long.valueOf(601L));
/*     */       }
/*  50 */       else if (ad11.getAaa121().equals("K10088") || ad11.getAaa121().equals("K10098") || ad11.getAaa121().equals("N10018") || ad11.getAaa121().equals("N10019") || ad11.getAaa121().equals("N10020")) {
/*  51 */         ad52.setAaa121(ad11.getAaa121());
/*  52 */         ad52.setEad014(Long.valueOf(962L));
/*     */       } else {
/*  54 */         ad52.setAaa121(ad11.getAaa121());
/*  55 */         ad52.setEad014(Long.valueOf(561L));
/*     */       } 
/*     */       
/*  58 */       ad52.setEad041(ad11.getEad031());
/*  59 */       ad52.setEad131(DateUtil.stringToDate(DateUtil.numDateToStr(ead131), "yyyy-MM-dd"));
/*     */       
/*  61 */       if (ad11.getAaa121().equals("K10088") || ad11.getAaa121().equals("K10098") || ad11.getAaa121().equals("N10018") || ad11.getAaa121().equals("N10019") || ad11.getAaa121().equals("N10020")) {
/*  62 */         ad52.setEad040("106");
/*     */       } else {
/*  64 */         ad52.setEad040("103");
/*     */       } 
/*     */       
/*  67 */       ad52.setAae008(ad11.getAae008());
/*  68 */       ad52.setAae009(ad11.getAae009());
/*  69 */       ad52.setAae010(ad11.getAae010());
/*  70 */       ad52.setEad165("0");
/*  71 */       sess.save(ad52);
/*  72 */       Ad53 ad53 = new Ad53();
/*  73 */       ad53.setAaz308(aaz308);
/*  74 */       ad53.setEad001(ad11.getEad001());
/*  75 */       ad53.setEad135(Long.valueOf(HBUtil.getSequence("SQ_EAD135")));
/*  76 */       sess.save(ad53);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void updateResult(String vouno) throws AppException {
/*  81 */     HBSession sess = HBUtil.getHBSession();
/*  82 */     Adf7 adf7 = (Adf7)sess.createQuery("from Adf7 a where a.vouno=:vouno").setString("vouno", vouno).uniqueResult();
/*  83 */     System.out.println(vouno);
/*  84 */     adf7.setResultcode("1");
/*  85 */     adf7.setResultinfo("鏀粯鎴愬姛");
/*  86 */     sess.save(adf7);
/*     */   }
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/*  90 */     HBSession session = HBUtil.getHBSession();
/*  91 */     session.flush();
/*  92 */     CallableStatement proc = null;
/*     */     try {
/*  94 */       proc = session
/*  95 */         .connection()
/*  96 */         .prepareCall(
/*  97 */           "{ call SBP_FINANCE.P_FINACEPAY_JMYL(?,?,?) }");
/*     */       
/*  99 */       proc.setLong(1, aaz002.longValue());
/* 100 */       proc.registerOutParameter(2, 4);
/* 101 */       proc.registerOutParameter(3, 12);
/* 102 */       proc.execute();
/* 103 */       Integer ret = Integer.valueOf(proc.getInt(2));
/* 104 */       String msg = proc.getString(3);
/* 105 */       if (ret.intValue() == -1) {
/* 106 */         throw new AppException(msg);
/*     */       }
/* 108 */       session.flush();
/* 109 */     } catch (SQLException e) {
/* 110 */       throw new AppException("璐㈠姟鏀粯寮傚父", e);
/*     */     } finally {
/*     */       try {
/* 113 */         if (proc != null)
/* 114 */           proc.close(); 
/* 115 */       } catch (SQLException ex) {
/* 116 */         throw new AppException("", ex);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\FinancePayImportBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
