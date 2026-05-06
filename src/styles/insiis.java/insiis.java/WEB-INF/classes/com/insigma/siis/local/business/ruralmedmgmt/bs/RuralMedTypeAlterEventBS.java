/*     */ package WEB.com.insigma.siis.local.business.ruralmedmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.common.entity.Aa03;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Aa05;
/*     */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.entity.Kc51;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.entity.Ac58;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.entity.Ac59;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.entity.Kc40;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedTypeAlterDTO;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.entity.Ac46;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.entity.Ac47;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.entity.Ac49;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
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
/*     */ public class RuralMedTypeAlterEventBS
/*     */   implements IEvent
/*     */ {
/*     */   private RuralMedTypeAlterDTO rmtypealterDTO;
/*     */   private Ac49 ac49;
/*     */   
/*     */   public Object save() throws AppException {
/*  39 */     Ac49 ac49 = new Ac49();
/*  40 */     CopyIgnoreProperty.copy(this.rmtypealterDTO, ac49);
/*  41 */     ac49.setAae140(this.rmtypealterDTO.getEaz090());
/*  42 */     if (this.rmtypealterDTO.getEaz090().equals("0")) {
/*  43 */       ac49.setAaz289(Long.valueOf(0L));
/*     */     }
/*  45 */     Long aae035 = DateUtil.sysDateToNum();
/*  46 */     ac49.setAae035(aae035);
/*  47 */     HBSession sess = HBUtil.getHBSession();
/*  48 */     Query query = sess.createQuery("select a.aaz159 from Ac02 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aae041<=:date and a.aae042>=:date and a.aac008=:aac008");
/*     */ 
/*     */     
/*  51 */     query.setLong("aac001", this.rmtypealterDTO.getAac001().longValue());
/*  52 */     query.setString("aae140", this.rmtypealterDTO.getEae036());
/*  53 */     query.setLong("date", aae035.longValue() / 100L);
/*  54 */     query.setString("aac008", "1");
/*  55 */     List<Long> aaz159list = query.list();
/*  56 */     if (aaz159list.size() <= 0) {
/*  57 */       throw new AppException("鍦ㄥ弬淇濅俊鎭腑鏈壘鍒拌浜哄憳鐨勫弬淇濇儏鍐?);
/*     */     }
/*  59 */     ac49.setAaz159(aaz159list.get(0));
/*  60 */     sess.save(ac49);
/*  61 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/*  67 */     HBSession sess = HBUtil.getHBSession();
/*  68 */     Query query = sess.createQuery("from Ac49 a where a.aaz308=:aaz308");
/*  69 */     query.setLong("aaz308", aaz308.longValue());
/*  70 */     if (query.list().size() <= 0) {
/*  71 */       throw new AppException("鏈壘鍒颁簨浠朵俊鎭?);
/*     */     }
/*  73 */     this.ac49 = new Ac49();
/*  74 */     this.ac49 = query.list().get(0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/*  81 */     if (this.ac49 == null) {
/*  82 */       throw new AppException("瀹℃牳鍑洪敊锛?);
/*     */     }
/*  84 */     HBSession sess = HBUtil.getHBSession();
/*  85 */     Query queryAa03 = sess.createQuery("from Aa03 a where a.eaa024=:eaa024 and a.aae041<=:date and a.aae042>=:date");
/*  86 */     queryAa03.setString("eaa024", "20");
/*  87 */     queryAa03.setLong("date", this.ac49.getAae035().longValue() / 100L);
/*  88 */     List<Aa03> listAa03 = queryAa03.list();
/*  89 */     if (listAa03.size() <= 0) {
/*  90 */       throw new AppException("鏈彇鍒板勾搴﹀弬鏁?);
/*     */     }
/*  92 */     Aa03 aa03 = listAa03.get(0);
/*  93 */     Long aae030 = Long.valueOf(aa03.getAae041().longValue() * 100L + 1L);
/*  94 */     Long aae031 = Long.valueOf(aa03.getAae042().longValue() * 100L + 30L);
/*  95 */     Long aae001 = aa03.getAae001();
/*  96 */     if (this.ac49.getAae140().equals("0")) {
/*  97 */       Query queryAc47 = sess.createQuery("from Ac47 a where a.aac001=:aac001 and aae001=:aae001");
/*  98 */       queryAc47.setLong("aac001", this.ac49.getAac001().longValue());
/*  99 */       queryAc47.setLong("aae001", aae001.longValue());
/* 100 */       List<Ac47> listAc47 = queryAc47.list();
/* 101 */       if (listAc47.size() <= 0) {
/* 102 */         throw new AppException("鏈壘鍒拌浜哄憳瀵瑰簲鐨勫勾搴﹀弬淇濇。妗?);
/*     */       }
/* 104 */       Ac47 ac47 = listAc47.get(0);
/* 105 */       ac47.setAae140("0");
/* 106 */       ac47.setEac114("0");
/* 107 */       ac47.setAac050(this.ac49.getAac050());
/* 108 */       ac47.setAaz289(Long.valueOf(0L));
/* 109 */       sess.update(ac47);
/* 110 */       Query queryAc46 = sess.createQuery("from Ac46 a where a.eaz078=:eaz078");
/* 111 */       queryAc46.setLong("eaz078", ac47.getEaz078().longValue());
/* 112 */       List<Ac46> listAc46 = queryAc46.list();
/* 113 */       if (listAc46.size() <= 0) {
/* 114 */         throw new AppException("鏈壘鍒扮即璐规槑缁?);
/*     */       }
/* 116 */       Ac46 ac46 = listAc46.get(0);
/*     */       
/* 118 */       Ac46 ac46back = new Ac46();
/* 119 */       BeanUtil.propertyCopy(ac46, ac46back);
/* 120 */       if (this.ac49.getEae041().equals("1")) {
/* 121 */         ac46back.setAae022(Double.valueOf(0.0D - ac46.getAae022().doubleValue()));
/*     */       } else {
/* 123 */         ac46back.setAae022(Double.valueOf(0.0D));
/*     */       } 
/* 125 */       if (this.ac49.getEae042().equals("1")) {
/* 126 */         ac46back.setAae026(Double.valueOf(0.0D - ac46.getAae026().doubleValue()));
/*     */       } else {
/* 128 */         ac46back.setAae026(Double.valueOf(0.0D));
/*     */       } 
/* 130 */       if (this.ac49.getEae043().equals("1")) {
/* 131 */         ac46back.setAae024(Double.valueOf(0.0D - ac46.getAae024().doubleValue()));
/*     */       } else {
/* 133 */         ac46back.setAae024(Double.valueOf(0.0D));
/*     */       } 
/* 135 */       if (this.ac49.getEae044().equals("1")) {
/* 136 */         ac46back.setAae028(Double.valueOf(0.0D - ac46.getAae028().doubleValue()));
/*     */       } else {
/* 138 */         ac46back.setAae028(Double.valueOf(0.0D));
/*     */       } 
/* 140 */       Long eac087 = Long.valueOf(HBUtil.getSequence("SQ_EAC087"));
/* 141 */       ac46back.setEac087(eac087);
/* 142 */       ac46back.setEac088(Double.valueOf(0.0D));
/* 143 */       ac46back.setAae078("0");
/* 144 */       ac46back.setAaz289(Long.valueOf(0L));
/* 145 */       sess.save(ac46back);
/* 146 */       Query queryAc02 = sess.createQuery("from Ac02 a where a.aaz159=:aaz159");
/* 147 */       queryAc02.setLong("aaz159", this.ac49.getAaz159().longValue());
/* 148 */       List<Ac02> listAc02 = queryAc02.list();
/* 149 */       if (listAc02.size() <= 0) {
/* 150 */         throw new AppException("鏈壘鍒板煄涔″眳姘戝尰鐤楀弬淇濅俊鎭?);
/*     */       }
/* 152 */       Ac02 ac02 = listAc02.get(0);
/* 153 */       ac02.setAac008("4");
/* 154 */       sess.update(ac02);
/*     */       
/* 156 */       Query queryAc59 = sess.createQuery("from Ac59 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aae001=:aae001 and a.aaa097=:aaa097");
/* 157 */       queryAc59.setLong("aac001", this.ac49.getAac001().longValue());
/* 158 */       queryAc59.setString("aae140", this.ac49.getEae036());
/* 159 */       queryAc59.setLong("aae001", aae001.longValue());
/* 160 */       queryAc59.setString("aaa097", "105");
/* 161 */       List<Ac59> listAc59 = queryAc59.list();
/* 162 */       if (listAc59.size() <= 0) {
/* 163 */         throw new AppException("鏈壘鍒拌浜哄憳鐨勫尰淇濊处鎴锋槑缁?);
/*     */       }
/* 165 */       Ac59 ac59 = listAc59.get(0);
/* 166 */       sess.delete(ac59);
/*     */       
/* 168 */       Query queryAc58 = sess.createQuery("from Ac58 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aaz159=:aaz159");
/* 169 */       queryAc58.setLong("aac001", this.ac49.getAac001().longValue());
/* 170 */       queryAc58.setString("aae140", this.ac49.getEae036());
/* 171 */       queryAc58.setLong("aaz159", this.ac49.getAaz159().longValue());
/* 172 */       List<Ac58> listAc58 = queryAc58.list();
/* 173 */       if (listAc58.size() <= 0) {
/* 174 */         throw new AppException("鏈壘鍒拌浜哄憳鐨勫尰淇濊处鎴?);
/*     */       }
/* 176 */       Ac58 ac58 = listAc58.get(0);
/*     */       
/* 178 */       sess.update(ac58);
/*     */       
/* 180 */       Query queryKc51 = sess.createQuery("from Kc51 a where a.aac001=:aac001 and a.eae020=:eae020 and a.aae030=:aae030 and a.aae031=:aae031");
/* 181 */       queryKc51.setLong("aac001", this.ac49.getAac001().longValue());
/* 182 */       queryKc51.setString("eae020", this.ac49.getEae036());
/* 183 */       queryKc51.setLong("aae030", aae030.longValue());
/* 184 */       queryKc51.setLong("aae031", aae031.longValue());
/* 185 */       List<Kc51> listKc51 = queryKc51.list();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 191 */       if (listKc51.size() > 0) {
/* 192 */         Kc51 kc51 = listKc51.get(0);
/* 193 */         sess.delete(kc51);
/*     */       } 
/* 195 */       Query queryKc40 = sess.createQuery("from Kc40 a where a.aaz159=:aaz159 and a.aac001=:aac001 and a.aae001=:aae001");
/* 196 */       queryKc40.setLong("aaz159", this.ac49.getAaz159().longValue());
/* 197 */       queryKc40.setLong("aac001", this.ac49.getAac001().longValue());
/* 198 */       queryKc40.setLong("aae001", aae001.longValue());
/* 199 */       List<Kc40> listKc40 = queryKc40.list();
/*     */ 
/*     */ 
/*     */       
/* 203 */       if (listKc40.size() > 0) {
/* 204 */         for (Kc40 i : listKc40) {
/* 205 */           sess.delete(i);
/*     */         
/*     */         }
/*     */       
/*     */       }
/*     */     }
/*     */     else {
/*     */       
/* 213 */       if (!this.ac49.getEae036().equals(this.ac49.getAae140())) {
/* 214 */         Long aaz159 = this.ac49.getAaz159();
/* 215 */         Query queryAc02 = sess.createQuery("from Ac02 a where a.aaz159=:aaz159");
/* 216 */         queryAc02.setLong("aaz159", aaz159.longValue());
/* 217 */         List<Ac02> listAc02 = queryAc02.list();
/* 218 */         if (listAc02.size() <= 0) {
/* 219 */           throw new AppException("鏈壘鍒板煄涔″眳姘戝尰鐤楀弬淇濅俊鎭?);
/*     */         }
/* 221 */         Ac02 ac02 = listAc02.get(0);
/* 222 */         ac02.setAae140(this.ac49.getAae140());
/* 223 */         sess.update(ac02);
/* 224 */         Query queryAc58 = sess.createQuery("from Ac58 a where a.aaz159=:aaz159 and a.aac001=:aac001 and a.aae140=:aae140");
/* 225 */         queryAc58.setLong("aaz159", aaz159.longValue());
/* 226 */         queryAc58.setLong("aac001", this.ac49.getAac001().longValue());
/* 227 */         queryAc58.setString("aae140", this.ac49.getEae036());
/* 228 */         List<Ac58> listAc58 = queryAc58.list();
/* 229 */         if (listAc58.size() <= 0) {
/* 230 */           throw new AppException("鏈壘鍒拌浜哄憳鍩庝埂灞呮皯鍖荤枟璐︽埛");
/*     */         }
/* 232 */         Ac58 ac58 = listAc58.get(0);
/* 233 */         ac58.setAae140(this.ac49.getAae140());
/* 234 */         sess.update(ac58);
/* 235 */         Query queryKc51 = sess.createQuery("from Kc51 a where a.aac001=:aac001 and a.eae020=:eae020 and a.aae030<=:date and a.aae031>=:date");
/* 236 */         queryKc51.setLong("aac001", this.ac49.getAac001().longValue());
/* 237 */         queryKc51.setString("eae020", this.ac49.getEae036());
/* 238 */         queryKc51.setLong("date", DateUtil.sysDateToNum().longValue());
/* 239 */         List<Kc51> listKc51 = queryKc51.list();
/* 240 */         if (listKc51.size() <= 0) {
/* 241 */           throw new AppException("鏈壘鍒颁汉鍛樺緟閬囦韩鍙椾俊鎭?);
/*     */         }
/* 243 */         Kc51 kc51 = listKc51.get(0);
/* 244 */         kc51.setEae020(this.ac49.getAae140());
/* 245 */         sess.update(kc51);
/*     */       } 
/* 247 */       Query queryAc47 = sess.createQuery("from Ac47 a where a.aac001=:aac001 and aae001=:aae001");
/* 248 */       queryAc47.setLong("aac001", this.ac49.getAac001().longValue());
/* 249 */       queryAc47.setLong("aae001", aae001.longValue());
/* 250 */       List<Ac47> listAc47 = queryAc47.list();
/* 251 */       if (listAc47.size() <= 0) {
/* 252 */         throw new AppException("鏈壘鍒拌浜哄憳瀵瑰簲鐨勫勾搴﹀弬淇濇。妗?);
/*     */       }
/* 254 */       Ac47 ac47 = listAc47.get(0);
/* 255 */       Query queryAa05 = sess.createQuery("from Aa05 a where a.aaz289=:aaz289");
/* 256 */       queryAa05.setLong("aaz289", this.ac49.getAaz289().longValue());
/* 257 */       List<Aa05> listAa05 = queryAa05.list();
/* 258 */       Aa05 aa05 = listAa05.get(0);
/* 259 */       ac47.setAae140(this.ac49.getAae140());
/*     */       
/* 261 */       ac47.setEac114("0");
/* 262 */       ac47.setAac050(this.ac49.getAac050());
/* 263 */       sess.update(ac47);
/* 264 */       Query queryAc46 = sess.createQuery("from Ac46 a where a.eaz078=:eaz078");
/* 265 */       queryAc46.setLong("eaz078", ac47.getEaz078().longValue());
/* 266 */       List<Ac46> listAc46 = queryAc46.list();
/* 267 */       if (listAc46.size() <= 0) {
/* 268 */         throw new AppException("鏈壘鍒扮即璐规槑缁?);
/*     */       }
/* 270 */       Ac46 ac46 = listAc46.get(0);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 276 */       Ac46 ac46in = new Ac46();
/* 277 */       BeanUtil.propertyCopy(ac46, ac46in);
/* 278 */       Long eac087 = Long.valueOf(HBUtil.getSequence("SQ_EAC087"));
/* 279 */       ac46in.setEac087(eac087);
/* 280 */       ac46in.setAae140(this.ac49.getAae140());
/* 281 */       if (!this.ac49.getEae037().equals("1") && !this.ac49.getEae041().equals("1"))
/*     */       {
/*     */         
/* 284 */         ac46in.setAae022(Double.valueOf(0.0D));
/*     */       }
/* 286 */       if (!this.ac49.getEae038().equals("1") && !this.ac49.getEae042().equals("1"))
/*     */       {
/*     */         
/* 289 */         ac46in.setAae026(Double.valueOf(0.0D));
/*     */       }
/* 291 */       if (!this.ac49.getEae039().equals("1") && !this.ac49.getEae043().equals("1"))
/*     */       {
/*     */         
/* 294 */         ac46in.setAae024(Double.valueOf(0.0D));
/*     */       }
/* 296 */       if (!this.ac49.getEae040().equals("1") && !this.ac49.getEae044().equals("1"))
/*     */       {
/*     */         
/* 299 */         ac46in.setAae028(Double.valueOf(0.0D));
/*     */       }
/* 301 */       ac46in.setEac088(Double.valueOf(0.0D - ac46.getEac088().doubleValue()));
/* 302 */       ac46in.setAae078("0");
/*     */       
/* 304 */       sess.save(ac46in);
/*     */     } 
/*     */   }
/*     */   public RuralMedTypeAlterDTO getRmtypealterDTO() {
/* 308 */     return this.rmtypealterDTO;
/*     */   }
/*     */   public void setRmtypealterDTO(RuralMedTypeAlterDTO rmtypealterDTO) {
/* 311 */     this.rmtypealterDTO = rmtypealterDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ruralmedmgmt\bs\RuralMedTypeAlterEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
