/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.siis.local.business.accountmanage.entity.Ic02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.AlertRetireDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class CareerMiddleManBS
/*     */   extends BSSupport {
/*     */   public void saveAc02Ac20(AlertRetireDTO dto) throws AppException {
/*     */     Long aaz308;
/*  25 */     HBSession sess = HBUtil.getHBSession();
/*  26 */     SysCal syscal = new SysCal();
/*  27 */     Long aac001 = dto.getAac001();
/*  28 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  29 */     eventDto.setAaz002(dto.getAaz002());
/*  30 */     eventDto.setAaz309("AC21");
/*     */     
/*     */     try {
/*  33 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  34 */     } catch (Exception e) {
/*  35 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/*     */     
/*  38 */     Query query_ac02 = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140='11' and a.aac008='1'");
/*  39 */     query_ac02.setLong("aac001", aac001.longValue());
/*  40 */     List<Ac02> ac02Lst = query_ac02.list();
/*  41 */     Ac02 ac02old = ac02Lst.get(0);
/*  42 */     Ac02 ac02new = new Ac02();
/*  43 */     Long aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/*  44 */     CopyEventBeanExtends.copy(ac02old, ac02new);
/*  45 */     ac02new.setAaz159(aaz159);
/*  46 */     ac02new.setAae140("10");
/*  47 */     ac02new.setAae030(syscal.getOpym());
/*  48 */     ac02new.setAac033(syscal.getOpym());
/*  49 */     ac02new.setAab050(syscal.getOpym());
/*  50 */     ac02new.setAae002(syscal.getOpym());
/*  51 */     ac02new.setAaz308(aaz308);
/*  52 */     ac02new.setEac070("0");
/*  53 */     ac02new.setEaz132("9");
/*  54 */     sess.save(ac02new);
/*     */     
/*  56 */     Query query_ac20 = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aae140='11' ");
/*  57 */     query_ac20.setLong("aac001", aac001.longValue());
/*  58 */     List<Ac20> ac20Lst = query_ac20.list();
/*  59 */     Ac20 ac20old = ac20Lst.get(0);
/*  60 */     Ac20 ac20new = new Ac20();
/*  61 */     Long aaz157 = Long.valueOf(HBUtil.getSequence("SQ_AAZ157"));
/*  62 */     CopyEventBeanExtends.copy(ac20old, ac20new);
/*  63 */     ac20new.setAaz157(aaz157);
/*  64 */     ac20new.setAaz159(aaz159);
/*  65 */     ac20new.setAae140("10");
/*  66 */     ac20new.setAac031("3");
/*  67 */     ac20new.setAaz308(aaz308);
/*  68 */     ac20new.setEaz132("9");
/*  69 */     ac20new.setAae030(syscal.getOpym());
/*  70 */     sess.save(ac20new);
/*     */     
/*  72 */     Query query_ic02 = sess.createQuery("from Ic02 a where a.aac001=:aac001 and a.aaa119='11'  ");
/*  73 */     query_ic02.setLong("aac001", aac001.longValue());
/*  74 */     List<Ic02> ic02Lst = query_ic02.list();
/*  75 */     if (ic02Lst != null && !ic02Lst.isEmpty()) {
/*  76 */       for (int i = 0; i < ic02Lst.size(); i++) {
/*  77 */         Ic02 ic02old = ic02Lst.get(i);
/*  78 */         Ic02 ic02new = new Ic02();
/*  79 */         CopyEventBeanExtends.copy(ic02old, ic02new);
/*  80 */         ic02new.setAaa119("10");
/*  81 */         ic02new.setAaz159(aaz159);
/*  82 */         ic02new.setAaz117(Long.valueOf(HBUtil.getSequence("SQ_AAZ117")));
/*  83 */         if (ic02old.getAae001().longValue() <= 2005L) {
/*  84 */           ic02new.setEac040("5");
/*     */         } else {
/*  86 */           ic02new.setEac040("1");
/*     */         } 
/*  88 */         sess.save(ic02new);
/*     */         
/*  90 */         if (ic02old.getAic079().longValue() != 0L && ic02old.getAic080().doubleValue() != 0.0D) {
/*  91 */           for (int k = 0; k < ic02old.getAic079().longValue(); k++) {
/*  92 */             Ac43 ac43 = new Ac43();
/*  93 */             ac43.setAaz223(Long.valueOf(HBUtil.getSequence("SQ_AAZ223").toString()));
/*  94 */             ac43.setEaz058(Long.valueOf(0L));
/*  95 */             ac43.setEaz035(Long.valueOf(0L));
/*  96 */             ac43.setAaa027("330400");
/*  97 */             ac43.setAae002(syscal.getOpym());
/*  98 */             if (12 - k < 0) {
/*  99 */               ac43.setAae003(Long.valueOf(ic02old.getAae001() + '\f'));
/* 100 */             } else if (12 - k < 10) {
/* 101 */               ac43.setAae003(Long.valueOf(ic02old.getAae001() + "0" + (12 - k)));
/*     */             } else {
/* 103 */               ac43.setAae003(Long.valueOf(ic02old.getAae001() + (12 - k)));
/*     */             } 
/* 105 */             ac43.setAaa115("1");
/* 106 */             ac43.setEac066(null);
/* 107 */             ac43.setAac013(null);
/* 108 */             ac43.setAab033("0");
/* 109 */             ac43.setAac001(aac001);
/* 110 */             ac43.setAaz001(ac20old.getAaz001());
/* 111 */             ac43.setAae140("10");
/* 112 */             ac43.setEac003(Long.valueOf(1L));
/* 113 */             ac43.setEac002("0");
/* 114 */             ac43.setAaz289(Long.valueOf(0L));
/* 115 */             ac43.setAic020(Double.valueOf(Arith.div(ic02old.getAic080().doubleValue(), ic02old.getAic079().longValue(), 0)));
/* 116 */             ac43.setAae020(Double.valueOf(0.0D));
/* 117 */             ac43.setAae021(Double.valueOf(0.0D));
/* 118 */             ac43.setAae022(Double.valueOf(0.0D));
/*     */             
/* 120 */             ac43.setAae024(Double.valueOf(0.0D));
/* 121 */             ac43.setAae025(Double.valueOf(0.0D));
/* 122 */             ac43.setAae026(Double.valueOf(0.0D));
/* 123 */             ac43.setAae027(Double.valueOf(0.0D));
/* 124 */             ac43.setAae028(Double.valueOf(0.0D));
/* 125 */             ac43.setAae029(Double.valueOf(0.0D));
/* 126 */             if (ic02old.getAae001().longValue() > 2005L) {
/* 127 */               ac43.setAae023(Double.valueOf(ac43.getAic020().doubleValue() * 0.08D));
/*     */             } else {
/* 129 */               ac43.setAae023(Double.valueOf(ac43.getAic020().doubleValue() * 0.11D));
/*     */             } 
/* 131 */             ac43.setAae017("0");
/* 132 */             ac43.setAae078("1");
/* 133 */             ac43.setAaz159(aaz159);
/* 134 */             ac43.setAaz157(aaz157);
/* 135 */             ac43.setEzd001("00");
/* 136 */             ac43.setAaz308(Long.valueOf(0L));
/* 137 */             ac43.setAae079(DateUtil.stringToDate(String.valueOf(ac43.getAae003().toString()) + "01", "yyyyMMdd"));
/* 138 */             ac43.setAaa121("A90110");
/* 139 */             ac43.setAae058(ac43.getAae023());
/* 140 */             sess.save(ac43);
/*     */           } 
/*     */         }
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save(AlertRetireDTO dto) throws AppException {
/* 165 */     Long aac001 = dto.getAac001();
/* 166 */     HBSession sess = HBUtil.getHBSession();
/* 167 */     SysCal syscal = new SysCal();
/* 168 */     Query query_ac021 = sess.createQuery("from Ac02 where  aac001=:aac001  and aae140='10' ");
/* 169 */     query_ac021.setLong("aac001", aac001.longValue());
/* 170 */     List<Ac02> ac021Lst = query_ac021.list();
/* 171 */     if (ac021Lst != null && !ac021Lst.isEmpty()) {
/* 172 */       if (((Ac02)ac021Lst.get(0)).getAac008().equalsIgnoreCase("1")) {
/* 173 */         Query query_ac02 = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aae140='11' ");
/* 174 */         query_ac02.setLong("aac001", aac001.longValue());
/* 175 */         List<Ac20> ac02Lst = query_ac02.list();
/* 176 */         Ac20 ac02old = ac02Lst.get(0);
/*     */ 
/*     */         
/* 179 */         Query query_ic02old = sess.createQuery("from Ic02 a where a.aac001=:aac001 and a.aaa119='10' and a.aae001<2006 ");
/* 180 */         query_ic02old.setLong("aac001", aac001.longValue());
/* 181 */         List<Ic02> ic02oldLst = query_ic02old.list();
/* 182 */         if (ic02oldLst != null && !ic02oldLst.isEmpty()) {
/* 183 */           for (int j = 0; j < ic02oldLst.size(); j++) {
/* 184 */             Ic02 ic02Old = ic02oldLst.get(j);
/* 185 */             sess.delete(ic02Old);
/*     */           } 
/*     */         }
/*     */         
/* 189 */         Query query_ic02 = sess.createQuery("from Ic02 a where a.aac001=:aac001 and a.aaa119='11' ");
/* 190 */         query_ic02.setLong("aac001", aac001.longValue());
/* 191 */         List<Ic02> ic02Lst = query_ic02.list();
/* 192 */         if (ic02Lst != null && !ic02Lst.isEmpty()) {
/* 193 */           for (int i = 0; i < ic02Lst.size(); i++) {
/* 194 */             Ic02 ic02old = ic02Lst.get(i);
/* 195 */             Ic02 ic02new = new Ic02();
/* 196 */             CopyEventBeanExtends.copy(ic02old, ic02new);
/* 197 */             ic02new.setAaa119("10");
/* 198 */             ic02new.setAaz159(((Ac02)ac021Lst.get(0)).getAaz159());
/* 199 */             ic02new.setAaz117(Long.valueOf(HBUtil.getSequence("SQ_AAZ117")));
/* 200 */             if (ic02old.getAae001().longValue() <= 2005L) {
/* 201 */               ic02new.setEac040("5");
/* 202 */               sess.save(ic02new);
/*     */             } else {
/* 204 */               ic02new.setEac040("1");
/*     */             } 
/*     */ 
/*     */             
/* 208 */             if (ic02old.getAic079().longValue() != 0L && ic02old.getAic080().doubleValue() != 0.0D) {
/* 209 */               for (int k = 0; k < ic02old.getAic079().longValue(); k++) {
/* 210 */                 Ac43 ac43 = new Ac43();
/* 211 */                 ac43.setAaz223(Long.valueOf(HBUtil.getSequence("SQ_AAZ223").toString()));
/* 212 */                 ac43.setEaz058(Long.valueOf(0L));
/* 213 */                 ac43.setEaz035(Long.valueOf(0L));
/* 214 */                 ac43.setAaa027("330400");
/* 215 */                 ac43.setAae002(syscal.getOpym());
/* 216 */                 if (12 - k < 10) {
/* 217 */                   ac43.setAae003(Long.valueOf(ic02old.getAae001() + "0" + (12 - k)));
/*     */                 } else {
/* 219 */                   ac43.setAae003(Long.valueOf(ic02old.getAae001() + (12 - k)));
/*     */                 } 
/* 221 */                 ac43.setAaa115("1");
/* 222 */                 ac43.setEac066(null);
/* 223 */                 ac43.setAac013(null);
/* 224 */                 ac43.setAab033("0");
/* 225 */                 ac43.setAac001(aac001);
/* 226 */                 ac43.setAaz001(ac02old.getAaz001());
/* 227 */                 ac43.setAae140("10");
/* 228 */                 ac43.setEac003(Long.valueOf(1L));
/* 229 */                 ac43.setEac002("0");
/* 230 */                 ac43.setAaz289(Long.valueOf(0L));
/* 231 */                 ac43.setAic020(Double.valueOf(Arith.div(ic02old.getAic080().doubleValue(), ic02old.getAic079().longValue(), 0)));
/* 232 */                 ac43.setAae020(Double.valueOf(0.0D));
/* 233 */                 ac43.setAae021(Double.valueOf(0.0D));
/* 234 */                 ac43.setAae022(Double.valueOf(0.0D));
/*     */                 
/* 236 */                 ac43.setAae024(Double.valueOf(0.0D));
/* 237 */                 ac43.setAae025(Double.valueOf(0.0D));
/* 238 */                 ac43.setAae026(Double.valueOf(0.0D));
/* 239 */                 ac43.setAae027(Double.valueOf(0.0D));
/* 240 */                 ac43.setAae028(Double.valueOf(0.0D));
/* 241 */                 ac43.setAae029(Double.valueOf(0.0D));
/* 242 */                 if (ic02old.getAae001().longValue() > 2005L) {
/* 243 */                   ac43.setAae023(Double.valueOf(ac43.getAic020().doubleValue() * 0.08D));
/*     */                 } else {
/* 245 */                   ac43.setAae023(Double.valueOf(ac43.getAic020().doubleValue() * 0.11D));
/*     */                 } 
/* 247 */                 ac43.setAae058(ac43.getAae023());
/* 248 */                 ac43.setAae017("0");
/* 249 */                 ac43.setAae078("1");
/* 250 */                 ac43.setAaz159(((Ac02)ac021Lst.get(0)).getAaz159());
/* 251 */                 ac43.setAaz157(Long.valueOf(0L));
/* 252 */                 ac43.setEzd001("00");
/* 253 */                 ac43.setAaz308(Long.valueOf(0L));
/* 254 */                 ac43.setAae079(DateUtil.stringToDate(String.valueOf(ac43.getAae003().toString()) + "01", "yyyyMMdd"));
/* 255 */                 ac43.setAaa121("A90110");
/* 256 */                 sess.save(ac43);
/*     */               }
/*     */             
/*     */             }
/*     */           }
/*     */         
/*     */         }
/*     */       } else {
/*     */         
/* 265 */         Query query_ac02 = sess.createQuery(" from Ac02 where  aac001=:aac001  and aae140='10' ");
/* 266 */         query_ac02.setLong("aac001", aac001.longValue());
/* 267 */         Ac02 ac02 = query_ac02.list().get(0);
/* 268 */         sess.delete(ac02);
/*     */         
/* 270 */         Query query_ac20 = sess.createQuery(" from Ac20 where  aac001=:aac001  and aae140='10' ");
/* 271 */         query_ac20.setLong("aac001", aac001.longValue());
/* 272 */         Ac20 ac20 = query_ac20.list().get(0);
/* 273 */         sess.delete(ac20);
/* 274 */         sess.flush();
/* 275 */         saveAc02Ac20(dto);
/*     */       } 
/*     */     } else {
/*     */       
/* 279 */       saveAc02Ac20(dto);
/*     */     } 
/* 281 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesbuild\bs\CareerMiddleManBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
