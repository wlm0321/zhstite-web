/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalquery;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalquery.entity.Kc81;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalquery.entity.Kc82;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalquery.entity.Kc83;
/*     */ import com.insigma.siis.local.module.medicalmgmt.drugrecordreghos.DrugRecordRegDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ public class DrugRecordReghosBS
/*     */   extends BSSupport {
/*     */   private List<Kc81> kc81List;
/*     */   
/*     */   public DrugRecordRegDTO isTheBody(Long aac001) throws AppException {
/*  23 */     DrugRecordRegDTO dto = new DrugRecordRegDTO();
/*  24 */     HBSession sess = HBUtil.getHBSession();
/*  25 */     StringBuffer sql = new StringBuffer();
/*     */ 
/*     */     
/*  28 */     sql.append("select a.ekc207,a.aac001,a.ake021,a.ake024,a.ekc208,a.aae041,a.aae042,a.aae030,a.aae031,a.ake001,a.ekc209,a.ekc210,a.ekc211 from Kc81 a where a.aac001=" + 
/*  29 */         aac001);
/*  30 */     List kc81List = sess.createSQLQuery(sql.toString()).list();
/*     */     
/*  32 */     dto.setKc81List(kc81List);
/*  33 */     return dto;
/*     */   }
/*     */   
/*     */   public DrugRecordRegDTO getHospital(Long ekc207) throws AppException {
/*  37 */     DrugRecordRegDTO dto = new DrugRecordRegDTO();
/*  38 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/*  41 */     StringBuffer sql = new StringBuffer();
/*  42 */     sql.append("select b.aaz107,b.aae044,b.akb022 from Kc82 a,kb01 b where a.aaz107=b.aaz107 and a.ekc207 =" + ekc207);
/*     */     
/*  44 */     System.out.println(sql.toString());
/*  45 */     SQLQuery sQLQuery = sess.createSQLQuery(sql.toString());
/*  46 */     List<?> queryList = sQLQuery.list();
/*  47 */     if (queryList.size() > 0) {
/*  48 */       if (queryList.size() >= 1) {
/*  49 */         dto.setAkb021_1((String)((Object[])queryList.get(0))[1]);
/*  50 */         Long Akb0201 = Long.valueOf(((Object[])queryList.get(0))[0].toString());
/*  51 */         dto.setAkb0201(Akb0201);
/*  52 */         dto.setAkb022_1((String)((Object[])queryList.get(0))[2]);
/*     */       } 
/*  54 */       if (queryList.size() >= 2) {
/*  55 */         dto.setAkb021_2((String)((Object[])queryList.get(1))[1]);
/*  56 */         Long Akb0202 = Long.valueOf(((Object[])queryList.get(1))[0].toString());
/*  57 */         dto.setAkb0202(Akb0202);
/*  58 */         dto.setAkb022_2((String)((Object[])queryList.get(1))[2]);
/*     */       } 
/*  60 */       if (queryList.size() >= 3) {
/*  61 */         dto.setAkb021_3((String)((Object[])queryList.get(2))[1]);
/*  62 */         Long Akb0203 = Long.valueOf(((Object[])queryList.get(2))[0].toString());
/*  63 */         dto.setAkb0203(Akb0203);
/*  64 */         dto.setAkb022_3((String)((Object[])queryList.get(2))[2]);
/*     */       } 
/*  66 */       if (queryList.size() >= 4) {
/*  67 */         dto.setAkb021_4((String)((Object[])queryList.get(3))[1]);
/*  68 */         Long Akb0204 = Long.valueOf(((Object[])queryList.get(3))[0].toString());
/*  69 */         dto.setAkb0204(Akb0204);
/*  70 */         dto.setAkb022_4((String)((Object[])queryList.get(3))[2]);
/*     */       } 
/*     */     } 
/*  73 */     return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public void save(DrugRecordRegDTO dto) throws AppException {
/*  78 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  80 */     if (dto.getFlag().equals("1")) {
/*     */       
/*  82 */       Kc81 kc81 = new Kc81();
/*  83 */       CopyIgnoreProperty.copy(dto, kc81);
/*  84 */       if (dto.getMode().longValue() != 3L)
/*  85 */         kc81.setEkc207(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKC207")))); 
/*  86 */       kc81.setAae030(DateUtil.strDateToNum(dto.getAae030()));
/*  87 */       if (dto.getAae031() != null && !dto.getAae031().equals(""))
/*     */       {
/*     */         
/*  90 */         kc81.setAae031(DateUtil.strDateToNum(dto.getAae031()));
/*     */       }
/*  92 */       kc81.setAae041(DateUtil.strDateToNum(dto.getAae041()));
/*  93 */       if (dto.getAae042() != null && !dto.getAae042().equals(""))
/*     */       {
/*     */         
/*  96 */         kc81.setAae042(DateUtil.strDateToNum(dto.getAae042()));
/*     */       }
/*  98 */       kc81.setAae036(HBUtil.getSysdate());
/*  99 */       kc81.setAae011(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 100 */       kc81.setAae100("1");
/* 101 */       kc81.setAae016("1");
/* 102 */       sess.save(kc81);
/*     */       
/* 104 */       if (dto.getAkb021_1() != null && !dto.getAkb021_1().equals("")) {
/* 105 */         Kc82 kc82 = new Kc82();
/* 106 */         kc82.setEkc212(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKC212"))));
/* 107 */         kc82.setEkc207(kc81.getEkc207());
/* 108 */         kc82.setAae100("1");
/* 109 */         kc82.setAaz107(dto.getAkb0201());
/* 110 */         sess.save(kc82);
/*     */       } 
/* 112 */       if (dto.getAkb021_2() != null && !dto.getAkb021_2().equals("")) {
/* 113 */         Kc82 kc82 = new Kc82();
/* 114 */         kc82.setEkc212(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKC212"))));
/* 115 */         kc82.setEkc207(kc81.getEkc207());
/* 116 */         kc82.setAae100("1");
/* 117 */         kc82.setAaz107(dto.getAkb0202());
/* 118 */         sess.save(kc82);
/*     */       } 
/* 120 */       if (dto.getAkb021_3() != null && !dto.getAkb021_3().equals("")) {
/* 121 */         Kc82 kc82 = new Kc82();
/* 122 */         kc82.setEkc212(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKC212"))));
/* 123 */         kc82.setEkc207(kc81.getEkc207());
/* 124 */         kc82.setAae100("1");
/* 125 */         kc82.setAaz107(dto.getAkb0203());
/* 126 */         sess.save(kc82);
/*     */       } 
/* 128 */       if (dto.getAkb021_4() != null && !dto.getAkb021_4().equals("")) {
/* 129 */         Kc82 kc82 = new Kc82();
/* 130 */         kc82.setEkc212(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKC212"))));
/* 131 */         kc82.setEkc207(kc81.getEkc207());
/* 132 */         kc82.setAae100("1");
/* 133 */         kc82.setAaz107(dto.getAkb0204());
/* 134 */         sess.save(kc82);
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
/* 157 */     if (dto.getFlag().equals("3")) {
/* 158 */       Query query = sess.createQuery("from Kc81 where ekc207=:ekc207 ");
/* 159 */       query.setLong("ekc207", dto.getEkc207().longValue());
/* 160 */       List<Kc81> querylist = query.list();
/* 161 */       if (querylist.size() > 0) {
/* 162 */         Kc81 kc81 = new Kc81();
/* 163 */         kc81 = querylist.get(0);
/* 164 */         CopyIgnoreProperty.copy(dto, kc81);
/* 165 */         kc81.setAae030(DateUtil.strDateToNum(dto.getAae030()));
/* 166 */         kc81.setAae031(DateUtil.strDateToNum(dto.getAae031()));
/* 167 */         kc81.setAae041(DateUtil.strDateToNum(dto.getAae041()));
/* 168 */         kc81.setAae042(DateUtil.strDateToNum(dto.getAae042()));
/* 169 */         kc81.setAae036(HBUtil.getSysdate());
/* 170 */         kc81.setAae011(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 171 */         sess.update(kc81);
/*     */       } 
/*     */       
/* 174 */       Query query2 = sess.createQuery("from Kc82 where ekc207=:ekc207 ");
/* 175 */       query2.setLong("ekc207", dto.getEkc207().longValue());
/* 176 */       List<Kc81> querylist2 = query2.list();
/* 177 */       if (querylist2.size() > 0) {
/* 178 */         for (int i = 0; i < querylist2.size(); i++) {
/* 179 */           sess.delete(querylist2.get(i));
/*     */         }
/*     */       }
/*     */       
/* 183 */       if (dto.getAkb021_1() != null && !dto.getAkb021_1().equals("")) {
/* 184 */         Kc82 kc82 = new Kc82();
/* 185 */         kc82.setEkc212(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKC212"))));
/* 186 */         kc82.setEkc207(dto.getEkc207());
/* 187 */         kc82.setAae100("1");
/* 188 */         kc82.setAaz107(dto.getAkb0201());
/* 189 */         sess.save(kc82);
/*     */       } 
/* 191 */       if (dto.getAkb021_2() != null && !dto.getAkb021_2().equals("")) {
/* 192 */         Kc82 kc82 = new Kc82();
/* 193 */         kc82.setEkc212(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKC212"))));
/* 194 */         kc82.setEkc207(dto.getEkc207());
/* 195 */         kc82.setAae100("1");
/* 196 */         kc82.setAaz107(dto.getAkb0202());
/* 197 */         sess.save(kc82);
/*     */       } 
/* 199 */       if (dto.getAkb021_3() != null && !dto.getAkb021_3().equals("")) {
/* 200 */         Kc82 kc82 = new Kc82();
/* 201 */         kc82.setEkc212(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKC212"))));
/* 202 */         kc82.setEkc207(dto.getEkc207());
/* 203 */         kc82.setAae100("1");
/* 204 */         kc82.setAaz107(dto.getAkb0203());
/* 205 */         sess.save(kc82);
/*     */       } 
/* 207 */       if (dto.getAkb021_4() != null && !dto.getAkb021_4().equals("")) {
/* 208 */         Kc82 kc82 = new Kc82();
/* 209 */         kc82.setEkc212(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKC212"))));
/* 210 */         kc82.setEkc207(dto.getEkc207());
/* 211 */         kc82.setAae100("1");
/* 212 */         kc82.setAaz107(dto.getAkb0203());
/* 213 */         sess.save(kc82);
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 220 */     if (dto.getFlag().equals("2")) {
/* 221 */       Query query = sess.createQuery("from Kc81 where ekc207=:ekc207 ");
/* 222 */       query.setLong("ekc207", dto.getEkc207().longValue());
/* 223 */       List<Kc81> querylist = query.list();
/* 224 */       if (querylist.size() > 0) {
/* 225 */         Kc81 kc81 = new Kc81();
/* 226 */         kc81 = querylist.get(0);
/* 227 */         kc81.setAae016("2");
/* 228 */         sess.update(kc81);
/*     */       } 
/* 230 */       Query query2 = sess.createQuery("from Kc82 where ekc207=:ekc207 ");
/* 231 */       query2.setLong("ekc207", dto.getEkc207().longValue());
/* 232 */       List<Kc82> querylist2 = query2.list();
/* 233 */       if (querylist2.size() > 0)
/* 234 */         for (Kc82 kc82 : querylist2) {
/* 235 */           kc82.setAae100("0");
/* 236 */           sess.update(kc82);
/*     */         }  
/*     */     } 
/*     */   }
/*     */   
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


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalquery\DrugRecordReghosBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
