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
/*     */ public class EgressregBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   private Long aaz308;
/*     */   private List<Kc41> kc41List;
/*     */   
/*     */   public void doSave(EgressregDTO eDTO) throws AppException {
/*  38 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  40 */     Kc41 kc41 = new Kc41();
/*  41 */     HashMap<Object, Object> tmp = new HashMap<Object, Object>();
/*     */     try {
/*  43 */       tmp = MedicalCommonBS.getQualification1(eDTO.getAac001(), DateUtil.stringToDate(eDTO.getAae030(), "yyyy-MM-dd"));
/*  44 */     } catch (Exception e) {
/*  45 */       throw (AppException)e;
/*     */     } 
/*  47 */     kc41.setAae140((String)tmp.get(Integer.valueOf(1)));
/*  48 */     kc41.setEae020((String)tmp.get(Integer.valueOf(2)));
/*  49 */     eDTO.setAae140(kc41.getAae140());
/*  50 */     eDTO.setEae020(kc41.getEae020());
/*  51 */     CopyIgnoreProperty.copy(eDTO, kc41);
/*  52 */     if (kc41.getAae031() == null) {
/*  53 */       kc41.setAae031(new Long(99999999L));
/*     */     }
/*  55 */     kc41.setAka083("34");
/*  56 */     kc41.setAaa027("330400");
/*     */     
/*  58 */     kc41.setAae127(new Long(DateUtil.dateToString(HBUtil.getSysdate(), "yyyyMMdd")));
/*  59 */     kc41.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  60 */     kc41.setAae036(HBUtil.getSysdate());
/*  61 */     kc41.setAae016("1");
/*  62 */     this.aaz308 = kc41.getAaz308();
/*  63 */     kc41.setAaz267(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ267"))));
/*  64 */     sess.save(kc41);
/*     */     
/*  66 */     Kc45 kc45 = new Kc45();
/*  67 */     CopyIgnoreProperty.copy(eDTO, kc45);
/*  68 */     kc45.setAaz071(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ071"))));
/*  69 */     kc45.setAaz267(kc41.getAaz267());
/*  70 */     kc45.setAaa130(eDTO.getAaa170());
/*     */     
/*  72 */     sess.save(kc45);
/*     */     
/*  74 */     for (int i = 0; i < 4; i++) {
/*  75 */       Kc48 kc48new = new Kc48();
/*  76 */       kc48new.setAaz071(kc45.getAaz071());
/*  77 */       kc48new.setAaz267(kc45.getAaz267());
/*  78 */       kc48new.setAac001(eDTO.getAac001());
/*  79 */       kc48new.setEkz005(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKZ005"))));
/*     */ 
/*     */       
/*     */       try {
/*  83 */         switch (i) {
/*     */           case 0:
/*  85 */             if (eDTO.getAkb021_1().equals("") || 
/*  86 */               eDTO.getAkb021_1().equals(null)) {
/*     */               break;
/*     */             }
/*  89 */             kc48new.setAkb021(eDTO.getAkb021_1());
/*     */             
/*  91 */             kc48new.setAaz107(Long.valueOf(Long.parseLong(eDTO.getAkb0201())));
/*     */ 
/*     */ 
/*     */           
/*     */           case 1:
/*  96 */             if (eDTO.getAkb021_2().equals("") || 
/*  97 */               eDTO.getAkb021_2().equals(null)) {
/*     */               break;
/*     */             }
/* 100 */             kc48new.setAkb021(eDTO.getAkb021_2());
/*     */             
/* 102 */             kc48new.setAaz107(Long.valueOf(Long.parseLong(eDTO.getAkb0202())));
/*     */ 
/*     */ 
/*     */           
/*     */           case 2:
/* 107 */             if (eDTO.getAkb021_3().equals("") || 
/* 108 */               eDTO.getAkb021_3().equals(null)) {
/*     */               break;
/*     */             }
/* 111 */             kc48new.setAkb021(eDTO.getAkb021_3());
/*     */             
/* 113 */             kc48new.setAaz107(Long.valueOf(Long.parseLong(eDTO.getAkb0203())));
/*     */ 
/*     */ 
/*     */           
/*     */           case 3:
/* 118 */             if (eDTO.getAkb021_4().equals("") || 
/* 119 */               eDTO.getAkb021_4().equals(null)) {
/*     */               break;
/*     */             }
/* 122 */             kc48new.setAkb021(eDTO.getAkb021_4());
/*     */             
/* 124 */             kc48new.setAaz107(Long.valueOf(Long.parseLong(eDTO.getAkb0204())));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           default:
/* 132 */             sess.save(kc48new);
/*     */             break;
/*     */         } 
/*     */       } catch (Exception e) {
/*     */         throw new AppException("璇烽€夋嫨瀹氱偣鏈烘瀯绫诲瀷 锛?);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   public void goBack(EgressregDTO eDTO) throws AppException {
/* 141 */     StringBuffer sql = new StringBuffer();
/* 142 */     Long nowDate = DateUtil.sysDateToNum();
/* 143 */     sql.append("from Kc41 a where a.aaz267 = " + eDTO.getAaz267());
/* 144 */     HBSession sess = HBUtil.getHBSession();
/* 145 */     Query query = sess.createQuery(sql.toString());
/* 146 */     List<?> queryList = query.list();
/* 147 */     if (queryList.size() == 0) {
/* 148 */       throw new AppException("鏃犲紓鍦板畨缃敵璇蜂簨浠?);
/*     */     }
/* 150 */     Kc41 kc41 = (Kc41)queryList.get(0);
/* 151 */     if (eDTO.getAae031() != null) {
/*     */ 
/*     */       
/* 154 */       kc41.setAae031(nowDate);
/*     */     } else {
/* 156 */       kc41.setAae031(nowDate);
/*     */     } 
/* 158 */     kc41.setAae016("2");
/* 159 */     kc41.setAae011(
/* 160 */         SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 161 */     kc41.setAae036(HBUtil.getSysdate());
/* 162 */     sess.update(kc41);
/*     */   }
/*     */   
/*     */   public void invalidRegister(Long aaz267) throws AppException {
/* 166 */     HBSession sess = HBUtil.getHBSession();
/* 167 */     Query query = sess
/* 168 */       .createQuery("from Kc41 a where a.aaz267=:aaz267");
/* 169 */     query.setLong("aaz267", aaz267.longValue());
/* 170 */     List<Kc41> kc41Lst = query.list();
/* 171 */     Kc41 kc41 = kc41Lst.get(0);
/*     */     
/* 173 */     kc41.setAae016("2");
/* 174 */     kc41.setAae011(
/* 175 */         SysUtil.getCacheCurrentUser().getUser().getUsername());
/*     */     
/* 177 */     kc41.setAae036(HBUtil.getSysdate());
/*     */     
/* 179 */     sess.update(kc41);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HisPatientRelocatedDTO getEgressregInfo(Long aac001) throws AppException {
/* 187 */     HisPatientRelocatedDTO dto = new HisPatientRelocatedDTO();
/*     */     try {
/* 189 */       MedicalCommonBS.getQualification1(aac001, HBUtil.getSysdate());
/* 190 */     } catch (Exception e) {
/* 191 */       if (e instanceof AppException) {
/* 192 */         dto.setFlag("-1");
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 197 */     HBSession sess = HBUtil.getHBSession();
/* 198 */     StringBuffer sql = new StringBuffer();
/* 199 */     sql.append("from Kc41 a,Kc45 b where a.aka083='34' and a.aae140='20' and a.aae016='1' and a.aac001 = " + aac001);
/* 200 */     sql.append("  and a.aaz267=b.aaz267 ");
/*     */     
/* 202 */     Query query = sess.createQuery(sql.toString());
/* 203 */     List<?> queryList = query.list();
/*     */     
/* 205 */     if (queryList.size() != 0) {
/*     */ 
/*     */       
/* 208 */       for (int i = 0; i < queryList.size(); i++);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 213 */       dto.setHisPatientRelocatedList(queryList);
/*     */     } 
/*     */     
/* 216 */     return dto;
/*     */   }
/*     */   
/*     */   public RetCodeDTO checkEgressReg(CheckRegDTO chrDTO) throws AppException {
/* 220 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/* 223 */     String sql = new String();
/* 224 */     String sql1 = new String();
/* 225 */     String sql2 = new String();
/* 226 */     String sql3 = new String();
/* 227 */     if (chrDTO.getAaz267() != null && !chrDTO.getAaz267().equals(""))
/*     */     {
/*     */       
/* 230 */       sql = String.valueOf(sql) + " and a.aaz267<>" + chrDTO.getAaz267() + " ";
/*     */     }
/*     */     
/* 233 */     if (chrDTO.getAae031() == null || chrDTO.getAae031().equals("")) {
/* 234 */       chrDTO.setAae031("99999999");
/*     */     }
/*     */ 
/*     */     
/* 238 */     sql1 = " and a.aac001=" + chrDTO.getAac001() + sql;
/* 239 */     sql1 = String.valueOf(sql1) + " and a.aae031>= " + chrDTO.getAae030();
/* 240 */     sql1 = String.valueOf(sql1) + " and a.aae030<=" + chrDTO.getAae030();
/* 241 */     Query queryList1 = sess.createQuery("select count(*)from Kc41 a where a.aka083='34' and a.aae140='20' and a.aae016='1' " + sql1);
/* 242 */     long l = ((Long)queryList1.uniqueResult()).longValue();
/*     */     
/* 244 */     sql3 = " and a.aac001=" + chrDTO.getAac001() + sql;
/* 245 */     sql3 = String.valueOf(sql3) + " and a.aae031<= " + chrDTO.getAae031();
/* 246 */     sql3 = String.valueOf(sql3) + " and a.aae030>=" + chrDTO.getAae030();
/* 247 */     Query queryList3 = sess.createQuery("select count(*)from Kc41 a where a.aka083='34' and a.aae140='20' and a.aae016='1' " + sql3);
/* 248 */     l = ((Long)queryList3.uniqueResult()).longValue() + l;
/*     */     
/* 250 */     sql2 = " and a.aac001=" + chrDTO.getAac001() + sql;
/* 251 */     sql2 = String.valueOf(sql2) + " and a.aae031>=" + chrDTO.getAae031();
/* 252 */     sql2 = String.valueOf(sql2) + " and a.aae030<=" + chrDTO.getAae031();
/* 253 */     Query queryList2 = sess.createQuery("select count(*)from Kc41 a where a.aka083='34' and a.aae140='20' and a.aae016='1' " + sql2);
/* 254 */     long l1 = ((Long)queryList2.uniqueResult()).longValue() + l;
/* 255 */     RetCodeDTO dto = new RetCodeDTO();
/* 256 */     dto.setL1(Long.valueOf(l1));
/* 257 */     return dto;
/*     */   }
/*     */   
/*     */   public List getKc48(EgressregDTO edto) throws AppException {
/* 261 */     StringBuffer sql = new StringBuffer();
/* 262 */     sql.append("from Kc48 a where a.aaz267 = " + edto.getAaz267());
/* 263 */     HBSession sess = HBUtil.getHBSession();
/* 264 */     Query query = sess.createQuery(sql.toString());
/* 265 */     List<?> queryList = query.list();
/* 266 */     if (queryList.size() == 0) {
/* 267 */       throw new AppException("鏃犲紓鍦板畨缃敵璇峰尰闄C48");
/*     */     }
/* 269 */     return queryList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 279 */     Query query = HBUtil.getHBSession().createQuery("from Kc41 a where a.aaz308=:aaz308");
/* 280 */     query.setLong("aaz308", aaz308.longValue());
/* 281 */     this.kc41List = query.list();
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
/* 293 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalbenefitapplymgmt\bs\EgressregBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
