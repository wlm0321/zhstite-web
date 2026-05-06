/*     */ package WEB.com.insigma.siis.local.business.injury.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*     */ import com.insigma.siis.local.business.injury.bs.AccidentDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.AccidentsDTO;
/*     */ import com.insigma.siis.local.business.injury.entity.Lc13;
/*     */ import com.insigma.siis.local.business.injury.entity.Lc14;
/*     */ import com.insigma.siis.local.business.injury.entity.Lc31;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.util.Calendar;
/*     */ import java.util.GregorianCalendar;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class AccidentBS extends BSSupport {
/*     */   public AccidentDTO getAccdto() {
/*  23 */     return this.accdto;
/*     */   }
/*     */   private AccidentDTO accdto;
/*     */   public void setAccdto(AccidentDTO accdto) {
/*  27 */     this.accdto = accdto;
/*     */   }
/*     */   
/*     */   public AccidentDTO select(Long aac001, Long aaz127) throws AppException {
/*  31 */     HBSession session = HBUtil.getHBSession();
/*  32 */     AccidentDTO dto = new AccidentDTO();
/*  33 */     String hql = "from Lc13 a where a.id.aac001=" + aac001 + " and a.aaz127=" + aaz127 + " and a.ejc005='0'";
/*  34 */     Query query = session.createQuery(hql);
/*  35 */     List<Lc13> listLc13 = query.list();
/*  36 */     dto.setElc055(Double.valueOf(0.0D));
/*  37 */     dto.setElc055s(Double.valueOf(0.0D));
/*  38 */     dto.setAlc178(Double.valueOf(0.0D));
/*  39 */     dto.setElc055d(Double.valueOf(0.0D));
/*  40 */     dto.setElc055f(Double.valueOf(0.0D));
/*  41 */     dto.setElc055e(Double.valueOf(0.0D));
/*  42 */     dto.setElc055g(Double.valueOf(0.0D));
/*  43 */     dto.setAlc178s(Double.valueOf(0.0D));
/*  44 */     dto.setElc063(Double.valueOf(0.0D));
/*  45 */     dto.setElc064(Double.valueOf(0.0D));
/*  46 */     dto.setElc065(Double.valueOf(0.0D));
/*  47 */     dto.setElc056(Double.valueOf(0.0D));
/*  48 */     dto.setElc090(Double.valueOf(0.0D));
/*  49 */     dto.setElc093(Double.valueOf(0.0D));
/*  50 */     dto.setElc096(Double.valueOf(0.0D));
/*  51 */     if (listLc13.size() <= 0) {
/*  52 */       throw new AppException("鏈壘鍒伴渶琛ュ樊璁板綍锛?);
/*     */     }
/*  54 */     for (int i = 0; i < listLc13.size(); i++) {
/*  55 */       if (((Lc13)listLc13.get(i)).getId().getAaa036().equals("300007")) {
/*  56 */         dto.setElc055(Double.valueOf(Arith.add(dto.getElc055().doubleValue(), ((Lc13)listLc13.get(i)).getAae019().doubleValue())));
/*  57 */       } else if (((Lc13)listLc13.get(i)).getId().getAaa036().equals("300008")) {
/*  58 */         dto.setElc055s(Double.valueOf(Arith.add(dto.getElc055s().doubleValue(), ((Lc13)listLc13.get(i)).getAae019().doubleValue())));
/*  59 */       } else if (((Lc13)listLc13.get(i)).getId().getAaa036().equals("300009")) {
/*  60 */         dto.setAlc178(Double.valueOf(Arith.add(dto.getAlc178().doubleValue(), ((Lc13)listLc13.get(i)).getAae019().doubleValue())));
/*  61 */       } else if (((Lc13)listLc13.get(i)).getId().getAaa036().equals("300010")) {
/*  62 */         dto.setElc055d(Double.valueOf(Arith.add(dto.getElc055d().doubleValue(), ((Lc13)listLc13.get(i)).getAae019().doubleValue())));
/*  63 */       } else if (((Lc13)listLc13.get(i)).getId().getAaa036().equals("300011")) {
/*  64 */         dto.setElc055f(Double.valueOf(Arith.add(dto.getElc055f().doubleValue(), ((Lc13)listLc13.get(i)).getAae019().doubleValue())));
/*  65 */       } else if (((Lc13)listLc13.get(i)).getId().getAaa036().equals("300012")) {
/*  66 */         dto.setAlc178s(Double.valueOf(Arith.add(dto.getAlc178s().doubleValue(), ((Lc13)listLc13.get(i)).getAae019().doubleValue())));
/*  67 */       } else if (((Lc13)listLc13.get(i)).getId().getAaa036().equals("301800")) {
/*  68 */         dto.setElc063(Double.valueOf(Arith.add(dto.getElc063().doubleValue(), ((Lc13)listLc13.get(i)).getAae019().doubleValue())));
/*  69 */       } else if (((Lc13)listLc13.get(i)).getId().getAaa036().equals("300101")) {
/*  70 */         dto.setElc064(Double.valueOf(Arith.add(dto.getElc064().doubleValue(), ((Lc13)listLc13.get(i)).getAae019().doubleValue())));
/*  71 */       } else if (((Lc13)listLc13.get(i)).getId().getAaa036().equals("300102")) {
/*  72 */         dto.setElc065(Double.valueOf(Arith.add(dto.getElc065().doubleValue(), ((Lc13)listLc13.get(i)).getAae019().doubleValue())));
/*  73 */       } else if (((Lc13)listLc13.get(i)).getId().getAaa036().equals("300003")) {
/*  74 */         dto.setElc056(Double.valueOf(Arith.add(dto.getElc056().doubleValue(), ((Lc13)listLc13.get(i)).getAae019().doubleValue())));
/*  75 */       } else if (((Lc13)listLc13.get(i)).getId().getAaa036().equals("300020")) {
/*  76 */         dto.setElc055e(Double.valueOf(Arith.add(dto.getElc055e().doubleValue(), ((Lc13)listLc13.get(i)).getAae019().doubleValue())));
/*  77 */       } else if (((Lc13)listLc13.get(i)).getId().getAaa036().equals("300021")) {
/*  78 */         dto.setElc055g(Double.valueOf(Arith.add(dto.getElc055g().doubleValue(), ((Lc13)listLc13.get(i)).getAae019().doubleValue())));
/*  79 */       } else if (((Lc13)listLc13.get(i)).getId().getAaa036().equals("300024")) {
/*  80 */         dto.setElc090(Double.valueOf(Arith.add(dto.getElc090().doubleValue(), ((Lc13)listLc13.get(i)).getAae019().doubleValue())));
/*  81 */       } else if (((Lc13)listLc13.get(i)).getId().getAaa036().equals("300025")) {
/*  82 */         dto.setElc093(Double.valueOf(Arith.add(dto.getElc093().doubleValue(), ((Lc13)listLc13.get(i)).getAae019().doubleValue())));
/*  83 */       } else if (((Lc13)listLc13.get(i)).getId().getAaa036().equals("300026")) {
/*  84 */         dto.setElc096(Double.valueOf(Arith.add(dto.getElc096().doubleValue(), ((Lc13)listLc13.get(i)).getAae019().doubleValue())));
/*     */       } 
/*  86 */       dto.setAae002(((Lc13)listLc13.get(i)).getAae002());
/*  87 */       dto.setAaz001(((Lc13)listLc13.get(i)).getAaz001());
/*  88 */       dto.setAaz127(((Lc13)listLc13.get(i)).getAaz127());
/*  89 */       dto.setAaz159(((Lc13)listLc13.get(i)).getAaz159());
/*  90 */       dto.setAac001(((Lc13)listLc13.get(i)).getId().getAac001());
/*     */     } 
/*     */ 
/*     */     
/*  94 */     return dto;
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
/*     */ 
/*     */   
/*     */   public AccidentsDTO count(Double elc055, Double alc178, Double elc056, Double elc057, Double elc058, Double elc059, Long aaz127, Double elc063, Double elc064, Double elc065, Double elc066, Double elc067, Double elc068, Double elc075, Double elc090, Double elc091, Double elc093, Double elc094, Double elc096, Double elc097) throws AppException {
/* 111 */     AccidentsDTO adto = new AccidentsDTO();
/* 112 */     HBSession session = HBUtil.getHBSession();
/* 113 */     String sql = "from Lc31 a where a.aaz127=" + aaz127;
/* 114 */     Query query1 = session.createQuery(sql);
/* 115 */     Lc31 lc31 = (Lc31)query1.uniqueResult();
/* 116 */     DateUtil da = new DateUtil();
/* 117 */     adto.setAlc020(DateUtil.formatDateTime(lc31.getAlc020()));
/*     */     
/* 119 */     Calendar c = new GregorianCalendar(2009, 7, 1);
/* 120 */     Calendar c2 = new GregorianCalendar(2018, 0, 1);
/* 121 */     if (lc31.getAlc020().after(c2.getTime())) {
/* 122 */       Double elc060s = Double.valueOf(elc055.doubleValue() - elc057.doubleValue());
/* 123 */       Double elc061s = Double.valueOf(alc178.doubleValue() - elc058.doubleValue());
/* 124 */       Double elc062s = Double.valueOf(elc056.doubleValue() - elc059.doubleValue());
/*     */       
/* 126 */       Double elc069s = Double.valueOf(elc063.doubleValue() - elc066.doubleValue());
/* 127 */       Double elc070s = Double.valueOf(elc064.doubleValue() - elc067.doubleValue());
/* 128 */       Double elc071s = Double.valueOf(elc065.doubleValue() - elc068.doubleValue());
/*     */       
/* 130 */       Double elc095s = Double.valueOf(elc093.doubleValue() - elc094.doubleValue());
/* 131 */       Double elc098s = Double.valueOf(elc096.doubleValue() - elc097.doubleValue());
/* 132 */       Double elc092s = Double.valueOf(elc090.doubleValue() - elc091.doubleValue());
/* 133 */       adto.setElc075(elc075);
/* 134 */       adto.setElc060(elc060s);
/* 135 */       adto.setElc061(elc061s);
/* 136 */       adto.setElc062(elc062s);
/* 137 */       adto.setElc069(elc069s);
/* 138 */       adto.setElc070(elc070s);
/* 139 */       adto.setElc071(elc071s);
/*     */       
/* 141 */       adto.setElc092(elc092s);
/* 142 */       adto.setElc095(elc095s);
/* 143 */       adto.setElc098(elc098s);
/* 144 */       adto.setElc072(
/* 145 */           Double.valueOf(adto.getElc060().doubleValue() + adto.getElc061().doubleValue() + adto.getElc062().doubleValue() + adto.getElc069().doubleValue() + adto.getElc070().doubleValue() + adto.getElc071().doubleValue() + adto.getElc092().doubleValue() + adto.getElc095().doubleValue() + adto.getElc098().doubleValue()));
/* 146 */       adto.setEac046(
/* 147 */           Double.valueOf(adto.getElc062().doubleValue() + adto.getElc060().doubleValue() + adto.getElc061().doubleValue() + adto.getElc069().doubleValue() + adto.getElc070().doubleValue() + adto.getElc071().doubleValue() + adto.getElc075().doubleValue() + elc092s.doubleValue() + elc095s.doubleValue() + elc098s.doubleValue()));
/* 148 */     } else if (lc31.getAlc020().before(c.getTime())) {
/* 149 */       Double elc060s = Double.valueOf(elc055.doubleValue() - elc057.doubleValue());
/* 150 */       Double elc061s = Double.valueOf(alc178.doubleValue() - elc058.doubleValue());
/* 151 */       Double elc062s = Double.valueOf(elc056.doubleValue() - elc059.doubleValue());
/*     */       
/* 153 */       Double elc069s = Double.valueOf(elc063.doubleValue() - elc066.doubleValue());
/* 154 */       Double elc070s = Double.valueOf(elc064.doubleValue() - elc067.doubleValue());
/* 155 */       Double elc071s = Double.valueOf(elc065.doubleValue() - elc068.doubleValue());
/*     */       
/* 157 */       Double elc092s = Double.valueOf(elc090.doubleValue() - elc091.doubleValue());
/* 158 */       if (elc092s.doubleValue() < 0.0D) {
/* 159 */         elc092s = Double.valueOf(0.0D);
/*     */       }
/* 161 */       Double elc095s = Double.valueOf(elc093.doubleValue() - elc094.doubleValue());
/* 162 */       if (elc095s.doubleValue() < 0.0D) {
/* 163 */         elc095s = Double.valueOf(0.0D);
/*     */       }
/*     */       
/* 166 */       Double elc098s = Double.valueOf(elc096.doubleValue() - elc097.doubleValue());
/*     */       
/* 168 */       adto.setElc075(elc075);
/* 169 */       adto.setElc060(elc060s);
/* 170 */       adto.setElc061(elc061s);
/* 171 */       adto.setElc062(elc062s);
/* 172 */       adto.setElc069(elc069s);
/* 173 */       adto.setElc070(elc070s);
/* 174 */       adto.setElc071(elc071s);
/*     */       
/* 176 */       adto.setElc092(elc092s);
/* 177 */       adto.setElc095(elc095s);
/* 178 */       adto.setElc098(elc098s);
/*     */       
/* 180 */       adto.setElc072(
/* 181 */           Double.valueOf(adto.getElc060().doubleValue() + adto.getElc061().doubleValue() + adto.getElc062().doubleValue() + adto.getElc069().doubleValue() + adto.getElc070().doubleValue() + adto.getElc071().doubleValue() + adto.getElc092().doubleValue() + adto.getElc095().doubleValue() + adto.getElc098().doubleValue()));
/* 182 */       if (adto.getElc072().doubleValue() <= 0.0D) {
/* 183 */         adto.setEac046(adto.getElc075());
/*     */       } else {
/* 185 */         adto.setEac046(Double.valueOf(adto.getElc072().doubleValue() + adto.getElc075().doubleValue()));
/*     */       } 
/*     */     } else {
/* 188 */       Double elc060d, elc061d, elc069d, elc070d, elc071d, elc060s = Double.valueOf(elc055.doubleValue() - elc057.doubleValue());
/* 189 */       Double elc061s = Double.valueOf(alc178.doubleValue() - elc058.doubleValue());
/*     */       
/* 191 */       Double elc069s = Double.valueOf(elc063.doubleValue() - elc066.doubleValue());
/* 192 */       Double elc070s = Double.valueOf(elc064.doubleValue() - elc067.doubleValue());
/* 193 */       Double elc071s = Double.valueOf(elc065.doubleValue() - elc068.doubleValue());
/* 194 */       Double elc092s = Double.valueOf(elc090.doubleValue() - elc091.doubleValue());
/* 195 */       if (elc092s.doubleValue() < 0.0D) {
/* 196 */         elc092s = Double.valueOf(0.0D);
/*     */       }
/* 198 */       Double elc095s = Double.valueOf(elc093.doubleValue() - elc094.doubleValue());
/* 199 */       if (elc095s.doubleValue() < 0.0D) {
/* 200 */         elc095s = Double.valueOf(0.0D);
/*     */       }
/* 202 */       Double elc098s = Double.valueOf(elc096.doubleValue() - elc097.doubleValue());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 208 */       adto.setElc062(elc056);
/* 209 */       adto.setElc060(elc060s);
/* 210 */       adto.setElc061(elc061s);
/* 211 */       adto.setElc069(elc069s);
/* 212 */       adto.setElc070(elc070s);
/* 213 */       adto.setElc071(elc071s);
/* 214 */       adto.setElc075(elc075);
/* 215 */       adto.setElc092(elc092s);
/* 216 */       adto.setElc095(elc095s);
/* 217 */       adto.setElc098(elc098s);
/* 218 */       adto.setElc072(Double.valueOf(adto.getElc060().doubleValue() + adto.getElc061().doubleValue() + adto.getElc062().doubleValue() + adto.getElc069().doubleValue() + adto.getElc070().doubleValue() + adto.getElc071().doubleValue() + adto.getElc092().doubleValue() + adto.getElc095().doubleValue() + adto.getElc098().doubleValue()));
/* 219 */       if (elc060s.doubleValue() <= 0.0D) { elc060d = Double.valueOf(0.0D); } else { elc060d = adto.getElc060(); }
/* 220 */        if (elc061s.doubleValue() <= 0.0D) { elc061d = Double.valueOf(0.0D); } else { elc061d = adto.getElc061(); }
/* 221 */        if (elc069s.doubleValue() <= 0.0D) { elc069d = Double.valueOf(0.0D); } else { elc069d = adto.getElc069(); }
/* 222 */        if (elc070s.doubleValue() <= 0.0D) { elc070d = Double.valueOf(0.0D); } else { elc070d = adto.getElc070(); }
/* 223 */        if (elc071s.doubleValue() <= 0.0D) { elc071d = Double.valueOf(0.0D); } else { elc071d = adto.getElc071(); }
/* 224 */        adto.setEac046(Double.valueOf(adto.getElc062().doubleValue() + elc060d.doubleValue() + elc061d.doubleValue() + elc069d.doubleValue() + elc070d.doubleValue() + elc071d.doubleValue() + adto.getElc075().doubleValue() + elc092s.doubleValue() + elc095s.doubleValue() + elc098s.doubleValue()));
/*     */     } 
/* 226 */     return adto;
/*     */   }
/*     */   public Object save() throws AppException {
/* 229 */     Lc14 lc14 = new Lc14();
/* 230 */     HBSession sess = HBUtil.getHBSession();
/* 231 */     BeanUtil.propertyCopy(this.accdto, lc14);
/*     */     
/* 233 */     sess.save(lc14);
/* 234 */     Ac72 ac72 = new Ac72();
/* 235 */     BeanUtil.propertyCopy(this.accdto, ac72);
/* 236 */     sess.save(ac72);
/* 237 */     return null;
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
/*     */   public void load(Long aaz308) throws AppException {
/* 250 */     HBSession sess = HBUtil.getHBSession();
/* 251 */     String hql = "from Lc14 a where a.aaz308=:aaz308 ";
/* 252 */     Query query = sess.createQuery(hql);
/* 253 */     query.setLong("aaz308", aaz308.longValue());
/* 254 */     Lc14 lc14 = (Lc14)query.uniqueResult();
/* 255 */     this.accdto = new AccidentDTO();
/* 256 */     BeanUtil.propertyCopy(lc14, this.accdto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 263 */     HBSession sess = HBUtil.getHBSession();
/* 264 */     String sql = "from Lc13 a where a.aaz127=:aaz127 and a.ejc005='0'";
/* 265 */     Query query = sess.createQuery(sql);
/* 266 */     query.setLong("aaz127", this.accdto.getAaz127().longValue());
/* 267 */     List<Lc13> listlc13 = query.list();
/* 268 */     for (int i = 0; i < listlc13.size(); i++) {
/* 269 */       Lc13 lc13 = listlc13.get(i);
/* 270 */       lc13.setEjc005("1");
/* 271 */       sess.update(lc13);
/* 272 */       sess.flush();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\injury\bs\AccidentBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
