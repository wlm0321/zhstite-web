/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.entity.Ka05;
/*     */ import com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.entity.Ka08;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc41;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc66;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc67;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Ka02;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Ka03;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kb01;
/*     */ import com.insigma.siis.local.module.medicalmgmt.chronicdiseaseregsave.ChronicDiseaseListDTO;
/*     */ import com.insigma.siis.local.module.medicalmgmt.chronicdiseaseregsave.ChronicDiseaseSaveDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.Date;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ChronicDiseaseRegSaveBS
/*     */   extends BSSupport
/*     */ {
/*     */   protected static final int MAX_RETURN_ROWS = 2147483647;
/*     */   
/*     */   public ChronicDiseaseSaveDTO queryHistory(Long aac001) throws AppException {
/*  48 */     ChronicDiseaseSaveDTO dto = new ChronicDiseaseSaveDTO();
/*     */     try {
/*  50 */       MedicalCommonBS.getQualification1(aac001, HBUtil.getSysdate());
/*  51 */     } catch (Exception e) {
/*  52 */       if (e instanceof AppException) {
/*  53 */         dto.setFlag(-1);
/*     */       }
/*     */     } 
/*  56 */     HBSession sess = HBUtil.getHBSession();
/*  57 */     List<?> kc66List = sess
/*  58 */       .createQuery(
/*  59 */         " from Kc41 a, Kc66 b,Kb01 c where a.aaz267 = b.aaz267 and c.aaz107=b.aaz107 and a.aka083 = '37'  and a.aae140 in('20','25') and a.aae016='1' and a.aac001 =" + 
/*     */         
/*  61 */         aac001 + " order by a.aaz267").list();
/*  62 */     if (kc66List.isEmpty()) {
/*  63 */       dto.setFlag2(-1);
/*     */     }
/*  65 */     dto.setKc66List(kc66List);
/*  66 */     return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public Object add(ChronicDiseaseSaveDTO dto) throws AppException {
/*  71 */     HashMap<String, String> map = new HashMap<String, String>();
/*     */     try {
/*  73 */       map = MedicalCommonBS.getQualification1(dto.getAac001(), HBUtil.getSysdate());
/*  74 */     } catch (Exception e) {
/*  75 */       if (e instanceof AppException) {
/*  76 */         dto.setFlag(-1);
/*     */       }
/*     */     } 
/*  79 */     HBSession sess = HBUtil.getHBSession();
/*  80 */     Long aaz267 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ267")));
/*  81 */     Kc41 kc41 = new Kc41();
/*  82 */     BeanUtil.propertyCopy(dto, kc41);
/*  83 */     kc41.setAaz267(aaz267);
/*  84 */     kc41.setAae140(((String)map.get(Integer.valueOf(1))).toString());
/*  85 */     kc41.setEae020(((String)map.get(Integer.valueOf(2))).toString());
/*  86 */     kc41.setAka083("37");
/*  87 */     kc41.setAae030(Long.valueOf(Long.parseLong(dto.getAae030())));
/*  88 */     if (dto.getAae031() != null && !dto.getAae031().equals("")) {
/*  89 */       kc41.setAae127(Long.valueOf(Long.parseLong(dto.getAae031())));
/*     */     }
/*  91 */     kc41.setAae127(Long.valueOf(Long.parseLong(dto.getAae030())));
/*  92 */     kc41.setAae036(new Date());
/*  93 */     kc41.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  94 */     kc41.setAae016("1");
/*  95 */     kc41.setAae015(new Date());
/*  96 */     kc41.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  97 */     kc41.setAae013(dto.getAae013());
/*  98 */     kc41.setEka010("0");
/*  99 */     kc41.setAaa027("330402");
/* 100 */     sess.save(kc41);
/* 101 */     Kc66 kc66 = new Kc66();
/* 102 */     BeanUtil.propertyCopy(dto, kc66);
/* 103 */     kc66.setAae140(((String)map.get(Integer.valueOf(1))).toString());
/* 104 */     kc66.setAka121(getaka120(dto.getAka120()));
/* 105 */     kc66.setAaz267(aaz267);
/* 106 */     kc66.setAac003(dto.getAac003s());
/* 107 */     Ka08 ka08 = sess.createQuery("from Ka08 where aka035=:aka035").setString("aka035", dto.getAka120()).list().get(0);
/* 108 */     kc66.setGah001(ka08.getGah001());
/* 109 */     Kb01 kb01 = sess.createQuery("from Kb01 where aaz107=:aaz107").setLong("aaz107", dto.getAaz107().longValue()).list().get(0);
/* 110 */     kc66.setGaa001(kb01.getGaa001());
/* 111 */     sess.save(kc66);
/*     */     
/* 113 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/* 114 */     for (int i = 0; i < jList.size(); i++) {
/* 115 */       JSONObject jo = jList.getJSONObject(i);
/* 116 */       Kc67 kc67 = new Kc67();
/* 117 */       kc67.setEkz027(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKZ027"))));
/* 118 */       kc67.setAaz267(aaz267);
/* 119 */       kc67.setAac001(dto.getAac001());
/* 120 */       kc67.setAke001(jo.getString("ake001"));
/* 121 */       kc67.setAke002(jo.getString("ake002"));
/* 122 */       kc67.setAka070(jo.getString("aka070"));
/* 123 */       kc67.setAka061(jo.getString("aka061"));
/* 124 */       kc67.setAka074(jo.getString("aka074"));
/* 125 */       kc67.setEke003(jo.getString("eke003"));
/* 126 */       kc67.setAkc226(Double.valueOf(jo.getDouble("akc226")));
/* 127 */       kc67.setAka068(Double.valueOf(jo.getDouble("aka068")));
/* 128 */       kc67.setAae030(Long.valueOf(jo.getLong("aae030")));
/* 129 */       if (jo.get("aae031") != null && !jo.get("aae031").toString().equals("")) {
/* 130 */         kc67.setAae031(Long.valueOf(jo.getLong("aae031")));
/*     */       }
/* 132 */       kc67.setAae100(jo.getString("aae100"));
/* 133 */       kc67.setAae036(DateUtil.stringToDate(jo.getString("aae036"), "yyyyMMdd HH:mm:ss"));
/* 134 */       kc67.setAae013(jo.getString("aae013"));
/* 135 */       sess.save(kc67);
/*     */     } 
/* 137 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public Object save(ChronicDiseaseSaveDTO dto) throws AppException {
/* 142 */     HashMap<String, String> map = new HashMap<String, String>();
/*     */     try {
/* 144 */       map = MedicalCommonBS.getQualification1(dto.getAac001(), HBUtil.getSysdate());
/* 145 */     } catch (Exception e) {
/* 146 */       if (e instanceof AppException) {
/* 147 */         dto.setFlag(-1);
/*     */       }
/*     */     } 
/* 150 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 152 */     Kc41 kc41 = (Kc41)sess.createQuery("from Kc41 where aaz267=" + dto.getAaz267()).uniqueResult();
/* 153 */     Kc66 kc66 = (Kc66)sess.createQuery("from Kc66 where aaz267=" + dto.getAaz267()).uniqueResult();
/* 154 */     List<Kc67> kc67List_old = sess.createQuery("from Kc67 where to_char(sysdate,'yyyymmdd') between aae030 and nvl(aae031,20991231)  and aaz267=" + 
/* 155 */         dto.getAaz267()).list();
/* 156 */     Long aaz267 = kc41.getAaz267();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 162 */     Long aaz308 = kc41.getAaz308();
/* 163 */     BeanUtil.propertyCopy(dto, kc41);
/* 164 */     kc41.setAaz308(aaz308);
/* 165 */     kc41.setAae140(((String)map.get(Integer.valueOf(1))).toString());
/* 166 */     kc41.setEae020(((String)map.get(Integer.valueOf(2))).toString());
/* 167 */     kc41.setAka083("37");
/* 168 */     kc41.setAae030(Long.valueOf(Long.parseLong(dto.getAae030())));
/* 169 */     if (dto.getAae031() != null && !dto.getAae031().equals("")) {
/* 170 */       kc41.setAae127(Long.valueOf(Long.parseLong(dto.getAae031())));
/*     */     }
/* 172 */     kc41.setAae127(Long.valueOf(Long.parseLong(dto.getAae030())));
/* 173 */     kc41.setAae036(new Date());
/* 174 */     kc41.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 175 */     kc41.setAae016("1");
/* 176 */     kc41.setAae015(new Date());
/* 177 */     kc41.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 178 */     kc41.setAae013(dto.getAae013());
/* 179 */     kc41.setEka010("0");
/* 180 */     kc41.setAaa027("330400");
/* 181 */     sess.update(kc41);
/* 182 */     BeanUtil.propertyCopy(dto, kc66);
/* 183 */     kc66.setAae140(((String)map.get(Integer.valueOf(1))).toString());
/* 184 */     kc66.setAac003(dto.getAac003s());
/* 185 */     kc66.setAka121(getaka120(dto.getAka120()));
/* 186 */     Ka08 ka08 = sess.createQuery("from Ka08 where aka035=:aka035").setString("aka035", dto.getAka120()).list().get(0);
/* 187 */     kc66.setGah001(ka08.getGah001());
/* 188 */     Kb01 kb01 = sess.createQuery("from Kb01 where aaz107=:aaz107").setLong("aaz107", dto.getAaz107().longValue()).list().get(0);
/* 189 */     kc66.setGaa001(kb01.getGaa001());
/* 190 */     sess.update(kc66);
/*     */     
/* 192 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/* 193 */     for (int i = 0; i < jList.size(); i++) {
/* 194 */       JSONObject jo = jList.getJSONObject(i);
/* 195 */       for (Kc67 kc671 : kc67List_old) {
/* 196 */         if (kc671.getAke001().equals(jo.get("ake001").toString())) {
/* 197 */           kc671.setAae031(Long.valueOf(Long.parseLong(DateClac(jo.getString("aae030")))));
/* 198 */           kc671.setAae036(HBUtil.getSysdate());
/* 199 */           sess.update(kc671);
/*     */         } 
/*     */       } 
/* 202 */       Kc67 kc67 = new Kc67();
/* 203 */       kc67.setEkz027(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKZ027"))));
/* 204 */       kc67.setAaz267(aaz267);
/* 205 */       kc67.setAac001(dto.getAac001());
/* 206 */       kc67.setAke001(jo.getString("ake001"));
/* 207 */       kc67.setAke002(jo.getString("ake002"));
/* 208 */       kc67.setAka070(jo.getString("aka070"));
/* 209 */       kc67.setAka061(jo.getString("aka061"));
/* 210 */       kc67.setAka074(jo.getString("aka074"));
/* 211 */       kc67.setEke003(jo.getString("eke003"));
/* 212 */       kc67.setAkc226(Double.valueOf(jo.getDouble("akc226")));
/* 213 */       kc67.setAka068(Double.valueOf(jo.getDouble("aka068")));
/* 214 */       kc67.setAae030(Long.valueOf(jo.getLong("aae030")));
/* 215 */       if (jo.get("aae031") != null && !jo.get("aae031").toString().equals("null") && !jo.get("aae031").toString().equals("")) {
/* 216 */         kc67.setAae031(Long.valueOf(jo.getLong("aae031")));
/*     */       }
/* 218 */       kc67.setAae100(jo.getString("aae100"));
/* 219 */       kc67.setAae036(DateUtil.stringToDate(jo.getString("aae036"), "yyyy-MM-dd HH:mm:ss"));
/* 220 */       kc67.setAae013(jo.getString("aae013"));
/* 221 */       kc67.setAae100("1");
/* 222 */       sess.save(kc67);
/*     */     } 
/*     */     
/* 225 */     return null;
/*     */   }
/*     */   
/*     */   public Object del(ChronicDiseaseSaveDTO dto) throws AppException {
/* 229 */     HBSession sess = HBUtil.getHBSession();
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
/* 245 */     Kc41 kc41 = (Kc41)sess.createQuery("from Kc41 where aaz267=" + dto.getAaz267()).uniqueResult();
/* 246 */     kc41.setAae016("2");
/* 247 */     kc41.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 248 */     kc41.setAae015(HBUtil.getSysdate());
/* 249 */     sess.update(kc41);
/* 250 */     return null;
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
/*     */   public ChronicDiseaseListDTO getMedicineById(ChronicDiseaseListDTO dto) throws AppException {
/* 263 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 265 */     Query query = sess
/* 266 */       .createQuery("from Ka03 a where a.ake001='" + dto.getAke001() + "'");
/*     */     
/* 268 */     List<Ka03> Ka03Lst = query.list();
/* 269 */     if (Ka03Lst.size() != 0) {
/* 270 */       Ka03 ka03 = Ka03Lst.get(0);
/* 271 */       dto.setAke002(ka03.getAke002());
/* 272 */       dto.setAke001(ka03.getAke001());
/* 273 */       dto.setAka070("");
/* 274 */       dto.setAka061(ka03.getAka061());
/* 275 */       dto.setAka074("");
/* 276 */       dto.setEke003("");
/* 277 */       dto.setAkc226("");
/* 278 */       dto.setAae030(DateUtil.dateToCompactString(new Date()));
/* 279 */       dto.setAae036(DateUtil.dateToString(new Date(), "yyyyMMdd HH:mm:ss"));
/* 280 */       dto.setAka068(ka03.getAka068());
/*     */     } else {
/* 282 */       Query query2 = sess.createQuery("from Ka02 a where a.ake001='" + dto.getAke001() + "'");
/* 283 */       List<Ka02> Ka02Lst = query2.list();
/* 284 */       if (Ka02Lst.size() != 0) {
/* 285 */         Ka02 ka02 = Ka02Lst.get(0);
/* 286 */         dto.setAke002(ka02.getAke002());
/* 287 */         dto.setAke001(ka02.getAke001());
/* 288 */         dto.setAka070(ka02.getAka070());
/* 289 */         dto.setAka061(ka02.getAka061());
/* 290 */         dto.setAka074(ka02.getAka074());
/* 291 */         dto.setEke003(ka02.getEke003());
/* 292 */         dto.setAkc226("");
/* 293 */         dto.setAka068(ka02.getAka068());
/* 294 */         dto.setAae030(DateUtil.dateToCompactString(new Date()));
/* 295 */         dto.setAae036(DateUtil.dateToString(new Date(), "yyyyMMdd HH:mm:ss"));
/*     */       }
/* 297 */       else if (dto.getAke001().length() <= 3) {
/* 298 */         String c = dto.getAke001().trim();
/* 299 */         Query query5 = sess.createQuery("from Ka05 a where a.eka007='" + c + "'");
/*     */         
/* 301 */         List<Ka05> Ka05Lst = query5.list();
/* 302 */         Ka05 ka05 = Ka05Lst.get(0);
/* 303 */         dto.setAke002(ka05.getAka110());
/* 304 */         dto.setAke001(String.valueOf(ka05.getEka007()));
/* 305 */         dto.setAae030(DateUtil.dateToCompactString(new Date()));
/* 306 */         dto.setAae036(DateUtil.dateToString(new Date(), "yyyyMMdd HH:mm:ss"));
/*     */       } 
/*     */     } 
/*     */     
/* 310 */     return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getaka120(String aka121) {
/* 315 */     HBSession sess = HBUtil.getHBSession();
/* 316 */     String aka120 = sess.createSQLQuery("select aaa103 from v_aa10 where aaa100='AKA035_CH' and aaa102='" + aka121 + "'").uniqueResult().toString();
/* 317 */     return aka120;
/*     */   }
/*     */   
/*     */   public String DateClac(String day) {
/* 321 */     SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
/* 322 */     String re = "";
/*     */     try {
/* 324 */       Date d = sdf.parse(day);
/* 325 */       re = sdf.format(new Date(d.getTime() - 86400000L));
/* 326 */     } catch (Exception e) {
/* 327 */       e.printStackTrace();
/*     */     } 
/* 329 */     return re;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalbenefitapplymgmt\bs\ChronicDiseaseRegSaveBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
