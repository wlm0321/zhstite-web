/*     */ package WEB.com.insigma.siis.local.business.netdeclare.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.comm.CommQueryBS;
/*     */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.entity.Operationaudit;
/*     */ import com.insigma.odin.framework.sys.entity.SbdsUserlog;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgArchiveRegisterCardAlterDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PayBaseControlBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab58;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac04;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ae50;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ae52;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.FindOrgInfoRtnDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.PersonInfoDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac30;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac31;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae02;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.common.entity.CommonAudit;
/*     */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetDeclareDTO;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.PasswordChangeDTO;
/*     */ import com.insigma.siis.local.business.netdeclare.entity.Ea08;
/*     */ import com.insigma.siis.local.business.netdeclare.entity.Ea09;
/*     */ import com.insigma.siis.local.module.netdeclare.netfiveinsureregapply.NetFiveInsureregApplyDTO;
/*     */ import com.insigma.siis.local.module.netdeclare.paymentdeclaredatecontrol.PaymentDeclareDateControlDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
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
/*     */ 
/*     */ public class NetDeclareBS
/*     */   extends BSSupport
/*     */ {
/*     */   public PageQueryData getPersonAlterInfo(SearchDTO searchDTO, String cae002, String cae003, String cae005) throws AppException {
/*  71 */     String sql = "select b.cae005,b.cae002,d.cae010,(select c.aae044 from ae10 c where c.aaz001=d.cae003) aae044,'璇︾粏淇℃伅' info,'鍕鹃櫎涓嶅' cancel,b.cae001  from net_ae01 b,net_ae02 d where b.cae002 not in ('41','42') and b.cae006 in ('11','21','31','33') and b.cae001=d.cae001  and d.cae005=(select max(a.cae005) from net_ae02 a where a.cae001=d.cae001) ";
/*     */     
/*  73 */     if (cae002 != null && !cae002.equalsIgnoreCase("")) {
/*  74 */       sql = String.valueOf(sql) + " and b.cae002 ='" + cae002 + "'";
/*     */     }
/*  76 */     if (cae003 != null && !cae003.equalsIgnoreCase("")) {
/*  77 */       sql = String.valueOf(sql) + " and b.cae003 ='" + cae003 + "'";
/*     */     }
/*  79 */     if (cae005 != null && !cae005.equalsIgnoreCase("")) {
/*  80 */       sql = String.valueOf(sql) + " and b.cae005 >=to_date('" + cae005 + "','yyyy-mm-dd') and b.cae005<=(select last_day(to_date('" + cae005 + "','yyyy-mm-dd')) value from dual)";
/*     */     }
/*  82 */     sql = String.valueOf(sql) + " order by b.cae001 asc";
/*  83 */     CommQueryBS bs = new CommQueryBS();
/*  84 */     return bs.query(sql, "SQL", (Integer.valueOf(searchDTO.getStart()) == null) ? 0 : searchDTO.getStart(), searchDTO.getLimit());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<NetDeclareDTO> getPersonAlterInfo(int count, String cae002, String cae003, String cae005) throws AppException {
/*  95 */     CommonQueryBS query = new CommonQueryBS();
/*  96 */     query.setConnection(HBUtil.getHBSession().connection());
/*  97 */     String sql = "select b.cae002,b.cae001,to_char(b.cae005,'yyyy-mm-dd hh24:mi:ss') as cae005  from net_ae01 b,net_ae02 d where b.cae006 in ('11','21','31','33') and b.cae001=d.cae001 and b.cae002<>'46' and d.cae005=(select max(a.cae005) from net_ae02 a where a.cae001=d.cae001)";
/*     */     
/*  99 */     if (cae002 != null && !cae002.equalsIgnoreCase("")) {
/* 100 */       sql = String.valueOf(sql) + " and b.cae002 ='" + cae002 + "'";
/*     */     }
/* 102 */     if (cae003 != null && !cae003.equalsIgnoreCase("")) {
/* 103 */       sql = String.valueOf(sql) + " and b.cae003 ='" + cae003 + "'";
/*     */     }
/* 105 */     if (cae005 != null && !cae005.equalsIgnoreCase("")) {
/* 106 */       sql = String.valueOf(sql) + " and b.cae005 >=to_date('" + cae005 + "','yyyy-mm-dd') and b.cae005<=(select last_day(to_date('" + cae005 + "','yyyy-mm-dd')) value from dual)";
/*     */     }
/* 108 */     sql = String.valueOf(sql) + " and rownum <=" + count;
/* 109 */     query.setQuerySQL(sql);
/* 110 */     Vector<?> vector = query.query();
/* 111 */     Iterator<?> iterator = vector.iterator();
/* 112 */     List<NetDeclareDTO> lst = new ArrayList<NetDeclareDTO>();
/* 113 */     while (iterator.hasNext()) {
/*     */       
/* 115 */       HashMap tmp = (HashMap)iterator.next();
/* 116 */       NetDeclareDTO dto = new NetDeclareDTO();
/* 117 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 118 */       dto.setCae005(DateUtil.parseDateTime((String)tmp.get("cae005")));
/* 119 */       lst.add(dto);
/*     */     } 
/* 121 */     return lst;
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
/*     */   public NetDeclareDTO getNetDeclareInfoByCae001(Long cae001, String cae002) throws AppException {
/* 133 */     CommonQueryBS query = new CommonQueryBS();
/* 134 */     query.setConnection(HBUtil.getHBSession().connection());
/* 135 */     NetDeclareDTO dto = new NetDeclareDTO();
/* 136 */     PayBaseControlBS bs = new PayBaseControlBS();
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
/* 149 */     if (cae002 != null && cae002.equalsIgnoreCase("41")) {
/*     */       
/* 151 */       String sql = "select aab001,aae006,aae005,aae007,aae285,aab019,aab031,aab032,aae045,aae004,aae005,aac047 from net_ab04 where cae001=" + 
/*     */         
/* 153 */         cae001 + " ";
/* 154 */       query.setQuerySQL(sql);
/* 155 */       Vector<?> vector = query.query();
/* 156 */       Iterator<?> iterator = vector.iterator();
/* 157 */       if (iterator.hasNext()) {
/*     */         
/* 159 */         HashMap tmp = (HashMap)iterator.next();
/* 160 */         dto.getClass(); NetDeclareDTO.Net_Ab04 ab04 = new NetDeclareDTO.Net_Ab04(dto);
/* 161 */         CopyIgnoreProperty.copyHashMap(tmp, ab04);
/* 162 */         dto.setAb04(ab04);
/*     */       } 
/*     */     } 
/* 165 */     if (cae002 != null && cae002.equalsIgnoreCase("42")) {
/* 166 */       String sql = "select aac001,aae006,aae005,aae007 from net_ac20 where cae001=" + 
/* 167 */         cae001 + " ";
/* 168 */       query.setQuerySQL(sql);
/* 169 */       Vector<?> vector = query.query();
/* 170 */       Iterator<?> iterator = vector.iterator();
/* 171 */       if (iterator.hasNext()) {
/*     */         
/* 173 */         HashMap tmp = (HashMap)iterator.next();
/* 174 */         dto.getClass(); NetDeclareDTO.Net_Ac20 ac20 = new NetDeclareDTO.Net_Ac20(dto);
/* 175 */         CopyIgnoreProperty.copyHashMap(tmp, ac20);
/* 176 */         dto.setAc20(ac20);
/*     */       } 
/*     */     } 
/* 179 */     if (cae002 != null && cae002.equalsIgnoreCase("43")) {
/* 180 */       String sql = "select a.cae001,a.ezz001,a.aab001,a.aab002,a.aac003,a.aac004,a.aac006,a.aac009,a.aac005,a.eac067,a.aac007,a.aac008,a.aac045,a.aac046,a.aac047,a.aac039,a.aac013,a.aaz315,a.aae013,a.aac157,(select b.aac001 from ac01 b where b.aae135=a.aac157 ) as aac001 from net_ac21 a where a.cae001=" + 
/*     */         
/* 182 */         cae001;
/* 183 */       query.setQuerySQL(sql);
/* 184 */       Vector<?> vector = query.query();
/* 185 */       Iterator<?> iterator = vector.iterator();
/* 186 */       if (iterator.hasNext()) {
/*     */         
/* 188 */         HashMap tmp = (HashMap)iterator.next();
/* 189 */         dto.getClass(); NetDeclareDTO.Net_Ac21 ac21 = new NetDeclareDTO.Net_Ac21(dto);
/* 190 */         CopyIgnoreProperty.copyHashMap(tmp, ac21);
/* 191 */         dto.setAc21(ac21);
/*     */       } 
/*     */       
/* 194 */       String sql2 = "select c.cae001,c.aae140,c.aab050 as aae035,(select a.aab019 from ab01 a where a.aaz001=" + dto.getAc21().getAab001() + ") as eac066," + 
/* 195 */         "(select b.aaz289 from ab02 b where b.aaz001=" + dto.getAc21().getAab001() + " and b.aae140=c.aae140) as aaz289,(select d.aab033 from ab02 d where d.aaz001=" + dto.getAc21().getAab001() + " and d.aae140=c.aae140) as aab033 " + 
/* 196 */         " from net_ac22 c where cae001=" + cae001;
/* 197 */       query.setQuerySQL(sql2);
/* 198 */       Vector<?> vector2 = query.query();
/* 199 */       Iterator<?> iterator2 = vector2.iterator();
/* 200 */       List<NetDeclareDTO.Net_Ac22> ac22Lst = new ArrayList<NetDeclareDTO.Net_Ac22>();
/* 201 */       while (iterator2.hasNext()) {
/*     */         
/* 203 */         HashMap tmp = (HashMap)iterator2.next();
/* 204 */         dto.getClass(); NetDeclareDTO.Net_Ac22 ac22 = new NetDeclareDTO.Net_Ac22(dto);
/* 205 */         CopyIgnoreProperty.copyHashMap(tmp, ac22);
/* 206 */         ac22.setCheck(Boolean.valueOf(true));
/* 207 */         Double aae180 = bs.getAae180ByPayBaseControl(Double.valueOf(dto.getAc21().getAac039().toString()), ac22.getAaz289());
/* 208 */         ac22.setAae180(aae180);
/* 209 */         String eaz036 = ac22.getAae035().substring(0, 6);
/* 210 */         if (eaz036.length() == 6) {
/* 211 */           eaz036 = String.valueOf(eaz036.substring(0, 4)) + "-" + eaz036.substring(4, 6);
/*     */         }
/* 213 */         ac22.setEaz036(eaz036);
/* 214 */         ac22Lst.add(ac22);
/*     */       } 
/* 216 */       dto.setAc22Lst(ac22Lst);
/*     */     } 
/* 218 */     if (cae002 != null && cae002.equalsIgnoreCase("45")) {
/*     */       
/* 220 */       String sql = "select c.cae001,c.aac001,c.aab001,c.aaz316,c.aaz317,c.aae013,(select a.aac003 from ac01 a where a.aac001=c.aac001) as aac003,(select b.aae044 from ae10 b where b.aaz001=c.aab001) as aae044 from net_ac23 c where c.cae001=" + 
/*     */         
/* 222 */         cae001 + " ";
/* 223 */       query.setQuerySQL(sql);
/* 224 */       Vector<?> vector = query.query();
/* 225 */       Iterator<?> iterator = vector.iterator();
/* 226 */       if (iterator.hasNext()) {
/*     */         
/* 228 */         HashMap tmp = (HashMap)iterator.next();
/* 229 */         dto.getClass(); NetDeclareDTO.Net_Ac23 ac23 = new NetDeclareDTO.Net_Ac23(dto);
/* 230 */         CopyIgnoreProperty.copyHashMap(tmp, ac23);
/* 231 */         dto.setAc23(ac23);
/*     */       } 
/* 233 */       List<NetDeclareDTO.Insure> insureLst = new ArrayList<NetDeclareDTO.Insure>();
/* 234 */       String sql2 = "select aaz157,aaz001,aac001,aae140,eac066,aaz289,aab033,aae180,aac031,aaz159 from ac20 where aac001=" + 
/* 235 */         dto.getAc23().getAac001() + " and aaz001=" + dto.getAc23().getAab001() + " and aac031='1'";
/* 236 */       query.setQuerySQL(sql2);
/* 237 */       Vector<?> vector2 = query.query();
/* 238 */       Iterator<?> iterator2 = vector2.iterator();
/* 239 */       while (iterator2.hasNext()) {
/*     */         
/* 241 */         HashMap tmp = (HashMap)iterator2.next();
/* 242 */         dto.getClass(); NetDeclareDTO.Insure insure = new NetDeclareDTO.Insure(dto);
/* 243 */         insure.setCheck(Boolean.valueOf(true));
/* 244 */         CopyIgnoreProperty.copyHashMap(tmp, insure);
/* 245 */         insureLst.add(insure);
/*     */       } 
/* 247 */       dto.setInsureLst(insureLst);
/*     */     } 
/*     */     
/* 250 */     if (cae002 != null && cae002.equalsIgnoreCase("46")) {
/* 251 */       String sql = "select cae001,aac001,aab001,aae001,aac040,aae013 from net_ac23 where cae001=" + 
/* 252 */         cae001 + " ";
/* 253 */       query.setQuerySQL(sql);
/* 254 */       Vector<?> vector = query.query();
/* 255 */       Iterator<?> iterator = vector.iterator();
/* 256 */       if (iterator.hasNext()) {
/*     */         
/* 258 */         HashMap tmp = (HashMap)iterator.next();
/* 259 */         dto.getClass(); NetDeclareDTO.Net_Ac04 ac04 = new NetDeclareDTO.Net_Ac04(dto);
/* 260 */         CopyIgnoreProperty.copyHashMap(tmp, ac04);
/* 261 */         dto.setAc04(ac04);
/*     */       } 
/*     */     } 
/*     */     
/* 265 */     if (cae002 != null && cae002.equalsIgnoreCase("47")) {
/*     */       
/* 267 */       String sql = "select a.cae001,a.azz002,a.aac001,a.aab001,a.aae013,(select b.aac003 from ac01 b where b.aac001=a.aac001) as aac003,(select c.aae044 from ae10 c where c.aaz001=a.aab001) as aae044 from net_ac24 a where a.azz002='47' and a.cae001=" + 
/*     */         
/* 269 */         cae001;
/* 270 */       query.setQuerySQL(sql);
/* 271 */       Vector<?> vector = query.query();
/* 272 */       Iterator<?> iterator = vector.iterator();
/* 273 */       if (iterator.hasNext()) {
/*     */         
/* 275 */         HashMap tmp = (HashMap)iterator.next();
/* 276 */         dto.getClass(); NetDeclareDTO.Net_Ac24 ac24 = new NetDeclareDTO.Net_Ac24(dto);
/* 277 */         CopyIgnoreProperty.copyHashMap(tmp, ac24);
/* 278 */         dto.setAc24(ac24);
/*     */       } 
/* 280 */       HBSession sess = HBUtil.getHBSession();
/* 281 */       Query query_ac20 = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aaz001=:aaz001 and a.aac031='1' and a.aae140<>'21' and rownum=1");
/* 282 */       query_ac20.setLong("aac001", dto.getAc24().getAac001().longValue());
/* 283 */       query_ac20.setLong("aaz001", dto.getAc24().getAab001().longValue());
/* 284 */       Ac20 ac20 = (Ac20)query_ac20.uniqueResult();
/*     */       
/* 286 */       String aac013 = ac20.getAac013();
/* 287 */       String sql2 = "select c.cae001,c.aae140,c.aab050 as aae035,(select a.aab019 from ab01 a where a.aaz001=" + dto.getAc24().getAab001() + ") as eac066," + 
/* 288 */         "(select b.aaz289 from ab02 b where b.aaz001=" + dto.getAc24().getAab001() + " and b.aae140=c.aae140) as aaz289,(select d.aab033 from ab02 d where d.aaz001=" + dto.getAc24().getAab001() + " and d.aae140=c.aae140) as aab033 " + 
/* 289 */         " from net_ac22 c where cae001=" + cae001;
/* 290 */       query.setQuerySQL(sql2);
/* 291 */       Vector<?> vector2 = query.query();
/* 292 */       Iterator<?> iterator2 = vector2.iterator();
/* 293 */       List<NetDeclareDTO.Net_Ac22> ac22Lst = new ArrayList<NetDeclareDTO.Net_Ac22>();
/* 294 */       while (iterator2.hasNext()) {
/*     */         
/* 296 */         HashMap tmp = (HashMap)iterator2.next();
/* 297 */         dto.getClass(); NetDeclareDTO.Net_Ac22 ac22 = new NetDeclareDTO.Net_Ac22(dto);
/* 298 */         CopyIgnoreProperty.copyHashMap(tmp, ac22);
/* 299 */         ac22.setCheck(Boolean.valueOf(true));
/*     */ 
/*     */         
/* 302 */         ac22.setAac013(aac013);
/* 303 */         String eaz036 = ac22.getAae035().substring(0, 6);
/* 304 */         if (eaz036.length() == 6) {
/* 305 */           eaz036 = String.valueOf(eaz036.substring(0, 4)) + "-" + eaz036.substring(4, 6);
/*     */         }
/* 307 */         ac22.setEaz036(eaz036);
/* 308 */         ac22Lst.add(ac22);
/*     */       } 
/* 310 */       dto.setAc22Lst(ac22Lst);
/*     */     } 
/*     */     
/* 313 */     if (cae002 != null && cae002.equalsIgnoreCase("48")) {
/*     */       
/* 315 */       String sql = "select a.cae001,a.azz002,a.aac001,a.aab001,a.aae013,(select b.aac003 from ac01 b where b.aac001=a.aac001) as aac003,(select c.aae044 from ae10 c where c.aaz001=a.aab001) as aae044 from net_ac24 a where a.azz002='48' and a.cae001=" + 
/*     */         
/* 317 */         cae001;
/* 318 */       query.setQuerySQL(sql);
/* 319 */       Vector<?> vector = query.query();
/* 320 */       Iterator<?> iterator = vector.iterator();
/* 321 */       if (iterator.hasNext()) {
/*     */         
/* 323 */         HashMap tmp = (HashMap)iterator.next();
/* 324 */         dto.getClass(); NetDeclareDTO.Net_Ac24 ac24 = new NetDeclareDTO.Net_Ac24(dto);
/* 325 */         CopyIgnoreProperty.copyHashMap(tmp, ac24);
/* 326 */         dto.setAc24(ac24);
/*     */       } 
/*     */       
/* 329 */       String sql2 = "select c.cae001,c.aae140,c.aab050 as aae035,(select a.aab019 from ab01 a where a.aaz001=" + dto.getAc24().getAab001() + ") as eac066," + 
/* 330 */         "(select b.aaz289 from ab02 b where b.aaz001=" + dto.getAc24().getAab001() + " and b.aae140=c.aae140) as aaz289,(select d.aab033 from ab02 d where d.aaz001=" + dto.getAc24().getAab001() + " and d.aae140=c.aae140) as aab033, " + 
/* 331 */         "(select e.aaz157 from ac20 e where e.aaz001=" + dto.getAc24().getAab001() + " and e.aae140=c.aae140 and e.aac031='1' and e.aac001=" + dto.getAc24().getAac001() + ") as aaz157, " + 
/* 332 */         "(select f.aaz159 from ac20 f where f.aaz001=" + dto.getAc24().getAab001() + " and f.aae140=c.aae140 and f.aac031='1' and f.aac001=" + dto.getAc24().getAac001() + ") as aaz159  from net_ac22 c where cae001=" + cae001;
/* 333 */       query.setQuerySQL(sql2);
/* 334 */       Vector<?> vector2 = query.query();
/* 335 */       Iterator<?> iterator2 = vector2.iterator();
/* 336 */       List<NetDeclareDTO.Net_Ac22_2> ac22_2Lst = new ArrayList<NetDeclareDTO.Net_Ac22_2>();
/* 337 */       while (iterator2.hasNext()) {
/*     */         
/* 339 */         HashMap tmp = (HashMap)iterator2.next();
/* 340 */         dto.getClass(); NetDeclareDTO.Net_Ac22_2 ac22 = new NetDeclareDTO.Net_Ac22_2(dto);
/* 341 */         CopyIgnoreProperty.copyHashMap(tmp, ac22);
/* 342 */         ac22.setCheck(Boolean.valueOf(false));
/* 343 */         ac22_2Lst.add(ac22);
/*     */       } 
/* 345 */       dto.setAc22_2Lst(ac22_2Lst);
/*     */     } 
/* 347 */     if (cae002 != null && cae002.equalsIgnoreCase("49")) {
/* 348 */       String sql = "select a.cae001,a.ezz001,a.aab001,a.aab002,a.aac003,a.aac004,a.aac006,a.aac009,a.aac005,a.eac067,a.aac007,a.aac008,a.aac045,a.aac046,a.aac047,a.aac039,a.aac013,a.aaz315,a.aae013,a.aac157,(select b.aac001 from ac01 b where b.aae135=a.aac157 ) as aac001 from net_ac21 a where a.cae001=" + 
/*     */         
/* 350 */         cae001;
/* 351 */       query.setQuerySQL(sql);
/* 352 */       Vector<?> vector = query.query();
/* 353 */       Iterator<?> iterator = vector.iterator();
/* 354 */       if (iterator.hasNext()) {
/*     */         
/* 356 */         HashMap tmp = (HashMap)iterator.next();
/* 357 */         dto.getClass(); NetDeclareDTO.Net_Ac21 ac21 = new NetDeclareDTO.Net_Ac21(dto);
/* 358 */         CopyIgnoreProperty.copyHashMap(tmp, ac21);
/* 359 */         dto.setAc21(ac21);
/*     */       } 
/*     */       
/* 362 */       String sql2 = "select c.cae001,c.aae140,c.aab050 as aae035,(select a.aab019 from ab01 a where a.aaz001=" + dto.getAc21().getAab001() + ") as eac066," + 
/* 363 */         "(select b.aaz289 from ab02 b where b.aaz001=" + dto.getAc21().getAab001() + " and b.aae140=c.aae140) as aaz289,(select d.aab033 from ab02 d where d.aaz001=" + dto.getAc21().getAab001() + " and d.aae140=c.aae140) as aab033 " + 
/* 364 */         " from net_ac22 c where c.aae140='30' and c.cae001=" + cae001;
/* 365 */       query.setQuerySQL(sql2);
/* 366 */       Vector<?> vector2 = query.query();
/* 367 */       Iterator<?> iterator2 = vector2.iterator();
/* 368 */       List<NetDeclareDTO.Net_Ac22> ac22Lst = new ArrayList<NetDeclareDTO.Net_Ac22>();
/* 369 */       while (iterator2.hasNext()) {
/*     */         
/* 371 */         HashMap tmp = (HashMap)iterator2.next();
/* 372 */         dto.getClass(); NetDeclareDTO.Net_Ac22 ac22 = new NetDeclareDTO.Net_Ac22(dto);
/* 373 */         CopyIgnoreProperty.copyHashMap(tmp, ac22);
/* 374 */         ac22.setCheck(Boolean.valueOf(true));
/* 375 */         Double aae180 = bs.getAae180ByPayBaseControl(Double.valueOf(dto.getAc21().getAac039().toString()), ac22.getAaz289());
/* 376 */         ac22.setAae180(aae180);
/* 377 */         String eaz036 = ac22.getAae035().substring(0, 6);
/* 378 */         if (eaz036.length() == 6) {
/* 379 */           eaz036 = String.valueOf(eaz036.substring(0, 4)) + "-" + eaz036.substring(4, 6);
/*     */         }
/* 381 */         ac22.setEaz036(eaz036);
/* 382 */         ac22Lst.add(ac22);
/*     */       } 
/* 384 */       dto.setAc22Lst(ac22Lst);
/*     */     } 
/* 386 */     return dto;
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
/*     */   public void setNetDeclareState(Long cae001, String cae006, String cae009) throws AppException {
/* 398 */     String sql_ae01 = "update net_ae01 set cae006='" + cae006 + "',cae007='" + SysUtil.getCacheCurrentUser().getUser().getUsername() + "'," + 
/* 399 */       "cae008=sysdate,cae009='" + cae009 + "' where cae001=" + cae001 + " and cae005=(select max(b.cae005) from net_ae01 b where b.cae001=" + cae001 + ")";
/* 400 */     String sql_ae02 = "update net_ae02 set cae006='" + cae006 + "',cae007='" + SysUtil.getCacheCurrentUser().getUser().getUsername() + "'," + 
/* 401 */       "cae009='" + cae009 + "' where cae001=" + cae001 + " and cae005=(select max(b.cae005) from net_ae02 b where b.cae001=" + cae001 + ")";
/* 402 */     HBUtil.executeUpdate(sql_ae01);
/* 403 */     HBUtil.executeUpdate(sql_ae02);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updatePersonBaseInfo(PersonInfoDTO personInfoDto) throws AppException {
/* 412 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 414 */     Long aaz002 = null;
/*     */     try {
/* 416 */       aaz002 = BusinessLogBS.initializeBusLog("A40002", "1");
/* 417 */     } catch (Exception e) {
/* 418 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 420 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 421 */     eventDto.setAaz002(aaz002);
/* 422 */     eventDto.setAaz309("AC30");
/* 423 */     Long aaz308 = null;
/*     */     try {
/* 425 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 426 */     } catch (Exception e) {
/* 427 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!");
/*     */     } 
/* 429 */     Ac30 ac30 = new Ac30();
/* 430 */     ac30.setAaz308(aaz308);
/* 431 */     ac30.setAac001(personInfoDto.getAac001());
/* 432 */     ac30.setAae035(DateUtil.sysDateToNum());
/* 433 */     sess.save(ac30);
/*     */     
/* 435 */     Query query = sess.createQuery("from Ac01 a where a.aac001=:aac001");
/* 436 */     query.setLong("aac001", personInfoDto.getAac001().longValue());
/* 437 */     Ac01 ac01_old = (Ac01)query.uniqueResult();
/* 438 */     if (ac01_old.getAae005() != null && !personInfoDto.getAae005().equalsIgnoreCase("") && !ac01_old.getAae005().equalsIgnoreCase(personInfoDto.getAae005())) {
/* 439 */       Ac31 ac31 = new Ac31();
/* 440 */       ac31.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/* 441 */       ac31.setAae121("鑱旂郴鐢佃瘽");
/* 442 */       ac31.setAae122("AAE005");
/* 443 */       ac31.setAae123(ac01_old.getAae005());
/* 444 */       ac31.setAae124(personInfoDto.getAae005());
/* 445 */       ac31.setAaz308(aaz308);
/* 446 */       sess.save(ac31);
/*     */     } 
/* 448 */     if (ac01_old.getAae006() != null && !personInfoDto.getAae006().equalsIgnoreCase("") && !ac01_old.getAae006().equalsIgnoreCase(personInfoDto.getAae006())) {
/* 449 */       Ac31 ac31 = new Ac31();
/* 450 */       ac31.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/* 451 */       ac31.setAae121("浣忔墍(鍦板潃)");
/* 452 */       ac31.setAae122("AAE006");
/* 453 */       ac31.setAae123(ac01_old.getAae006());
/* 454 */       ac31.setAae124(personInfoDto.getAae006());
/* 455 */       ac31.setAaz308(aaz308);
/* 456 */       sess.save(ac31);
/*     */     } 
/* 458 */     if (ac01_old.getAae007() != null && !personInfoDto.getAae007().equalsIgnoreCase("") && !ac01_old.getAae007().equalsIgnoreCase(personInfoDto.getAae007())) {
/* 459 */       Ac31 ac31 = new Ac31();
/* 460 */       ac31.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/* 461 */       ac31.setAae121("閭斂缂栫爜");
/* 462 */       ac31.setAae122("AAE007");
/* 463 */       ac31.setAae123(ac01_old.getAae007());
/* 464 */       ac31.setAae124(personInfoDto.getAae007());
/* 465 */       ac31.setAaz308(aaz308);
/* 466 */       sess.save(ac31);
/*     */     } 
/* 468 */     Ac01 ac01 = (Ac01)sess.load(Ac01.class, personInfoDto.getAac001());
/* 469 */     ac01.setAae005(personInfoDto.getAae005());
/* 470 */     ac01.setAae006(personInfoDto.getAae006());
/* 471 */     ac01.setAae007(personInfoDto.getAae007());
/* 472 */     sess.update(ac01);
/* 473 */     operationAudit(aaz002, ac01.getAac001().toString(), null);
/* 474 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateOrgnazitionBaseInfo(FindOrgInfoRtnDTO findOrgInfoRtnDTO) throws AppException {
/* 483 */     HBSession sess = HBUtil.getHBSession();
/* 484 */     Ae10 ae10 = (Ae10)sess.load(Ae10.class, findOrgInfoRtnDTO.getAaz001());
/* 485 */     Ab01 ab01 = (Ab01)sess.load(Ab01.class, findOrgInfoRtnDTO.getAaz001());
/* 486 */     Query query = sess.createQuery("from Ae50 a where a.aaz001=:aaz001 and a.eaz071='1'");
/* 487 */     query.setLong("aaz001", findOrgInfoRtnDTO.getAaz001().longValue());
/* 488 */     Ae50 ae50 = (Ae50)query.uniqueResult();
/* 489 */     if (ae50 == null) {
/* 490 */       ae50 = new Ae50();
/* 491 */       Long aaz310 = Long.valueOf(HBUtil.getSequence("SQ_AAZ310"));
/* 492 */       ae50.setAaz310(aaz310);
/* 493 */       ae50.setAaz001(findOrgInfoRtnDTO.getAaz001());
/* 494 */       ae50.setEaz071("1");
/*     */       
/* 496 */       ae50.setAae004(findOrgInfoRtnDTO.getAae004());
/* 497 */       ae50.setAae159(findOrgInfoRtnDTO.getAae159());
/* 498 */       ae50.setAaf032(findOrgInfoRtnDTO.getAae006());
/* 499 */       sess.save(ae50);
/*     */     } else {
/*     */       
/* 502 */       ae50.setAae004(findOrgInfoRtnDTO.getAae004());
/* 503 */       ae50.setAae159(findOrgInfoRtnDTO.getAae159());
/* 504 */       ae50.setAaf032(findOrgInfoRtnDTO.getAae006());
/* 505 */       sess.update(ae50);
/*     */     } 
/*     */     
/* 508 */     ae10.setAae004(findOrgInfoRtnDTO.getAae004());
/* 509 */     ae10.setAae006(findOrgInfoRtnDTO.getAae006());
/* 510 */     ae10.setAae007(findOrgInfoRtnDTO.getAae007());
/* 511 */     ae10.setAae159(findOrgInfoRtnDTO.getAae159());
/* 512 */     ae10.setAae045(findOrgInfoRtnDTO.getAae045());
/* 513 */     sess.update(ae10);
/*     */     
/* 515 */     ab01.setAab022(findOrgInfoRtnDTO.getAab022());
/* 516 */     ab01.setAab021(findOrgInfoRtnDTO.getAab021());
/* 517 */     sess.update(ab01);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OrgArchiveRegisterCardAlterDTO getOrgArchiveRegisterCardAlter(Long aaz001) throws AppException {
/* 528 */     HBSession sess = HBUtil.getHBSession();
/* 529 */     Query query = sess.createQuery("from Ab58 a where a.aaz001=:aaz001 and a.aab452='1'");
/* 530 */     query.setLong("aaz001", aaz001.longValue());
/* 531 */     Ab58 ab58 = (Ab58)query.uniqueResult();
/* 532 */     OrgArchiveRegisterCardAlterDTO dto = new OrgArchiveRegisterCardAlterDTO();
/* 533 */     if (ab58 != null) {
/* 534 */       CopyIgnoreProperty.copy(ab58, dto);
/*     */     }
/* 536 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAe52Data(Long aaz001) throws AppException {
/* 547 */     HBSession sess = HBUtil.getHBSession();
/* 548 */     List<Ae52> ae52List = sess.createQuery(
/* 549 */         "from Ae52 a where a.aaz001=" + aaz001).list();
/* 550 */     NetDeclareDTO dto = new NetDeclareDTO();
/* 551 */     List<NetDeclareDTO.Net_Ae52> net_ae52Lst = new ArrayList<NetDeclareDTO.Net_Ae52>();
/* 552 */     for (int i = 0; i < ae52List.size(); i++) {
/* 553 */       Ae52 ae52 = ae52List.get(i);
/* 554 */       dto.getClass(); NetDeclareDTO.Net_Ae52 net_ae52 = new NetDeclareDTO.Net_Ae52(dto);
/* 555 */       CopyIgnoreProperty.copy(ae52, net_ae52);
/* 556 */       net_ae52.setFlag(Boolean.valueOf(true));
/* 557 */       net_ae52Lst.add(net_ae52);
/*     */     } 
/* 559 */     JSONArray ae52Data = JSONArray.fromObject(net_ae52Lst);
/* 560 */     return ae52Data.toString();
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
/*     */   public Long getAaz157ForPersonInsureTerminate(Long aac001, Long aaz001, String aae140) throws AppException {
/* 572 */     HBSession sess = HBUtil.getHBSession();
/* 573 */     Query query = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aaz001=:aaz001 and a.aae140=:aae140 and a.aac031='1' and rownum=1");
/* 574 */     query.setLong("aac001", aac001.longValue());
/* 575 */     query.setLong("aaz001", aaz001.longValue());
/* 576 */     query.setString("aae140", aae140);
/* 577 */     Ac20 ac20 = (Ac20)query.uniqueResult();
/* 578 */     return ac20.getAaz157();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void operationAudit(Long aaz002, String aac001, String aaz001) throws AppException {
/* 589 */     HBSession sess = HBUtil.getHBSession();
/* 590 */     Operationaudit audit = new Operationaudit();
/* 591 */     Long opseno = Long.valueOf(HBUtil.getSequence("SB_OPSENO"));
/* 592 */     audit.setOpseno(opseno);
/* 593 */     audit.setSeno(aaz002);
/* 594 */     audit.setAuflag("1");
/* 595 */     sess.save(audit);
/* 596 */     SbdsUserlog log = new SbdsUserlog();
/* 597 */     log.setOpseno(opseno);
/* 598 */     log.setAac001(aac001);
/* 599 */     log.setAab001(aaz001);
/* 600 */     log.setFunctionid("4db867f6e6381118207963fbfc9edaf9");
/* 601 */     log.setAae002(Integer.valueOf(Integer.parseInt(DateUtil.sysDateToNum().toString().substring(0, 6))));
/* 602 */     log.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 603 */     log.setAae036(HBUtil.getSysdate());
/* 604 */     log.setEae024("0");
/* 605 */     sess.save(log);
/*     */   }
/*     */   
/*     */   public void auditBusLog(Long aaz002, String aae016, String busType) throws AppException {
/* 609 */     BusinessLogDTO busLogDTO = new BusinessLogDTO();
/* 610 */     busLogDTO.setAaz002(aaz002);
/* 611 */     busLogDTO.setAae016(aae016);
/* 612 */     busLogDTO.setBusType(busType);
/*     */ 
/*     */     
/* 615 */     if (busLogDTO.getAaz002() == null || busLogDTO.getBusType() == null) {
/* 616 */       throw new AppException("涓氬姟鏃ュ織ID閿欒銆佷笟鍔＄被鍨嬮敊璇?");
/*     */     }
/* 618 */     Ae02 ae02 = (Ae02)HBUtil.getHBSession().load(Ae02.class, busLogDTO.getAaz002());
/*     */ 
/*     */     
/* 621 */     if (busLogDTO.getAae016() == null) {
/* 622 */       throw new AppException("澶嶆牳鏍囧織閿欒!");
/*     */     }
/* 624 */     ae02.setAae016(busLogDTO.getAae016());
/*     */     
/* 626 */     if (busLogDTO.getAae002() != null) {
/* 627 */       ae02.setAae284(busLogDTO.getAae284());
/*     */     } else {
/* 629 */       ae02.setAae284(getBusinessPeriod(busLogDTO.getBusType()));
/*     */     } 
/*     */     
/* 632 */     ae02.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*     */     
/* 634 */     ae02.setAae016(busLogDTO.getAae016());
/* 635 */     ae02.setAae218(HBUtil.getSysdate());
/*     */     
/* 637 */     HBUtil.getHBSession().update(ae02);
/*     */   }
/*     */ 
/*     */   
/*     */   private Long getBusinessPeriod(String busType) throws AppException {
/* 642 */     SysCal sysCal = new SysCal();
/* 643 */     if (busType.equals("1"))
/* 644 */       return sysCal.getOpym(); 
/* 645 */     if (busType.equals("2"))
/*     */     {
/* 647 */       return sysCal.getPyym();
/*     */     }
/* 649 */     throw new AppException("涓氬姟绫诲瀷閿欒");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void paybasedeclare(NetDeclareDTO netDeclareDto) throws AppException {
/* 659 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 661 */     Long aaz002 = null;
/*     */     try {
/* 663 */       aaz002 = BusinessLogBS.initializeBusLog("A40007", "1");
/* 664 */     } catch (Exception e) {
/* 665 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 667 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 668 */     eventDto.setAaz002(aaz002);
/* 669 */     eventDto.setAaz309("AC04");
/* 670 */     Long aaz308 = null;
/*     */     try {
/* 672 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 673 */     } catch (Exception e) {
/* 674 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!");
/*     */     } 
/* 676 */     Ac04 ac04 = new Ac04();
/* 677 */     ac04.setAaz308(aaz308);
/* 678 */     ac04.setAaz001(netDeclareDto.getAc04().getAab001());
/* 679 */     CopyIgnoreProperty.copy(netDeclareDto.getAc04(), ac04);
/*     */     
/* 681 */     sess.save(ac04);
/* 682 */     operationAudit(aaz002, null, ac04.getAaz001().toString());
/* 683 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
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
/*     */   public List<PasswordChangeDTO> queryPswChangeInfo(String aae135, String eab001, String changedate) throws AppException {
/* 697 */     int i = 0;
/* 698 */     HBSession session = HBUtil.getHBSession();
/* 699 */     CommonQueryBS query = new CommonQueryBS();
/* 700 */     query.setConnection(session.connection());
/* 701 */     List<PasswordChangeDTO> list = new ArrayList<PasswordChangeDTO>();
/* 702 */     String sql = "  Select numberid,eab001,aac003,aae044,o_psw, n_psw,decode(x.type,'1','鍗曚綅淇敼','2','涓汉淇敼') type,changedate From (Select t.Numberid,'' Eab001,a.Aac003,'' Aae044,t.o_Psw,t.n_Psw,t.Type,t.Changedate From User_Password_Log t, Ac01 a Where t.Numberid = '" + 
/*     */       
/* 704 */       aae135 + "' And Length(t.Numberid) = 18 And t.Numberid = a.Aae135 Union All Select t.Numberid,a.eab001," + 
/* 705 */       "'' Aac003,b.Aae044 Aae044,t.o_Psw,t.n_Psw,t.Type,t.Changedate From User_Password_Log t, Ab01 a, Ae10 b Where t.Numberid = '" + eab001 + "' " + 
/* 706 */       "And Length(t.Numberid) < 18 And t.Numberid = a.Eab001 And a.Aaz001 = b.Aaz001) x";
/* 707 */     if (eab001 != null && !eab001.equalsIgnoreCase("")) {
/* 708 */       sql = String.valueOf(sql) + " where x.Numberid='" + eab001 + "'";
/* 709 */       i = 1;
/*     */     } 
/* 711 */     if (aae135 != null && !aae135.equalsIgnoreCase("")) {
/* 712 */       if (i == 0) {
/* 713 */         sql = String.valueOf(sql) + " where x.Numberid='" + aae135 + "'";
/*     */       } else {
/* 715 */         sql = String.valueOf(sql) + " and x.Numberid='" + aae135 + "'";
/*     */       } 
/*     */     }
/*     */     
/* 719 */     if (changedate != null && !changedate.equalsIgnoreCase("")) {
/* 720 */       if (i == 0) {
/* 721 */         sql = String.valueOf(sql) + " where to_char(x.changedate,'yyyy-mm-dd')='" + changedate + "'";
/*     */       } else {
/* 723 */         sql = String.valueOf(sql) + " and to_char(x.changedate,'yyyy-mm-dd')='" + changedate + "'";
/*     */       } 
/*     */     }
/*     */     
/* 727 */     query.setQuerySQL(sql);
/* 728 */     Vector<?> vector = query.query();
/* 729 */     Iterator<?> iterator = vector.iterator();
/* 730 */     if (iterator.hasNext()) {
/* 731 */       while (iterator.hasNext()) {
/* 732 */         PasswordChangeDTO dto = new PasswordChangeDTO();
/* 733 */         HashMap tmp = (HashMap)iterator.next();
/* 734 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 735 */         list.add(dto);
/*     */       } 
/*     */     }
/* 738 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveNetFiveInsurereg(NetFiveInsureregApplyDTO dto) throws AppException {
/*     */     Long aaz308;
/* 747 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 748 */     eventDto.setAaz002(dto.getAaz002());
/* 749 */     eventDto.setAaz309("CAudit");
/* 750 */     HBSession sess = HBUtil.getHBSession();
/* 751 */     CommonAudit audit = new CommonAudit();
/*     */     
/*     */     try {
/* 754 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 755 */     } catch (Exception e) {
/* 756 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/* 758 */     String jsonchan = "{'aaz001':" + dto.getAaz001() + ",'eab001':'" + dto.getEab001() + "'," + 
/* 759 */       "'aae044':'" + dto.getAae044() + "','aab030':'" + dto.getAab030() + "','aae045':'" + dto.getAae045() + "'," + 
/* 760 */       "'ezb001':'" + dto.getEzb001() + "','aae011':'" + dto.getAae011() + "','aae005':'" + dto.getAae005() + "'" + 
/* 761 */       ",'eac101':'" + dto.getEac101() + "','aae006':'" + dto.getAae006() + "','aaz002':" + dto.getAaz002() + ",'flag':'" + dto.getFlag() + "'}";
/* 762 */     audit.setAaz308(aaz308);
/* 763 */     audit.setJsonchan(jsonchan);
/* 764 */     sess.save(audit);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void auditNetFiveInsurereg(Long aaz002) throws AppException {
/* 774 */     HBSession sess = HBUtil.getHBSession();
/* 775 */     Query query = sess.createQuery("from CommonAudit b where b.aaz308 = (select a.aaz308 from Aa50 a where a.aaz002 =:aaz002 and a.aaz309='CAudit')");
/* 776 */     query.setLong("aaz002", aaz002.longValue());
/* 777 */     CommonAudit audit = (CommonAudit)query.uniqueResult();
/* 778 */     JSONObject obj = JSONObject.fromObject(audit.getJsonchan().replaceAll("'", "\""));
/* 779 */     query = sess.createQuery("from Ea08 a where a.aaz001=:aaz001");
/* 780 */     query.setLong("aaz001", obj.getLong("aaz001"));
/* 781 */     Ea08 ea08 = (Ea08)query.uniqueResult();
/* 782 */     if (ea08 == null) {
/* 783 */       ea08 = new Ea08();
/* 784 */       if (obj.containsKey("aae005")) {
/* 785 */         ea08.setAae005(obj.getString("aae005"));
/*     */       }
/* 787 */       ea08.setAae006(obj.getString("aae006"));
/* 788 */       ea08.setEab001(obj.getString("eab001"));
/* 789 */       ea08.setAab030(obj.getString("aab030"));
/* 790 */       ea08.setAae011(obj.getString("aae011"));
/* 791 */       ea08.setAae044(obj.getString("aae044"));
/* 792 */       ea08.setAae045(obj.getString("aae045"));
/* 793 */       ea08.setAaz001(Long.valueOf(obj.getLong("aaz001")));
/* 794 */       ea08.setAaz308(audit.getAaz308());
/* 795 */       if (obj.containsKey("eac101")) {
/* 796 */         ea08.setEac101(obj.getString("eac101"));
/*     */       }
/* 798 */       if (obj.containsKey("flag") && "1".equalsIgnoreCase(obj.getString("flag"))) {
/* 799 */         ea08.setAae016("2");
/*     */       } else {
/* 801 */         ea08.setAae016("9");
/*     */       } 
/* 803 */       ea08.setEzb001(obj.getString("ezb001"));
/* 804 */       sess.save(ea08);
/*     */     } else {
/*     */       
/* 807 */       if (obj.containsKey("aae005")) {
/* 808 */         ea08.setAae005(obj.getString("aae005"));
/*     */       }
/* 810 */       ea08.setAae006(obj.getString("aae006"));
/* 811 */       ea08.setAae011(obj.getString("aae011"));
/* 812 */       ea08.setAaz001(Long.valueOf(obj.getLong("aaz001")));
/* 813 */       ea08.setAaz308(audit.getAaz308());
/* 814 */       if (obj.containsKey("eac101")) {
/* 815 */         ea08.setEac101(obj.getString("eac101"));
/*     */       }
/* 817 */       if (obj.containsKey("flag") && "1".equalsIgnoreCase(obj.getString("flag"))) {
/* 818 */         ea08.setAae016("2");
/*     */       } else {
/* 820 */         ea08.setAae016("9");
/*     */       } 
/* 822 */       ea08.setEzb001(obj.getString("ezb001"));
/* 823 */       sess.update(ea08);
/*     */     } 
/*     */     
/*     */     try {
/* 827 */       sess.flush();
/* 828 */       CallableStatement proc = sess.connection().prepareCall("{ call Netp_Netdeclareverify.Orgnetdeclarefiveinsure(?) }");
/* 829 */       proc.setLong(1, obj.getLong("aaz001"));
/* 830 */       proc.execute();
/* 831 */       if (proc != null) {
/* 832 */         proc.close();
/*     */       }
/* 834 */     } catch (Exception e) {
/* 835 */       if (e instanceof AppException) {
/* 836 */         throw (AppException)e;
/*     */       }
/* 838 */       throw new AppException("鍗曚綅娉ㄥ唽澶辫触!", e);
/*     */     } 
/* 840 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public NetFiveInsureregApplyDTO getHistoryApplyInfo(Long aaz001) throws AppException {
/* 849 */     HBSession sess = HBUtil.getHBSession();
/* 850 */     Query query = sess.createQuery("from Ea08 a where a.aaz308 = (select max(b.aaz308) from Ea08 b where b.aaz001=:aaz001)");
/* 851 */     query.setLong("aaz001", aaz001.longValue());
/* 852 */     Ea08 ea08 = (Ea08)query.uniqueResult();
/* 853 */     NetFiveInsureregApplyDTO dto = null;
/* 854 */     if (ea08 != null) {
/* 855 */       dto = new NetFiveInsureregApplyDTO();
/* 856 */       CopyIgnoreProperty.copy(ea08, dto);
/*     */     } 
/* 858 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<PaymentDeclareDateControlDTO> getHistoryDateControlInfo() throws AppException {
/* 868 */     HBSession sess = HBUtil.getHBSession();
/* 869 */     Query query = sess.createQuery("from Ea09 a order by a.aae001 desc");
/* 870 */     List<Ea09> ea09Lst = query.list();
/* 871 */     PaymentDeclareDateControlDTO dto = null;
/* 872 */     List<PaymentDeclareDateControlDTO> dtoLst = new ArrayList<PaymentDeclareDateControlDTO>();
/* 873 */     for (int i = 0; i < ea09Lst.size(); i++) {
/* 874 */       Ea09 ea09 = ea09Lst.get(i);
/* 875 */       dto = new PaymentDeclareDateControlDTO();
/* 876 */       CopyIgnoreProperty.copy(ea09, dto);
/* 877 */       dtoLst.add(dto);
/*     */     } 
/* 879 */     return dtoLst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void savePaymentDeclareDateControl(PaymentDeclareDateControlDTO dto) throws AppException {
/* 889 */     HBSession sess = HBUtil.getHBSession();
/* 890 */     Query query = sess.createQuery("from Ea09 a order by a.aae001 desc");
/* 891 */     List<Ea09> ea09Lst = query.list();
/* 892 */     for (int i = 0; i < ea09Lst.size(); i++) {
/* 893 */       Ea09 ea09 = ea09Lst.get(i);
/* 894 */       sess.delete(ea09);
/*     */     } 
/* 896 */     sess.flush();
/* 897 */     JSONArray dateList = JSONArray.fromObject(dto.getDateData());
/* 898 */     for (int j = 0; j < dateList.size(); j++) {
/* 899 */       JSONObject jObj = dateList.getJSONObject(j);
/*     */       try {
/* 901 */         dto.setAae001(Long.valueOf(jObj.getLong("aae001")));
/* 902 */       } catch (Exception e) {
/* 903 */         throw new AppException("骞村害杈撳叆鍑洪敊锛侊紒锛?);
/*     */       } 
/* 905 */       dto.setAae013(jObj.getString("aae013"));
/*     */       try {
/* 907 */         dto.setEza003(
/* 908 */             DateUtil.stringToDate(jObj.getString("eza003"), "yyyy-MM-dd"));
/* 909 */       } catch (Exception e) {
/* 910 */         throw new AppException("寮€濮嬫棩鏈熻緭鍏ュ嚭閿欙紒锛侊紒");
/*     */       } 
/*     */       try {
/* 913 */         dto.setEza004(
/* 914 */             DateUtil.stringToDate(jObj.getString("eza004"), "yyyy-MM-dd"));
/* 915 */       } catch (Exception e) {
/* 916 */         throw new AppException("缁撴潫鏃ユ湡杈撳叆鍑洪敊锛侊紒锛?);
/*     */       } 
/* 918 */       Ea09 ea09 = new Ea09();
/* 919 */       CopyIgnoreProperty.copy(dto, ea09);
/* 920 */       sess.save(ea09);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\netdeclare\bs\NetDeclareBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
