/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalquery;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalquery.entity.Kc81;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalquery.entity.Kc82;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalquery.entity.Kc83;
/*     */ import com.insigma.siis.local.module.medicalmgmt.drugrecordreg.DrugRecordRegDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ 
/*     */ public class DrugRecordRegBS
/*     */   extends BSSupport
/*     */ {
/*     */   private List<Kc81> kc81List;
/*     */   
/*     */   public DrugRecordRegDTO isTheBody(Long aac001) throws AppException {
/*  25 */     DrugRecordRegDTO dto = new DrugRecordRegDTO();
/*  26 */     HBSession sess = HBUtil.getHBSession();
/*  27 */     StringBuffer sql = new StringBuffer();
/*     */ 
/*     */     
/*  30 */     sql.append("select a.ekc207,a.aac001,a.ake021,a.ake024,a.ekc208,a.aae041,a.aae042,a.aae030,a.aae031,a.ake001,a.ekc209,a.ekc210,a.ekc211 from Kc81 a where a.aac001=" + 
/*  31 */         aac001);
/*  32 */     List kc81List = sess.createSQLQuery(sql.toString()).list();
/*     */     
/*  34 */     dto.setKc81List(kc81List);
/*  35 */     return dto;
/*     */   }
/*     */   
/*     */   public DrugRecordRegDTO getHospital(Long ekc207) throws AppException {
/*  39 */     DrugRecordRegDTO dto = new DrugRecordRegDTO();
/*  40 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/*  43 */     StringBuffer sql = new StringBuffer();
/*  44 */     sql.append("select b.aaz107,b.aae044,b.akb022 from Kc82 a,kb01 b where a.aaz107=b.aaz107 and a.ekc207 =" + ekc207);
/*     */     
/*  46 */     System.out.println(sql.toString());
/*  47 */     SQLQuery sQLQuery = sess.createSQLQuery(sql.toString());
/*  48 */     List<?> queryList = sQLQuery.list();
/*  49 */     if (queryList.size() > 0) {
/*  50 */       if (queryList.size() >= 1) {
/*  51 */         dto.setAkb021_1((String)((Object[])queryList.get(0))[1]);
/*  52 */         Long Akb0201 = Long.valueOf(((Object[])queryList.get(0))[0].toString());
/*  53 */         dto.setAkb0201(Akb0201);
/*  54 */         dto.setAkb022_1((String)((Object[])queryList.get(0))[2]);
/*     */       } 
/*  56 */       if (queryList.size() >= 2) {
/*  57 */         dto.setAkb021_2((String)((Object[])queryList.get(1))[1]);
/*  58 */         Long Akb0202 = Long.valueOf(((Object[])queryList.get(1))[0].toString());
/*  59 */         dto.setAkb0202(Akb0202);
/*  60 */         dto.setAkb022_2((String)((Object[])queryList.get(1))[2]);
/*     */       } 
/*  62 */       if (queryList.size() >= 3) {
/*  63 */         dto.setAkb021_3((String)((Object[])queryList.get(2))[1]);
/*  64 */         Long Akb0203 = Long.valueOf(((Object[])queryList.get(2))[0].toString());
/*  65 */         dto.setAkb0203(Akb0203);
/*  66 */         dto.setAkb022_3((String)((Object[])queryList.get(2))[2]);
/*     */       } 
/*  68 */       if (queryList.size() >= 4) {
/*  69 */         dto.setAkb021_4((String)((Object[])queryList.get(3))[1]);
/*  70 */         Long Akb0204 = Long.valueOf(((Object[])queryList.get(3))[0].toString());
/*  71 */         dto.setAkb0204(Akb0204);
/*  72 */         dto.setAkb022_4((String)((Object[])queryList.get(3))[2]);
/*     */       } 
/*     */     } 
/*  75 */     return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public void save(DrugRecordRegDTO dto) throws AppException {
/*  80 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  82 */     if (dto.getFlag().equals("1")) {
/*     */       
/*  84 */       Kc81 kc81 = new Kc81();
/*  85 */       CopyIgnoreProperty.copy(dto, kc81);
/*  86 */       if (dto.getMode().longValue() != 3L)
/*  87 */         kc81.setEkc207(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKC207")))); 
/*  88 */       kc81.setAae030(DateUtil.strDateToNum(dto.getAae030()));
/*  89 */       if (dto.getAae031() != null && !dto.getAae031().equals(""))
/*     */       {
/*     */         
/*  92 */         kc81.setAae031(DateUtil.strDateToNum(dto.getAae031()));
/*     */       }
/*  94 */       kc81.setAae041(DateUtil.strDateToNum(dto.getAae041()));
/*  95 */       if (dto.getAae042() != null && !dto.getAae042().equals(""))
/*     */       {
/*     */         
/*  98 */         kc81.setAae042(DateUtil.strDateToNum(dto.getAae042()));
/*     */       }
/* 100 */       kc81.setAae036(HBUtil.getSysdate());
/* 101 */       kc81.setAae011(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 102 */       kc81.setAae100("1");
/* 103 */       kc81.setAae016("1");
/* 104 */       sess.save(kc81);
/*     */       
/* 106 */       if (dto.getAkb021_1() != null && !dto.getAkb021_1().equals("")) {
/* 107 */         Kc82 kc82 = new Kc82();
/* 108 */         kc82.setEkc212(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKC212"))));
/* 109 */         kc82.setEkc207(kc81.getEkc207());
/* 110 */         kc82.setAae100("1");
/* 111 */         kc82.setAaz107(dto.getAkb0201());
/* 112 */         sess.save(kc82);
/*     */       } 
/* 114 */       if (dto.getAkb021_2() != null && !dto.getAkb021_2().equals("")) {
/* 115 */         Kc82 kc82 = new Kc82();
/* 116 */         kc82.setEkc212(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKC212"))));
/* 117 */         kc82.setEkc207(kc81.getEkc207());
/* 118 */         kc82.setAae100("1");
/* 119 */         kc82.setAaz107(dto.getAkb0202());
/* 120 */         sess.save(kc82);
/*     */       } 
/* 122 */       if (dto.getAkb021_3() != null && !dto.getAkb021_3().equals("")) {
/* 123 */         Kc82 kc82 = new Kc82();
/* 124 */         kc82.setEkc212(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKC212"))));
/* 125 */         kc82.setEkc207(kc81.getEkc207());
/* 126 */         kc82.setAae100("1");
/* 127 */         kc82.setAaz107(dto.getAkb0203());
/* 128 */         sess.save(kc82);
/*     */       } 
/* 130 */       if (dto.getAkb021_4() != null && !dto.getAkb021_4().equals("")) {
/* 131 */         Kc82 kc82 = new Kc82();
/* 132 */         kc82.setEkc212(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKC212"))));
/* 133 */         kc82.setEkc207(kc81.getEkc207());
/* 134 */         kc82.setAae100("1");
/* 135 */         kc82.setAaz107(dto.getAkb0204());
/* 136 */         sess.save(kc82);
/*     */       } 
/*     */     } 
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
/* 159 */     if (dto.getFlag().equals("3")) {
/* 160 */       Query query = sess.createQuery("from Kc81 where ekc207=:ekc207 ");
/* 161 */       query.setLong("ekc207", dto.getEkc207().longValue());
/* 162 */       List<Kc81> querylist = query.list();
/* 163 */       if (querylist.size() > 0) {
/* 164 */         Kc81 kc81 = new Kc81();
/* 165 */         kc81 = querylist.get(0);
/* 166 */         CopyIgnoreProperty.copy(dto, kc81);
/* 167 */         kc81.setAae030(DateUtil.strDateToNum(dto.getAae030()));
/* 168 */         kc81.setAae031(DateUtil.strDateToNum(dto.getAae031()));
/* 169 */         kc81.setAae041(DateUtil.strDateToNum(dto.getAae041()));
/* 170 */         kc81.setAae042(DateUtil.strDateToNum(dto.getAae042()));
/* 171 */         kc81.setAae036(HBUtil.getSysdate());
/* 172 */         kc81.setAae011(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 173 */         sess.update(kc81);
/*     */       } 
/*     */       
/* 176 */       Query query2 = sess.createQuery("from Kc82 where ekc207=:ekc207 ");
/* 177 */       query2.setLong("ekc207", dto.getEkc207().longValue());
/* 178 */       List<Kc81> querylist2 = query2.list();
/* 179 */       if (querylist2.size() > 0) {
/* 180 */         for (int i = 0; i < querylist2.size(); i++) {
/* 181 */           sess.delete(querylist2.get(i));
/*     */         }
/*     */       }
/*     */       
/* 185 */       if (dto.getAkb021_1() != null && !dto.getAkb021_1().equals("")) {
/* 186 */         Kc82 kc82 = new Kc82();
/* 187 */         kc82.setEkc212(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKC212"))));
/* 188 */         kc82.setEkc207(dto.getEkc207());
/* 189 */         kc82.setAae100("1");
/* 190 */         kc82.setAaz107(dto.getAkb0201());
/* 191 */         sess.save(kc82);
/*     */       } 
/* 193 */       if (dto.getAkb021_2() != null && !dto.getAkb021_2().equals("")) {
/* 194 */         Kc82 kc82 = new Kc82();
/* 195 */         kc82.setEkc212(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKC212"))));
/* 196 */         kc82.setEkc207(dto.getEkc207());
/* 197 */         kc82.setAae100("1");
/* 198 */         kc82.setAaz107(dto.getAkb0202());
/* 199 */         sess.save(kc82);
/*     */       } 
/* 201 */       if (dto.getAkb021_3() != null && !dto.getAkb021_3().equals("")) {
/* 202 */         Kc82 kc82 = new Kc82();
/* 203 */         kc82.setEkc212(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKC212"))));
/* 204 */         kc82.setEkc207(dto.getEkc207());
/* 205 */         kc82.setAae100("1");
/* 206 */         kc82.setAaz107(dto.getAkb0203());
/* 207 */         sess.save(kc82);
/*     */       } 
/* 209 */       if (dto.getAkb021_4() != null && !dto.getAkb021_4().equals("")) {
/* 210 */         Kc82 kc82 = new Kc82();
/* 211 */         kc82.setEkc212(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKC212"))));
/* 212 */         kc82.setEkc207(dto.getEkc207());
/* 213 */         kc82.setAae100("1");
/* 214 */         kc82.setAaz107(dto.getAkb0203());
/* 215 */         sess.save(kc82);
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 222 */     if (dto.getFlag().equals("2")) {
/* 223 */       Query query = sess.createQuery("from Kc81 where ekc207=:ekc207 ");
/* 224 */       query.setLong("ekc207", dto.getEkc207().longValue());
/* 225 */       List<Kc81> querylist = query.list();
/* 226 */       if (querylist.size() > 0) {
/* 227 */         Kc81 kc81 = new Kc81();
/* 228 */         kc81 = querylist.get(0);
/* 229 */         sess.delete(kc81);
/*     */       } 
/* 231 */       Query query2 = sess.createQuery("from Kc82 where ekc207=:ekc207 ");
/* 232 */       query2.setLong("ekc207", dto.getEkc207().longValue());
/* 233 */       List<Kc82> querylist2 = query2.list();
/* 234 */       if (querylist2.size() > 0) {
/* 235 */         Kc82 kc82 = new Kc82();
/* 236 */         kc82 = querylist2.get(0);
/* 237 */         sess.delete(kc82);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   public void audit() throws AppException {
/* 242 */     HBSession sess = HBUtil.getHBSession();
/* 243 */     if (this.kc81List.size() <= 0) {
/* 244 */       throw new AppException("鏃犲熀鏈壒娈婄梾鐧昏浜嬩欢!");
/*     */     }
/* 246 */     Kc81 kc81 = this.kc81List.get(0);
/* 247 */     kc81.setAae014(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 248 */     kc81.setAae015(HBUtil.getSysdate());
/* 249 */     kc81.setAae016("1");
/* 250 */     sess.update(kc81);
/*     */   }
/*     */   public List<Kc81> getKc80List() {
/* 253 */     return this.kc81List;
/*     */   }
/*     */   public void setKc81List(List<Kc81> kc80List) {
/* 256 */     this.kc81List = this.kc81List;
/*     */   }
/*     */   
/*     */   public Double queryDrug(String nd, String ake001, Long aac001) throws AppException {
/* 260 */     HBSession sess = HBUtil.getHBSession();
/* 261 */     Query querykc83 = sess.createQuery("from Kc83 a where a.aac001=:aac001 and instr(ake001, substr(:ake001, 1,13),1,1) > 0  and eke054 =:nd");
/* 262 */     querykc83.setString("nd", nd);
/* 263 */     querykc83.setString("ake001", ake001);
/* 264 */     querykc83.setLong("aac001", aac001.longValue());
/* 265 */     List<Kc83> listKc83 = querykc83.list();
/* 266 */     Double zy = Double.valueOf(0.0D);
/* 267 */     if (listKc83.size() > 0) {
/* 268 */       for (int i = 0; i < listKc83.size(); i++) {
/* 269 */         Double aae019 = Double.valueOf(0.0D);
/* 270 */         Double akc268 = Double.valueOf(0.0D);
/* 271 */         aae019 = ((Kc83)listKc83.get(i)).getAae019();
/* 272 */         akc268 = ((Kc83)listKc83.get(i)).getAkc268();
/* 273 */         zy = Double.valueOf(zy.doubleValue() + aae019.doubleValue() - akc268.doubleValue());
/*     */       } 
/*     */     }
/* 276 */     return zy;
/*     */   }
/*     */   
/*     */   public Double queryDrug(String ake001, Long aac001) throws AppException {
/* 280 */     HBSession sess = HBUtil.getHBSession();
/* 281 */     Query querykc83 = sess.createQuery("from Kc83 a where a.aac001=:aac001 and instr(ake001, substr(:ake001, 1,13),1,1) > 0 ");
/* 282 */     querykc83.setString("ake001", ake001);
/* 283 */     querykc83.setLong("aac001", aac001.longValue());
/* 284 */     List<Kc83> listKc83 = querykc83.list();
/* 285 */     Double zy = Double.valueOf(0.0D);
/* 286 */     if (listKc83.size() > 0) {
/* 287 */       for (int i = 0; i < listKc83.size(); i++) {
/* 288 */         Double aae019 = Double.valueOf(0.0D);
/* 289 */         Double akc268 = Double.valueOf(0.0D);
/* 290 */         aae019 = ((Kc83)listKc83.get(i)).getAae019();
/* 291 */         akc268 = ((Kc83)listKc83.get(i)).getAkc268();
/* 292 */         zy = Double.valueOf(zy.doubleValue() + aae019.doubleValue() - akc268.doubleValue());
/*     */       } 
/*     */     }
/* 295 */     return zy;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalquery\DrugRecordRegBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
