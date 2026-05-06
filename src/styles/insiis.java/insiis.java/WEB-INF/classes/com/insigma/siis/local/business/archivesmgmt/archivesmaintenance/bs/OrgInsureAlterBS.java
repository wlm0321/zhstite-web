/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.comm.CodeManager;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.InsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ea01;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.InsureAlterDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrgInsureInfoDTO;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.bs.InsureRulesDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.LinkedList;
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
/*     */ public class OrgInsureAlterBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<InsureDTO> getOrgInsureInfo(Long aaz001, String choose) throws AppException {
/*  42 */     HBSession sess = HBUtil.getHBSession();
/*  43 */     List<InsureDTO> list_dto = new ArrayList<InsureDTO>();
/*     */     
/*  45 */     Ab01 ab01 = (Ab01)sess.get(Ab01.class, aaz001);
/*     */     
/*  47 */     OrgInfoPublicBS bs = new OrgInfoPublicBS();
/*  48 */     List<InsureRulesDTO> list_ea33 = bs.getEa33Info(ab01.getEab014(), ab01.getAab019(), ab01.getEab031(), ab01.getAab022());
/*  49 */     List<Ab02> list_ab02 = bs.getOrgInsureInfo(aaz001, null);
/*  50 */     if (list_ab02 != null && list_ea33 != null && list_ea33.size() > 0 && list_ab02.size() > 0) {
/*  51 */       list_dto = chooseInsure(list_ea33, list_ab02);
/*     */     }
/*  53 */     else if (list_ab02.size() > 0) {
/*  54 */       for (int i = 0; i < list_ab02.size(); i++) {
/*  55 */         InsureDTO insdto = new InsureDTO();
/*  56 */         Ab02 ab02 = list_ab02.get(i);
/*  57 */         CopyEventBeanExtends.copy(ab02, insdto);
/*  58 */         list_dto.add(insdto);
/*     */       }
/*     */     
/*     */     }
/*  62 */     else if (list_ea33.size() > 0) {
/*  63 */       for (int i = 0; i < list_ea33.size(); i++) {
/*  64 */         InsureDTO insdto = new InsureDTO();
/*  65 */         InsureRulesDTO dto = list_ea33.get(i);
/*  66 */         CopyEventBeanExtends.copy(dto, insdto);
/*  67 */         list_dto.add(insdto);
/*     */       } 
/*     */     } else {
/*     */       
/*  71 */       list_dto = null;
/*  72 */     }  return list_dto;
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
/*     */   private List<InsureDTO> chooseInsure(List<InsureRulesDTO> list_ea33, List<Ab02> list_ab02) throws AppException {
/* 132 */     List<InsureDTO> list_dto = new ArrayList<InsureDTO>();
/* 133 */     for (int i = 0; i < list_ea33.size(); i++) {
/*     */       
/* 135 */       InsureDTO insdto = new InsureDTO();
/* 136 */       InsureRulesDTO dto = list_ea33.get(i);
/*     */       
/* 138 */       for (int j = 0; j < list_ab02.size(); j++) {
/*     */         
/* 140 */         Ab02 ab02 = list_ab02.get(j);
/* 141 */         if (dto.getAae140().equalsIgnoreCase(ab02.getAae140()) && 
/* 142 */           dto.getAab033().equalsIgnoreCase(ab02.getAab033()) && 
/* 143 */           dto.getEzd001().equalsIgnoreCase(ab02.getEzd001()))
/*     */         {
/* 145 */           if (dto.getAaz289().toString().equalsIgnoreCase(ab02.getAaz289().toString())) {
/* 146 */             CopyEventBeanExtends.copy(ab02, insdto);
/* 147 */             insdto.setEaz138(dto.getEaz138());
/* 148 */             j = list_ab02.size(); continue;
/*     */           }  } 
/* 150 */         if (j == list_ab02.size() - 1) {
/* 151 */           CopyEventBeanExtends.copy(dto, insdto);
/* 152 */           insdto.setAaz040(Long.valueOf(0L));
/* 153 */           insdto.setAaz001(Long.valueOf(0L));
/* 154 */           insdto.setAaz308(Long.valueOf(0L));
/* 155 */           insdto.setAab051("1");
/* 156 */           insdto.setEaz132("1");
/*     */         }  continue;
/*     */       } 
/* 159 */       list_dto.add(insdto);
/*     */     } 
/* 161 */     return list_dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private List<InsureDTO> chooseDelInsure(List<Ab02> list_ab02, List<InsureDTO> list_dto) throws AppException {
/* 171 */     List<InsureDTO> del_dto = new ArrayList<InsureDTO>();
/*     */     
/* 173 */     for (int m = 0; m < list_ab02.size(); m++) {
/*     */       
/* 175 */       Ab02 ab02 = list_ab02.get(m);
/* 176 */       for (int n = 0; n < list_dto.size(); n++) {
/*     */         
/* 178 */         InsureDTO dto = list_dto.get(n);
/* 179 */         if (ab02.getAaz040().longValue() - dto.getAaz040().longValue() == 0L) {
/*     */           break;
/*     */         }
/* 182 */         if (n == list_dto.size() - 1) {
/*     */           
/* 184 */           InsureDTO insdto = new InsureDTO();
/* 185 */           CopyEventBeanExtends.copy(ab02, insdto);
/* 186 */           del_dto.add(insdto);
/*     */         } 
/*     */       } 
/*     */     } 
/* 190 */     return del_dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<InsureAlterDTO> getInsureInfo(Long aaz001, String aae140, Long aae030, Long aae031, String aab051) throws AppException {
/* 200 */     HBSession session = HBUtil.getHBSession();
/* 201 */     CommonQueryBS query = new CommonQueryBS();
/* 202 */     query.setConnection(session.connection());
/* 203 */     StringBuffer buffer = new StringBuffer();
/* 204 */     buffer.append("select a.*,c.aaa121 ,e.opseno from Ab02 a,Aa50 b,Ae02 c,OPERATIONAUDIT e where a.aaz308 = b.Aaz308(+) And b.Aaz002 = c.Aaz002(+) and c.Aaz002 = e.seno(+) and a.aaz001=");
/* 205 */     buffer.append(aaz001);
/* 206 */     if (aae140 != null && !"".equals(aae140)) {
/* 207 */       buffer.append("  and a.aae140='");
/* 208 */       buffer.append(aae140);
/* 209 */       buffer.append("'");
/*     */     } 
/* 211 */     if (aae030 != null && aae030.longValue() > 0L) {
/* 212 */       buffer.append("  and a.aae030>=");
/* 213 */       buffer.append(aae030);
/*     */     } 
/* 215 */     if (aab051 != null && !"".equals(aab051)) {
/* 216 */       buffer.append("  and a.aab051='");
/* 217 */       buffer.append(aab051);
/* 218 */       buffer.append("'");
/*     */     } 
/* 220 */     buffer.append(" order by a.aae036 desc,a.aae140");
/* 221 */     query.setQuerySQL(buffer.toString());
/* 222 */     Vector<?> vector = query.query();
/* 223 */     Iterator<?> iterator = vector.iterator();
/* 224 */     List<InsureAlterDTO> list = null;
/* 225 */     if (iterator.hasNext()) {
/* 226 */       list = new ArrayList<InsureAlterDTO>();
/* 227 */       while (iterator.hasNext()) {
/* 228 */         InsureAlterDTO ab02 = new InsureAlterDTO();
/* 229 */         HashMap tmp = (HashMap)iterator.next();
/* 230 */         CopyEventBeanExtends.copyHashMap(tmp, ab02);
/* 231 */         list.add(ab02);
/*     */       } 
/*     */     } 
/* 234 */     return list;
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
/*     */   public List<InsureAlterDTO> getHangAccountInfo(Long aaz001, String aae140, Long aae030, Long aae031, String aab051) throws AppException {
/* 249 */     HBSession session = HBUtil.getHBSession();
/* 250 */     CommonQueryBS query = new CommonQueryBS();
/* 251 */     query.setConnection(session.connection());
/* 252 */     StringBuffer buffer = new StringBuffer();
/* 253 */     buffer.append("select a.*,c.aaa121,e.opseno from Eb02 a,Aa50 b,Ae02 c,OPERATIONAUDIT e where a.aaz308 = b.Aaz308(+) And b.Aaz002 = c.Aaz002(+) and c.aaz002 = e.seno(+) and a.aaz001=");
/* 254 */     buffer.append(aaz001);
/* 255 */     if (aae140 != null && !"".equals(aae140)) {
/* 256 */       buffer.append("  and a.aae140='");
/* 257 */       buffer.append(aae140);
/* 258 */       buffer.append("'");
/*     */     } 
/* 260 */     if (aae030 != null && aae030.longValue() > 0L) {
/* 261 */       buffer.append("  and a.aae030>=");
/* 262 */       buffer.append(aae030);
/*     */     } 
/* 264 */     if (aae031 != null && aae031.longValue() > 0L) {
/* 265 */       buffer.append("  and a.aae031<=");
/* 266 */       buffer.append(aae031);
/*     */     } 
/* 268 */     if (aab051 != null && !"".equals(aab051)) {
/* 269 */       buffer.append("  and a.aab051='");
/* 270 */       buffer.append(aab051);
/* 271 */       buffer.append("'");
/*     */     } 
/* 273 */     buffer.append(" order by a.eab080 desc ,a.aae036 desc,a.aae140");
/* 274 */     query.setQuerySQL(buffer.toString());
/* 275 */     Vector<?> vector = query.query();
/* 276 */     Iterator<?> iterator = vector.iterator();
/* 277 */     List<InsureAlterDTO> list = null;
/* 278 */     if (iterator.hasNext()) {
/* 279 */       list = new ArrayList<InsureAlterDTO>();
/* 280 */       while (iterator.hasNext()) {
/* 281 */         InsureAlterDTO ab02 = new InsureAlterDTO();
/* 282 */         HashMap tmp = (HashMap)iterator.next();
/* 283 */         CopyEventBeanExtends.copyHashMap(tmp, ab02);
/* 284 */         list.add(ab02);
/*     */       } 
/*     */     } 
/* 287 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<OrgInsureInfoDTO> getOrgPayInsureInfo(Long aaz001) throws AppException {
/* 297 */     HBSession session = HBUtil.getHBSession();
/* 298 */     CommonQueryBS query = new CommonQueryBS();
/* 299 */     query.setConnection(session.connection());
/* 300 */     String sql = null;
/* 301 */     sql = "select distinct a.aab051,a.aae140, a.aaz289,a.aab033 from ab02 a where a.aaz001=" + 
/*     */       
/* 303 */       aaz001;
/* 304 */     query.setQuerySQL(sql);
/* 305 */     Vector<?> vector = query.query();
/* 306 */     Iterator<?> iterator = vector.iterator();
/* 307 */     List<OrgInsureInfoDTO> list = new LinkedList<OrgInsureInfoDTO>();
/* 308 */     if (iterator.hasNext()) {
/* 309 */       while (iterator.hasNext()) {
/* 310 */         OrgInsureInfoDTO dto = new OrgInsureInfoDTO();
/* 311 */         HashMap tmp = (HashMap)iterator.next();
/* 312 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 313 */         if (dto.getAab051().equalsIgnoreCase("1")) {
/* 314 */           dto.setCheck(Boolean.valueOf(true));
/* 315 */           list.add(dto); continue;
/* 316 */         }  if (dto.getAab051().equalsIgnoreCase("2")) {
/* 317 */           dto.setCheck(Boolean.valueOf(false));
/* 318 */           list.add(dto);
/*     */         } 
/*     */       } 
/*     */     } else {
/*     */       
/* 323 */       throw new AppException("璇ュ崟浣嶆棤姝ｅ父鍙備繚鐨勯櫓绉?);
/*     */     } 
/* 325 */     return list;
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
/*     */   public static void checkOrgInsure(Long aaz001, String aab019, JSONArray jList) throws AppException {
/* 338 */     HBSession session = HBUtil.getHBSession();
/* 339 */     Query queryEa01 = session.createQuery("from Ea01 a where a.aab019=:aab019 ");
/* 340 */     queryEa01.setString("aab019", aab019);
/* 341 */     List<Ea01> ea01Lst = queryEa01.list();
/* 342 */     StringBuffer errorMsg = new StringBuffer();
/* 343 */     for (int i = 0; i < jList.size(); i++) {
/* 344 */       JSONObject jObj = jList.getJSONObject(i);
/* 345 */       boolean checked = jObj.getBoolean("check");
/* 346 */       if (checked) {
/* 347 */         String aae140 = jObj.getString("aae140");
/* 348 */         for (int j = 0; j < ea01Lst.size(); j++) {
/* 349 */           Ea01 ea01 = ea01Lst.get(j);
/* 350 */           if (aae140.equalsIgnoreCase(ea01.getAae140())) {
/*     */             break;
/*     */           }
/* 353 */           if (j == ea01Lst.size() - 1) {
/* 354 */             errorMsg.append("[" + CodeManager.getValueByCode("AAE140", aae140) + "]");
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/* 359 */     if (!errorMsg.toString().equals("")) {
/* 360 */       throw new AppException(String.valueOf(errorMsg.toString()) + "涓嶅厑璁稿湪 " + CodeManager.getValueByCode("AAB019", aab019) + " 鍗曚綅鍙備繚");
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkinsureterminate(Long aaz001, Long aaz289) throws AppException {
/* 372 */     HBSession sess = HBUtil.getHBSession();
/* 373 */     CommonQueryBS query_ac20 = new CommonQueryBS();
/* 374 */     query_ac20.setConnection(sess.connection());
/* 375 */     String sql = "select distinct aac001 from ac20  where aaz001=" + 
/* 376 */       aaz001 + " and aaz289=" + aaz289 + " and aac031 in ('1','2','4') " + 
/* 377 */       " union all " + 
/* 378 */       " select distinct aac001 from ac25 " + 
/* 379 */       " where aaz001=" + aaz001 + " and aaz289=" + aaz289 + " and aac031 in ('1','2','4') ";
/* 380 */     query_ac20.setQuerySQL(sql);
/* 381 */     Vector<?> vector = query_ac20.query();
/* 382 */     Iterator<?> iterator = vector.iterator();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 391 */     if (iterator.hasNext()) {
/* 392 */       return true;
/*     */     }
/* 394 */     return false;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesmaintenance\bs\OrgInsureAlterBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
