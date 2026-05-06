/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalmaintainmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.entity.Kai3;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.entity.Kf11;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalmaintainmgmt.bs.ReserveExpenseDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.Connection;
/*     */ import java.sql.ResultSet;
/*     */ import java.sql.SQLException;
/*     */ import java.sql.Statement;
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
/*     */ public class ReserveExpenseBS
/*     */   extends BSSupport
/*     */ {
/*     */   private ReserveExpenseDTO reDTO;
/*     */   private List<Kai3> kai3list;
/*     */   
/*     */   public ReserveExpenseDTO reserveQuery(Integer aae001) throws AppException {
/*  41 */     HBSession session = HBUtil.getHBSession();
/*  42 */     List<?> queryList = session.createQuery("from Kf11 a,Kb01 b where a.aaz107=b.aaz107 and a.aae001=:aae001 ").setInteger("aae001", aae001.intValue()).list();
/*  43 */     if (queryList.isEmpty()) {
/*  44 */       throw new AppException("棰勭暀娆炬瘮渚嬩俊鎭笉瀛樺湪!");
/*     */     }
/*  46 */     ReserveExpenseDTO reDTO = new ReserveExpenseDTO();
/*  47 */     reDTO.setQueryList(queryList);
/*  48 */     return reDTO;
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
/*     */   
/*     */   public void save() throws AppException {
/* 122 */     HBSession sess = HBUtil.getHBSession();
/* 123 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 124 */     Long aaz308 = null;
/* 125 */     eventDto.setAaz002(this.reDTO.getAaz002());
/* 126 */     eventDto.setAaz309("KAI3");
/*     */     try {
/* 128 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 129 */     } catch (Exception e) {
/* 130 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!");
/*     */     } 
/* 132 */     if (this.reDTO.getFlag().equals("1")) {
/* 133 */       String jsonstr = this.reDTO.getGrid5Data();
/* 134 */       JSONArray jsonArray = JSONArray.fromObject(jsonstr);
/* 135 */       List<Kf11> queryList = sess.createQuery("from Kf11 a where a.aae001=:aae001").setLong("aae001", this.reDTO.getAae0011().longValue()).list();
/* 136 */       if (queryList.isEmpty()) {
/* 137 */         for (int i = 0; i < jsonArray.size(); i++) {
/* 138 */           JSONObject jObj = jsonArray.getJSONObject(i);
/* 139 */           List<Kf11> List1 = sess.createQuery("from Kf11 a where a.aaz274=:aaz274").setLong("aaz274", jObj.getLong("aaz274")).list();
/* 140 */           Kai3 kai3 = new Kai3();
/* 141 */           CopyIgnoreProperty.copy(List1.get(0), kai3);
/* 142 */           kai3.setAaz274(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ274"))));
/* 143 */           kai3.setAaz275(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ275"))));
/* 144 */           kai3.setAae001(this.reDTO.getAae0011());
/* 145 */           kai3.setAaz308(aaz308);
/* 146 */           kai3.setAaz002(this.reDTO.getAaz002());
/* 147 */           kai3.setAae100("1");
/* 148 */           kai3.setAae016("1");
/* 149 */           sess.save(kai3);
/*     */         } 
/*     */       } else {
/* 152 */         throw new AppException("鏁版嵁搴撲腑瀛樺湪鏈夋晥鐨勮褰?");
/*     */       } 
/*     */     } 
/* 155 */     if (this.reDTO.getFlag().equals("2")) {
/* 156 */       Kai3 kai3 = new Kai3();
/* 157 */       CopyIgnoreProperty.copy(this.reDTO, kai3);
/* 158 */       kai3.setAkb020(this.reDTO.getAaz107().toString());
/* 159 */       kai3.setAaz275(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ275"))));
/* 160 */       if (this.reDTO.getAaz107() != null) {
/* 161 */         kai3.setAaz274(this.reDTO.getAaz274());
/*     */       } else {
/* 163 */         kai3.setAaz274(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ274"))));
/*     */       } 
/* 165 */       kai3.setAaz002(this.reDTO.getAaz002());
/* 166 */       kai3.setAae030(DateUtil.strDateToNum(this.reDTO.getAae030()));
/* 167 */       kai3.setAae031(DateUtil.strDateToNum(this.reDTO.getAae031()));
/* 168 */       kai3.setAae001(Long.valueOf(Long.parseLong(this.reDTO.getAae030().substring(0, 4))));
/* 169 */       kai3.setAae140("20");
/* 170 */       kai3.setEke074(this.reDTO.getEke074());
/* 171 */       kai3.setEke081(this.reDTO.getEke081());
/* 172 */       kai3.setAae013(this.reDTO.getAae013());
/* 173 */       kai3.setAae011(
/* 174 */           SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 175 */       kai3.setAae036(HBUtil.getSysdate());
/* 176 */       kai3.setAaz308(aaz308);
/* 177 */       kai3.setAae100("1");
/* 178 */       kai3.setAae016("1");
/* 179 */       sess.save(kai3);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 188 */     Query query = HBUtil.getHBSession().createQuery(
/* 189 */         "from Kai3 a where a.aaz308=:aaz308");
/* 190 */     query.setLong("aaz308", aaz308.longValue());
/* 191 */     this.kai3list = query.list();
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 196 */     HBSession session = HBUtil.getHBSession();
/* 197 */     if (this.kai3list.size() > 0) {
/* 198 */       for (int i = 0; i < this.kai3list.size(); i++) {
/* 199 */         Kf11 kf11 = new Kf11();
/* 200 */         Kai3 kai3 = new Kai3();
/* 201 */         kai3 = this.kai3list.get(i);
/* 202 */         List<Kf11> List1 = session.createQuery("from Kf11 a where a.aaz274=:aaz274").setLong("aaz274", kai3.getAaz274().longValue()).list();
/* 203 */         if (List1.isEmpty()) {
/* 204 */           CopyIgnoreProperty.copy(kai3, kf11);
/* 205 */           session.save(kf11);
/*     */         } else {
/* 207 */           kf11 = List1.get(0);
/* 208 */           CopyIgnoreProperty.copy(kai3, kf11);
/* 209 */           session.update(kf11);
/*     */         } 
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public ReserveExpenseDTO getReDTO() {
/* 217 */     return this.reDTO;
/*     */   }
/*     */   
/*     */   public void setReDTO(ReserveExpenseDTO reDTO) {
/* 221 */     this.reDTO = reDTO;
/*     */   }
/*     */   
/*     */   public List<Kai3> getKai3list() {
/* 225 */     return this.kai3list;
/*     */   }
/*     */   
/*     */   public void setKai3list(List<Kai3> kai3list) {
/* 229 */     this.kai3list = kai3list;
/*     */   }
/*     */ 
/*     */   
/*     */   public static void addAudit(Long seno) throws AppException, SQLException {
/* 234 */     HBSession hbsess = HBUtil.getHBSession();
/*     */ 
/*     */     
/* 237 */     hbsess.flush();
/*     */ 
/*     */     
/* 240 */     Connection conn = hbsess.connection();
/* 241 */     Statement stmt = conn.createStatement();
/* 242 */     ResultSet rs = stmt.executeQuery("select glog.getopseno() from dual");
/* 243 */     if (rs.next()) {
/* 244 */       long opseno = rs.getLong(1);
/* 245 */       if (rs != null) rs.close(); 
/* 246 */       if (stmt != null) stmt.close();
/*     */     
/*     */     } 
/* 249 */     if (rs != null) rs.close(); 
/* 250 */     if (stmt != null) stmt.close(); 
/* 251 */     throw new AppException("鏃犳硶鍙栧緱鎿嶄綔鏃ュ織搴忓垪鍙?);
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
/*     */   public static long getOpseno() throws AppException {
/* 263 */     HBSession hbsess = HBUtil.getHBSession();
/* 264 */     hbsess.flush();
/*     */     try {
/* 266 */       Connection conn = hbsess.connection();
/* 267 */       Statement stmt = conn.createStatement();
/* 268 */       ResultSet rs = stmt.executeQuery("select glog.getopseno() from dual");
/* 269 */       if (rs.next()) {
/* 270 */         long opseno = rs.getLong(1);
/* 271 */         if (rs != null) rs.close(); 
/* 272 */         if (stmt != null) stmt.close();
/*     */ 
/*     */         
/* 275 */         return opseno;
/*     */       } 
/* 277 */       if (rs != null) rs.close(); 
/* 278 */       if (stmt != null) stmt.close(); 
/* 279 */       throw new AppException("鏃犳硶鍙栧緱鎿嶄綔鏃ュ織搴忓垪鍙?);
/*     */     }
/* 281 */     catch (Exception e) {
/* 282 */       throw new AppException("鏁版嵁搴撳鐞嗗嚭鐜板紓甯革紒", e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalmaintainmgmt\bs\ReserveExpenseBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
