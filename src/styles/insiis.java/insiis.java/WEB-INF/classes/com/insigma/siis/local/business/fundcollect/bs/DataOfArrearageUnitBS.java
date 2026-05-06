/*     */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.abnormalunit.entity.Kk06;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgArchiveregEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac05;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac24;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.CommonAudit;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.DataOfArrearageUnitDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ab10;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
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
/*     */ public class DataOfArrearageUnitBS
/*     */ {
/*     */   public List<DataOfArrearageUnitDTO> getOrgPerson(Long aae002) throws AppException {
/*  44 */     HBSession sess = HBUtil.getHBSession();
/*  45 */     CommonQueryBS query = new CommonQueryBS();
/*  46 */     query.setConnection(sess.connection());
/*  47 */     String sql = " Select D.AAB001 ,E.AAB004 ,d.aab030,d.aaz001,a.aae140,COUNT(DISTINCT A.AAC001) qfrs,SUM(A.AAE020+A.AAE022) qfje,TO_CHAR(SYSDATE,'YYYYMMDD') aae035 from AC43 A, AB10 B, AD10 C,AB01 D,AE10 E  WHERE A.EAZ058 = B.EAZ058 AND A.EAZ035 = B.EAZ035 AND B.EAD001 = C.EAD001 AND A.AAZ001 = D.AAZ001  AND D.AAZ001 = E.AAZ001 AND C.AAA121 = 'A10020' AND C.EZD001 <> '29' AND C.AAE140 = '20' AND C.AAB033 = '2' AND B.AAB033 = '2' AND A.AAE140 = '20'   AND A.AAE078 = 0 AND A.AAE017 = 0  AND A.EAC002 = 0  AND C.AAE002 =    " + 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  52 */       aae002 + 
/*  53 */       "  AND C.AAE002 <= SBP_COMMON.F_AddMonths(TO_CHAR(SYSDATE, 'YYYYMM'), -2) " + 
/*  54 */       "  AND NOT EXISTS(SELECT 1 FROM KK06 WHERE AAB001=D.AAB001 AND AAE100=1 AND AAE036 IS NULL) " + 
/*  55 */       " GROUP BY D.AAB001,E.AAB004,d.aab030,d.aaz001,a.aae140 ";
/*  56 */     query.setQuerySQL(sql);
/*  57 */     Vector<?> vector = query.query();
/*  58 */     Iterator<?> iterator = vector.iterator();
/*  59 */     List<DataOfArrearageUnitDTO> dtolist = null;
/*  60 */     if (iterator.hasNext()) {
/*     */       
/*  62 */       dtolist = new ArrayList<DataOfArrearageUnitDTO>();
/*  63 */       while (iterator.hasNext()) {
/*     */         
/*  65 */         HashMap tmp = (HashMap)iterator.next();
/*  66 */         DataOfArrearageUnitDTO dto = new DataOfArrearageUnitDTO();
/*  67 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/*  68 */         dtolist.add(dto);
/*     */       } 
/*     */     } 
/*  71 */     return dtolist;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(DataOfArrearageUnitDTO dto) throws AppException {
/*  80 */     OrgArchiveregEventBS bs = new OrgArchiveregEventBS();
/*     */     try {
/*  82 */       dto.setAaz308(bs.getAaz308(dto.getAaz002(), "CAudit"));
/*  83 */     } catch (Exception e) {
/*  84 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/*  86 */     List<DataOfArrearageUnitDTO> dtolist = new ArrayList<DataOfArrearageUnitDTO>();
/*  87 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/*  88 */     Date date = HBUtil.getSysdate();
/*  89 */     for (int i = 0; i < jList.size(); i++) {
/*     */       
/*  91 */       JSONObject jObj = jList.getJSONObject(i);
/*  92 */       boolean checked = jObj.getBoolean("check");
/*  93 */       if (checked) {
/*     */         
/*  95 */         DataOfArrearageUnitDTO doaudto = new DataOfArrearageUnitDTO();
/*     */         try {
/*  97 */           doaudto.setAaz308(bs.getAaz308(dto.getAaz002(), "KK06"));
/*  98 */         } catch (Exception e) {
/*  99 */           throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!");
/*     */         } 
/* 101 */         doaudto.setAab001(jObj.getString("aab001"));
/* 102 */         doaudto.setAab030(jObj.getString("aab030"));
/* 103 */         doaudto.setAab004(jObj.getString("aab004"));
/* 104 */         doaudto.setAae140(jObj.getString("aae140"));
/* 105 */         doaudto.setAae160(jObj.getString("aae160"));
/* 106 */         doaudto.setAae035(jObj.getString("aae035"));
/* 107 */         doaudto.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 108 */         SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
/* 109 */         doaudto.setAae012(sdf.format(date));
/* 110 */         doaudto.setAaz001(Long.valueOf(jObj.getLong("aaz001")));
/* 111 */         doaudto.setAae100(jObj.getString("aae100"));
/* 112 */         dtolist.add(doaudto);
/*     */       } 
/*     */     } 
/* 115 */     saveToCommonaudit(dto);
/* 116 */     savePersonChangedInfo(dtolist);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveToCommonaudit(DataOfArrearageUnitDTO dto) throws AppException {
/* 124 */     HBSession sess = HBUtil.getHBSession();
/* 125 */     dto.setGrid1Data(null);
/* 126 */     JSONObject jObj = JSONObject.fromObject(dto);
/* 127 */     CommonAudit audit = new CommonAudit();
/* 128 */     audit.setAaz308(dto.getAaz308());
/* 129 */     audit.setAac001(null);
/* 130 */     audit.setJsonchan(jObj.toString());
/* 131 */     sess.save(audit);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void savePersonChangedInfo(List<DataOfArrearageUnitDTO> newlist) throws AppException {
/* 141 */     HBSession sess = HBUtil.getHBSession();
/* 142 */     for (int i = 0; i < newlist.size(); i++) {
/*     */       
/* 144 */       DataOfArrearageUnitDTO newdto = newlist.get(i);
/* 145 */       Kk06 kk06 = new Kk06();
/* 146 */       CopyEventBeanExtends.copy(newdto, kk06);
/* 147 */       sess.save(kk06);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveOrgRepayInfo(Long aaz308) throws AppException {
/* 156 */     HBSession sess = HBUtil.getHBSession();
/* 157 */     Date date = HBUtil.getSysdate();
/* 158 */     Query query = sess.createQuery("from CommonAudit c where c.aaz308=:aaz308");
/* 159 */     query.setLong("aaz308", aaz308.longValue());
/* 160 */     if (query.list().size() < 0)
/* 161 */       throw new AppException("鑾峰彇鍗曚綅瑙嗗悓缂磋垂淇℃伅澶辫触"); 
/* 162 */     CommonAudit audit = query.list().get(0);
/* 163 */     JSONObject jObj = JSONObject.fromObject(audit.getJsonchan());
/* 164 */     Ab01 ab01 = (Ab01)sess.get(Ab01.class, Long.valueOf(jObj.getLong("aaz001")));
/* 165 */     OrgInfoPublicBS bs = new OrgInfoPublicBS();
/* 166 */     List<Ab02> list_ab02 = bs.getOrgInsureInfo(ab01.getAaz001(), null);
/* 167 */     Ab10 ab10 = new Ab10();
/* 168 */     ab10.setEaz058(Long.valueOf(HBUtil.getSequence("SQ_EAZ058")));
/* 169 */     ab10.setEaz035(Long.valueOf(0L));
/* 170 */     ab10.setAaa027(null);
/* 171 */     ab10.setAaa121("A10061");
/* 172 */     ab10.setAaz001(Long.valueOf(jObj.getLong("aaz001")));
/* 173 */     ab10.setAac001(null);
/* 174 */     ab10.setAae140(((Ab02)list_ab02.get(0)).getAae140());
/* 175 */     SimpleDateFormat sdf = new SimpleDateFormat("yyyyMM");
/* 176 */     ab10.setAae002(Long.valueOf(sdf.format(date)));
/* 177 */     ab10.setAab033(jObj.getString("aab033"));
/* 178 */     ab10.setEaa035(jObj.getString("eaa035"));
/* 179 */     ab10.setAab119(Long.valueOf(jObj.getLong("aab119")));
/* 180 */     ab10.setAae020(Double.valueOf(jObj.getDouble("aae020")));
/* 181 */     ab10.setAae021(Double.valueOf(0.0D));
/* 182 */     ab10.setAae022(Double.valueOf(0.0D));
/* 183 */     ab10.setAae023(Double.valueOf(0.0D));
/* 184 */     ab10.setAae024(Double.valueOf(0.0D));
/* 185 */     ab10.setAae025(Double.valueOf(0.0D));
/* 186 */     ab10.setAae026(Double.valueOf(0.0D));
/* 187 */     ab10.setAae027(Double.valueOf(0.0D));
/* 188 */     ab10.setAae028(Double.valueOf(0.0D));
/* 189 */     ab10.setAae029(Double.valueOf(0.0D));
/* 190 */     ab10.setAae078("0");
/* 191 */     ab10.setAae079(Long.valueOf(0L));
/* 192 */     ab10.setAae017("0");
/* 193 */     ab10.setAab019(ab01.getAab019());
/* 194 */     ab10.setAab020(ab01.getAab020());
/* 195 */     ab10.setAaz308(Long.valueOf(jObj.getLong("aaz308")));
/* 196 */     ab10.setEzd001(null);
/* 197 */     ab10.setEad001(Long.valueOf(HBUtil.getSequence("SQ_EAD001")));
/* 198 */     ab10.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 199 */     ab10.setAae036(date);
/* 200 */     sess.save(ab10);
/* 201 */     sess.flush();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Ac02DTO saveToAc02(Long aaz308) throws AppException {
/* 211 */     HBSession sess = HBUtil.getHBSession();
/* 212 */     Query query_ac05 = sess.createQuery("from Ac05 a where a.aaz308=:aaz308");
/* 213 */     query_ac05.setLong("aaz308", aaz308.longValue());
/* 214 */     if (query_ac05.list().size() < 0)
/* 215 */       throw new AppException("鑾峰彇瑙嗗悓缂磋垂浜哄憳鏇存柊淇℃伅澶辫触"); 
/* 216 */     Ac05 ac05 = (Ac05)query_ac05.uniqueResult();
/* 217 */     Query query_ac02 = sess.createQuery("from Ac02 a where a.aaz159=:aaz159");
/* 218 */     query_ac02.setLong("aaz159", ac05.getAaz159().longValue());
/* 219 */     if (query_ac02.list().size() < 0)
/* 220 */       throw new AppException("鑾峰彇瑙嗗悓缂磋垂浜哄憳鍘熸湁淇℃伅澶辫触"); 
/* 221 */     Ac02 ac02 = query_ac02.list().get(0);
/* 222 */     Ac02DTO ac02dto = new Ac02DTO();
/* 223 */     CopyEventBeanExtends.copy(ac02, ac02dto);
/* 224 */     Query query_ac24 = sess.createQuery("from Ac24 a where a.aaz308=:aaz308");
/* 225 */     query_ac24.setLong("aaz308", aaz308.longValue());
/* 226 */     if (query_ac24.list().size() < 0)
/* 227 */       throw new AppException("鑾峰彇瑙嗗悓缂磋垂浜哄憳鏇存柊淇℃伅澶辫触"); 
/* 228 */     List<Ac24> list_ac24 = query_ac24.list();
/* 229 */     ac02dto = (Ac02DTO)CopyEventBeanExtends.longitudinalsToSidelongTo(list_ac24, ac02dto, "aae122", "aae124");
/* 230 */     ac02dto.setAae031(ac05.getAae035());
/* 231 */     ac02dto.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 232 */     ac02dto.setAae036(HBUtil.getSysdate());
/* 233 */     return ac02dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\DataOfArrearageUnitBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
