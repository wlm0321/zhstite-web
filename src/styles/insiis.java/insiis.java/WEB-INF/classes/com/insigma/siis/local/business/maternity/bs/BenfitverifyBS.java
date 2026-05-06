/*     */ package WEB.com.insigma.siis.local.business.maternity.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.maternity.bs.BenefitverifilyDTO;
/*     */ import com.insigma.siis.local.business.maternity.bs.BenefitverifyDTO;
/*     */ import com.insigma.siis.local.business.maternity.entity.Ma01;
/*     */ import com.insigma.siis.local.business.maternity.entity.Mc02;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kc29;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class BenfitverifyBS
/*     */   implements IEvent
/*     */ {
/*     */   private List<BenefitverifyDTO> item;
/*     */   private BenefitverifilyDTO benefitverifilyDTO;
/*     */   
/*     */   public BenefitverifilyDTO getBenefitverifilyDTO() {
/*  36 */     return this.benefitverifilyDTO;
/*     */   }
/*     */   
/*     */   public void setBenefitverifilyDTO(BenefitverifilyDTO benefitverifilyDTO) {
/*  40 */     this.benefitverifilyDTO = benefitverifilyDTO;
/*     */   }
/*     */   
/*     */   public List<BenefitverifyDTO> getItem() {
/*  44 */     return this.item;
/*     */   }
/*     */   
/*     */   public void setItem(List<BenefitverifyDTO> item) {
/*  48 */     this.item = item;
/*     */   }
/*     */   
/*     */   public List<BenefitverifyDTO> select() throws AppException {
/*  52 */     HBSession sess = HBUtil.getHBSession();
/*  53 */     CommonQueryBS query = new CommonQueryBS();
/*  54 */     query.setConnection(sess.connection());
/*  55 */     query.setQuerySQL("select c.aac001,c.eac001,c.aac003,c.aae135,a.akc021,b.akc196,b.amc028,a.aka130,a.elc007,b.amc020,a.aaz217,a.aaz218,a.aaz159,a.aaz001 from kc25 a,kc29 b,ac01 c where a.aac001=c.aac001 and a.aka130='52' and a.akc021='70' and a.eae020='40' and a.aaz218=b.aaz218 and a.aaz217=b.aaz217 and b.eaz002 not in (Select d.eaz002 from kc29 d where d.eaz002='1')");
/*  56 */     Vector<?> vector = query.query();
/*  57 */     Iterator<?> iterator = vector.iterator();
/*  58 */     List<BenefitverifyDTO> list = new ArrayList<BenefitverifyDTO>();
/*  59 */     while (iterator.hasNext()) {
/*  60 */       HashMap obj = (HashMap)iterator.next();
/*  61 */       BenefitverifyDTO dto = new BenefitverifyDTO();
/*  62 */       CopyIgnoreProperty.copyHashMap(obj, dto);
/*  63 */       if (dto.getAkc196() == null || dto.getAkc196().equals(""))
/*  64 */         throw new AppException("濮撳悕锛? + dto.getAac003() + " 韬唤璇佸彿鐮?" + dto.getAae135() + "鐢熻偛鍖荤枟绫诲埆涓虹┖ 璇锋牳瀵?); 
/*  65 */       if (dto.getAkc196().equals("0201") || dto.getAkc196().equals("0202") || dto.getAkc196().equals("0207")) {
/*  66 */         dto.setAmc026("0101");
/*  67 */       } else if (dto.getAkc196() == "0203") {
/*  68 */         dto.setAmc026("0102");
/*  69 */       } else if (dto.getAkc196() == "0204") {
/*  70 */         dto.setAmc026("0103");
/*  71 */       } else if (dto.getAkc196() == "0205") {
/*  72 */         dto.setAmc026("0105");
/*  73 */       } else if (dto.getAkc196() == "0206") {
/*  74 */         dto.setAmc026("0106");
/*     */       } else {
/*  76 */         throw new AppException("濮撳悕锛? + dto.getAac003() + " 韬唤璇佸彿鐮?" + dto.getAae135() + "鐢熻偛鍖荤枟绫诲埆涓虹┖ 璇锋牳瀵?);
/*     */       } 
/*     */       
/*  79 */       if (dto.getAmc028().longValue() > 1L)
/*     */       {
/*  81 */         dto.setAmc026("0104");
/*     */       }
/*  83 */       list.add(dto);
/*     */     } 
/*  85 */     return list;
/*     */   }
/*     */   
/*     */   public List<BenefitverifyDTO> BenfitverifyQuery(BenefitverifilyDTO bfDTO) throws AppException {
/*  89 */     HBSession sess = HBUtil.getHBSession();
/*  90 */     List<BenefitverifyDTO> list = new ArrayList<BenefitverifyDTO>();
/*  91 */     String sql = new String();
/*  92 */     if (!bfDTO.getEac001().equals("")) {
/*  93 */       sql = String.valueOf(sql) + " and c.eac001='" + bfDTO.getEac001().toString() + "'";
/*     */     }
/*  95 */     if (!bfDTO.getAac003().equals("")) {
/*  96 */       sql = String.valueOf(sql) + " and c.aac003='" + bfDTO.getAac003().toString() + "'";
/*     */     }
/*  98 */     if (!bfDTO.getAae135().equals("")) {
/*  99 */       sql = String.valueOf(sql) + " and c.aae135='" + bfDTO.getAae135().toString() + "'";
/*     */     }
/* 101 */     if (!bfDTO.getAke010_str().equals("")) {
/* 102 */       sql = String.valueOf(sql) + " and a.ake010>=" + DateUtil.strDateToNum(bfDTO.getAke010_str()).toString();
/*     */     }
/* 104 */     if (!bfDTO.getAke010_end().equals("")) {
/* 105 */       sql = String.valueOf(sql) + " and a.ake010<=" + DateUtil.strDateToNum(bfDTO.getAke010_end()).toString();
/*     */     }
/* 107 */     CommonQueryBS query = new CommonQueryBS();
/* 108 */     query.setConnection(sess.connection());
/* 109 */     sql = "select c.aac001,c.eac001,c.aac003,c.aae135,a.akc021,b.akc196,b.amc028,a.aka130,a.elc007,b.amc020,a.aaz217,a.aaz218,a.aaz159,a.aaz001 from kc25 a,kc29 b,ac01 c where a.aac001=c.aac001" + sql + " and a.aka130='52' and a.akc021='70' and a.eae020='40' and a.aaz218=b.aaz218 and a.aaz217=b.aaz217 and b.eaz002 not in (Select d.eaz002 from kc29 d where d.eaz002='1')";
/* 110 */     query.setQuerySQL(sql);
/* 111 */     Vector<?> vector = query.query();
/* 112 */     Iterator<?> iterator = vector.iterator();
/* 113 */     while (iterator.hasNext()) {
/* 114 */       HashMap obj = (HashMap)iterator.next();
/* 115 */       BenefitverifyDTO dto = new BenefitverifyDTO();
/* 116 */       CopyIgnoreProperty.copyHashMap(obj, dto);
/* 117 */       System.out.println(dto.getAmc028());
/*     */       
/* 119 */       System.out.println(dto.getAkc196());
/* 120 */       if (dto.getAkc196() == null || dto.getAkc196().equals("")) {
/* 121 */         throw new AppException("濮撳悕锛? + dto.getAac003() + " 韬唤璇佸彿鐮?" + dto.getAae135() + "鐢熻偛鍖荤枟绫诲埆涓虹┖ 璇锋牳瀵?);
/*     */       }
/* 123 */       if (dto.getAkc196().equals("0201") || dto.getAkc196().equals("0202") || dto.getAkc196().equals("0207")) {
/*     */         
/* 125 */         if (dto.getAmc028().longValue() <= 1L) {
/* 126 */           dto.setAmc026("0101");
/*     */         } else {
/* 128 */           dto.setAmc026("0104");
/*     */         } 
/* 130 */       } else if (dto.getAkc196() == "0203") {
/*     */         
/* 132 */         if (dto.getAmc028().longValue() <= 1L) {
/* 133 */           dto.setAmc026("0102");
/*     */         } else {
/* 135 */           dto.setAmc026("0104");
/*     */         } 
/* 137 */       } else if (dto.getAkc196() == "0204") {
/*     */         
/* 139 */         if (dto.getAmc028().longValue() <= 1L) {
/* 140 */           dto.setAmc026("0103");
/*     */         } else {
/* 142 */           dto.setAmc026("0104");
/*     */         } 
/* 144 */       } else if (dto.getAkc196() == "0205") {
/*     */         
/* 146 */         if (dto.getAmc028().longValue() <= 1L) {
/* 147 */           dto.setAmc026("0105");
/*     */         } else {
/* 149 */           dto.setAmc026("0104");
/*     */         } 
/* 151 */       } else if (dto.getAkc196() == "0206") {
/* 152 */         if (dto.getAmc028().longValue() <= 1L) {
/* 153 */           dto.setAmc026("0106");
/*     */         } else {
/* 155 */           dto.setAmc026("0104");
/*     */         } 
/*     */       } else {
/* 158 */         throw new AppException("濮撳悕锛? + dto.getAac003() + " 韬唤璇佸彿鐮?" + dto.getAae135() + "鐢熻偛鍖荤枟绫诲埆涓虹┖ 璇锋牳瀵?);
/*     */       } 
/*     */ 
/*     */       
/* 162 */       list.add(dto);
/*     */     } 
/* 164 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<BenefitverifyDTO> count1() throws AppException {
/* 173 */     List<BenefitverifyDTO> list = new ArrayList<BenefitverifyDTO>();
/* 174 */     for (int i = 0; i < this.item.size(); i++) {
/* 175 */       BenefitverifyDTO dto1 = this.item.get(i);
/*     */       
/* 177 */       Long amc028 = dto1.getAmc028();
/* 178 */       String amc020 = dto1.getAmc020();
/* 179 */       Long aac001 = dto1.getAac001();
/* 180 */       String amc026 = dto1.getAmc026();
/* 181 */       Double sum = Double.valueOf(0.0D);
/* 182 */       int lastMonth = DateUtil.addMonths(DateUtil.getYM(amc020).intValue(), -1);
/*     */       
/* 184 */       Long aae003 = new Long(lastMonth);
/*     */       
/* 186 */       PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/* 187 */       Double salary = Double.valueOf(personnelCollectBS.getSomePayFee(aac001, aae003));
/* 188 */       dto1.setEmc001(salary);
/* 189 */       String eae012 = DateUtil.dateToCompactString(DateUtil.addMonths(DateUtil.parseDate(amc020), -1));
/* 190 */       String eae012Num = eae012.substring(4, 6);
/* 191 */       HBSession sess = HBUtil.getHBSession();
/* 192 */       String queryString = "from Ma01 where amc026=:amc026 and (amc028=:amc028 or amc028 is null) and aae041<=:maternityTime and (:maternityTime<=aae042 or aae042 is null)and eae012 like '%" + eae012Num + "%'";
/* 193 */       Query query = sess.createQuery(queryString);
/* 194 */       query.setString("amc026", amc026);
/* 195 */       query.setLong("amc028", amc028.longValue());
/* 196 */       query.setLong("maternityTime", aae003.longValue());
/* 197 */       List<Ma01> list1 = query.list();
/* 198 */       if (list1.size() <= 0) {
/* 199 */         throw new AppException("娌℃湁绗﹀悎鏉′欢鐨勫緟閬囦俊鎭紒");
/*     */       }
/* 201 */       for (int j = 0; j < list1.size(); j++) {
/* 202 */         Ma01 ma01 = list1.get(j);
/* 203 */         sum = Double.valueOf(Arith.round(Arith.mul(ma01.getEae010().doubleValue(), salary.doubleValue()), 2));
/* 204 */         dto1.setEac046(sum);
/*     */       } 
/*     */     } 
/* 207 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 212 */     JSONArray jList = JSONArray.fromObject(this.benefitverifilyDTO.getGrid1Data());
/* 213 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 215 */     SysCal syscal = new SysCal();
/* 216 */     Long aaz002 = BusinessLogBS.initializeBusLog("M10002", "2");
/* 217 */     for (int i = 0; i < jList.size(); i++) {
/* 218 */       JSONObject jObj = jList.getJSONObject(i);
/* 219 */       Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "MC02");
/* 220 */       Long aae002 = syscal.getPyym();
/* 221 */       Mc02 mc02 = new Mc02();
/* 222 */       mc02.setAac001(Long.valueOf(jObj.getLong("aac001")));
/* 223 */       mc02.setAae002(aae002);
/* 224 */       mc02.setAaz001(Long.valueOf(jObj.getLong("aaz001")));
/* 225 */       mc02.setAaz002(aaz002);
/* 226 */       mc02.setAaz159(Long.valueOf(jObj.getLong("aaz159")));
/* 227 */       mc02.setAaz217(Long.valueOf(jObj.getLong("aaz217")));
/* 228 */       mc02.setAaz308(aaz308);
/* 229 */       mc02.setAka107("1");
/* 230 */       mc02.setAmc020(DateUtil.compactStringToDate(jObj.getString("amc020")));
/* 231 */       mc02.setAmc024(jObj.getString("akc196"));
/* 232 */       mc02.setAmc026(jObj.getString("amc026"));
/* 233 */       mc02.setAmc027(jObj.getString("amc027"));
/* 234 */       mc02.setAmc028(Long.valueOf(jObj.getLong("amc028")));
/* 235 */       mc02.setEac046(Double.valueOf(jObj.getDouble("eac046")));
/* 236 */       mc02.setEmc001(Double.valueOf(jObj.getDouble("emc001")));
/* 237 */       sess.save(mc02);
/* 238 */       sess.flush();
/* 239 */       boolean checked = jObj.getBoolean("check");
/* 240 */       String queryString = "from Kc29 a where a.aaz217=" + jObj.getLong("aaz217") + " and a.aaz218=" + jObj.getLong("aaz218") + " and a.aac001=" + jObj.getLong("aac001");
/* 241 */       Query query = sess.createQuery(queryString);
/* 242 */       List<Kc29> kc29List = query.list();
/* 243 */       for (int j = 0; j < kc29List.size(); j++) {
/* 244 */         Kc29 kc29 = kc29List.get(j);
/* 245 */         kc29.setEaz003(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 246 */         kc29.setEaz004(HBUtil.getSysdate());
/* 247 */         kc29.setEaz002("1");
/* 248 */         sess.update(kc29);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 253 */     return aaz002;
/*     */   }
/*     */   
/*     */   public void audit() throws AppException {}
/*     */   
/*     */   public void load(Long aaz308) throws AppException {}
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\maternity\bs\BenfitverifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
