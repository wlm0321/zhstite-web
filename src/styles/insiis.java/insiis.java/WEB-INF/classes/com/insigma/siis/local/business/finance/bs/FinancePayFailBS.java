/*     */ package WEB.com.insigma.siis.local.business.finance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd8;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.finance.bs.FinancePayDTO;
/*     */ import com.insigma.siis.local.business.finance.bs.FinancePayImportBS;
/*     */ import com.insigma.siis.local.business.finance.bs.PublicDefrayal;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad11;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad12;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad13;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad52;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad53;
/*     */ import com.insigma.siis.local.business.finance.entity.Adf7;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ab10;
/*     */ import com.insigma.siis.local.business.maternity.entity.Mc09;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kc57;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class FinancePayFailBS extends BSSupport {
/*     */   public List<FinancePayDTO> queryPayInfo(String vouno) throws AppException {
/*  29 */     HBSession sess = HBUtil.getHBSession();
/*  30 */     Query query = sess.createQuery("select a from Adf7 a where  a.vouno=:vouno ");
/*  31 */     query.setString("vouno", vouno);
/*  32 */     List<Adf7> listAdf7 = query.list();
/*  33 */     List<FinancePayDTO> list = new ArrayList<FinancePayDTO>();
/*     */     
/*  35 */     for (Adf7 i : listAdf7) {
/*  36 */       FinancePayDTO dto = new FinancePayDTO();
/*  37 */       BeanUtil.propertyCopy(i, dto);
/*  38 */       list.add(dto);
/*     */     } 
/*  40 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public void save(Long ezd001, String ead185) throws AppException {
/*  45 */     HBSession sess = HBUtil.getHBSession();
/*  46 */     Adf7 adf7 = (Adf7)sess.load(Adf7.class, ezd001);
/*  47 */     Query query = sess.createQuery("select a from Ad11 a,Adf8 b where a.ead001=b.id.ead001 and b.id.ezd001=:ezd001")
/*  48 */       .setLong("ezd001", ezd001.longValue());
/*  49 */     List<Ad11> list = query.list();
/*  50 */     adf7.setResultcode("2");
/*  51 */     adf7.setResultinfo("璐㈡斂鏈敮浠?);
/*  52 */     if (!((Ad11)list.get(0)).getAae117().equals("0") && !((Ad11)list.get(0)).getAae117().equals("7")) {
/*     */       
/*  54 */       adf7.setResultinfo("璐㈡斂宸叉敮浠樺苟閫€鍥?);
/*  55 */       for (Ad11 ad11 : list) {
/*  56 */         Ad11 ad11back = new Ad11();
/*  57 */         Long ead001back = Long.valueOf(HBUtil.getSequence("SQ_EAD001"));
/*  58 */         BeanUtil.propertyCopy(ad11, ad11back);
/*  59 */         ad11back.setEad001(ead001back);
/*  60 */         ad11back.setAae117("0");
/*  61 */         ad11back.setEad031(Double.valueOf(-ad11.getEad031().doubleValue()));
/*  62 */         ad11back.setEad028(Long.valueOf(0L));
/*  63 */         sess.save(ad11back);
/*     */         
/*  65 */         List<Ad12> list_ad12 = sess.createQuery("select a from Ad12 a where a.ead001=:ead001").setLong("ead001", ad11.getEad001().longValue()).list();
/*  66 */         for (Ad12 ad12 : list_ad12) {
/*  67 */           Ad12 ad12back = new Ad12();
/*  68 */           BeanUtil.propertyCopy(ad12, ad12back);
/*  69 */           Long ead027 = Long.valueOf(HBUtil.getSequence("SQ_EAD027"));
/*  70 */           ad12back.setEad027(ead027);
/*  71 */           ad12back.setEad001(ad11back.getEad001());
/*  72 */           ad12back.setEad018(Double.valueOf(-ad12back.getEad018().doubleValue()));
/*  73 */           sess.save(ad12back);
/*     */         } 
/*     */         
/*  76 */         Long aaz002 = null;
/*  77 */         if (ad11back.getAaa121().equals("N10081") || ad11back.getAaa121().equals("K10081")) {
/*  78 */           aaz002 = BusinessLogBS.initializeBusLog("D10102", "2");
/*  79 */         } else if (ad11back.getAaa121().equals("N10082") || ad11back.getAaa121().equals("K10082")) {
/*  80 */           aaz002 = BusinessLogBS.initializeBusLog("D10104", "2");
/*  81 */         } else if (ad11back.getAaa121().equals("N10083") || ad11back.getAaa121().equals("K10083")) {
/*  82 */           aaz002 = BusinessLogBS.initializeBusLog("D10106", "2");
/*  83 */         } else if (ad11back.getAaa121().equals("M10001") || ad11back.getAaa121().equals("M10003") || ad11back.getAaa121().equals("M10011")) {
/*  84 */           aaz002 = BusinessLogBS.initializeBusLog("D10023", "2");
/*  85 */         } else if (ad11back.getAaa121().equals("A20024")) {
/*  86 */           aaz002 = BusinessLogBS.initializeBusLog("A20024", "2");
/*     */         } else {
/*  88 */           aaz002 = BusinessLogBS.initializeBusLog("D10037", "2");
/*     */         } 
/*  90 */         Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "AD52");
/*     */         
/*  92 */         Ad52 ad52 = new Ad52();
/*  93 */         ad52.setAaz308(aaz308);
/*  94 */         if (ad11.getAaa121().equals("N10001") || ad11.getAaa121().equals("N20007")) {
/*  95 */           ad52.setAaa121("D10037");
/*  96 */           ad52.setEad014(Long.valueOf(681L));
/*  97 */         } else if (ad11back.getAaa121().equals("N10081") || ad11back.getAaa121().equals("K10081")) {
/*  98 */           ad52.setAaa121(ad11.getAaa121());
/*  99 */           ad52.setEad014(Long.valueOf(355L));
/* 100 */         } else if (ad11back.getAaa121().equals("N10082") || ad11back.getAaa121().equals("K10082")) {
/* 101 */           ad52.setAaa121(ad11.getAaa121());
/* 102 */           ad52.setEad014(Long.valueOf(356L));
/* 103 */         } else if (ad11back.getAaa121().equals("N10083") || ad11back.getAaa121().equals("K10083")) {
/* 104 */           ad52.setAaa121(ad11.getAaa121());
/* 105 */           ad52.setEad014(Long.valueOf(357L));
/* 106 */         } else if (ad11back.getAaa121().equals("M10001") || ad11back.getAaa121().equals("M10003") || ad11back.getAaa121().equals("M10011")) {
/* 107 */           ad52.setAaa121("D10023");
/* 108 */           ad52.setEad014(Long.valueOf(601L));
/*     */         } else {
/*     */           
/* 111 */           Ad13 ad13 = (Ad13)sess.load(Ad13.class, ad11.getEad028());
/* 112 */           ad52.setAaa121(ad13.getAaa121());
/* 113 */           ad52.setEad014(ad13.getEad014());
/*     */         } 
/*     */         
/* 116 */         ad52.setEad041(ad11back.getEad031());
/*     */         
/* 118 */         ad52.setEad131(DateUtil.compactStringToDate(ead185));
/* 119 */         ad52.setEad040("103");
/* 120 */         ad52.setAae008(ad11back.getAae008());
/* 121 */         ad52.setAae009(ad11back.getAae009());
/* 122 */         ad52.setAae010(ad11back.getAae010());
/* 123 */         ad52.setEad165("0");
/* 124 */         sess.save(ad52);
/* 125 */         Ad53 ad53 = new Ad53();
/* 126 */         ad53.setAaz308(aaz308);
/* 127 */         ad53.setEad001(ad11back.getEad001());
/* 128 */         ad53.setEad135(Long.valueOf(HBUtil.getSequence("SQ_EAD135")));
/* 129 */         sess.save(ad53);
/* 130 */         PublicDefrayal def = new PublicDefrayal();
/* 131 */         def.setSno(aaz002);
/* 132 */         def.audit();
/*     */         
/* 134 */         sess.flush();
/* 135 */         FinancePayImportBS bs = new FinancePayImportBS();
/* 136 */         bs.audit(aaz002);
/*     */         
/* 138 */         Ad11 ad11new = new Ad11();
/* 139 */         Long ead001new = Long.valueOf(HBUtil.getSequence("SQ_EAD001"));
/* 140 */         BeanUtil.propertyCopy(ad11, ad11new);
/* 141 */         ad11new.setEad001(ead001new);
/* 142 */         ad11new.setAae117("0");
/* 143 */         ad11new.setEad028(Long.valueOf(0L));
/* 144 */         ad11new.setAae011("鍐嶆敮浠?);
/* 145 */         for (Ad12 ad12 : list_ad12) {
/* 146 */           Ad12 ad12new = new Ad12();
/* 147 */           BeanUtil.propertyCopy(ad12, ad12new);
/* 148 */           Long ead027 = Long.valueOf(HBUtil.getSequence("SQ_EAD027"));
/* 149 */           ad12new.setEad027(ead027);
/* 150 */           ad12new.setEad001(ad11new.getEad001());
/* 151 */           ad12new.setEad167("0");
/* 152 */           sess.save(ad12new);
/*     */         } 
/* 154 */         if (ad11new.getAaa121().equals("N20007")) {
/* 155 */           Ab10 ab10 = (Ab10)sess.createQuery("from Ab10 a where a.ead001=:ead001").setLong("ead001", ad11.getEad001().longValue()).uniqueResult();
/* 156 */           ab10.setEad001(ead001new);
/* 157 */           sess.update(ab10);
/* 158 */         } else if (!ad11new.getAaa121().equals("K10003") && !"A20068".equals(ad11new.getAaa121()) && !"K10017".equals(ad11new.getAaa121()) && !"K10073".equals(ad11new.getAaa121()) && !"K10074".equals(ad11new.getAaa121()) && 
/* 159 */           !"N10081".equals(ad11new.getAaa121()) && !"K10016".equals(ad11new.getAaa121()) && !"A20024".equals(ad11new.getAaa121()) && !"A20224".equals(ad11new.getAaa121()) && !"M10012".equals(ad11new.getAaa121()) && !"A30010".equals(ad11new.getAaa121()) && !"K10059".equals(ad11new.getAaa121())) {
/*     */           
/* 161 */           if ("M10001".equals(ad11new.getAaa121()) || "M10003".equals(ad11new.getAaa121()) || "M10010".equals(ad11new.getAaa121())) {
/* 162 */             Acd8 acd8 = (Acd8)sess.createQuery("from Acd8 a where a.ead001=:ead001").setLong("ead001", ad11.getEad001().longValue()).uniqueResult();
/* 163 */             acd8.setEad001(ead001new);
/* 164 */             sess.update(acd8);
/* 165 */           } else if ("M10011".equals(ad11new.getAaa121())) {
/* 166 */             Mc09 mc09 = (Mc09)sess.createQuery("from Mc09 a where a.ead001=:ead001").setLong("ead001", ad11.getEad001().longValue()).uniqueResult();
/* 167 */             mc09.setEad001(ead001new);
/* 168 */             sess.update(mc09);
/*     */           
/*     */           }
/*     */           else {
/*     */             
/* 173 */             Kc57 kc57 = (Kc57)sess.createQuery("from Kc57 a where a.ead001=:ead001").setLong("ead001", ad11.getEad001().longValue()).uniqueResult();
/* 174 */             kc57.setEad001(ead001new);
/* 175 */             sess.update(kc57);
/*     */           } 
/*     */         } 
/* 178 */         sess.save(ad11new);
/*     */       }
/*     */     
/*     */     }
/* 182 */     else if (((Ad11)list.get(0)).getAae117().equals("7")) {
/* 183 */       for (Ad11 ad11 : list) {
/* 184 */         ad11.setAae117("4");
/* 185 */         sess.update(ad11);
/* 186 */         Ad11 ad11new = new Ad11();
/* 187 */         Long ead001new = Long.valueOf(HBUtil.getSequence("SQ_EAD001"));
/* 188 */         BeanUtil.propertyCopy(ad11, ad11new);
/* 189 */         ad11new.setEad001(ead001new);
/* 190 */         ad11new.setAae117("0");
/* 191 */         ad11new.setEad028(Long.valueOf(0L));
/* 192 */         ad11new.setAae011("鍐嶆敮浠?);
/* 193 */         List<Ad12> list_ad12 = sess.createQuery("select a from Ad12 a where a.ead001=:ead001").setLong("ead001", ad11.getEad001().longValue()).list();
/* 194 */         for (Ad12 ad12 : list_ad12) {
/* 195 */           Ad12 ad12new = new Ad12();
/* 196 */           BeanUtil.propertyCopy(ad12, ad12new);
/* 197 */           Long ead027 = Long.valueOf(HBUtil.getSequence("SQ_EAD027"));
/* 198 */           ad12new.setEad027(ead027);
/* 199 */           ad12new.setEad001(ad11new.getEad001());
/* 200 */           ad12new.setEad167("0");
/* 201 */           sess.save(ad12new);
/*     */         } 
/* 203 */         if (ad11new.getAaa121().equals("N20007")) {
/* 204 */           Ab10 ab10 = (Ab10)sess.createQuery("from Ab10 a where a.ead001=:ead001").setLong("ead001", ad11.getEad001().longValue()).uniqueResult();
/* 205 */           ab10.setEad001(ead001new);
/* 206 */           sess.update(ab10);
/* 207 */         } else if (!ad11new.getAaa121().equals("K10003")) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 213 */           Kc57 kc57 = (Kc57)sess.createQuery("from Kc57 a where a.ead001=:ead001").setLong("ead001", ad11.getEad001().longValue()).uniqueResult();
/* 214 */           kc57.setEad001(ead001new);
/* 215 */           sess.update(kc57);
/*     */         } 
/*     */         
/* 218 */         sess.save(ad11new);
/*     */       } 
/*     */     } 
/*     */     
/* 222 */     sess.update(adf7);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\FinancePayFailBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
