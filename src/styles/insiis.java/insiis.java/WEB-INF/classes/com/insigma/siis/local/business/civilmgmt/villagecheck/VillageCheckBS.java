/*     */ package WEB.com.insigma.siis.local.business.civilmgmt.villagecheck;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.comm.CodeManager;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac05;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac24;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac30;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac31;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc4;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc5;
/*     */ import com.insigma.siis.local.business.civilmgmt.villagecheck.ArchiveQueryDTO;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.module.civilmgmt.villagecheck.VillageCheckFormDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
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
/*     */ public class VillageCheckBS
/*     */ {
/*     */   public void save(VillageCheckFormDTO dto) throws AppException {
/*  39 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  41 */     Hkc5 hkc5 = (Hkc5)sess.createQuery("from Hkc5 where hkc001=" + dto.getHkc001()).uniqueResult();
/*  42 */     if (hkc5 == null) {
/*  43 */       throw new AppException("涓嶅瓨鍦ㄦ潙/绀惧尯瀹℃牳鎰忚锛?HKC5)");
/*     */     }
/*     */     
/*  46 */     hkc5.setHkc053("1");
/*  47 */     sess.update(hkc5);
/*     */     
/*  49 */     Hkc4 hkc4 = (Hkc4)sess.createQuery("from Hkc4 where hkc001=" + dto.getHkc001()).uniqueResult();
/*  50 */     if (hkc4 == null) {
/*  51 */       throw new AppException("涓嶅瓨鍦ㄥ鏍歌繘搴︿俊鎭紒(HKC4)");
/*     */     }
/*  53 */     hkc4.setAaz002(dto.getAaz002());
/*  54 */     hkc4.setHkc050("2");
/*  55 */     sess.update(hkc4);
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
/*     */   public ArchiveQueryDTO getPersonArchiveQuery(Long aac001, String flag) throws AppException {
/*  79 */     HBSession sess = HBUtil.getHBSession();
/*  80 */     ArchiveQueryDTO archiveQueryDTO = new ArchiveQueryDTO();
/*     */     
/*  82 */     if (flag.equalsIgnoreCase("change")) {
/*  83 */       List<ArchiveQueryDTO.ArchiveQueryInsurePara> queryLst = new ArrayList<ArchiveQueryDTO.ArchiveQueryInsurePara>();
/*  84 */       CommonQueryBS query_person = new CommonQueryBS();
/*  85 */       query_person.setConnection(sess.connection());
/*  86 */       String sql = "";
/*  87 */       if (aac001 != null && aac001.intValue() != 0) {
/*  88 */         sql = "and s.aac001='" + aac001 + "' ";
/*     */       }
/*  90 */       query_person.setQuerySQL("select /*+rule*/s.opseno,s.aae002,a.aae284,s.aac001,(select t.operatorname from sysuser t where lower(username)=lower(s.aae011)) aae011,(select t.operatorname from sysuser t where lower(username)=lower(a.aae014)) aae014,to_char(a.aae217,'yyyy-mm-dd hh24:mi:ss') as aae217,to_char(a.aae218,'yyyy-mm-dd hh24:mi:ss') as aae218,a.aaz002,a.aaa121,f.title,s.functionid, to_char(s.aae036,'yyyy-mm-dd hh24:mi:ss') as aae036 ,c.hkc001,d.aac003,d.aae135 from operationaudit o,sbds_userlog s,Ae02 a,sysfunction f,hkc5 b,hkc1 c ,ac01 d where  o.opseno(+)=s.opseno " + 
/*     */ 
/*     */ 
/*     */           
/*  94 */           sql + " and a.aaa121='H00001' and o.seno=a.aaz002(+) " + 
/*  95 */           " and s.aac001=to_char(b.aac001) and c.hkc001=b.hkc001 and a.aaz002=c.aaz002  and b.aac001=d.aac001" + 
/*  96 */           " and s.functionid=f.functionid(+) and s.eae024='0' and nvl(b.hkc053,'0')!='1' order by s.opseno desc");
/*  97 */       Vector<?> vector_person = query_person.query();
/*  98 */       Iterator<?> iterator_person = vector_person.iterator();
/*  99 */       ArchiveQueryDTO dto = new ArchiveQueryDTO();
/* 100 */       while (iterator_person.hasNext()) {
/*     */         
/* 102 */         HashMap tmp = (HashMap)iterator_person.next();
/* 103 */         dto.getClass(); ArchiveQueryDTO.ArchiveQueryInsurePara p = new ArchiveQueryDTO.ArchiveQueryInsurePara(dto);
/* 104 */         CopyIgnoreProperty.copyHashMap(tmp, p);
/* 105 */         p.setAae217(DateUtil.parseDateTime((String)tmp.get("aae217")));
/* 106 */         p.setAae218(DateUtil.parseDateTime((String)tmp.get("aae218")));
/* 107 */         p.setAae036(DateUtil.parseDateTime((String)tmp.get("aae036")));
/* 108 */         p.setAaa121(p.getTitle());
/* 109 */         p.setAae014(p.getAae011());
/* 110 */         p.setAae217(p.getAae036());
/* 111 */         p.setAae218(p.getAae036());
/* 112 */         queryLst.add(p);
/*     */       } 
/* 114 */       archiveQueryDTO.setPersonInsureChangeLst(queryLst);
/*     */     } 
/*     */ 
/*     */     
/* 118 */     return archiveQueryDTO;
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
/*     */   public ArchiveQueryDTO getPersonChangeInfo(Long aaz002, Boolean changeFlag, Boolean archiveFlag, Boolean propertyFlag) throws AppException {
/* 147 */     HBSession sess = HBUtil.getHBSession();
/* 148 */     ArchiveQueryDTO dto = new ArchiveQueryDTO();
/* 149 */     if (changeFlag.booleanValue()) {
/* 150 */       Query query_aa50 = sess.createQuery("from Aa50 a where a.aaz002=:aaz002 and a.aaz309=:aaz309");
/* 151 */       query_aa50.setLong("aaz002", aaz002.longValue());
/* 152 */       query_aa50.setString("aaz309", "AC05");
/* 153 */       List<Aa50> aa50Lst = query_aa50.list();
/* 154 */       List<ArchiveQueryDTO.ArchiveQueryInsureChangePara> pLst = new ArrayList<ArchiveQueryDTO.ArchiveQueryInsureChangePara>();
/*     */       
/* 156 */       for (int i = 0; i < aa50Lst.size(); i++) {
/* 157 */         Aa50 aa50 = aa50Lst.get(i);
/* 158 */         Query query_ac05 = sess.createQuery("from Ac05 a where a.aaz308=:aaz308 and a.aae160=:aae160");
/* 159 */         query_ac05.setLong("aaz308", aa50.getAaz308().longValue());
/* 160 */         query_ac05.setString("aae160", "332");
/* 161 */         List<Ac05> ac05Lst = query_ac05.list();
/* 162 */         if (ac05Lst.size() > 0) {
/* 163 */           Ac05 ac05 = ac05Lst.get(0);
/* 164 */           Query query_ac24 = sess.createQuery("from Ac24 a where a.aaz308=:aaz308");
/* 165 */           query_ac24.setLong("aaz308", ac05.getAaz308().longValue());
/* 166 */           List<Ac24> ac24Lst = query_ac24.list();
/* 167 */           for (int j = 0; j < ac24Lst.size(); j++) {
/* 168 */             dto.getClass(); ArchiveQueryDTO.ArchiveQueryInsureChangePara p = new ArchiveQueryDTO.ArchiveQueryInsureChangePara(dto);
/* 169 */             Ac24 ac24 = ac24Lst.get(j);
/* 170 */             p.setAae123(ac24.getAae123());
/* 171 */             p.setAae124(ac24.getAae124());
/* 172 */             if (ac24.getAae122().equalsIgnoreCase("AAC013")) {
/* 173 */               p.setAae123(CodeManager.getValueByCode("AAC013", ac24.getAae123()));
/* 174 */               p.setAae124(CodeManager.getValueByCode("AAC013", ac24.getAae124()));
/*     */             } 
/* 176 */             if (ac24.getAae122().equalsIgnoreCase("AAZ289")) {
/* 177 */               p.setAae123(CodeManager.getValueByCode("AAZ289", ac24.getAae123()));
/* 178 */               p.setAae124(CodeManager.getValueByCode("AAZ289", ac24.getAae124()));
/*     */             } 
/* 180 */             if (ac24.getAae122().equalsIgnoreCase("AAB033")) {
/* 181 */               p.setAae123(CodeManager.getValueByCode("AAB033", ac24.getAae123()));
/* 182 */               p.setAae124(CodeManager.getValueByCode("AAB033", ac24.getAae124()));
/*     */             } 
/* 184 */             if (ac24.getAae122().equalsIgnoreCase("EAC066")) {
/* 185 */               p.setAae123(CodeManager.getValueByCode("EAC066", ac24.getAae123()));
/* 186 */               p.setAae124(CodeManager.getValueByCode("EAC066", ac24.getAae124()));
/*     */             } 
/* 188 */             p.setAae121(ac24.getAae121());
/* 189 */             pLst.add(p);
/*     */           } 
/*     */         } 
/*     */       } 
/* 193 */       dto.setAc24Lst(pLst);
/*     */     } 
/* 195 */     if (archiveFlag.booleanValue()) {
/* 196 */       Query query_aa50 = sess.createQuery("from Aa50 a where a.aaz002=:aaz002 and a.aaz309=:aaz309");
/* 197 */       query_aa50.setLong("aaz002", aaz002.longValue());
/* 198 */       query_aa50.setString("aaz309", "AC30");
/* 199 */       List<Aa50> aa50Lst = query_aa50.list();
/* 200 */       List<ArchiveQueryDTO.ArchiveQueryInsureChangePara> pLst = new ArrayList<ArchiveQueryDTO.ArchiveQueryInsureChangePara>();
/*     */       
/* 202 */       for (int i = 0; i < aa50Lst.size(); i++) {
/* 203 */         Aa50 aa50 = aa50Lst.get(i);
/* 204 */         Query query_ac30 = sess.createQuery("from Ac30 a where a.aaz308=:aaz308");
/* 205 */         query_ac30.setLong("aaz308", aa50.getAaz308().longValue());
/* 206 */         List<Ac30> ac30Lst = query_ac30.list();
/* 207 */         if (ac30Lst.size() > 0) {
/* 208 */           Ac30 ac30 = ac30Lst.get(0);
/* 209 */           Query query_ac31 = sess.createQuery("from Ac31 a where a.aaz308=:aaz308");
/* 210 */           query_ac31.setLong("aaz308", ac30.getAaz308().longValue());
/* 211 */           List<Ac31> ac31Lst = query_ac31.list();
/* 212 */           for (int j = 0; j < ac31Lst.size(); j++) {
/* 213 */             dto.getClass(); ArchiveQueryDTO.ArchiveQueryInsureChangePara p = new ArchiveQueryDTO.ArchiveQueryInsureChangePara(dto);
/* 214 */             Ac31 ac31 = ac31Lst.get(j);
/* 215 */             p.setAae123(ac31.getAae123());
/* 216 */             p.setAae124(ac31.getAae124());
/* 217 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAA029")) {
/* 218 */               p.setAae123(CodeManager.getValueByCode("AAA029", ac31.getAae123()));
/* 219 */               p.setAae124(CodeManager.getValueByCode("AAA029", ac31.getAae124()));
/*     */             } 
/* 221 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAA130")) {
/* 222 */               p.setAae123(CodeManager.getValueByCode("AAA130", ac31.getAae123()));
/* 223 */               p.setAae124(CodeManager.getValueByCode("AAA130", ac31.getAae124()));
/*     */             } 
/* 225 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAC004")) {
/* 226 */               p.setAae123(CodeManager.getValueByCode("AAC004", ac31.getAae123()));
/* 227 */               p.setAae124(CodeManager.getValueByCode("AAC004", ac31.getAae124()));
/*     */             } 
/* 229 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAC009")) {
/* 230 */               p.setAae123(CodeManager.getValueByCode("AAC009", ac31.getAae123()));
/* 231 */               p.setAae124(CodeManager.getValueByCode("AAC009", ac31.getAae124()));
/*     */             } 
/* 233 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAC012")) {
/* 234 */               p.setAae123(CodeManager.getValueByCode("AAC012", ac31.getAae123()));
/* 235 */               p.setAae124(CodeManager.getValueByCode("AAC012", ac31.getAae124()));
/*     */             } 
/* 237 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAC014")) {
/* 238 */               p.setAae123(CodeManager.getValueByCode("AAC014", ac31.getAae123()));
/* 239 */               p.setAae124(CodeManager.getValueByCode("AAC014", ac31.getAae124()));
/*     */             } 
/* 241 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAC015")) {
/* 242 */               p.setAae123(CodeManager.getValueByCode("AAC015", ac31.getAae123()));
/* 243 */               p.setAae124(CodeManager.getValueByCode("AAC015", ac31.getAae124()));
/*     */             } 
/* 245 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAC017")) {
/* 246 */               p.setAae123(CodeManager.getValueByCode("AAC017", ac31.getAae123()));
/* 247 */               p.setAae124(CodeManager.getValueByCode("AAC017", ac31.getAae124()));
/*     */             } 
/* 249 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAC020")) {
/* 250 */               p.setAae123(CodeManager.getValueByCode("AAC020", ac31.getAae123()));
/* 251 */               p.setAae124(CodeManager.getValueByCode("AAC020", ac31.getAae124()));
/*     */             } 
/* 253 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAC011")) {
/* 254 */               p.setAae123(CodeManager.getValueByCode("AAC011", ac31.getAae123()));
/* 255 */               p.setAae124(CodeManager.getValueByCode("AAC011", ac31.getAae124()));
/*     */             } 
/* 257 */             p.setAae121(ac31.getAae121());
/* 258 */             pLst.add(p);
/*     */           } 
/*     */         } 
/*     */       } 
/* 262 */       dto.setAc31Lst(pLst);
/*     */     } 
/* 264 */     if (propertyFlag.booleanValue()) {
/* 265 */       Query query_aa50_2 = sess.createQuery("from Aa50 a where a.aaz002=:aaz002 and a.aaz309=:aaz309");
/* 266 */       query_aa50_2.setLong("aaz002", aaz002.longValue());
/* 267 */       query_aa50_2.setString("aaz309", "AC30");
/* 268 */       List<Aa50> aa50_2Lst = query_aa50_2.list();
/* 269 */       List<ArchiveQueryDTO.ArchiveQueryInsureChangePara> p2Lst = new ArrayList<ArchiveQueryDTO.ArchiveQueryInsureChangePara>();
/*     */       
/* 271 */       for (int i = 0; i < aa50_2Lst.size(); i++) {
/* 272 */         Aa50 aa50 = aa50_2Lst.get(i);
/* 273 */         Query query_ac30 = sess.createQuery("from Ac30 a where a.aaz308=:aaz308");
/* 274 */         query_ac30.setLong("aaz308", aa50.getAaz308().longValue());
/* 275 */         List<Ac30> ac30Lst = query_ac30.list();
/* 276 */         if (ac30Lst.size() > 0) {
/* 277 */           Ac30 ac30 = ac30Lst.get(0);
/* 278 */           Query query_ac31 = sess.createQuery("from Ac31 a where a.aaz308=:aaz308");
/* 279 */           query_ac31.setLong("aaz308", ac30.getAaz308().longValue());
/* 280 */           List<Ac31> ac31Lst = query_ac31.list();
/* 281 */           for (int j = 0; j < ac31Lst.size(); j++) {
/* 282 */             dto.getClass(); ArchiveQueryDTO.ArchiveQueryInsureChangePara p = new ArchiveQueryDTO.ArchiveQueryInsureChangePara(dto);
/* 283 */             Ac31 ac31 = ac31Lst.get(j);
/* 284 */             p.setAae123(ac31.getAae123());
/* 285 */             p.setAae124(ac31.getAae124());
/* 286 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAC019")) {
/* 287 */               p.setAae123(CodeManager.getValueByCode("AAC019", ac31.getAae123()));
/* 288 */               p.setAae124(CodeManager.getValueByCode("AAC019", ac31.getAae124()));
/*     */             } 
/* 290 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("EAC076")) {
/* 291 */               p.setAae123(CodeManager.getValueByCode("EAC076", ac31.getAae123()));
/* 292 */               p.setAae124(CodeManager.getValueByCode("EAC076", ac31.getAae124()));
/*     */             } 
/* 294 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAC013")) {
/* 295 */               p.setAae123(CodeManager.getValueByCode("AAC013", ac31.getAae123()));
/* 296 */               p.setAae124(CodeManager.getValueByCode("AAC013", ac31.getAae124()));
/*     */             } 
/* 298 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAA152")) {
/* 299 */               p.setAae123(CodeManager.getValueByCode("AAA152", ac31.getAae123()));
/* 300 */               p.setAae124(CodeManager.getValueByCode("AAA152", ac31.getAae124()));
/*     */             } 
/* 302 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAA154")) {
/* 303 */               p.setAae123(CodeManager.getValueByCode("AAA154", ac31.getAae123()));
/* 304 */               p.setAae124(CodeManager.getValueByCode("AAA154", ac31.getAae124()));
/*     */             } 
/* 306 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("EAC075")) {
/* 307 */               p.setAae123(CodeManager.getValueByCode("EAC075", ac31.getAae123()));
/* 308 */               p.setAae124(CodeManager.getValueByCode("EAC075", ac31.getAae124()));
/*     */             } 
/* 310 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("EAC078")) {
/* 311 */               p.setAae123(CodeManager.getValueByCode("EAC078", ac31.getAae123()));
/* 312 */               p.setAae124(CodeManager.getValueByCode("EAC078", ac31.getAae124()));
/*     */             } 
/* 314 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("EAC077")) {
/* 315 */               p.setAae123(CodeManager.getValueByCode("EAC077", ac31.getAae123()));
/* 316 */               p.setAae124(CodeManager.getValueByCode("EAC077", ac31.getAae124()));
/*     */             } 
/* 318 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AKC021")) {
/* 319 */               p.setAae123(CodeManager.getValueByCode("AKC021", ac31.getAae123()));
/* 320 */               p.setAae124(CodeManager.getValueByCode("AKC021", ac31.getAae124()));
/*     */             } 
/* 322 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAA179")) {
/* 323 */               p.setAae123(CodeManager.getValueByCode("AAA179", ac31.getAae123()));
/* 324 */               p.setAae124(CodeManager.getValueByCode("AAA179", ac31.getAae124()));
/*     */             } 
/* 326 */             p.setAae121(ac31.getAae121());
/* 327 */             p2Lst.add(p);
/*     */           } 
/*     */         } 
/*     */       } 
/* 331 */       dto.setAc31Lst(p2Lst);
/*     */     } 
/* 333 */     return dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilmgmt\villagecheck\VillageCheckBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
