/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.CheckRegDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.EgDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.FamilyBedRegDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.RetCodeDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc41;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc46;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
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
/*     */ public class FamilyBedRegBS
/*     */   extends BSSupport
/*     */ {
/*     */   private Long aaz308;
/*     */   private List<Kc41> kc41List;
/*     */   
/*     */   public EgDTO isTheBody(Long aac001) throws AppException {
/*  38 */     EgDTO dto = new EgDTO();
/*     */     try {
/*  40 */       MedicalCommonBS.getQualification1(aac001, HBUtil.getSysdate());
/*  41 */     } catch (Exception e) {
/*  42 */       if (e instanceof AppException) {
/*  43 */         dto.setFlag(-1);
/*     */       }
/*     */     } 
/*  46 */     HBSession sess = HBUtil.getHBSession();
/*  47 */     List<?> kc41List = sess.createQuery("from Kc41 a, Kc46 b,Kb01 c,Sysuser s where c.aaz107=b.aaz107 and a.aae140='20' and a.aka083 = '41'  and a.aaz267 = b.aaz267 and a.aae016='1' and a.aac001 =" + 
/*  48 */         aac001 + " and b.aac001=" + aac001 + " and s.username(+)=a.aae011").list();
/*  49 */     if (kc41List.isEmpty()) {
/*  50 */       dto.setFlag2(-1);
/*     */     }
/*  52 */     dto.setKc20List(kc41List);
/*  53 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveInfo1(FamilyBedRegDTO fbrDTO) throws NumberFormatException, AppException {
/*  60 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/*  63 */     Kc41 kc41 = new Kc41();
/*  64 */     CopyIgnoreProperty.copy(fbrDTO, kc41);
/*  65 */     if (kc41.getAae031() == null) {
/*  66 */       kc41.setAae031(new Long(99999999L));
/*     */     }
/*  68 */     kc41.setAka083("41");
/*  69 */     kc41.setAka084("0");
/*  70 */     HashMap<Object, Object> tmp = new HashMap<Object, Object>();
/*     */     try {
/*  72 */       tmp = MedicalCommonBS.getQualification1(fbrDTO.getAac001(), DateUtil.stringToDate(fbrDTO.getAae030(), "yyyy-MM-dd"));
/*  73 */     } catch (Exception e) {
/*  74 */       e.printStackTrace();
/*     */     } 
/*  76 */     kc41.setAae140((String)tmp.get(Integer.valueOf(1)));
/*  77 */     kc41.setEae020((String)tmp.get(Integer.valueOf(2)));
/*  78 */     kc41.setAae127(DateUtil.sysDateToNum());
/*  79 */     kc41.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  80 */     kc41.setAae036(HBUtil.getSysdate());
/*  81 */     if (fbrDTO.getAaz267() != null) {
/*  82 */       kc41.setAae016("4");
/*     */     } else {
/*  84 */       kc41.setAae016("0");
/*     */     } 
/*  86 */     kc41.setAae030(DateUtil.strDateToNum(fbrDTO.getAae030()));
/*  87 */     this.aaz308 = kc41.getAaz308();
/*  88 */     kc41.setAaz267(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ267"))));
/*  89 */     kc41.setAaa027("330400");
/*     */     
/*  91 */     sess.save(kc41);
/*     */     
/*  93 */     Kc46 kc46 = new Kc46();
/*  94 */     CopyIgnoreProperty.copy(fbrDTO, kc46);
/*  95 */     kc46.setAaz267(kc41.getAaz267());
/*  96 */     kc46.setAae140(kc41.getAae140());
/*     */ 
/*     */     
/*  99 */     sess.save(kc46);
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
/*     */   public void goBack(FamilyBedRegDTO fbrDTO) throws AppException {
/* 112 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 114 */     Query query = sess.createQuery("from Kc41 a where a.aae016='1' and a.aaz267=:aaz267");
/* 115 */     query.setLong("aaz267", fbrDTO.getAaz267().longValue());
/* 116 */     List<Kc41> kc41Lst = query.list();
/* 117 */     Kc41 kc41 = kc41Lst.get(0);
/* 118 */     kc41.setAae016("2");
/* 119 */     kc41.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 120 */     kc41.setAae036(HBUtil.getSysdate());
/* 121 */     sess.update(kc41);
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
/*     */   public void goBack1(FamilyBedRegDTO fbrDTO) throws AppException {
/* 133 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 135 */     Query query = sess.createQuery("from Kc41 a where a.aae016='1' and a.aaz267=:aaz267");
/* 136 */     query.setLong("aaz267", fbrDTO.getAaz267().longValue());
/* 137 */     List<Kc41> kc41Lst = query.list();
/* 138 */     Kc41 kc41 = kc41Lst.get(0);
/* 139 */     kc41.setAae016("5");
/* 140 */     kc41.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 141 */     kc41.setAae036(HBUtil.getSysdate());
/* 142 */     sess.update(kc41);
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
/*     */   public void goBack2(FamilyBedRegDTO fbrDTO) throws AppException {
/* 154 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 156 */     Query query = sess.createQuery("from Kc41 a where a.aae016='1' and a.aaz267=:aaz267");
/* 157 */     query.setLong("aaz267", fbrDTO.getAaz267().longValue());
/* 158 */     List<Kc41> kc41Lst = query.list();
/* 159 */     Kc41 kc41 = kc41Lst.get(0);
/* 160 */     kc41.setAae016("6");
/* 161 */     kc41.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 162 */     kc41.setAae036(HBUtil.getSysdate());
/* 163 */     sess.update(kc41);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public RetCodeDTO checkFamBedRelReg(CheckRegDTO chrDTO) throws AppException {
/* 169 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/* 172 */     String sql = new String();
/* 173 */     String sql1 = new String();
/* 174 */     String sql2 = new String();
/* 175 */     String sql3 = new String();
/* 176 */     if (chrDTO.getAaz267() != null && !chrDTO.getAaz267().equals(""))
/*     */     {
/* 178 */       sql = String.valueOf(sql) + " and a.aaz267<>" + chrDTO.getAaz267() + " ";
/*     */     }
/* 180 */     if (chrDTO.getAae031() == null || chrDTO.getAae031().equals("")) {
/* 181 */       chrDTO.setAae031("99999999");
/*     */     }
/*     */     
/* 184 */     sql1 = " and a.aac001=" + chrDTO.getAac001() + sql;
/* 185 */     sql1 = String.valueOf(sql1) + " and a.aae031>= " + chrDTO.getAae030();
/* 186 */     sql1 = String.valueOf(sql1) + " and a.aae030<=" + chrDTO.getAae030();
/* 187 */     Query queryList1 = sess.createQuery("select count(*)from Kc41 a where a.aka083='41' and a.aae140='20' and a.aae016='1' " + sql1);
/* 188 */     long l = ((Long)queryList1.uniqueResult()).longValue();
/*     */     
/* 190 */     sql3 = " and a.aac001=" + chrDTO.getAac001() + sql;
/* 191 */     sql3 = String.valueOf(sql3) + " and a.aae031<= " + chrDTO.getAae031();
/* 192 */     sql3 = String.valueOf(sql3) + " and a.aae030>=" + chrDTO.getAae030();
/* 193 */     Query queryList3 = sess.createQuery("select count(*)from Kc41 a where a.aka083='41' and a.aae140='20' and a.aae016='1' " + sql3);
/* 194 */     l = ((Long)queryList3.uniqueResult()).longValue() + l;
/*     */     
/* 196 */     sql2 = " and a.aac001=" + chrDTO.getAac001() + sql;
/* 197 */     sql2 = String.valueOf(sql2) + " and a.aae031>=" + chrDTO.getAae031();
/* 198 */     sql2 = String.valueOf(sql2) + " and a.aae030<=" + chrDTO.getAae031();
/* 199 */     Query queryList2 = sess.createQuery("select count(*)from Kc41 a where a.aka083='41'  and a.aae140='20' and a.aae016='1' " + sql2);
/* 200 */     long l1 = ((Long)queryList2.uniqueResult()).longValue() + l;
/* 201 */     RetCodeDTO dto = new RetCodeDTO();
/* 202 */     dto.setL1(Long.valueOf(l1));
/* 203 */     return dto;
/*     */   }
/*     */   
/*     */   public FamilyBedRegDTO getFamilyBedRegInfo(Long aac001) throws AppException {
/* 207 */     HBSession sess = HBUtil.getHBSession();
/* 208 */     FamilyBedRegDTO fbrDTO = new FamilyBedRegDTO();
/* 209 */     String hql = "from Kc41 a, Kc46 b,Kb01 c,Sysuser s ,Ac01 d where c.aaz107=b.aaz107 and a.aae140='20' and a.aka083 = '41'  and a.aaz267 = b.aaz267 and a.aae016='0' and a.aac001 =" + 
/* 210 */       aac001 + " and b.aac001=" + aac001 + " and s.username(+)=a.aae011" + " and d.aac001" + aac001;
/* 211 */     if (aac001.longValue() != -1L) {
/* 212 */       String hql1 = "from Kc41 a, Kc46 b,Kb01 c,Sysuser s Ac01 d  where c.aaz107=b.aaz107 and a.aae140='20' and a.aka083 = '41'  and a.aaz267 = b.aaz267 and a.aae016 in(0,4,5) and a.aac001 =" + 
/* 213 */         aac001 + " and b.aac001=" + aac001 + " and s.username(+)=a.aae011" + " and d.aac001=a.aac001";
/* 214 */       List<?> fbrlist = sess.createQuery(hql1).list();
/* 215 */       fbrDTO.setFBRlist(fbrlist);
/* 216 */     } else if (aac001.longValue() == -1L) {
/* 217 */       String hql2 = "from Kc41 a, Kc46 b,Kb01 c,Sysuser s ,Ac01 d where c.aaz107=b.aaz107 and a.aae140='20' and a.aka083 = '41'  and a.aaz267 = b.aaz267 and a.aae016 in(0,4,5)  and s.username(+)=a.aae011 and d.aac001=a.aac001";
/*     */       
/* 219 */       List<?> fbrlist = sess.createQuery(hql2).list();
/* 220 */       fbrDTO.setFBRlist(fbrlist);
/*     */     } 
/*     */     
/* 223 */     return fbrDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(FamilyBedRegDTO fbrDTO) throws Exception {
/* 234 */     HBSession sess = HBUtil.getHBSession();
/* 235 */     JSONArray jList = JSONArray.fromObject(fbrDTO.getGrid1Data());
/*     */ 
/*     */     
/* 238 */     for (int i = 0; i < jList.size(); i++) {
/* 239 */       JSONObject jo = jList.getJSONObject(i);
/* 240 */       Kc41 kc41 = new Kc41();
/* 241 */       String eae024 = "0";
/* 242 */       String eae025 = "I";
/* 243 */       kc41 = (Kc41)sess.load(Kc41.class, 
/* 244 */           Long.valueOf(jList.getJSONObject(i).getLong("aaz308")));
/* 245 */       if (!jo.get("check").equals("") && jo.getBoolean("check"))
/* 246 */         if (fbrDTO.getTotal().equals("1")) {
/* 247 */           if (kc41.getAae016().equals("4")) {
/* 248 */             eae024 = "1";
/* 249 */             eae025 = "U";
/* 250 */             kc41.setAae016("1");
/* 251 */             sess.update(kc41);
/* 252 */             Long aac001 = fbrDTO.getAac001();
/* 253 */             String hql1 = "from Kc41 a where a.aae016 ='6' and a.aac001 =" + aac001;
/* 254 */             Kc41 kc41old = (Kc41)sess.createQuery(hql1).uniqueResult();
/* 255 */             kc41old.setAae016("2");
/* 256 */             sess.update(kc41old);
/* 257 */           } else if (kc41.getAae016().equals("0")) {
/* 258 */             kc41.setAae016("1");
/* 259 */             sess.update(kc41);
/* 260 */           } else if (kc41.getAae016().equals("5")) {
/* 261 */             eae024 = "2";
/* 262 */             eae025 = "D";
/* 263 */             kc41.setAae016("2");
/* 264 */             sess.update(kc41);
/*     */           } 
/* 266 */           YgBS bs = new YgBS();
/* 267 */           YgDTO ygdto = new YgDTO();
/* 268 */           ygdto.setAaa121("K10077");
/* 269 */           ygdto.setAac001(kc41.getAac001().toString());
/* 270 */           ygdto.setEae024(eae024);
/* 271 */           ygdto.setFunctionid("F90B5CF0CB242B6D2FC005FE748E2771");
/* 272 */           ygdto.setFromdata("0");
/* 273 */           ygdto.setSyncStatus(eae025);
/* 274 */           ygdto.setSystemid("005");
/* 275 */           bs.banli(ygdto);
/* 276 */         } else if (fbrDTO.getTotal().equals("2")) {
/* 277 */           if (kc41.getAae016().equals("4")) {
/* 278 */             eae024 = "1";
/* 279 */             eae025 = "U";
/* 280 */             kc41.setAae016("2");
/* 281 */             sess.update(kc41);
/* 282 */             Long aac001 = fbrDTO.getAac001();
/* 283 */             String hql1 = "from Kc41 a where a.aae016 ='6' and a.aac001 =" + aac001;
/* 284 */             Kc41 kc41old = (Kc41)sess.createQuery(hql1).uniqueResult();
/* 285 */             kc41old.setAae016("1");
/* 286 */             sess.update(kc41old);
/* 287 */           } else if (kc41.getAae016().equals("0")) {
/* 288 */             kc41.setAae016("2");
/* 289 */             sess.update(kc41);
/* 290 */           } else if (kc41.getAae016().equals("5")) {
/* 291 */             eae024 = "2";
/* 292 */             eae025 = "D";
/* 293 */             kc41.setAae016("1");
/* 294 */             sess.update(kc41);
/*     */           } 
/* 296 */           YgBS bs = new YgBS();
/* 297 */           YgDTO ygdto = new YgDTO();
/* 298 */           ygdto.setAaa121("K10077");
/* 299 */           ygdto.setAac001(kc41.getAac001().toString());
/* 300 */           ygdto.setEae024(eae024);
/* 301 */           ygdto.setFunctionid("F90B5CF0CB242B6D2FC005FE748E2771");
/* 302 */           ygdto.setFromdata("0");
/* 303 */           ygdto.setSyncStatus(eae025);
/* 304 */           ygdto.setSystemid("005");
/* 305 */           bs.banli(ygdto);
/*     */         }  
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalbenefitapplymgmt\bs\FamilyBedRegBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
