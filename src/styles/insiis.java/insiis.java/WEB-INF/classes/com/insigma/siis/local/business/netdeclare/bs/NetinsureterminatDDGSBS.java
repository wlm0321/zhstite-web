/*     */ package WEB.com.insigma.siis.local.business.netdeclare.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgArchiveregEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac05;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac25;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac24;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ea31;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetAb02DTO;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetDeclarePublicBS;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetInsureTerminatDDGSDTO;
/*     */ import com.insigma.siis.local.business.netdeclare.entity.NETAE10;
/*     */ import com.insigma.siis.local.business.netdeclare.entity.NETAE11;
/*     */ import com.insigma.siis.local.business.netdeclare.entity.NetAc22;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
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
/*     */ public class NetinsureterminatDDGSBS
/*     */ {
/*     */   private List<Ac05> ac05List;
/*     */   private Long aaz308_all;
/*     */   private List<Long> aaz308Lst;
/*     */   
/*     */   public NetinsureterminatDDGSBS() {
/*  53 */     if (this.ac05List == null)
/*  54 */       this.ac05List = new ArrayList<Ac05>(); 
/*  55 */     if (this.aaz308Lst == null) {
/*  56 */       this.aaz308Lst = new ArrayList<Long>();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public String getError(String aac001, String aaz001, String aae135) throws AppException {
/*  62 */     HBSession sess = HBUtil.getHBSession();
/*  63 */     String s = "4";
/*  64 */     String sql3 = "SELECT a FROM Ac20 a WHERE a.aac001=" + aac001 + 
/*  65 */       " and a.aaz001=" + aaz001;
/*  66 */     Query query3 = sess.createQuery(sql3);
/*  67 */     List<Ac20> list3 = query3.list();
/*     */     
/*  69 */     if (list3.size() <= 0) {
/*  70 */       s = "0";
/*     */     } else {
/*     */       
/*  73 */       String sql4 = "SELECT a FROM Ac01 a WHERE a.aae135='" + aae135 + 
/*  74 */         "'";
/*  75 */       Query query4 = sess.createQuery(sql4);
/*  76 */       List<Ac20> list4 = query4.list();
/*  77 */       if (list4.size() <= 1) {
/*  78 */         String sql2 = "SELECT a.* FROM ac02 a,ac20 ac20 WHERE a.aac008='1' and a.aac001=" + 
/*  79 */           aac001 + " and a.aae140='30' and a.aaz159=ac20.aaz159 and a.aac001=ac20.aac001 and ac20.eac066='130' ";
/*  80 */         SQLQuery sQLQuery = sess.createSQLQuery(sql2);
/*  81 */         List<Object> list2 = sQLQuery.list();
/*  82 */         if (list2.size() <= 0) {
/*  83 */           s = "1";
/*     */         } else {
/*  85 */           String sql1 = "SELECT a FROM Ac20 a WHERE a.aac031='1' and a.aac001=" + 
/*  86 */             aac001 + 
/*  87 */             " and a.aaz001=" + 
/*  88 */             aaz001 + 
/*  89 */             " and a.aae140='30' and eac066='130'";
/*  90 */           Query query1 = sess.createQuery(sql1);
/*  91 */           List<Ac20> list1 = query1.list();
/*  92 */           if (list1.size() <= 0) {
/*  93 */             s = "2";
/*     */           }
/*     */         }
/*     */       
/*     */       } else {
/*     */         
/*  99 */         s = "3";
/*     */       } 
/*     */     } 
/*     */     
/* 103 */     return s;
/*     */   }
/*     */   
/*     */   public List getRegInfo(String aaz001, String aae135) throws AppException {
/* 107 */     SQLQuery query = 
/* 108 */       HBUtil.getHBSession()
/* 109 */       .createSQLQuery(
/* 110 */         "select a.aae140 aae140,a.aaz289 aaz289,c.aab050 aac030 FROM ac20 a,ac01 b,ac02 c WHERE c.aac001=b.aac001 and a.aaz159=c.aaz159 and a.aaz001=" + 
/*     */         
/* 112 */         aaz001 + " and b.aae135='" + 
/* 113 */         aae135 + "'");
/* 114 */     List list = query.list();
/* 115 */     List<NetAc22> Ac22Lst = new ArrayList();
/* 116 */     Iterator<Object[]> it = list.iterator();
/* 117 */     while (it.hasNext()) {
/* 118 */       NetAc22 ac22 = new NetAc22();
/* 119 */       Object[] obj = it.next();
/* 120 */       if (obj[0] != null) {
/* 121 */         ac22.setAAE140(obj[0].toString());
/*     */       }
/* 123 */       if (obj[1] != null) {
/* 124 */         ac22.setAAA042(Long.valueOf(obj[1].toString()));
/*     */       }
/* 126 */       if (obj[2] != null) {
/* 127 */         ac22.setAAC030(obj[2].toString());
/*     */       }
/* 129 */       Ac22Lst.add(ac22);
/*     */     } 
/* 131 */     if (Ac22Lst.size() <= 0) {
/* 132 */       throw new AppException("娌℃湁绗﹀悎鏉′欢鐨勪俊鎭紒");
/*     */     }
/* 134 */     return Ac22Lst;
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
/*     */   public List getPerInsuerTerminatInfo(String aac001, String aaz001, String cae005) throws AppException {
/* 150 */     HBSession sess = HBUtil.getHBSession();
/* 151 */     StringBuffer buff = new StringBuffer(
/* 152 */         "SELECT  a.cae001,to_char(b.cae005,'yyyy-mm-dd') cae005,c.eac001,c.aac001,d.aab001,e.aab004,c.aac003,c.aae135,to_char(a.aae035,'yyyy-mm-dd'),Sbp_Public.f_Get_Codeview('AAE160', a.aae160) aae160,a.aab001 aaz001 from netrep_jxv6.net_ac23@SB_NET_LINK a,netrep_jxv6.net_ae10@SB_NET_LINK b,ac01 c,ab01 d,ae10 e WHERE a.cae001=b.cae001 AND a.aac001=c.aac001 and d.aaz001=a.aab001 and e.aaz001=d.aaz001 and b.cae002 in ('45') and b.cae006='2' and b.cae004='1'");
/*     */ 
/*     */     
/* 155 */     if (aac001 != null && !"".equalsIgnoreCase(aac001)) {
/* 156 */       buff.append(" and a.aac001='" + aac001 + "'");
/*     */     }
/* 158 */     if (aaz001 != null && !"".equalsIgnoreCase(aaz001)) {
/* 159 */       buff.append(" and a.aab001='" + aaz001 + "'");
/*     */     }
/* 161 */     if (cae005 != null && !"".equalsIgnoreCase(cae005)) {
/* 162 */       buff.append(" and to_char(b.cae005,'yyyy-mm-dd')='" + cae005 + "'");
/*     */     }
/* 164 */     buff.append(" order by cae005,c.eac001");
/* 165 */     SQLQuery sQLQuery = sess.createSQLQuery(buff.toString());
/* 166 */     List list = sQLQuery.list();
/* 167 */     if (list.size() <= 0) {
/* 168 */       throw new AppException("娌℃湁绗﹀悎鏉′欢鐨勪俊鎭紒");
/*     */     }
/* 170 */     return list;
/*     */   }
/*     */   
/*     */   public List getOrganizationInfo(String aaz001, String cae005) throws AppException {
/* 174 */     HBSession sess = HBUtil.getHBSession();
/* 175 */     StringBuffer buff = new StringBuffer(
/* 176 */         "SELECT distinct a.aab001 aaz001,d.aab001,e.aab004,d.aab023 from netrep_jxv6.net_ac23@SB_NET_LINK a,netrep_jxv6.net_ae10@SB_NET_LINK b,ac01 c,ab01 d,ae10 e WHERE a.cae001=b.cae001 AND a.aac001=c.aac001 and d.aaz001=a.aab001 and e.aaz001=d.aaz001 and b.cae002 in ('45') and b.cae006='2' and b.cae004='1'");
/*     */ 
/*     */ 
/*     */     
/* 180 */     if (aaz001 != null && !"".equalsIgnoreCase(aaz001)) {
/* 181 */       buff.append(" and a.aab001='" + aaz001 + "'");
/*     */     }
/* 183 */     if (cae005 != null && !"".equalsIgnoreCase(cae005)) {
/* 184 */       buff.append(" and to_char(b.cae005,'yyyy-mm-dd')='" + cae005 + "'");
/*     */     }
/* 186 */     SQLQuery sQLQuery = sess.createSQLQuery(buff.toString());
/* 187 */     List list = sQLQuery.list();
/* 188 */     return list;
/*     */   }
/*     */   
/*     */   public void save(NetInsureTerminatDDGSDTO dto) throws AppException {
/* 192 */     HBSession sess = HBUtil.getHBSession();
/* 193 */     NetDeclarePublicBS ndpbs = new NetDeclarePublicBS();
/* 194 */     SysCal syscal = new SysCal();
/* 195 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 196 */     JSONArray jList = JSONArray.fromObject(dto.getAaa());
/* 197 */     OrgArchiveregEventBS bs = new OrgArchiveregEventBS();
/* 198 */     for (int i = 0; i < jList.size(); i++) {
/* 199 */       ShuXingAlterBS ppbs = new ShuXingAlterBS();
/* 200 */       JSONObject jObj = jList.getJSONObject(i);
/* 201 */       String aae011 = SysUtil.getCacheCurrentUser().getUser()
/* 202 */         .getUsername();
/* 203 */       Date aae036 = (new SysCal()).getSysdate();
/* 204 */       boolean checked = jObj.getBoolean("check");
/* 205 */       if (checked) {
/* 206 */         Long aaz308 = null;
/* 207 */         Long aaz001 = Long.valueOf(jObj.getLong("aaz001"));
/* 208 */         Long aac001 = Long.valueOf(jObj.getLong("aac001"));
/* 209 */         Long cae001 = Long.valueOf(jObj.getLong("cae001"));
/* 210 */         String flag = jObj.getString("flag");
/* 211 */         String cae006 = "5";
/* 212 */         ndpbs.updateNet_ae02(cae001, cae006);
/* 213 */         String aae0035 = jObj.getString("aae035");
/* 214 */         String[] aae = aae0035.split("-");
/* 215 */         String aae035 = String.valueOf(aae[0]) + aae[1] + aae[2];
/* 216 */         String aae160 = jObj.getString("aae160");
/*     */ 
/*     */ 
/*     */         
/* 220 */         if (flag.equalsIgnoreCase("0")) {
/* 221 */           List<Ac20> ac20List = findInsureInfo(aac001, aaz001);
/*     */           
/* 223 */           if (ac20List != null && !ac20List.isEmpty()) {
/* 224 */             for (int j = 0; j < ac20List.size(); j++) {
/*     */               
/* 226 */               eventDto.setAaz002(dto.getAaz002());
/* 227 */               eventDto.setAaz309("AC05");
/* 228 */               Ac05 ac05 = new Ac05();
/*     */               try {
/* 230 */                 aaz308 = 
/* 231 */                   BusinessLogBS.initializeBusEvent(eventDto);
/* 232 */               } catch (Exception e) {
/* 233 */                 throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!");
/*     */               } 
/* 235 */               ac05.setAaz308(aaz308);
/* 236 */               ac05.setAae035(Long.valueOf(aae035));
/* 237 */               ac05.setAaz159(Long.valueOf((
/* 238 */                     (Ac20)ac20List.get(j)).getAaz159().longValue()));
/* 239 */               ac05.setAaz157(Long.valueOf((
/* 240 */                     (Ac20)ac20List.get(j)).getAaz157().longValue()));
/* 241 */               ac05.setAae160(aae160);
/* 242 */               ac05.setAae036(aae036);
/* 243 */               ac05.setAae011(aae011);
/* 244 */               sess.save(ac05);
/*     */               
/* 246 */               Ac24 ac24 = new Ac24();
/* 247 */               ac24.setAaz308(aaz308);
/* 248 */               ac24.setEae001("AC20");
/* 249 */               ac24.setAaz162(Long.valueOf(
/* 250 */                     HBUtil.getSequence("SQ_AAZ162")));
/* 251 */               ac24.setAae122("AAC031");
/* 252 */               String aac031 = ((Ac20)ac20List.get(j)).getAac031();
/* 253 */               ac24.setAae123(aac031);
/* 254 */               ac24.setAae124("3");
/* 255 */               ac24.setAae121("涓汉缂磋垂鐘舵€?);
/* 256 */               sess.save(ac24);
/*     */             } 
/*     */           }
/*     */ 
/*     */ 
/*     */           
/* 262 */           NETAE10 net = (NETAE10)sess.get(NETAE10.class, cae001);
/* 263 */           net.setCAE006("5");
/* 264 */           net.setCAE009("瀹℃牳閫氳繃锛?);
/* 265 */           sess.update(net);
/* 266 */           NETAE11 ae11 = new NETAE11();
/* 267 */           String name = SysUtil.getCacheCurrentUser().getUser()
/* 268 */             .getUsername();
/* 269 */           ae11.setCae001(cae001);
/* 270 */           ae11.setCae006("5");
/* 271 */           ae11.setCae007(name);
/* 272 */           ae11.setCae008(HBUtil.getSysdate());
/* 273 */           sess.save(ae11);
/* 274 */           sess.flush();
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<NetAb02DTO> getAae140ByAaz001(Long aaz001) throws AppException {
/* 285 */     HBSession sess = HBUtil.getHBSession();
/* 286 */     StringBuffer buff = new StringBuffer(
/* 287 */         "SELECT a.aab001,a.aae140,a.aab050,a.aab051,a.aaa042 FROM netrep_jxv6.net_ab02@SB_NET_LINK a");
/* 288 */     SQLQuery sQLQuery = sess.createSQLQuery(buff.toString());
/* 289 */     List<NetAb02DTO> list = sQLQuery.list();
/* 290 */     if (list.size() <= 0) {
/* 291 */       throw new AppException("璇ュ崟浣嶄笅娌℃湁鍙備繚闄╃锛?);
/*     */     }
/* 293 */     return list;
/*     */   }
/*     */   
/*     */   public String getEaa035ByAab033(String aab033) throws AppException {
/* 297 */     String eaa035 = null;
/* 298 */     if (aab033 == "2" || aab033 == "6" || aab033 == "7") {
/* 299 */       eaa035 = "1";
/*     */     } else {
/* 301 */       eaa035 = "2";
/*     */     } 
/* 303 */     return eaa035;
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
/*     */   public List<Ac20> findInsureInfo(Long aac001, Long aaz001) throws AppException {
/* 316 */     Query query = 
/* 317 */       HBUtil.getHBSession()
/* 318 */       .createQuery(
/* 319 */         "Select a from Ac20 a,Ac02 b where a.aaz159=b.aaz159 and a.eac066='130' and aae140='30' and  a.aaz001=:aaz001 and a.aac031 in ('1','2') and  a.aac001=:aac001 ");
/* 320 */     query.setLong("aac001", aac001.longValue());
/* 321 */     query.setLong("aaz001", aaz001.longValue());
/* 322 */     List<Ac20> ac20Lst = query.list();
/* 323 */     if (ac20Lst == null || ac20Lst.isEmpty()) {
/* 324 */       return null;
/*     */     }
/* 326 */     return ac20Lst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveFail(NetInsureTerminatDDGSDTO dto) throws AppException {
/* 335 */     HBSession sess = HBUtil.getHBSession();
/* 336 */     JSONArray jList = JSONArray.fromObject(dto.getAaa());
/* 337 */     for (int i = 0; i < jList.size(); i++) {
/* 338 */       JSONObject jObj = jList.getJSONObject(i);
/* 339 */       boolean checked = jObj.getBoolean("check");
/* 340 */       if (checked) {
/* 341 */         Long cae001 = Long.valueOf(jObj.getLong("cae001"));
/* 342 */         String cae009 = jObj.getString("cae009");
/* 343 */         List<NETAE10> li = sess.createQuery("from NETAE10 where cae001=" + cae001).list();
/* 344 */         if (li.size() > 0) {
/* 345 */           ((NETAE10)li.get(0)).setCAE006("6");
/* 346 */           ((NETAE10)li.get(0)).setCAE009(cae009);
/* 347 */           sess.update(li.get(0));
/* 348 */           NETAE11 ae11 = new NETAE11();
/* 349 */           String name = SysUtil.getCacheCurrentUser().getUser()
/* 350 */             .getUsername();
/* 351 */           ae11.setCae001(cae001);
/* 352 */           ae11.setCae006("6");
/* 353 */           ae11.setCae007(name);
/* 354 */           ae11.setCae008(HBUtil.getSysdate());
/* 355 */           ae11.setCae009(cae009);
/* 356 */           sess.saveOrUpdate(ae11);
/* 357 */           sess.flush();
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 370 */     HBSession session = HBUtil.getHBSession();
/* 371 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 372 */     SysCal syscal = new SysCal();
/* 373 */     ArchivesPublicBS bs = new ArchivesPublicBS();
/* 374 */     List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>();
/* 375 */     for (int i = 0; i < this.ac05List.size(); i++) {
/* 376 */       Long aaz157 = ((Ac05)this.ac05List.get(i)).getAaz157();
/* 377 */       Query query_ac20 = session
/* 378 */         .createQuery("from Ac20 a where a.aaz157=:aaz157");
/* 379 */       query_ac20.setLong("aaz157", aaz157.longValue());
/* 380 */       List<Ac20> ac20Lst = query_ac20.list();
/* 381 */       if (ac20Lst != null && !ac20Lst.isEmpty()) {
/* 382 */         for (int j = 0; j < ac20Lst.size(); j++) {
/* 383 */           ((Ac20)ac20Lst.get(j)).setAac031("3");
/*     */           
/* 385 */           ((Ac20)ac20Lst.get(j)).setAaz308(((Ac05)this.ac05List.get(i)).getAaz308());
/* 386 */           ((Ac20)ac20Lst.get(j)).setAae011(
/* 387 */               SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 388 */           ((Ac20)ac20Lst.get(j)).setAae036(HBUtil.getSysdate());
/* 389 */           session.update(ac20Lst.get(j));
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*     */         }
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       }
/*     */       else {
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 405 */         Query query_ac25 = session
/* 406 */           .createQuery("from Ac25 a where a.aaz157=:aaz157");
/* 407 */         query_ac25.setLong("aaz157", aaz157.longValue());
/* 408 */         List<Ac25> ac25Lst = query_ac25.list();
/* 409 */         Ac25 ac25 = ac25Lst.get(0);
/* 410 */         Ea31 ea31 = new Ea31();
/* 411 */         CopyEventBeanExtends.copy(ac25, ea31);
/* 412 */         ea31.setEac123(Long.valueOf(HBUtil.getSequence("SQ_EAC123")));
/* 413 */         ea31.setAae031(((Ac05)this.ac05List.get(i)).getAae035());
/* 414 */         ea31.setAae002(syscal.getOpym());
/* 415 */         session.save(ea31);
/* 416 */         ac25.setAac031("3");
/* 417 */         ac25.setAae002(syscal.getOpym());
/* 418 */         session.update(ac25);
/*     */       } 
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
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 433 */     Query query_ac05 = HBUtil.getHBSession().createQuery(
/* 434 */         "from Ac05 a where a.aaz308=:aaz308");
/* 435 */     query_ac05.setLong("aaz308", aaz308.longValue());
/* 436 */     List<Ac05> ac05Lst = query_ac05.list();
/* 437 */     if (ac05Lst != null && !ac05Lst.isEmpty()) {
/* 438 */       this.ac05List.addAll(ac05Lst);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void load1(Long aaz308) throws AppException {
/* 445 */     List<Long> list = new ArrayList<Long>();
/* 446 */     list.add(aaz308);
/* 447 */     this.aaz308Lst.addAll(list);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\netdeclare\bs\NetinsureterminatDDGSBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
