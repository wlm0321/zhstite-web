/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.common.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad11;
/*     */ import com.insigma.siis.local.business.finance.entity.TransferDetails;
/*     */ import com.insigma.siis.local.business.medicalmgmt.commercialinsurance.entity.Kd24;
/*     */ import com.insigma.siis.local.business.medicalmgmt.commercialinsurance.entity.Kd25;
/*     */ import com.insigma.siis.local.business.medicalmgmt.commercialinsurance.entity.Kd57;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kc25;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kc29;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kc57;
/*     */ import java.sql.CallableStatement;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class FundReturnBS
/*     */   extends BSSupport
/*     */ {
/*     */   public void save(Long ead001) throws AppException {
/*  28 */     HBSession sess = HBUtil.getHBSession();
/*  29 */     List<Kc57> kc57List = sess.createQuery("from Kc57 where ead001=:ead001").setLong("ead001", ead001.longValue()).list();
/*  30 */     if (kc57List.size() < 0) {
/*  31 */       throw new AppException("涓嶅瓨鍦ㄧ浉鍏宠褰昁c57");
/*     */     }
/*     */     
/*  34 */     List<Kc25> kc25list = sess.createQuery("from Kc25 where aaz216='" + ((Kc57)kc57List.get(0)).getAaz216() + "'").list();
/*  35 */     if (kc25list.size() < 0) {
/*  36 */       throw new AppException("涓嶅瓨鍦ㄧ浉鍏宠褰昁c25");
/*     */     }
/*  38 */     Kc57 kc57 = kc57List.get(0);
/*  39 */     List<Kc57> kc57List1 = sess.createQuery("from Kc57 where aaz216=:aaz216 and ead001<>" + ead001).setLong("aaz216", kc57.getAaz216().longValue()).list();
/*  40 */     for (int j = 0; j < kc57List1.size(); j++) {
/*  41 */       Kc57 kc571 = kc57List1.get(j);
/*  42 */       List<Ad11> Ad11List = sess.createQuery("from Ad11 where ead001=:ead001").setLong("ead001", kc571.getEad001().longValue()).list();
/*  43 */       Ad11 ad11 = Ad11List.get(0);
/*  44 */       if (ad11.getAae117().equals("9")) {
/*  45 */         throw new AppException("鐩稿叧涓氬姟宸叉敮浠橈紝璇ョ瑪涓嶈兘閫€鍥?);
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/*  50 */     List<Kc29> kc29List = sess.createQuery("from Kc29 where aaz217='" + ((Kc25)kc25list.get(0)).getAaz217() + "'").list();
/*  51 */     if (kc29List.size() <= 0) {
/*  52 */       throw new AppException("涓嶅瓨鍦ㄧ浉鍏宠褰?);
/*     */     }
/*  54 */     for (int i = 0; i < kc29List.size(); i++) {
/*  55 */       Kc29 kc29 = kc29List.get(i);
/*  56 */       if (kc29.getAae014() == null) {
/*  57 */         kc29.setEaz002("3");
/*  58 */         kc29.setAae016("");
/*  59 */         kc29.setAae020("3");
/*     */       } else {
/*  61 */         kc29.setAae016("3");
/*  62 */         kc29.setEaz002("3");
/*  63 */         kc29.setAae020("3");
/*     */       } 
/*     */       
/*  66 */       kc29.setEad001(null);
/*  67 */       sess.update(kc29);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void backComIns(Long ead001) throws AppException {
/*  73 */     HBSession sess = HBUtil.getHBSession();
/*  74 */     List<Kd57> kd57List = sess.createQuery("from Kd57 where ead001=:ead001").setLong("ead001", ead001.longValue()).list();
/*  75 */     if (kd57List.size() < 0) {
/*  76 */       throw new AppException("涓嶅瓨鍦ㄧ浉鍏宠褰昁c57");
/*     */     }
/*     */     
/*  79 */     List<Kd25> kd25list = sess.createQuery("from Kd25 where aaz226='" + ((Kd57)kd57List.get(0)).getAaz226() + "'").list();
/*  80 */     if (kd25list.size() < 0) {
/*  81 */       throw new AppException("涓嶅瓨鍦ㄧ浉鍏宠褰昁c25");
/*     */     }
/*     */     
/*  84 */     List<Kd24> kd24List = sess.createQuery("from Kd24 where aaz227='" + ((Kd25)kd25list.get(0)).getAaz227() + "'").list();
/*  85 */     if (kd24List.size() <= 0) {
/*  86 */       throw new AppException("涓嶅瓨鍦ㄧ浉鍏宠褰?);
/*     */     }
/*  88 */     for (int i = 0; i < kd24List.size(); i++) {
/*  89 */       Kd24 kd24 = kd24List.get(i);
/*  90 */       kd24.setAae016("3");
/*     */       
/*  92 */       kd24.setEad001(null);
/*  93 */       sess.update(kd24);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void backEasy(Long ead001) throws AppException {
/*  99 */     HBSession sess = HBUtil.getHBSession();
/* 100 */     List<TransferDetails> list = sess.createQuery("from TransferDetails where ead001=:ead001").setLong("ead001", ead001.longValue()).list();
/* 101 */     if (list.size() < 0) {
/* 102 */       throw new AppException("涓嶅瓨鍦ㄧ浉鍏冲彂閫侀摱琛岃褰?);
/*     */     }
/* 104 */     for (int i = 0; i < list.size(); i++) {
/* 105 */       TransferDetails transferDetails = list.get(i);
/* 106 */       if (!transferDetails.getStateOfPayment().equals("1")) {
/* 107 */         throw new AppException("鏁版嵁宸茬粡鍙戦€侀摱琛岋紝涓嶅厑璁搁€€鍥?);
/*     */       }
/* 109 */       sess.delete(transferDetails);
/*     */     } 
/*     */     
/* 112 */     List<Kc57> kc57List = sess.createQuery("from Kc57 where ead001=:ead001").setLong("ead001", ead001.longValue()).list();
/* 113 */     if (kc57List.size() < 0) {
/* 114 */       throw new AppException("涓嶅瓨鍦ㄧ浉鍏宠褰昁c57");
/*     */     }
/* 116 */     Kc57 kc57 = kc57List.get(0);
/* 117 */     List<Kc57> kc57List1 = sess.createQuery("from Kc57 where aaz216=:aaz216 and ead001<>" + ead001).setLong("aaz216", kc57.getAaz216().longValue()).list(); int j;
/* 118 */     for (j = 0; j < kc57List1.size(); j++) {
/* 119 */       Kc57 kc571 = kc57List1.get(j);
/* 120 */       List<Ad11> Ad11List = sess.createQuery("from Ad11 where ead001=:ead001").setLong("ead001", kc571.getEad001().longValue()).list();
/* 121 */       Ad11 ad11 = Ad11List.get(0);
/* 122 */       if (ad11.getAae117().equals("9")) {
/* 123 */         throw new AppException("鐩稿叧涓氬姟宸叉敮浠橈紝璇ョ瑪涓嶈兘閫€鍥?);
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 128 */     List<Kc25> kc25list = sess.createQuery("from Kc25 where aaz216='" + ((Kc57)kc57List.get(0)).getAaz216() + "'").list();
/* 129 */     if (kc25list.size() < 0) {
/* 130 */       throw new AppException("涓嶅瓨鍦ㄧ浉鍏宠褰昁c25");
/*     */     }
/*     */     
/* 133 */     List<Kc29> kc29List = sess.createQuery("from Kc29 where aaz217='" + ((Kc25)kc25list.get(0)).getAaz217() + "'").list();
/* 134 */     if (kc29List.size() <= 0) {
/* 135 */       throw new AppException("涓嶅瓨鍦ㄧ浉鍏宠褰?);
/*     */     }
/* 137 */     for (j = 0; j < kc29List.size(); j++) {
/* 138 */       Kc29 kc29 = kc29List.get(j);
/* 139 */       if (kc29.getAae014() == null) {
/* 140 */         kc29.setEaz002("3");
/* 141 */         kc29.setAae016("");
/* 142 */         kc29.setAae020("3");
/*     */       } else {
/* 144 */         kc29.setAae016("3");
/* 145 */         kc29.setEaz002("3");
/* 146 */         kc29.setAae020("3");
/*     */       } 
/*     */       
/* 149 */       kc29.setEad001(null);
/* 150 */       sess.update(kc29);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void backMonthExpense(Long ead001) throws AppException {
/* 160 */     HBSession sess = HBUtil.getHBSession();
/*     */     try {
/* 162 */       CallableStatement proc = sess.connection().prepareCall(
/* 163 */           "{call SIM_MEDICARE.p_Monthexpenseback(?,?,?)}");
/* 164 */       proc.setLong(1, ead001.longValue());
/* 165 */       proc.registerOutParameter(2, 4);
/* 166 */       proc.registerOutParameter(3, 12);
/* 167 */       proc.execute();
/* 168 */       int return_ret = proc.getInt(2);
/* 169 */       String return_msg = proc.getString(3);
/* 170 */       proc.close();
/* 171 */       if (return_ret == -1) {
/* 172 */         throw new AppException(return_msg);
/*     */       }
/* 174 */     } catch (Exception e) {
/* 175 */       throw new AppException("璋冪敤瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\common\bs\FundReturnBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
