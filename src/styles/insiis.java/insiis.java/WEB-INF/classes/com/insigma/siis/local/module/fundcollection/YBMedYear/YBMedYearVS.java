/*     */ package WEB.com.insigma.siis.local.module.fundcollection.YBMedYear;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac10;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Ac45DTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.FillmedYearApplyBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.FreelanceFillYearBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.StaffFillMed;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.StaffFillMedCollectionBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionCalculateIntFace;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionDTO;
/*     */ import com.insigma.siis.local.business.task.taskdto.ZY7104DTO;
/*     */ import com.insigma.siis.local.business.task.tasktable.oracle_jdbc;
/*     */ import com.insigma.siis.local.module.fundcollection.YBMedYear.BJ220003DTO;
/*     */ import com.insigma.siis.local.module.fundcollection.YBMedYear.FreelanceFillYear2020DTO;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import java.sql.PreparedStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class YBMedYearVS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long sno;
/*     */   
/*     */   public Long getSno() {
/*  44 */     return this.sno;
/*     */   }
/*     */   public void setSno(Long sno) {
/*  47 */     this.sno = sno;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<Long, String>> getOrg(Long aac001) throws AppException {
/*  56 */     List<KeyAndValueDTO<Long, String>> list = (new ArchivesPublicBS()).getMedInsuranceCompany(aac001);
/*  57 */     if (list == null || list.size() < 1)
/*     */     {
/*  59 */       throw new AppException("鏈壘鍒颁汉鍛樺弬淇濆崟浣嶏紒");
/*     */     }
/*  61 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String cheakyibao(Long aac001) {
/*  70 */     HBSession sess = HBUtil.getHBSession();
/*  71 */     List<Ac20> li_ac20 = sess.createQuery("from Ac20 where aae140='20' and aac031='1' and aac001=" + aac001).list();
/*  72 */     if (li_ac20.size() > 0) {
/*  73 */       if (((Ac20)li_ac20.get(0)).getEzd001().equals("20")) {
/*  74 */         return "璇ヤ汉鍛樺凡鍙傚姞缁熶簩";
/*     */       }
/*  76 */       if (((Ac20)li_ac20.get(0)).getEzd001().equals("24")) {
/*  77 */         return "璇ヤ汉鍛樺凡鍙傚姞缁熶竴";
/*     */       }
/*  79 */       return null;
/*     */     } 
/*  81 */     return null;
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
/*     */   public Ac20 getInsur(Long aac001, String aae140) {
/*  93 */     return (new FreelanceFillYearBS()).getInsur(aac001, aae140);
/*     */   }
/*     */   
/*     */   public BJ220003DTO getBJ220003(String aae135) throws AppException {
/*  97 */     ZY7104DTO dto = new ZY7104DTO();
/*  98 */     HBSession sess = HBUtil.getHBSession();
/*  99 */     BJ220003DTO BJ220003 = new BJ220003DTO();
/* 100 */     SQLQuery query = sess.createSQLQuery("SELECT aaz308, aae099, aae135, aac003, eac101, aaz001, aaz002, aae154, aae155, aae156, aae157 FROM TASK.BJ_22003 WHERE aae135=:aae135");
/* 101 */     query.setString("aae135", aae135);
/* 102 */     Iterator<Object[]> ite = query.list().iterator();
/* 103 */     while (ite.hasNext()) {
/* 104 */       Object[] obj = ite.next();
/* 105 */       BJ220003.setAaz308(Long.valueOf(Long.parseLong(obj[0].toString())));
/* 106 */       BJ220003.setAae099((obj[1] == null) ? "" : obj[2].toString());
/* 107 */       BJ220003.setAae135((obj[2] == null) ? "" : obj[2].toString());
/* 108 */       BJ220003.setAac003((obj[3] == null) ? "" : obj[3].toString());
/* 109 */       BJ220003.setEac101((obj[4] == null) ? "" : obj[4].toString());
/* 110 */       BJ220003.setAaz001((obj[5] == null) ? "" : obj[5].toString());
/* 111 */       BJ220003.setAaz002((obj[6] == null) ? "" : obj[6].toString());
/* 112 */       BJ220003.setAae154((obj[7] == null) ? "" : obj[7].toString());
/* 113 */       BJ220003.setAae155((obj[8] == null) ? "" : obj[8].toString());
/* 114 */       BJ220003.setAae156((obj[9] == null) ? "" : obj[9].toString());
/* 115 */       BJ220003.setAae157((obj[10] == null) ? "" : obj[10].toString());
/*     */     } 
/* 117 */     return BJ220003;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Ac20 injoy(Long aac001) throws AppException {
/* 127 */     return (new FreelanceFillYearBS()).injoy(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ac10> getMedicareMonth(Long aac001) {
/* 137 */     return (new FreelanceFillYearBS()).getMedicareMonth(aac001);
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
/*     */   public List<Ac45DTO> calculate(String grid, String aaa121, String aaa115, String eaa035, String eaz133) throws AppException {
/* 162 */     JSONArray jList = JSONArray.fromObject(grid);
/* 163 */     SubsequentCollectionDTO dto = new SubsequentCollectionDTO();
/* 164 */     dto.setAaa115(aaa115);
/* 165 */     dto.setAaa121(aaa121);
/* 166 */     dto.setEaz133(eaz133);
/* 167 */     for (int i = 0; i < jList.size(); i++) {
/* 168 */       JSONObject jObj = jList.getJSONObject(i);
/* 169 */       Long eaz036 = Long.valueOf(jObj.getLong("eaz036"));
/* 170 */       Long eaz037 = Long.valueOf(jObj.getLong("eaz037"));
/* 171 */       double aic020 = jObj.getDouble("aic020");
/* 172 */       double eaa048 = jObj.getDouble("eaa048");
/* 173 */       Long aaz157 = Long.valueOf(jObj.getLong("aaz157"));
/* 174 */       Long aaz159 = Long.valueOf(jObj.getLong("aaz159"));
/* 175 */       String aac003 = jObj.getString("aac003");
/* 176 */       String aae140 = jObj.getString("aae140");
/* 177 */       String ezd001 = jObj.getString("ezd001");
/* 178 */       String aab033 = jObj.getString("aab033");
/* 179 */       Long eac003 = Long.valueOf(jObj.getLong("eac003"));
/* 180 */       dto.setParameters(aaz159, aaz157, aac003, aae140, ezd001, aic020, eaa048, aab033, eac003, eaz036, eaz037);
/*     */     } 
/*     */     
/* 183 */     return (new StaffFillMed()).calculate(dto, (SubsequentCollectionCalculateIntFace)new StaffFillMedCollectionBS(), false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save(FreelanceFillYear2020DTO dto) throws AppException {
/* 190 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 191 */     logDto.setAaa121(dto.getAaa121());
/*     */ 
/*     */     
/* 194 */     SubsequentCollectionDTO collectiondto = new SubsequentCollectionDTO();
/* 195 */     BeanUtil.propertyCopy(dto, collectiondto);
/* 196 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/* 197 */     for (int i = 0; i < jList.size(); i++) {
/* 198 */       JSONObject jObj = jList.getJSONObject(i);
/* 199 */       Long eaz036 = Long.valueOf(jObj.getLong("eaz036"));
/* 200 */       Long eaz037 = Long.valueOf(jObj.getLong("eaz037"));
/* 201 */       double aic020 = jObj.getDouble("aic020");
/* 202 */       double eaa048 = jObj.getDouble("eaa048");
/* 203 */       Long aaz157 = Long.valueOf(jObj.getLong("aaz157"));
/* 204 */       Long aaz159 = Long.valueOf(jObj.getLong("aaz159"));
/* 205 */       String aac003 = jObj.getString("aac003");
/* 206 */       String aae140 = jObj.getString("aae140");
/* 207 */       String ezd001 = jObj.getString("ezd001");
/*     */       
/* 209 */       String aab033 = dto.getAab033();
/* 210 */       Long eac003 = Long.valueOf(jObj.getLong("eac003"));
/* 211 */       collectiondto.setParameters(aaz159, aaz157, aac003, aae140, ezd001, aic020, eaa048, aab033, eac003, eaz036, eaz037);
/*     */     } 
/*     */ 
/*     */     
/* 215 */     List<Ac45DTO> list = (new StaffFillMed()).calculate(collectiondto, (SubsequentCollectionCalculateIntFace)new StaffFillMedCollectionBS(), false);
/*     */     
/* 217 */     if (list == null || list.size() < 1)
/* 218 */       throw new AppException("娌℃湁闇€瑕佺即璐圭殑淇℃伅锛?); 
/* 219 */     for (Ac45DTO ac45dto : list) {
/* 220 */       ac45dto.setAaz001(dto.getAaz001());
/* 221 */       ac45dto.setEab009(dto.getEab009());
/*     */     } 
/*     */     
/*     */     try {
/* 225 */       this.sno = BusinessLogBS.initializeBusLog(dto.getAaa121(), "1");
/* 226 */       collectiondto.setSno(this.sno);
/* 227 */     } catch (Exception e) {
/* 228 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/* 230 */     (new FreelanceFillYearBS(this.sno)).save(list);
/* 231 */     AuditManager.addAudit(this.sno);
/* 232 */     PrintManager.addBillPrint("JX01010091", "", "sno " + this.sno, true, 1);
/* 233 */     PrintManager.addBillPrint("JX01010092", "", "sno " + this.sno, true, 2);
/* 234 */     PrintManager.addBillPrint("JX01010093", "", "sno " + this.sno, true, 3);
/* 235 */     return this.sno;
/*     */   }
/*     */   
/*     */   public void audit(Long businessID) throws AppException {
/* 239 */     (new FillmedYearApplyBS(businessID)).audit((SubsequentCollectionCalculateIntFace)new StaffFillMedCollectionBS());
/* 240 */     PrintManager.addBillPrint("JX01010093", "", "sno " + OpLogManager.getOpseno(), true, 1);
/* 241 */     BusinessLogBS.auditBusLog(businessID, "1", "1");
/*     */   }
/*     */   
/*     */   public void savefail(String aae154, String aae155, Long aaz308) throws AppException {
/* 245 */     oracle_jdbc jdbc = new oracle_jdbc();
/* 246 */     PreparedStatement pre = null;
/* 247 */     String sql_YLCHPZ = "update BJ_22003 set aae154=?,aae155=? WHERE aaz308=?";
/*     */     try {
/* 249 */       jdbc.getConnection();
/* 250 */       pre = jdbc.getConn().prepareStatement(sql_YLCHPZ);
/* 251 */       pre.setString(1, aae154);
/* 252 */       pre.setString(2, aae155);
/* 253 */       pre.setLong(2, aaz308.longValue());
/* 254 */       pre.executeUpdate();
/*     */     }
/* 256 */     catch (SQLException e) {
/*     */       
/* 258 */       e.printStackTrace();
/*     */       
/* 260 */       throw new AppException("淇濆瓨BJ_22003鎶ラ敊!");
/*     */     } finally {
/*     */       try {
/* 263 */         if (jdbc.getConn() != null) jdbc.getConn().close(); 
/* 264 */         if (pre != null) pre.close(); 
/* 265 */       } catch (SQLException e) {
/*     */         
/* 267 */         e.printStackTrace();
/* 268 */         throw new AppException("淇濆瓨BJ_22003鎶ラ敊!");
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void savepyc(Long aaz308, String aae154, String aae156, String aae157) throws AppException {
/* 278 */     oracle_jdbc jdbc = new oracle_jdbc();
/* 279 */     PreparedStatement pre = null;
/* 280 */     String sql_YLCHPZ = "update BJ_22003 set aae154=?,aae156=?,aae157=? WHERE aaz308=?";
/*     */     try {
/* 282 */       jdbc.getConnection();
/* 283 */       pre = jdbc.getConn().prepareStatement(sql_YLCHPZ);
/* 284 */       pre.setString(1, aae154);
/* 285 */       pre.setString(2, aae156);
/* 286 */       pre.setString(3, aae157);
/* 287 */       pre.setLong(4, aaz308.longValue());
/* 288 */       pre.executeUpdate();
/*     */     }
/* 290 */     catch (SQLException e) {
/*     */       
/* 292 */       e.printStackTrace();
/*     */       
/* 294 */       throw new AppException("淇濆瓨BJ_22003鎶ラ敊!");
/*     */     } finally {
/*     */       try {
/* 297 */         if (jdbc.getConn() != null) jdbc.getConn().close(); 
/* 298 */         if (pre != null) pre.close(); 
/* 299 */       } catch (SQLException e) {
/*     */         
/* 301 */         e.printStackTrace();
/* 302 */         throw new AppException("淇濆瓨BJ_22003鎶ラ敊!");
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\YBMedYear\YBMedYearVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
