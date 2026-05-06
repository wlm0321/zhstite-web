/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.abnormalunit;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.abnormalunit.entity.Kk06;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.module.organizationmgmt.treatmentstop.TreatmentstopDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.Connection;
/*     */ import java.sql.PreparedStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.util.ArrayList;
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
/*     */ public class TreatmentstopBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<TreatmentstopDTO> checkUnitInsure(String ab01Data) throws AppException {
/*  36 */     List<TreatmentstopDTO> batchList = new ArrayList<TreatmentstopDTO>();
/*  37 */     JSONArray ab01List = JSONArray.fromObject(ab01Data);
/*  38 */     for (int i = 0; i < ab01List.size(); i++) {
/*  39 */       JSONObject jObj = ab01List.getJSONObject(i);
/*  40 */       boolean checked = jObj.getBoolean("check");
/*  41 */       if (checked) {
/*  42 */         TreatmentstopDTO dto = new TreatmentstopDTO();
/*  43 */         String error = null;
/*  44 */         String aab030 = jObj.getString("aab030");
/*  45 */         String aab004 = jObj.getString("aab004");
/*  46 */         String aae035 = "";
/*  47 */         if (!jObj.getString("aae035").equals(null)) {
/*  48 */           aae035 = jObj.getString("aae035");
/*     */         }
/*  50 */         aab004 = aab004.trim();
/*  51 */         List<TreatmentstopDTO> dtoList = checkAab030(aab030, aab004, aae035);
/*  52 */         dto = dtoList.get(0);
/*  53 */         error = dto.getError();
/*  54 */         if (error != null && !error.equals("") && !error.equals("璇ュ崟浣嶄笅鏈夋甯稿弬淇濅汉鍛?)) {
/*  55 */           dto.setCheck(Boolean.valueOf(false));
/*     */         }
/*  57 */         batchList.add(dto);
/*     */       } 
/*     */     } 
/*  60 */     return batchList;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<TreatmentstopDTO> checkAab030(String aab030, String aab004, String aae035) throws AppException {
/*  65 */     HBSession session = HBUtil.getHBSession();
/*  66 */     List<TreatmentstopDTO> list = new ArrayList<TreatmentstopDTO>();
/*  67 */     TreatmentstopDTO dto = new TreatmentstopDTO();
/*  68 */     String error = "";
/*  69 */     String aab001 = null;
/*  70 */     Long aaz001 = null;
/*  71 */     String aab0041 = null;
/*  72 */     Boolean check = null;
/*  73 */     Query query = null;
/*  74 */     if (aae035 == null || aae035.equals("")) {
/*  75 */       error = "璇疯缃殏鍋滄棩鏈?;
/*  76 */       check = Boolean.valueOf(false);
/*     */     }
/*  78 */     else if (aae035.length() != 8) {
/*  79 */       error = "璇疯缃?浣嶆暟瀛楃殑鏈夋晥鏆傚仠鏃ユ湡";
/*  80 */       check = Boolean.valueOf(false);
/*     */     } else {
/*     */       
/*  83 */       query = session.createQuery("select a from Ab01 a,Ae10 b where a.aaz001=b.aaz001 and a.aab030=:aab030 and a.eab026<>'1'");
/*  84 */       query.setString("aab030", aab030);
/*  85 */       if (query.list().isEmpty()) {
/*  86 */         error = "鎵句笉鍒拌绋庡彿鐨勫崟浣嶄俊鎭?";
/*  87 */         check = Boolean.valueOf(false);
/*  88 */       } else if (query.list().size() > 1) {
/*  89 */         error = "璇ョ◣鍙锋湁澶氭潯鍗曚綅淇℃伅!";
/*  90 */         check = Boolean.valueOf(false);
/*     */       } else {
/*  92 */         Ab01 ab01 = query.list().get(0);
/*  93 */         aab001 = ab01.getAab001();
/*  94 */         aaz001 = ab01.getAaz001();
/*  95 */         query = session.createQuery("select b from Ab01 a,Ae10 b where a.aaz001=b.aaz001 and a.aab030=:aab030 and a.eab026<>'1'");
/*  96 */         query.setString("aab030", aab030);
/*  97 */         Ae10 ae10 = query.list().get(0);
/*  98 */         aab0041 = ae10.getAab004();
/*  99 */         if (!aab0041.equals(null) && !aab0041.equals(aab004)) {
/* 100 */           error = "瀵煎叆鍚嶇О锛? + aab004 + "锛変笌绋庡彿鏌ヨ鍑虹殑鍗曚綅鍚嶇О锛? + aab0041 + "锛変笉鍖归厤";
/* 101 */           check = Boolean.valueOf(false);
/*     */         } else {
/*     */           
/* 104 */           List<Kk06> kk06list = session.createQuery("from Kk06 where aab001='" + aab001 + "' and aae100='1' and aae035<=" + aae035 + " and nvl(aae036,99999999)>=" + aae035).list();
/* 105 */           if (kk06list.size() > 0) {
/* 106 */             error = "宸插瓨鍦ㄦ殏鍋滄棩鏈熶负<" + ((Kk06)kk06list.get(0)).getAae035() + ">鐨勬湁鏁堣褰?;
/* 107 */             check = Boolean.valueOf(false);
/*     */           } else {
/*     */             
/* 110 */             check = Boolean.valueOf(true);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/* 115 */     List<Ac20> li_ac20 = session.createQuery(" from Ac20 where aaz001=" + aaz001 + " and aac031='1'").list();
/* 116 */     if (li_ac20.size() > 0) {
/* 117 */       error = String.valueOf(error) + "璇ュ崟浣嶄笅鏈夋甯稿弬淇濅汉鍛?;
/*     */     }
/*     */     
/* 120 */     dto.setAab030(aab030);
/* 121 */     dto.setAab001(aab001);
/* 122 */     dto.setAaz001(aaz001);
/* 123 */     dto.setAab004(aab004);
/* 124 */     dto.setAae035(aae035);
/* 125 */     dto.setError(error);
/* 126 */     dto.setCheck(check);
/* 127 */     list.add(dto);
/* 128 */     return list;
/*     */   }
/*     */   
/*     */   public void save(String aae035, TreatmentstopDTO ab01Data) throws AppException {
/* 132 */     HBSession session = HBUtil.getHBSession();
/* 133 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 134 */     String aae012 = DateUtil.dateToString(HBUtil.getSysdate(), "yyyyMMdd");
/* 135 */     Connection connection = null;
/* 136 */     PreparedStatement statementinsert = null;
/* 137 */     String insertSql = "insert into KK06 (aab001,aab030,aab004,aae140,aae160,aae035,aae036,aae161,aae011,aae012,aaz001,aae014,aae015,aae100) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
/* 138 */     CommonQueryBS common = new CommonQueryBS();
/* 139 */     JSONArray ab01List = JSONArray.fromObject(ab01Data.getAb01Data());
/*     */     try {
/* 141 */       connection = session.connection();
/* 142 */       HBSession session1 = HBUtil.getHBSession();
/* 143 */       connection.setAutoCommit(false);
/* 144 */       statementinsert = common.getPreparedStatement(connection, insertSql);
/* 145 */       for (int i = 0; i < ab01List.size(); i++) {
/* 146 */         JSONObject jo = ab01List.getJSONObject(i);
/* 147 */         boolean checked = jo.getBoolean("check");
/* 148 */         String a = jo.getString("aab001");
/* 149 */         Query query = null;
/* 150 */         query = session1.createQuery("select k from Kk06 k where k.aab001='" + a + "'");
/* 151 */         if (checked) {
/* 152 */           if (query.list().size() > 0) {
/* 153 */             String hql = "from Kk06 where aab001=:aab001";
/* 154 */             Query query1 = session.createQuery(hql);
/* 155 */             query1.setString("aab001", a);
/* 156 */             List<Kk06> kk06List = query1.list();
/* 157 */             if (kk06List.size() > 0) {
/* 158 */               Kk06 kk06 = kk06List.get(0);
/* 159 */               session1.delete(kk06);
/* 160 */               session1.flush();
/*     */             } 
/*     */           } else {
/* 163 */             statementinsert.setObject(1, jo.getString("aab001"));
/* 164 */             statementinsert.setObject(2, jo.getString("aab030"));
/* 165 */             statementinsert.setObject(3, jo.getString("aab004"));
/* 166 */             statementinsert.setObject(4, jo.getString("aae140"));
/* 167 */             statementinsert.setObject(5, jo.getString("aae160"));
/* 168 */             statementinsert.setObject(6, jo.getString("aae035"));
/* 169 */             statementinsert.setObject(7, (Object)null);
/* 170 */             statementinsert.setObject(8, (Object)null);
/* 171 */             statementinsert.setObject(9, aae011);
/* 172 */             statementinsert.setObject(10, aae012);
/* 173 */             statementinsert.setObject(11, jo.getString("aaz001"));
/* 174 */             statementinsert.setObject(12, (Object)null);
/* 175 */             statementinsert.setObject(13, (Object)null);
/* 176 */             statementinsert.setObject(14, "1");
/* 177 */             statementinsert.addBatch();
/*     */           } 
/*     */         }
/*     */       } 
/* 181 */       session.flush();
/* 182 */       statementinsert.executeBatch();
/* 183 */     } catch (SQLException e) {
/* 184 */       common.isColse();
/* 185 */       throw new AppException("", e);
/*     */     } finally {
/* 187 */       common.isColse();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<TreatmentstopDTO> getAbnormalInfo(TreatmentstopDTO utdto) throws AppException {
/* 197 */     HBSession session = HBUtil.getHBSession();
/* 198 */     CommonQueryBS query = new CommonQueryBS();
/* 199 */     query.setConnection(session.connection());
/* 200 */     List<TreatmentstopDTO> list = new ArrayList<TreatmentstopDTO>();
/* 201 */     String sql = "select a.aab001,a.aaz001,a.aab004,a.aab030,a.aae035,a.aae160,a.aae036,a.aae161 from kk06 a where 1=1";
/* 202 */     if (!utdto.getAae035().equals(null) && !utdto.getAae035().equals("")) {
/* 203 */       sql = String.valueOf(sql) + " and a.aae035='" + utdto.getAae035() + "'";
/*     */     }
/* 205 */     if (!utdto.getAab001().equals(null) && !utdto.getAab001().equals("")) {
/* 206 */       sql = String.valueOf(sql) + " and a.aab001='" + utdto.getAab001() + "'";
/*     */     }
/* 208 */     query.setQuerySQL(sql);
/* 209 */     Vector<?> vector = query.query();
/* 210 */     Iterator<?> iterator = vector.iterator();
/* 211 */     while (iterator.hasNext()) {
/* 212 */       HashMap map = (HashMap)iterator.next();
/* 213 */       TreatmentstopDTO dto = new TreatmentstopDTO();
/* 214 */       CopyIgnoreProperty.copyHashMap(map, dto);
/* 215 */       list.add(dto);
/*     */     } 
/* 217 */     return list;
/*     */   }
/*     */   
/*     */   public void saveRecover(TreatmentstopDTO dto) throws AppException {
/* 221 */     HBSession session = HBUtil.getHBSession();
/* 222 */     String aae014 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 223 */     String aae015 = DateUtil.dateToString(HBUtil.getSysdate(), "yyyyMMdd");
/* 224 */     Connection connection = null;
/* 225 */     PreparedStatement statementupdate = null;
/* 226 */     CommonQueryBS common = new CommonQueryBS();
/* 227 */     JSONArray ab01List = JSONArray.fromObject(dto.getAb01Data());
/* 228 */     String updateSql = "update kk06 set aae036=?,aae161=?,aae014=?,aae015=?,aae100='0' where aab001=?";
/*     */     try {
/* 230 */       connection = session.connection();
/* 231 */       connection.setAutoCommit(false);
/* 232 */       statementupdate = common.getPreparedStatement(connection, updateSql);
/* 233 */       for (int i = 0; i < ab01List.size(); i++) {
/* 234 */         JSONObject jo = ab01List.getJSONObject(i);
/* 235 */         boolean checked = jo.getBoolean("check");
/* 236 */         if (checked) {
/* 237 */           String aab001 = jo.getString("aab001");
/* 238 */           String aae036 = jo.getString("aae036");
/* 239 */           String aae161 = jo.getString("aae161");
/* 240 */           statementupdate.setObject(1, aae036);
/* 241 */           statementupdate.setObject(2, aae161);
/* 242 */           statementupdate.setObject(3, aae014);
/* 243 */           statementupdate.setObject(4, aae015);
/* 244 */           statementupdate.setObject(5, aab001);
/*     */           
/* 246 */           statementupdate.addBatch();
/*     */         } 
/*     */       } 
/* 249 */       session.flush();
/* 250 */       statementupdate.executeBatch();
/* 251 */     } catch (SQLException e) {
/* 252 */       common.isColse();
/* 253 */       throw new AppException("", e);
/*     */     } finally {
/* 255 */       common.isColse();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public List<TreatmentstopDTO> getAbnormalInsure(TreatmentstopDTO utdto) throws AppException {
/* 261 */     HBSession session = HBUtil.getHBSession();
/* 262 */     CommonQueryBS query = new CommonQueryBS();
/* 263 */     query.setConnection(session.connection());
/* 264 */     List<TreatmentstopDTO> list = new ArrayList<TreatmentstopDTO>();
/* 265 */     String aab001 = utdto.getAab001();
/* 266 */     String aae012 = utdto.getAae012();
/* 267 */     String aae015 = utdto.getAae015();
/* 268 */     String sql = "select a.aab001,a.aaz001,a.aab004,a.aae035,a.aae160,a.aae036,a.aae161,a.aae012,a.aae011,a.aae014,a.aae015 from kk06 a where 1=1";
/* 269 */     if (!"".equalsIgnoreCase(aab001) && !"0".equalsIgnoreCase(aab001))
/* 270 */       sql = String.valueOf(sql) + " and a.aab001='" + aab001 + "'"; 
/* 271 */     if (!"".equalsIgnoreCase(aae012)) {
/* 272 */       sql = String.valueOf(sql) + " and a.aae012='" + aae012 + "'";
/*     */     }
/* 274 */     if (!"".equalsIgnoreCase(aae015)) {
/* 275 */       sql = String.valueOf(sql) + " and a.aae015='" + aae015 + "'";
/*     */     }
/* 277 */     query.setQuerySQL(sql);
/* 278 */     Vector<?> vector = query.query();
/* 279 */     Iterator<?> iterator = vector.iterator();
/* 280 */     while (iterator.hasNext()) {
/* 281 */       HashMap map = (HashMap)iterator.next();
/* 282 */       TreatmentstopDTO dto = new TreatmentstopDTO();
/* 283 */       CopyIgnoreProperty.copyHashMap(map, dto);
/* 284 */       list.add(dto);
/*     */     } 
/* 286 */     return list;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\abnormalunit\TreatmentstopBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
