/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.abnormalunit;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.abnormalunit.entity.Kk05;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.module.organizationmgmt.abnormalunit.UnitInsureDTO;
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
/*     */ public class AbnormalUnitBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<UnitInsureDTO> checkUnitInsure(String ab01Data) throws AppException {
/*  36 */     List<UnitInsureDTO> batchList = new ArrayList<UnitInsureDTO>();
/*  37 */     JSONArray ab01List = JSONArray.fromObject(ab01Data);
/*  38 */     for (int i = 0; i < ab01List.size(); i++) {
/*  39 */       JSONObject jObj = ab01List.getJSONObject(i);
/*  40 */       boolean checked = jObj.getBoolean("check");
/*  41 */       if (checked) {
/*  42 */         UnitInsureDTO dto = new UnitInsureDTO();
/*  43 */         String error = null;
/*  44 */         String aab030 = jObj.getString("aab030");
/*  45 */         String aab004 = jObj.getString("aab004");
/*  46 */         String aae035 = "";
/*  47 */         if (!jObj.getString("aae035").equals(null)) {
/*  48 */           aae035 = jObj.getString("aae035");
/*     */         }
/*  50 */         aab004 = aab004.trim();
/*  51 */         List<UnitInsureDTO> dtoList = checkAab030(aab030, aab004, aae035);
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
/*     */   public List<UnitInsureDTO> checkAab030(String aab030, String aab004, String aae035) throws AppException {
/*  65 */     HBSession session = HBUtil.getHBSession();
/*  66 */     List<UnitInsureDTO> list = new ArrayList<UnitInsureDTO>();
/*  67 */     UnitInsureDTO dto = new UnitInsureDTO();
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
/* 104 */           List<Kk05> kk05list = session.createQuery("from Kk05 where aab001='" + aab001 + "' and aae035<=" + aae035 + " and nvl(aae036,99999999)>=" + aae035).list();
/* 105 */           if (kk05list.size() > 0) {
/* 106 */             error = "宸插瓨鍦ㄦ殏鍋滄棩鏈熶负<" + ((Kk05)kk05list.get(0)).getAae035() + ">鐨勬湁鏁堣褰?;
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
/*     */   public void save(String aae035, UnitInsureDTO ab01Data) throws AppException {
/* 132 */     HBSession session = HBUtil.getHBSession();
/* 133 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 134 */     String aae012 = DateUtil.dateToString(HBUtil.getSysdate(), "yyyyMMdd");
/* 135 */     Connection connection = null;
/* 136 */     PreparedStatement statementinsert = null;
/* 137 */     String insertSql = "insert into KK05 (aab001,aab030,aab004,aae140,aae160,aae035,aae036,aae161,aae011,aae012,aaz001,aae014,aae015) values (?,?,?,?,?,?,?,?,?,?,?,?,?)";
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
/* 150 */         query = session1.createQuery("select k from Kk05 k where k.aab001='" + a + "'");
/* 151 */         if (checked) {
/* 152 */           if (query.list().size() > 0) {
/* 153 */             String hql = "from Kk05 where aab001=:aab001";
/* 154 */             Query query1 = session.createQuery(hql);
/* 155 */             query1.setString("aab001", a);
/* 156 */             List<Kk05> kk05List = query1.list();
/* 157 */             if (kk05List.size() > 0) {
/* 158 */               Kk05 kk05 = kk05List.get(0);
/* 159 */               session1.delete(kk05);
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
/* 176 */             statementinsert.addBatch();
/*     */           } 
/*     */         }
/*     */       } 
/* 180 */       session.flush();
/* 181 */       statementinsert.executeBatch();
/* 182 */     } catch (SQLException e) {
/* 183 */       common.isColse();
/* 184 */       throw new AppException("", e);
/*     */     } finally {
/* 186 */       common.isColse();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List<UnitInsureDTO> getAbnormalInfo(UnitInsureDTO utdto) throws AppException {
/* 193 */     HBSession session = HBUtil.getHBSession();
/* 194 */     CommonQueryBS query = new CommonQueryBS();
/* 195 */     query.setConnection(session.connection());
/* 196 */     List<UnitInsureDTO> list = new ArrayList<UnitInsureDTO>();
/* 197 */     String sql = "select a.aab001,a.aaz001,a.aab004,a.aab030,a.aae035,a.aae160,a.aae036,a.aae161 from kk05 a where 1=1";
/* 198 */     if (!utdto.getAae035().equals(null) && !utdto.getAae035().equals("")) {
/* 199 */       sql = String.valueOf(sql) + " and a.aae035='" + utdto.getAae035() + "'";
/*     */     }
/* 201 */     if (!utdto.getAab001().equals(null) && !utdto.getAab001().equals("")) {
/* 202 */       sql = String.valueOf(sql) + " and a.aab001='" + utdto.getAab001() + "'";
/*     */     }
/* 204 */     query.setQuerySQL(sql);
/* 205 */     Vector<?> vector = query.query();
/* 206 */     Iterator<?> iterator = vector.iterator();
/* 207 */     while (iterator.hasNext()) {
/* 208 */       HashMap map = (HashMap)iterator.next();
/* 209 */       UnitInsureDTO dto = new UnitInsureDTO();
/* 210 */       CopyIgnoreProperty.copyHashMap(map, dto);
/* 211 */       list.add(dto);
/*     */     } 
/* 213 */     return list;
/*     */   }
/*     */   
/*     */   public void saveRecover(UnitInsureDTO dto) throws AppException {
/* 217 */     HBSession session = HBUtil.getHBSession();
/* 218 */     String aae014 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 219 */     String aae015 = DateUtil.dateToString(HBUtil.getSysdate(), "yyyyMMdd");
/* 220 */     Connection connection = null;
/* 221 */     PreparedStatement statementupdate = null;
/* 222 */     CommonQueryBS common = new CommonQueryBS();
/* 223 */     JSONArray ab01List = JSONArray.fromObject(dto.getAb01Data());
/* 224 */     String updateSql = "update kk05 set aae036=?,aae161=?,aae014=?,aae015=? where aab001=?";
/*     */     try {
/* 226 */       connection = session.connection();
/* 227 */       connection.setAutoCommit(false);
/* 228 */       statementupdate = common.getPreparedStatement(connection, updateSql);
/* 229 */       for (int i = 0; i < ab01List.size(); i++) {
/* 230 */         JSONObject jo = ab01List.getJSONObject(i);
/* 231 */         boolean checked = jo.getBoolean("check");
/* 232 */         if (checked) {
/* 233 */           String aab001 = jo.getString("aab001");
/* 234 */           String aae036 = jo.getString("aae036");
/* 235 */           String aae161 = jo.getString("aae161");
/* 236 */           statementupdate.setObject(1, aae036);
/* 237 */           statementupdate.setObject(2, aae161);
/* 238 */           statementupdate.setObject(3, aae014);
/* 239 */           statementupdate.setObject(4, aae015);
/* 240 */           statementupdate.setObject(5, aab001);
/*     */           
/* 242 */           statementupdate.addBatch();
/*     */         } 
/*     */       } 
/* 245 */       session.flush();
/* 246 */       statementupdate.executeBatch();
/* 247 */     } catch (SQLException e) {
/* 248 */       common.isColse();
/* 249 */       throw new AppException("", e);
/*     */     } finally {
/* 251 */       common.isColse();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public List<UnitInsureDTO> getAbnormalInsure(UnitInsureDTO utdto) throws AppException {
/* 257 */     HBSession session = HBUtil.getHBSession();
/* 258 */     CommonQueryBS query = new CommonQueryBS();
/* 259 */     query.setConnection(session.connection());
/* 260 */     List<UnitInsureDTO> list = new ArrayList<UnitInsureDTO>();
/* 261 */     String aab001 = utdto.getAab001();
/* 262 */     String aae012 = utdto.getAae012();
/* 263 */     String aae015 = utdto.getAae015();
/* 264 */     String sql = "select a.aab001,a.aaz001,a.aab004,a.aae035,a.aae160,a.aae036,a.aae161,a.aae012,a.aae011,a.aae014,a.aae015 from kk05 a where 1=1";
/* 265 */     if (!"".equalsIgnoreCase(aab001) && !"0".equalsIgnoreCase(aab001))
/* 266 */       sql = String.valueOf(sql) + " and a.aab001='" + aab001 + "'"; 
/* 267 */     if (!"".equalsIgnoreCase(aae012)) {
/* 268 */       sql = String.valueOf(sql) + " and a.aae012='" + aae012 + "'";
/*     */     }
/* 270 */     if (!"".equalsIgnoreCase(aae015)) {
/* 271 */       sql = String.valueOf(sql) + " and a.aae015='" + aae015 + "'";
/*     */     }
/* 273 */     query.setQuerySQL(sql);
/* 274 */     Vector<?> vector = query.query();
/* 275 */     Iterator<?> iterator = vector.iterator();
/* 276 */     while (iterator.hasNext()) {
/* 277 */       HashMap map = (HashMap)iterator.next();
/* 278 */       UnitInsureDTO dto = new UnitInsureDTO();
/* 279 */       CopyIgnoreProperty.copyHashMap(map, dto);
/* 280 */       list.add(dto);
/*     */     } 
/* 282 */     return list;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\abnormalunit\AbnormalUnitBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
