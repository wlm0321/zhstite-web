/*     */ package WEB.com.insigma.siis.local.business.finance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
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
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class FinancepayFailnb2BS
/*     */   extends BSSupport {
/*     */   public List<FinancePayDTO> queryPayInfo(String vouno) throws AppException {
/*  26 */     HBSession sess = HBUtil.getHBSession();
/*  27 */     Query query = sess.createQuery("select a from Adf7 a where  a.vouno=:vouno ");
/*  28 */     query.setString("vouno", vouno);
/*  29 */     List<Adf7> listAdf7 = query.list();
/*  30 */     List<FinancePayDTO> list = new ArrayList<FinancePayDTO>();
/*     */     
/*  32 */     for (Adf7 i : listAdf7) {
/*  33 */       FinancePayDTO dto = new FinancePayDTO();
/*  34 */       BeanUtil.propertyCopy(i, dto);
/*  35 */       list.add(dto);
/*     */     } 
/*  37 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public void save(Long ezd001, String ead185) throws AppException {
/*  42 */     HBSession sess = HBUtil.getHBSession();
/*  43 */     Adf7 adf7 = (Adf7)sess.load(Adf7.class, ezd001);
/*  44 */     Query query = sess.createQuery("select a from Ad11 a,Adf8 b where a.ead001=b.id.ead001 and b.id.ezd001=:ezd001")
/*  45 */       .setLong("ezd001", ezd001.longValue());
/*  46 */     List<Ad11> list = query.list();
/*  47 */     adf7.setResultcode("2");
/*  48 */     adf7.setResultinfo("璐㈡斂鏈敮浠?);
/*  49 */     if (!((Ad11)list.get(0)).getAae117().equals("0") && !((Ad11)list.get(0)).getAae117().equals("7")) {
/*     */       
/*  51 */       adf7.setResultinfo("璐㈡斂宸叉敮浠樺苟閫€鍥?);
/*  52 */       for (Ad11 ad11 : list) {
/*  53 */         Ad11 ad11back = new Ad11();
/*  54 */         Long ead001back = Long.valueOf(HBUtil.getSequence("SQ_EAD001"));
/*  55 */         BeanUtil.propertyCopy(ad11, ad11back);
/*  56 */         ad11back.setEad001(ead001back);
/*  57 */         ad11back.setAae117("0");
/*  58 */         ad11back.setEad031(Double.valueOf(-ad11.getEad031().doubleValue()));
/*  59 */         ad11back.setEad028(Long.valueOf(0L));
/*  60 */         sess.save(ad11back);
/*     */         
/*  62 */         List<Ad12> list_ad12 = sess.createQuery("select a from Ad12 a where a.ead001=:ead001").setLong("ead001", ad11.getEad001().longValue()).list();
/*  63 */         for (Ad12 ad12 : list_ad12) {
/*  64 */           Ad12 ad12back = new Ad12();
/*  65 */           BeanUtil.propertyCopy(ad12, ad12back);
/*  66 */           Long ead027 = Long.valueOf(HBUtil.getSequence("SQ_EAD027"));
/*  67 */           ad12back.setEad027(ead027);
/*  68 */           ad12back.setEad001(ad11back.getEad001());
/*  69 */           ad12back.setEad018(Double.valueOf(-ad12back.getEad018().doubleValue()));
/*  70 */           sess.save(ad12back);
/*     */         } 
/*     */         
/*  73 */         Long aaz002 = BusinessLogBS.initializeBusLog("D10043", "2");
/*  74 */         Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "AD52");
/*  75 */         Ad52 ad52 = new Ad52();
/*  76 */         ad52.setAaz308(aaz308);
/*  77 */         if (ad11.getAaa121().equals("N10001") || ad11.getAaa121().equals("N20007")) {
/*  78 */           ad52.setAaa121("D10037");
/*  79 */           ad52.setEad014(Long.valueOf(681L));
/*  80 */         } else if (ad11.getAaa121().equals("T30015")) {
/*  81 */           ad52.setAaa121(ad11.getAaa121());
/*  82 */           ad52.setEad014(Long.valueOf(781L));
/*     */         } else {
/*     */           
/*  85 */           Ad13 ad13 = (Ad13)sess.load(Ad13.class, ad11.getEad028());
/*  86 */           ad52.setAaa121(ad13.getAaa121());
/*  87 */           ad52.setEad014(ad13.getEad014());
/*     */         } 
/*     */         
/*  90 */         ad52.setEad041(ad11back.getEad031());
/*     */         
/*  92 */         ad52.setEad131(DateUtil.compactStringToDate(ead185));
/*  93 */         ad52.setEad040("103");
/*  94 */         ad52.setAae008(ad11back.getAae008());
/*  95 */         ad52.setAae009(ad11back.getAae009());
/*  96 */         ad52.setAae010(ad11back.getAae010());
/*  97 */         ad52.setEad165("0");
/*  98 */         sess.save(ad52);
/*  99 */         Ad53 ad53 = new Ad53();
/* 100 */         ad53.setAaz308(aaz308);
/* 101 */         ad53.setEad001(ad11back.getEad001());
/* 102 */         ad53.setEad135(Long.valueOf(HBUtil.getSequence("SQ_EAD135")));
/* 103 */         sess.save(ad53);
/* 104 */         PublicDefrayal def = new PublicDefrayal();
/* 105 */         def.setSno(aaz002);
/* 106 */         def.audit();
/*     */         
/* 108 */         sess.flush();
/* 109 */         FinancePayImportBS bs = new FinancePayImportBS();
/* 110 */         bs.audit(aaz002);
/*     */         
/* 112 */         Ad11 ad11new = new Ad11();
/* 113 */         Long ead001new = Long.valueOf(HBUtil.getSequence("SQ_EAD001"));
/* 114 */         BeanUtil.propertyCopy(ad11, ad11new);
/* 115 */         ad11new.setEad001(ead001new);
/* 116 */         ad11new.setAae117("0");
/* 117 */         ad11new.setEad028(Long.valueOf(0L));
/* 118 */         ad11new.setAae011("鍐嶆敮浠?);
/* 119 */         for (Ad12 ad12 : list_ad12) {
/* 120 */           Ad12 ad12new = new Ad12();
/* 121 */           BeanUtil.propertyCopy(ad12, ad12new);
/* 122 */           Long ead027 = Long.valueOf(HBUtil.getSequence("SQ_EAD027"));
/* 123 */           ad12new.setEad027(ead027);
/* 124 */           ad12new.setEad001(ad11new.getEad001());
/* 125 */           ad12new.setEad167("0");
/* 126 */           sess.save(ad12new);
/*     */         } 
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
/* 138 */         sess.save(ad11new);
/*     */       }
/*     */     
/*     */     }
/* 142 */     else if (((Ad11)list.get(0)).getAae117().equals("7")) {
/* 143 */       for (Ad11 ad11 : list) {
/* 144 */         ad11.setAae117("4");
/* 145 */         sess.update(ad11);
/* 146 */         Ad11 ad11new = new Ad11();
/* 147 */         Long ead001new = Long.valueOf(HBUtil.getSequence("SQ_EAD001"));
/* 148 */         BeanUtil.propertyCopy(ad11, ad11new);
/* 149 */         ad11new.setEad001(ead001new);
/* 150 */         ad11new.setAae117("0");
/* 151 */         ad11new.setEad028(Long.valueOf(0L));
/* 152 */         ad11new.setAae011("鍐嶆敮浠?);
/* 153 */         List<Ad12> list_ad12 = sess.createQuery("select a from Ad12 a where a.ead001=:ead001").setLong("ead001", ad11.getEad001().longValue()).list();
/* 154 */         for (Ad12 ad12 : list_ad12) {
/* 155 */           Ad12 ad12new = new Ad12();
/* 156 */           BeanUtil.propertyCopy(ad12, ad12new);
/* 157 */           Long ead027 = Long.valueOf(HBUtil.getSequence("SQ_EAD027"));
/* 158 */           ad12new.setEad027(ead027);
/* 159 */           ad12new.setEad001(ad11new.getEad001());
/* 160 */           ad12new.setEad167("0");
/* 161 */           sess.save(ad12new);
/*     */         } 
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
/* 173 */         sess.save(ad11new);
/*     */       } 
/*     */     } 
/*     */     
/* 177 */     sess.update(adf7);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\FinancepayFailnb2BS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
