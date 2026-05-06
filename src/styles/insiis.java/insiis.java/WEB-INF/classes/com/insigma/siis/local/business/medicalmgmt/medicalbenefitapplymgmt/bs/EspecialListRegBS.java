/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.EgDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.EspecialListRegDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc41;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc43;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kci4;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.SQLException;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class EspecialListRegBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   private Long aaz308;
/*     */   
/*     */   public Long saveInfo(EspecialListRegDTO elrdto) throws NumberFormatException, AppException {
/*  35 */     HBSession sess = HBUtil.getHBSession();
/*  36 */     JSONArray jList = JSONArray.fromObject(elrdto.getGrid2Data());
/*  37 */     for (int i = 0; i < jList.size(); i++) {
/*  38 */       JSONObject jObj = jList.getJSONObject(i);
/*  39 */       if (!jObj.get("check").equals("") && jObj.getBoolean("check")) {
/*     */         
/*  41 */         String sql = " from Kc43 a where akc190=" + jObj.getString("aaz213");
/*  42 */         List<Kc43> list = sess.createQuery(sql).list();
/*  43 */         if (list.size() > 0) {
/*  44 */           Kc43 kc43 = list.get(0);
/*  45 */           kc43.setAkc226(Double.valueOf(jObj.getDouble("akc226")));
/*  46 */           kc43.setEke066(Double.valueOf(jObj.getDouble("akc226")));
/*  47 */           kc43.setAka057(Double.valueOf(jObj.getDouble("aka057")));
/*  48 */           if ("-1".equals(elrdto.getFlag())) {
/*  49 */             kc43.setEke066(new Double("0"));
/*  50 */             kc43.setAka057(new Double("1"));
/*     */           } 
/*  52 */           Kc41 kc41 = sess.createQuery("from Kc41 a where aaz267=" + kc43.getAaz267()).list().get(0);
/*     */           
/*  54 */           kc41.setAae016("1");
/*  55 */           kc41.setAae015(HBUtil.getSysdate());
/*  56 */           kc41.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  57 */           Kci4 kci4 = sess.createQuery("from Kci4 a where aaz213=" + jObj.getLong("aaz213")).list().get(0);
/*  58 */           kci4.setEke097(kc43.getEke066());
/*  59 */           kci4.setAka069(kc43.getAka057());
/*  60 */           kci4.setAkc228(Double.valueOf(Arith.mul(kci4.getAae019().doubleValue(), kci4.getAka069().doubleValue())));
/*  61 */           kci4.setEke022(kci4.getAkc228());
/*     */           
/*  63 */           sess.save(kc41);
/*  64 */           sess.save(kc43);
/*     */         } else {
/*     */           
/*  67 */           Kc41 kc41 = new Kc41();
/*  68 */           HashMap<Object, Object> tmp = new HashMap<Object, Object>();
/*     */           try {
/*  70 */             tmp = MedicalCommonBS.getQualification1(Long.valueOf(jObj.getLong("aac001")), HBUtil.getSysdate());
/*  71 */           } catch (Exception e) {
/*  72 */             throw new AppException("鑾峰彇鍖荤枟寰呴亣鍑洪敊");
/*     */           } 
/*     */           
/*  75 */           CopyIgnoreProperty.copy(elrdto, kc41);
/*  76 */           kc41.setAaa027("330400");
/*  77 */           kc41.setAae140((String)tmp.get(Integer.valueOf(1)));
/*  78 */           kc41.setEae020((String)tmp.get(Integer.valueOf(2)));
/*  79 */           kc41.setAaz267(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ267"))));
/*  80 */           kc41.setAac001(Long.valueOf(jObj.getLong("aac001")));
/*     */           
/*  82 */           kc41.setAka083("42");
/*  83 */           kc41.setAae030(DateUtil.sysDateToNum());
/*  84 */           kc41.setAae127(DateUtil.sysDateToNum());
/*  85 */           kc41.setAae016("1");
/*  86 */           kc41.setAae015(HBUtil.getSysdate());
/*  87 */           kc41.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*     */           
/*  89 */           kc41.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*     */           
/*  91 */           kc41.setAae036(HBUtil.getSysdate());
/*  92 */           sess.save(kc41);
/*  93 */           Kc43 kc43 = new Kc43();
/*  94 */           CopyIgnoreProperty.copy(kc41, kc43);
/*  95 */           kc43.setAaz217(Long.valueOf(jObj.getLong("aaz217")));
/*  96 */           kc43.setAaz267(kc41.getAaz267());
/*     */ 
/*     */           
/*  99 */           kc43.setAae140(kc41.getAae140());
/* 100 */           kc43.setAae127(DateUtil.sysDateToNum());
/* 101 */           kc43.setAkc226(Double.valueOf(jObj.getDouble("akc226")));
/* 102 */           kc43.setEke066(Double.valueOf(jObj.getDouble("akc226")));
/* 103 */           kc43.setAkc030(jObj.getString("akc030"));
/* 104 */           kc43.setAke005(jObj.getString("ake005"));
/* 105 */           kc43.setAka120(jObj.getString("akc193"));
/* 106 */           kc43.setAka121(jObj.getString("ekc004"));
/* 107 */           kc43.setAke001(jObj.getString("ake001"));
/* 108 */           kc43.setAkc190(jObj.getString("aaz213"));
/*     */           
/* 110 */           kc43.setAaz107(Long.valueOf(jObj.getLong("aaz107")));
/* 111 */           kc43.setAka057(Double.valueOf(jObj.getDouble("aka057")));
/* 112 */           if ("-1".equals(elrdto.getFlag())) {
/* 113 */             kc43.setEke066(new Double("0"));
/* 114 */             kc43.setAka057(new Double("1"));
/*     */           } 
/* 116 */           Kci4 kci4 = sess.createQuery("from Kci4 a where aaz213=" + jObj.getLong("aaz213")).list().get(0);
/*     */           
/* 118 */           kci4.setEke097(kc43.getEke066());
/* 119 */           kci4.setAkc228(Double.valueOf(Arith.mul(kci4.getAae019().doubleValue(), kci4.getAka069().doubleValue())));
/* 120 */           kci4.setEke022(kci4.getAkc228());
/* 121 */           sess.save(kci4);
/* 122 */           sess.save(kc43);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 130 */     return null;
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
/*     */   public EgDTO isTheBody(EspecialListRegDTO elrdto) throws AppException, SQLException {
/* 203 */     EgDTO dto = new EgDTO();
/* 204 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 206 */     String sql1 = "select aae044 ,aaz107,to_char(eke130,'yyyy-mm-dd'),ekc004,akc193 ,aaz217 ,ake024,akc190 from Kci2 where aac001='" + elrdto.getAac001() + "' and    aka078='2' and eke130<=sysdate and (eke131>=sysdate or eke131 is null ) ";
/* 207 */     SQLQuery sQLQuery = sess.createSQLQuery(sql1.toString());
/* 208 */     List queryList1 = sQLQuery.list();
/* 209 */     if (queryList1.size() == 0) {
/* 210 */       dto.setFlagKci2("0");
/*     */     } else {
/* 212 */       dto.setFlagKci2("1");
/*     */       
/* 214 */       dto.setKci2List(queryList1);
/*     */       
/* 216 */       StringBuffer sql = new StringBuffer();
/*     */       
/* 218 */       Long nowDate = DateUtil.sysDateToNum();
/*     */       
/* 220 */       sql
/* 221 */         .append(" from Kc41 a,Ac01 b ,Kc43 c ,Kci2 d ,Kb01 e where e.aaz107=c.aaz107 and  a.aae140='20' and d.aaz217=c.aaz217 and c.aaz267=a.aaz267    and a.aac001=b.aac001    and a.aka083='42' ");
/* 222 */       sql.append(" and  d.aaz217=" + Long.valueOf(String.valueOf(((Object[])queryList1.get(0))[5])));
/*     */ 
/*     */ 
/*     */       
/* 226 */       Query query = sess.createQuery(sql.toString());
/* 227 */       List<?> queryList = query.list();
/* 228 */       if (queryList.size() == 0) {
/* 229 */         dto.setFlag(0);
/*     */       } else {
/* 231 */         dto.setFlag(1);
/* 232 */         dto.setKc20List(queryList);
/*     */       } 
/*     */     } 
/*     */     
/* 236 */     return dto;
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
/*     */   public void audit() throws AppException {}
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
/*     */   public void load(Long aaz308) throws AppException {}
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
/*     */   public Object save() throws AppException {
/* 277 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalbenefitapplymgmt\bs\EspecialListRegBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
