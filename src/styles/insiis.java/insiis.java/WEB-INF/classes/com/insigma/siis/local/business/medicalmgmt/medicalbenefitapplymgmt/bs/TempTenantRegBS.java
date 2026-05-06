/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.CheckRegDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.EgressregDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.HisPatientRelocatedDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.RetCodeDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc41;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc45;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc48;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.Calendar;
/*     */ import java.util.HashMap;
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
/*     */ public class TempTenantRegBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   private Long aaz308;
/*     */   private List<Kc41> kc41List;
/*     */   
/*     */   public void doSave(EgressregDTO eDTO) throws AppException {
/*  39 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  41 */     Kc41 kc41 = new Kc41();
/*  42 */     HashMap<Object, Object> tmp = new HashMap<Object, Object>();
/*     */     try {
/*  44 */       tmp = MedicalCommonBS.getQualification1(eDTO.getAac001(), DateUtil.stringToDate(eDTO.getAae030(), "yyyy-MM-dd"));
/*  45 */     } catch (Exception e) {
/*  46 */       throw (AppException)e;
/*     */     } 
/*  48 */     kc41.setAae140((String)tmp.get(Integer.valueOf(1)));
/*  49 */     kc41.setEae020((String)tmp.get(Integer.valueOf(2)));
/*  50 */     eDTO.setAae140(kc41.getAae140());
/*  51 */     eDTO.setEae020(kc41.getEae020());
/*  52 */     CopyIgnoreProperty.copy(eDTO, kc41);
/*  53 */     if (kc41.getAae031() == null) {
/*  54 */       kc41.setAae031(new Long(99999999L));
/*     */     }
/*  56 */     kc41.setAka083("34");
/*  57 */     kc41.setAaa027("330400");
/*     */     
/*  59 */     kc41.setAae127(new Long(DateUtil.dateToString(HBUtil.getSysdate(), "yyyyMMdd")));
/*  60 */     kc41.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  61 */     kc41.setAae036(HBUtil.getSysdate());
/*  62 */     kc41.setAae016("1");
/*  63 */     this.aaz308 = kc41.getAaz308();
/*  64 */     kc41.setAaz267(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ267"))));
/*  65 */     sess.save(kc41);
/*     */     
/*  67 */     Kc45 kc45 = new Kc45();
/*  68 */     CopyIgnoreProperty.copy(eDTO, kc45);
/*  69 */     kc45.setAaz071(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ071"))));
/*  70 */     kc45.setAaz267(kc41.getAaz267());
/*  71 */     kc45.setAaa130(eDTO.getAaa170());
/*     */     
/*  73 */     sess.save(kc45);
/*     */     
/*  75 */     for (int i = 0; i < 4; i++) {
/*  76 */       Kc48 kc48new = new Kc48();
/*  77 */       kc48new.setAaz071(kc45.getAaz071());
/*  78 */       kc48new.setAaz267(kc45.getAaz267());
/*  79 */       kc48new.setAac001(eDTO.getAac001());
/*  80 */       kc48new.setEkz005(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKZ005"))));
/*     */ 
/*     */       
/*     */       try {
/*  84 */         switch (i) {
/*     */           case 0:
/*  86 */             if (eDTO.getAkb021_1().equals("") || 
/*  87 */               eDTO.getAkb021_1().equals(null)) {
/*     */               break;
/*     */             }
/*  90 */             kc48new.setAkb021(eDTO.getAkb021_1());
/*     */             
/*  92 */             kc48new.setAaz107(Long.valueOf(Long.parseLong(eDTO.getAkb0201())));
/*     */ 
/*     */ 
/*     */           
/*     */           case 1:
/*  97 */             if (eDTO.getAkb021_2().equals("") || 
/*  98 */               eDTO.getAkb021_2().equals(null)) {
/*     */               break;
/*     */             }
/* 101 */             kc48new.setAkb021(eDTO.getAkb021_2());
/*     */             
/* 103 */             kc48new.setAaz107(Long.valueOf(Long.parseLong(eDTO.getAkb0202())));
/*     */ 
/*     */ 
/*     */           
/*     */           case 2:
/* 108 */             if (eDTO.getAkb021_3().equals("") || 
/* 109 */               eDTO.getAkb021_3().equals(null)) {
/*     */               break;
/*     */             }
/* 112 */             kc48new.setAkb021(eDTO.getAkb021_3());
/*     */             
/* 114 */             kc48new.setAaz107(Long.valueOf(Long.parseLong(eDTO.getAkb0203())));
/*     */ 
/*     */ 
/*     */           
/*     */           case 3:
/* 119 */             if (eDTO.getAkb021_4().equals("") || 
/* 120 */               eDTO.getAkb021_4().equals(null)) {
/*     */               break;
/*     */             }
/* 123 */             kc48new.setAkb021(eDTO.getAkb021_4());
/*     */             
/* 125 */             kc48new.setAaz107(Long.valueOf(Long.parseLong(eDTO.getAkb0204())));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           default:
/* 133 */             sess.save(kc48new);
/*     */             break;
/*     */         } 
/*     */       } catch (Exception e) {
/*     */         throw new AppException("璇烽€夋嫨瀹氱偣鏈烘瀯绫诲瀷 锛?);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   public void goBack(EgressregDTO eDTO) throws AppException {
/* 142 */     StringBuffer sql = new StringBuffer();
/* 143 */     Long nowDate = DateUtil.sysDateToNum();
/* 144 */     sql.append("from Kc41 a where a.aaz267 = " + eDTO.getAaz267());
/* 145 */     HBSession sess = HBUtil.getHBSession();
/* 146 */     Query query = sess.createQuery(sql.toString());
/* 147 */     List<?> queryList = query.list();
/* 148 */     if (queryList.size() == 0) {
/* 149 */       throw new AppException("鏃犲紓鍦板畨缃敵璇蜂簨浠?);
/*     */     }
/* 151 */     Kc41 kc41 = (Kc41)queryList.get(0);
/* 152 */     if (eDTO.getAae031() != null) {
/*     */ 
/*     */       
/* 155 */       kc41.setAae031(nowDate);
/*     */     } else {
/* 157 */       kc41.setAae031(nowDate);
/*     */     } 
/* 159 */     kc41.setAae016("2");
/* 160 */     kc41.setAae011(
/* 161 */         SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 162 */     kc41.setAae036(HBUtil.getSysdate());
/* 163 */     sess.update(kc41);
/*     */   }
/*     */   
/*     */   public void invalidRegister(Long aaz267) throws AppException {
/* 167 */     HBSession sess = HBUtil.getHBSession();
/* 168 */     Query query = sess
/* 169 */       .createQuery("from Kc41 a where a.aaz267=:aaz267");
/* 170 */     query.setLong("aaz267", aaz267.longValue());
/* 171 */     List<Kc41> kc41Lst = query.list();
/* 172 */     Kc41 kc41 = kc41Lst.get(0);
/*     */     
/* 174 */     kc41.setAae016("2");
/* 175 */     kc41.setAae011(
/* 176 */         SysUtil.getCacheCurrentUser().getUser().getUsername());
/*     */     
/* 178 */     kc41.setAae036(HBUtil.getSysdate());
/*     */     
/* 180 */     sess.update(kc41);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HisPatientRelocatedDTO getEgressregInfo(Long aac001) throws AppException {
/* 188 */     HisPatientRelocatedDTO dto = new HisPatientRelocatedDTO();
/*     */     try {
/* 190 */       MedicalCommonBS.getQualification1(aac001, HBUtil.getSysdate());
/* 191 */     } catch (Exception e) {
/* 192 */       if (e instanceof AppException) {
/* 193 */         dto.setFlag("-1");
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 200 */     StringBuffer sql = new StringBuffer();
/* 201 */     sql.append("from Kc41 a,Kc45 b where a.aka083='34' and a.aae140='20' and  a.aae016='1' and a.aac001 = " + aac001);
/* 202 */     sql.append("  and a.aaz267=b.aaz267 ");
/* 203 */     HBSession sess = HBUtil.getHBSession();
/* 204 */     Query query = sess.createQuery(sql.toString());
/* 205 */     List<?> queryList = query.list();
/*     */     
/* 207 */     if (queryList.size() != 0) {
/*     */ 
/*     */       
/* 210 */       for (int i = 0; i < queryList.size(); i++);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 215 */       dto.setHisPatientRelocatedList(queryList);
/*     */     } 
/*     */     
/* 218 */     return dto;
/*     */   }
/*     */   
/*     */   public RetCodeDTO checkEgressReg(CheckRegDTO chrDTO) throws AppException {
/* 222 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/* 225 */     String sql = new String();
/* 226 */     String sql1 = new String();
/* 227 */     String sql2 = new String();
/* 228 */     String sql3 = new String();
/* 229 */     if (chrDTO.getAaz267() != null && !chrDTO.getAaz267().equals(""))
/*     */     {
/*     */       
/* 232 */       sql = String.valueOf(sql) + " and a.aaz267<>" + chrDTO.getAaz267() + " ";
/*     */     }
/*     */     
/* 235 */     if (chrDTO.getAae031() == null || chrDTO.getAae031().equals("")) {
/* 236 */       chrDTO.setAae031("99999999");
/*     */     }
/*     */ 
/*     */     
/* 240 */     sql1 = " and a.aac001=" + chrDTO.getAac001() + sql;
/* 241 */     sql1 = String.valueOf(sql1) + " and a.aae031>= " + chrDTO.getAae030();
/* 242 */     sql1 = String.valueOf(sql1) + " and a.aae030<=" + chrDTO.getAae030();
/* 243 */     Query queryList1 = sess.createQuery("select count(*)from Kc41 a where a.aka083='34' and a.aae140='20' and a.aae016='1' " + sql1);
/* 244 */     long l = ((Long)queryList1.uniqueResult()).longValue();
/*     */     
/* 246 */     sql3 = " and a.aac001=" + chrDTO.getAac001() + sql;
/* 247 */     sql3 = String.valueOf(sql3) + " and a.aae031<= " + chrDTO.getAae031();
/* 248 */     sql3 = String.valueOf(sql3) + " and a.aae030>=" + chrDTO.getAae030();
/* 249 */     Query queryList3 = sess.createQuery("select count(*)from Kc41 a where a.aka083='34' and a.aae140='20' and a.aae016='1' " + sql3);
/* 250 */     l = ((Long)queryList3.uniqueResult()).longValue() + l;
/*     */     
/* 252 */     sql2 = " and a.aac001=" + chrDTO.getAac001() + sql;
/* 253 */     sql2 = String.valueOf(sql2) + " and a.aae031>=" + chrDTO.getAae031();
/* 254 */     sql2 = String.valueOf(sql2) + " and a.aae030<=" + chrDTO.getAae031();
/* 255 */     Query queryList2 = sess.createQuery("select count(*)from Kc41 a where a.aka083='34' and a.aae140='20' and a.aae016='1' " + sql2);
/* 256 */     long l1 = ((Long)queryList2.uniqueResult()).longValue() + l;
/* 257 */     RetCodeDTO dto = new RetCodeDTO();
/* 258 */     dto.setL1(Long.valueOf(l1));
/* 259 */     return dto;
/*     */   }
/*     */   
/*     */   public List getKc48(EgressregDTO edto) throws AppException {
/* 263 */     StringBuffer sql = new StringBuffer();
/* 264 */     sql.append("from Kc48 a where a.aaz267 = " + edto.getAaz267());
/* 265 */     HBSession sess = HBUtil.getHBSession();
/* 266 */     Query query = sess.createQuery(sql.toString());
/* 267 */     List<?> queryList = query.list();
/* 268 */     if (queryList.size() == 0) {
/* 269 */       throw new AppException("鏃犲紓鍦板畨缃敵璇峰尰闄C48");
/*     */     }
/* 271 */     return queryList;
/*     */   }
/*     */   public String getEffectAae030(String aae030) throws AppException {
/* 274 */     Calendar cal = Calendar.getInstance();
/* 275 */     cal.setTime(DateUtil.stringToDate(aae030, "yyyy-MM-dd"));
/* 276 */     cal.add(2, 3);
/*     */ 
/*     */     
/* 279 */     cal.getTime();
/*     */     
/* 281 */     String s = DateUtil.dateToString(cal.getTime(), "yyyy-MM-dd");
/* 282 */     return s;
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
/*     */   public void load(Long aaz308) throws AppException {
/* 297 */     Query query = HBUtil.getHBSession().createQuery("from Kc41 a where a.aaz308=:aaz308");
/* 298 */     query.setLong("aaz308", aaz308.longValue());
/* 299 */     this.kc41List = query.list();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 311 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalbenefitapplymgmt\bs\TempTenantRegBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
