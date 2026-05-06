/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.comm.CodeManager;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveregDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.BatchInsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrgBatchTransferDTO;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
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
/*     */ public class BatchInsureBS
/*     */ {
/*     */   public List<BatchInsureDTO> getPersonInfoAdd(String aae140, Long aaz001) throws AppException {
/*  43 */     String sql = "select /*+rule*/distinct e.aac001,e.aae135 ,e.aac003  from ac20 a,ac02 b,ac01 e  where  b.aac001 = e.aac001 and a.aaz159=b.aaz159 and a.aac031 in ('1','4') and b.eac070='0' and a.aaz001 =" + 
/*  44 */       aaz001 + 
/*     */       
/*  46 */       " and (select count(1) from ac20 c,ac02 d where c.aaz159 = d.aaz159 and c.aac031 in ('1','4') and c.aac001 = b.aac001 and  c.aae140 = " + 
/*  47 */       aae140 + ") = 0";
/*  48 */     CommonQueryBS query = new CommonQueryBS();
/*  49 */     query.setConnection(HBUtil.getHBSession().connection());
/*  50 */     query.setQuerySQL(sql);
/*  51 */     Vector<?> vector = query.query();
/*  52 */     Iterator<?> iterator = vector.iterator();
/*  53 */     List<BatchInsureDTO> dtolst = new ArrayList<BatchInsureDTO>();
/*  54 */     while (iterator.hasNext()) {
/*  55 */       BatchInsureDTO dto = new BatchInsureDTO();
/*  56 */       HashMap tmp = (HashMap)iterator.next();
/*  57 */       String aac001 = (String)tmp.get("aac001");
/*  58 */       String aae135 = (String)tmp.get("aae135");
/*  59 */       String aac003 = (String)tmp.get("aac003");
/*  60 */       String aac013 = (String)tmp.get("aac013");
/*  61 */       dto.setAac001(Long.valueOf(aac001));
/*  62 */       dto.setAae135(aae135);
/*  63 */       dto.setAac003(aac003);
/*  64 */       dto.setAac013(aac013);
/*  65 */       dtolst.add(dto);
/*     */     } 
/*  67 */     return dtolst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<BatchInsureDTO> getPersonInfoTerm(String aae140, Long aaz001) throws AppException {
/*  76 */     HBSession session = HBUtil.getHBSession();
/*  77 */     Query queryAc20 = session
/*  78 */       .createQuery("from Ac20 a  where  a.aaz001=:aaz001 and a.aae140=:aae140 and a.aac031=:aac031");
/*  79 */     queryAc20.setLong("aaz001", aaz001.longValue());
/*  80 */     queryAc20.setString("aae140", aae140);
/*  81 */     queryAc20.setString("aac031", "1");
/*  82 */     List<BatchInsureDTO> dtolst = new ArrayList<BatchInsureDTO>();
/*  83 */     List<Ac20> ac20Lst = queryAc20.list();
/*  84 */     if (ac20Lst.size() <= 0) {
/*  85 */       throw new AppException("鍗曚綅鏃犲弬淇濊闄╃鐨勪汉鍛?);
/*     */     }
/*  87 */     for (int i = 0; i < ac20Lst.size(); i++) {
/*  88 */       BatchInsureDTO dto = new BatchInsureDTO();
/*  89 */       Query queryAc01 = session
/*  90 */         .createQuery("from Ac01 a where a.aac001=:aac001");
/*  91 */       queryAc01.setLong("aac001", ((Ac20)ac20Lst.get(i)).getAac001().longValue());
/*  92 */       List<Ac01> ac01Lst = queryAc01.list();
/*  93 */       if (ac01Lst.size() <= 0) {
/*  94 */         throw new AppException("浜哄憳淇℃伅涓嶅瓨鍦?);
/*     */       }
/*  96 */       dto.setAac003(((Ac01)ac01Lst.get(0)).getAac003());
/*  97 */       dto.setAae135(((Ac01)ac01Lst.get(0)).getAae135());
/*  98 */       dto.setAae030(((Ac20)ac20Lst.get(i)).getAae030());
/*  99 */       dto.setAic020(((Ac20)ac20Lst.get(i)).getAic020());
/* 100 */       dto.setAaz159(((Ac20)ac20Lst.get(i)).getAaz159());
/* 101 */       dto.setAaz157(((Ac20)ac20Lst.get(i)).getAaz157());
/* 102 */       dto.setAac001(((Ac20)ac20Lst.get(i)).getAac001());
/* 103 */       dto.setAaz289(((Ac20)ac20Lst.get(i)).getAaz289());
/* 104 */       dto.setAab033(((Ac20)ac20Lst.get(i)).getAab033());
/* 105 */       dtolst.add(dto);
/*     */     } 
/* 107 */     return dtolst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<BatchInsureDTO> getAac001FromExcuteExcel(String ab02Data) throws AppException {
/* 117 */     PersonPublicBS personBs = new PersonPublicBS();
/* 118 */     JSONArray jList = JSONArray.fromObject(ab02Data);
/* 119 */     List<BatchInsureDTO> lst = new ArrayList<BatchInsureDTO>();
/* 120 */     for (int i = 0; i < jList.size(); i++) {
/* 121 */       JSONObject jObj = jList.getJSONObject(i);
/* 122 */       BatchInsureDTO dto = new BatchInsureDTO();
/* 123 */       if (jObj.containsKey("aae135")) {
/* 124 */         String aae135 = jObj.getString("aae135");
/* 125 */         Long aac001 = null;
/*     */         try {
/* 127 */           aac001 = personBs.getAac001ByIdCard(aae135);
/* 128 */         } catch (Exception e) {
/* 129 */           throw new AppException(String.valueOf(jObj.getString("aac003")) + "杩欎釜浜虹殑韬唤璇佷笉瀵癸紝璇风‘璁や笅");
/*     */         } 
/* 131 */         dto.setAac001(aac001);
/* 132 */         dto.setAae135(aae135);
/*     */       } 
/* 134 */       dto.setAac003(jObj.getString("aac003"));
/* 135 */       lst.add(dto);
/*     */     } 
/* 137 */     return lst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<BatchInsureDTO> getAac001FromExcuteExcel(String ab02Data, String aae140) throws AppException {
/* 148 */     JSONArray jList = JSONArray.fromObject(ab02Data);
/* 149 */     List<BatchInsureDTO> lst = new ArrayList<BatchInsureDTO>();
/* 150 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/* 151 */     PersonPublicBS personBs = new PersonPublicBS();
/* 152 */     for (int i = 0; i < jList.size(); i++) {
/* 153 */       JSONObject jObj = jList.getJSONObject(i);
/* 154 */       BatchInsureDTO dto = new BatchInsureDTO();
/* 155 */       if (jObj.containsKey("aae135")) {
/* 156 */         String aae135 = jObj.getString("aae135");
/*     */         
/* 158 */         Long aac001 = personBs.getAac001ByIdCard(aae135);
/* 159 */         List<ArchiveregDTO.ArchiveInsurePara> pLst = bs.getPersonnelInsuranceInfo(aac001, "1", "1", aae140);
/* 160 */         if (pLst.size() > 0) {
/* 161 */           ArchiveregDTO.ArchiveInsurePara p = pLst.get(0);
/* 162 */           dto.setAic020(p.getAic020());
/* 163 */           dto.setAab033(p.getAab033());
/* 164 */           dto.setAaz289(p.getAaz289());
/* 165 */           dto.setAaz157(p.getAaz157());
/* 166 */           dto.setAae030(p.getAae030());
/*     */         } else {
/* 168 */           throw new AppException(String.valueOf(jObj.getString("aac003")) + "娌℃湁鍙備繚" + CodeManager.getValueByCode("AAE140", aae140));
/*     */         } 
/* 170 */         dto.setAac001(aac001);
/* 171 */         dto.setAae135(aae135);
/*     */       } 
/* 173 */       dto.setAac003(jObj.getString("aac003"));
/* 174 */       lst.add(dto);
/*     */     } 
/* 176 */     return lst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String societyPersonBatchAdd(ArchiveregDTO archiveregDto) throws AppException {
/* 185 */     String info = null;
/*     */     try {
/* 187 */       HBSession sess = HBUtil.getHBSession();
/* 188 */       sess.flush();
/* 189 */       CallableStatement proc = sess.connection().prepareCall("{ call SBP_BatchInsure.SocietyPersonBatchAdd(?,?,?,?,?,?,?,?,?) }");
/* 190 */       proc.setLong(1, archiveregDto.getAaz002().longValue());
/* 191 */       proc.setString(2, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 192 */       proc.setString(3, archiveregDto.getEac066());
/* 193 */       proc.setString(4, archiveregDto.getAac050());
/* 194 */       proc.setLong(5, Long.valueOf(archiveregDto.getAaz001()).longValue());
/* 195 */       proc.setLong(6, archiveregDto.getEaz036().longValue());
/* 196 */       proc.setString(7, archiveregDto.getAssistanceflag());
/* 197 */       proc.registerOutParameter(8, 4);
/* 198 */       proc.registerOutParameter(9, 12);
/* 199 */       proc.execute();
/* 200 */       info = proc.getString(9);
/* 201 */       if (proc != null) {
/* 202 */         proc.close();
/*     */       }
/*     */     }
/* 205 */     catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 211 */     return info;
/*     */   }
/*     */   
/*     */   public static void excelPersonBatchAdd(JSONObject jObj, Long aaz002) throws AppException {
/*     */     try {
/* 216 */       HBSession sess = HBUtil.getHBSession();
/* 217 */       sess.flush();
/* 218 */       CallableStatement proc = sess.connection().prepareCall("{ call SBP_BatchInsure.p_personbatchadd(?,?) }");
/* 219 */       proc.setLong(1, aaz002.longValue());
/* 220 */       proc.setString(2, jObj.toString());
/* 221 */       proc.execute();
/* 222 */       if (proc != null) {
/* 223 */         proc.close();
/*     */       }
/* 225 */     } catch (Exception e) {
/* 226 */       if (e instanceof AppException) {
/* 227 */         throw (AppException)e;
/*     */       }
/* 229 */       throw new AppException("瀵煎叆浜哄憳淇℃伅閿欒", e);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void excelPersonBatchTransfer(JSONObject jObj, Long aaz002) throws AppException {
/*     */     try {
/* 235 */       HBSession sess = HBUtil.getHBSession();
/* 236 */       sess.flush();
/* 237 */       CallableStatement proc = sess.connection().prepareCall("{ call SBP_BatchInsure.p_personbatchtransfer(?,?) }");
/* 238 */       proc.setLong(1, aaz002.longValue());
/* 239 */       proc.setString(2, jObj.toString());
/* 240 */       proc.execute();
/* 241 */       if (proc != null) {
/* 242 */         proc.close();
/*     */       }
/* 244 */     } catch (Exception e) {
/* 245 */       if (e instanceof AppException) {
/* 246 */         throw (AppException)e;
/*     */       }
/* 248 */       throw new AppException("瀵煎叆浜哄憳淇℃伅閿欒", e);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void excelInsureBatchAdd(JSONObject jObj, Long aaz002) throws AppException {
/*     */     try {
/* 254 */       HBSession sess = HBUtil.getHBSession();
/* 255 */       sess.flush();
/* 256 */       CallableStatement proc = sess.connection().prepareCall("{ call SBP_BatchInsure.p_insurebatchadd(?,?) }");
/* 257 */       proc.setLong(1, aaz002.longValue());
/* 258 */       proc.setString(2, jObj.toString());
/* 259 */       proc.execute();
/* 260 */       if (proc != null) {
/* 261 */         proc.close();
/*     */       }
/* 263 */     } catch (Exception e) {
/* 264 */       if (e instanceof AppException) {
/* 265 */         throw (AppException)e;
/*     */       }
/* 267 */       throw new AppException("瀵煎叆闄╃淇℃伅閿欒", e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String personBatchTransfer(OrgBatchTransferDTO orgBatchTransferDTO) throws AppException {
/* 277 */     String info = null;
/*     */     try {
/* 279 */       HBSession sess = HBUtil.getHBSession();
/* 280 */       sess.flush();
/* 281 */       CallableStatement proc = sess.connection().prepareCall("{ call SBP_BatchInsure.PersonBatchTransfer(?,?,?,?,?,?,?,?) }");
/* 282 */       proc.setLong(1, orgBatchTransferDTO.getAaz002().longValue());
/* 283 */       proc.setString(2, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 284 */       proc.setString(3, orgBatchTransferDTO.getAaz001_from());
/* 285 */       proc.setString(4, orgBatchTransferDTO.getAaz001_to());
/* 286 */       proc.setString(5, orgBatchTransferDTO.getInsureFlag());
/* 287 */       proc.setString(6, orgBatchTransferDTO.getRetireFlag());
/* 288 */       proc.registerOutParameter(7, 4);
/* 289 */       proc.registerOutParameter(8, 12);
/* 290 */       proc.execute();
/* 291 */       info = proc.getString(8);
/* 292 */       if ("淇濆瓨鎴愬姛".equalsIgnoreCase(info)) {
/* 293 */         info = "ok";
/*     */       }
/* 295 */       if (proc != null) {
/* 296 */         proc.close();
/*     */       }
/*     */     }
/* 299 */     catch (Exception exception) {}
/*     */ 
/*     */     
/* 302 */     return info;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesmaintenance\bs\BatchInsureBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
