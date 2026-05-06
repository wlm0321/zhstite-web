/*     */ package WEB.com.insigma.siis.local.business.shbxtfqc.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad11;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad12;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad13;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad15;
/*     */ import com.insigma.siis.local.business.shbxtfqc.entity.Shbxfqs;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.module.shbxtfqc.ShbxtfqcDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ShbxtfqcBS
/*     */   implements IEvent
/*     */ {
/*     */   private ShbxtfqcDTO dto;
/*     */   private Long aaz002;
/*     */   
/*     */   public Long getAaz002() {
/*  31 */     return this.aaz002;
/*     */   }
/*     */   
/*     */   public void setAaz002(Long aaz002) {
/*  35 */     this.aaz002 = aaz002;
/*     */   }
/*     */   
/*     */   public ShbxtfqcDTO getDto() {
/*  39 */     return this.dto;
/*     */   }
/*     */   
/*     */   public void setDto(ShbxtfqcDTO dto) {
/*  43 */     this.dto = dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/*  55 */     Long aae002 = (new SysCal()).getPyym();
/*  56 */     HBSession sess = HBUtil.getHBSession();
/*  57 */     String ssqbz = null;
/*  58 */     if (Long.parseLong(this.dto.getAae003().substring(0, 4)) < Long.parseLong(aae002.toString().substring(0, 4))) {
/*  59 */       ssqbz = "1";
/*     */     } else {
/*  61 */       ssqbz = "2";
/*     */     } 
/*  63 */     Long ead001 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EAD001")));
/*  64 */     Shbxfqs ss = new Shbxfqs();
/*  65 */     ss.setSxq001(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_SXQ001"))));
/*  66 */     ss.setAaa121(this.dto.getAaa121());
/*  67 */     ss.setAaz002(this.dto.getAaz002());
/*  68 */     ss.setAac001(this.dto.getAac001());
/*  69 */     ss.setAaz001(this.dto.getAaz001());
/*  70 */     ss.setAae140(this.dto.getAae140());
/*  71 */     ss.setTflx(this.dto.getTflx());
/*  72 */     if (this.dto.getAae140().equals("10")) {
/*  73 */       ss.setAae019(this.dto.getAae140_10());
/*  74 */     } else if (this.dto.getAae140().equals("20")) {
/*  75 */       ss.setAae019(this.dto.getAae140_20());
/*  76 */     } else if (this.dto.getAae140().equals("30")) {
/*  77 */       ss.setAae019(this.dto.getAae140_30());
/*  78 */     } else if (this.dto.getAae140().equals("40")) {
/*  79 */       ss.setAae019(this.dto.getAae140_40());
/*  80 */     } else if (this.dto.getAae140().equals("50")) {
/*  81 */       ss.setAae019(this.dto.getAae140_50());
/*  82 */     } else if (this.dto.getAae140().equals("11")) {
/*  83 */       ss.setAae019(this.dto.getAae140_11());
/*     */     } else {
/*  85 */       ss.setAae019(Double.valueOf(0.0D));
/*     */     } 
/*  87 */     ss.setBcze(this.dto.getTotle());
/*  88 */     ss.setAae002(aae002);
/*  89 */     ss.setAae003(Long.valueOf(Long.parseLong(this.dto.getAae003())));
/*  90 */     ss.setSsqbz(ssqbz);
/*  91 */     ss.setAae145(this.dto.getAae145());
/*  92 */     ss.setAae008(this.dto.getAae008());
/*  93 */     ss.setAae010(this.dto.getAae010());
/*  94 */     ss.setAae009(this.dto.getAae009());
/*  95 */     ss.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  96 */     ss.setAae036(HBUtil.getSysdate());
/*  97 */     ss.setEad001(ead001);
/*  98 */     sess.save(ss);
/*     */     
/* 100 */     Ad11 ad11 = new Ad11();
/* 101 */     ad11.setEad001(ead001);
/* 102 */     ad11.setAaa121(ss.getAaa121());
/* 103 */     ad11.setAae002(ss.getAae002());
/* 104 */     ad11.setAaz001(Long.valueOf((ss.getAaz001() == null) ? 0L : Long.parseLong(ss.getAaz001().toString())));
/* 105 */     ad11.setAac001(Long.valueOf((ss.getAac001() == null) ? 0L : Long.parseLong(ss.getAac001().toString())));
/* 106 */     ad11.setAae145(ss.getAae145());
/* 107 */     ad11.setEad031(ss.getAae019());
/* 108 */     ad11.setAae008(ss.getAae008());
/* 109 */     ad11.setAae010(ss.getAae010());
/* 110 */     ad11.setAae009(ss.getAae009());
/* 111 */     ad11.setAae117("0");
/* 112 */     ad11.setAae011(ss.getAae011());
/* 113 */     ad11.setAae036(HBUtil.getSysdate());
/* 114 */     sess.save(ad11);
/*     */     
/* 116 */     Ad12 ad12 = new Ad12();
/* 117 */     ad12.setEad027(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EAD027"))));
/* 118 */     ad12.setEad001(ead001);
/* 119 */     ad12.setAaa157(this.dto.getAaa157());
/* 120 */     ad12.setEad018(ad11.getEad031());
/* 121 */     ad12.setEad130("1");
/* 122 */     ad12.setEad167("0");
/* 123 */     sess.save(ad12);
/* 124 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 129 */     HBSession sess = HBUtil.getHBSession();
/* 130 */     Query query = sess.createQuery("from Shbxfqs where aaz002=:aaz002");
/* 131 */     query.setLong("aaz002", this.aaz002.longValue());
/* 132 */     List<Shbxfqs> sxlist = query.list();
/* 133 */     String zfsj = DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd");
/* 134 */     for (int i = 0; i < sxlist.size(); i++) {
/*     */       
/* 136 */       Shbxfqs ss = sxlist.get(i);
/* 137 */       Query query1 = sess.createQuery("from Ad11 where ead001=:ead001");
/* 138 */       query1.setLong("ead001", ss.getEad001().longValue());
/* 139 */       Ad11 ad11 = query1.list().get(0);
/* 140 */       Long ead028 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EAD028")));
/* 141 */       ad11.setEad028(ead028);
/* 142 */       ad11.setEad185(DateUtil.stringToDate(zfsj, "yyyy-MM-dd"));
/* 143 */       ad11.setAae117("9");
/* 144 */       sess.update(ad11);
/*     */       
/* 146 */       Query query2 = sess.createQuery("from Ad12 where ead001=:ead001");
/* 147 */       query2.setLong("ead001", ss.getEad001().longValue());
/* 148 */       Ad12 ad12 = query2.list().get(0);
/* 149 */       ad12.setEad167("9");
/* 150 */       sess.update(ad12);
/*     */       
/* 152 */       if (!ad11.getAaa121().equals("J20022")) {
/*     */         
/* 154 */         Ad13 ad13 = new Ad13();
/* 155 */         Ad15 ad15km1 = new Ad15();
/* 156 */         Ad15 ad15km2 = new Ad15();
/* 157 */         BeanUtil.propertyCopy(ad11, ad13);
/* 158 */         ad13.setEad028(ead028);
/* 159 */         ad13.setEad030(Long.valueOf(0L));
/* 160 */         ad13.setAaa121(ad11.getAaa121());
/* 161 */         ad13.setEad130(ad12.getEad130());
/* 162 */         ad13.setEad040("106");
/* 163 */         ad13.setEad041(ad11.getEad031());
/* 164 */         if (ad11.getAaa121().equals("I20022")) {
/* 165 */           ad13.setEad014(Long.valueOf(849L));
/* 166 */           ad13.setEad005("700");
/* 167 */         } else if (ad11.getAaa121().equals("K20022")) {
/* 168 */           ad13.setEad014(Long.valueOf(402L));
/* 169 */           ad13.setEad005("201");
/* 170 */         } else if (ad11.getAaa121().equals("L20022")) {
/* 171 */           ad13.setEad014(Long.valueOf(641L));
/* 172 */           ad13.setEad005("702");
/* 173 */         } else if (ad11.getAaa121().equals("M20022")) {
/* 174 */           ad13.setEad014(Long.valueOf(999L));
/* 175 */           ad13.setEad005("703");
/* 176 */         } else if (!ad11.getAaa121().equals("J20022")) {
/*     */           
/* 178 */           if (ad11.getAaa121().equals("I20023")) {
/* 179 */             ad13.setEad014(Long.valueOf(869L));
/* 180 */             ad13.setEad005("705");
/*     */           } 
/* 182 */         }  ad13.setAae008(ad11.getAae008());
/* 183 */         ad13.setAae010(ad11.getAae010());
/* 184 */         ad13.setAae009(ad11.getAae009());
/* 185 */         ad13.setEad131(DateUtil.stringToDate(zfsj, "yyyy-MM-dd"));
/* 186 */         ad13.setAaz001(ad11.getAaz001());
/* 187 */         ad13.setAac001(ad11.getAac001());
/* 188 */         ad13.setAae011(ad11.getAae011());
/* 189 */         ad13.setAae036(HBUtil.getSysdate());
/* 190 */         ad13.setAaz308(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ308"))));
/* 191 */         ad13.setAae013(ad11.getAae009());
/* 192 */         sess.save(ad13);
/*     */ 
/*     */         
/* 195 */         ad15km1.setEad141(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EAD141"))));
/* 196 */         ad15km1.setEad028(ead028);
/* 197 */         ad15km1.setEad142("閫€" + ad11.getAae009() + "绀句繚璐?);
/* 198 */         ad15km1.setEad149("1");
/* 199 */         if (ad11.getAaa121().equals("I20022")) {
/* 200 */           if (ss.getSsqbz().equals("1")) {
/*     */             
/* 202 */             ad15km1.setEad004("540102");
/* 203 */             ad15km1.setEad143(ad11.getEad031());
/* 204 */             ad15km1.setEad144(Double.valueOf(0.0D));
/*     */           } else {
/*     */             
/* 207 */             ad15km1.setEad004("1003");
/* 208 */             ad15km1.setEad143(Double.valueOf(-ad11.getEad031().doubleValue()));
/* 209 */             ad15km1.setEad144(Double.valueOf(0.0D));
/*     */           }
/*     */         
/* 212 */         } else if (ad11.getAaa121().equals("K20022")) {
/*     */           
/* 214 */           ad15km1.setEad004("100301");
/* 215 */           ad15km1.setEad143(Double.valueOf(-ad11.getEad031().doubleValue()));
/* 216 */           ad15km1.setEad144(Double.valueOf(0.0D));
/* 217 */         } else if (ad11.getAaa121().equals("L20022")) {
/* 218 */           if (ss.getSsqbz().equals("1")) {
/*     */             
/* 220 */             ad15km1.setEad004("540101");
/* 221 */             ad15km1.setEad143(ad11.getEad031());
/* 222 */             ad15km1.setEad144(Double.valueOf(0.0D));
/*     */           } else {
/*     */             
/* 225 */             ad15km1.setEad004("1003");
/* 226 */             ad15km1.setEad143(Double.valueOf(-ad11.getEad031().doubleValue()));
/* 227 */             ad15km1.setEad144(Double.valueOf(0.0D));
/*     */           }
/*     */         
/*     */         }
/* 231 */         else if (ad11.getAaa121().equals("M20022")) {
/*     */           
/* 233 */           ad15km1.setEad004("1003");
/* 234 */           ad15km1.setEad143(Double.valueOf(-ad11.getEad031().doubleValue()));
/* 235 */           ad15km1.setEad144(Double.valueOf(0.0D));
/* 236 */         } else if (ad11.getAaa121().equals("J20022")) {
/* 237 */           ss.getSsqbz().equals("1");
/*     */ 
/*     */ 
/*     */         
/*     */         }
/* 242 */         else if (ad11.getAaa121().equals("I20023")) {
/* 243 */           if (ss.getSsqbz().equals("1")) {
/*     */             
/* 245 */             ad15km1.setEad004("540102");
/* 246 */             ad15km1.setEad143(ad11.getEad031());
/* 247 */             ad15km1.setEad144(Double.valueOf(0.0D));
/*     */           } else {
/*     */             
/* 250 */             ad15km1.setEad004("1003");
/* 251 */             ad15km1.setEad143(Double.valueOf(-ad11.getEad031().doubleValue()));
/* 252 */             ad15km1.setEad144(Double.valueOf(0.0D));
/*     */           } 
/*     */         } 
/*     */         
/* 256 */         sess.save(ad15km1);
/*     */ 
/*     */ 
/*     */         
/* 260 */         ad15km2.setEad141(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EAD141"))));
/* 261 */         ad15km2.setEad028(ead028);
/* 262 */         ad15km2.setEad142("閫€" + ad11.getAae009() + "绀句繚璐?);
/* 263 */         ad15km2.setEad149("0");
/* 264 */         if (ad11.getAaa121().equals("I20022")) {
/* 265 */           if (ss.getSsqbz().equals("1")) {
/*     */             
/* 267 */             ad15km2.setEad004("1003");
/* 268 */             ad15km2.setEad143(Double.valueOf(0.0D));
/* 269 */             ad15km2.setEad144(ad11.getEad031());
/*     */           } else {
/*     */             
/* 272 */             if (ss.getTflx().equals("1")) {
/* 273 */               ad15km2.setEad004("40010201");
/* 274 */             } else if (ss.getTflx().equals("2")) {
/* 275 */               ad15km2.setEad004("40010101");
/*     */             } 
/* 277 */             ad15km2.setEad143(Double.valueOf(0.0D));
/* 278 */             ad15km2.setEad144(Double.valueOf(-ad11.getEad031().doubleValue()));
/*     */           }
/*     */         
/* 281 */         } else if (ad11.getAaa121().equals("K20022")) {
/* 282 */           if (ss.getSsqbz().equals("1")) {
/*     */             
/* 284 */             ad15km2.setEad004("450103");
/*     */           }
/*     */           else {
/*     */             
/* 288 */             ad15km2.setEad004("400101");
/*     */           } 
/* 290 */           ad15km2.setEad143(Double.valueOf(0.0D));
/* 291 */           ad15km2.setEad144(Double.valueOf(-ad11.getEad031().doubleValue()));
/* 292 */         } else if (ad11.getAaa121().equals("L20022")) {
/*     */           
/* 294 */           if (ss.getSsqbz().equals("1")) {
/*     */             
/* 296 */             ad15km2.setEad004("1003");
/* 297 */             ad15km2.setEad143(Double.valueOf(0.0D));
/* 298 */             ad15km2.setEad144(ad11.getEad031());
/*     */           } else {
/*     */             
/* 301 */             ad15km2.setEad004("400101");
/* 302 */             ad15km2.setEad143(Double.valueOf(0.0D));
/* 303 */             ad15km2.setEad144(Double.valueOf(-ad11.getEad031().doubleValue()));
/*     */           }
/*     */         
/* 306 */         } else if (ad11.getAaa121().equals("M20022")) {
/*     */           
/* 308 */           if (ss.getSsqbz().equals("1")) {
/* 309 */             ad15km2.setEad004("450101");
/*     */           } else {
/* 311 */             ad15km2.setEad004("40010101");
/*     */           } 
/* 313 */           ad15km2.setEad143(Double.valueOf(0.0D));
/* 314 */           ad15km2.setEad144(Double.valueOf(-ad11.getEad031().doubleValue()));
/* 315 */         } else if (ad11.getAaa121().equals("J20022")) {
/* 316 */           ss.getSsqbz().equals("1");
/*     */ 
/*     */ 
/*     */         
/*     */         }
/* 321 */         else if (ad11.getAaa121().equals("I20023")) {
/* 322 */           if (ss.getSsqbz().equals("1")) {
/*     */             
/* 324 */             ad15km2.setEad004("1003");
/* 325 */             ad15km2.setEad143(Double.valueOf(0.0D));
/* 326 */             ad15km2.setEad144(ad11.getEad031());
/*     */           } else {
/*     */             
/* 329 */             if (ss.getTflx().equals("1")) {
/* 330 */               ad15km2.setEad004("40010201");
/* 331 */             } else if (ss.getTflx().equals("2")) {
/* 332 */               ad15km2.setEad004("40010101");
/*     */             } 
/* 334 */             ad15km2.setEad143(Double.valueOf(0.0D));
/* 335 */             ad15km2.setEad144(Double.valueOf(-ad11.getEad031().doubleValue()));
/*     */           } 
/*     */         } 
/* 338 */         sess.save(ad15km2);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\shbxtfqc\bs\ShbxtfqcBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
