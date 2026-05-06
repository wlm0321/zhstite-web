/*     */ package WEB.com.insigma.siis.local.business.civilmgmt.publicprint;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.comm.CodeManager;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac05;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac24;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac30;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac31;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc5;
/*     */ import com.insigma.siis.local.business.civilmgmt.villagecheck.ArchiveQueryDTO;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.module.civilmgmt.publicprint.PublicPrintDTO;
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
/*     */ public class PublicPrintBS
/*     */ {
/*     */   public void save(PublicPrintDTO dto) throws AppException {
/*  36 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  38 */     Hkc5 hkc5 = (Hkc5)sess.createQuery("from Hkc5 where hkc001=" + dto.getHkc001()).uniqueResult();
/*  39 */     if (hkc5 == null) {
/*  40 */       throw new AppException("涓嶅瓨鍦ㄦ潙/绀惧尯瀹℃牳鎰忚锛?HKC5)");
/*     */     }
/*     */     
/*  43 */     hkc5.setHkc075(dto.getHkc075());
/*  44 */     sess.update(hkc5);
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
/*  68 */     HBSession sess = HBUtil.getHBSession();
/*  69 */     ArchiveQueryDTO archiveQueryDTO = new ArchiveQueryDTO();
/*     */     
/*  71 */     if (flag.equalsIgnoreCase("change")) {
/*  72 */       List<ArchiveQueryDTO.ArchiveQueryInsurePara> queryLst = new ArrayList<ArchiveQueryDTO.ArchiveQueryInsurePara>();
/*  73 */       CommonQueryBS query_person = new CommonQueryBS();
/*  74 */       query_person.setConnection(sess.connection());
/*  75 */       String sql = "";
/*  76 */       if (aac001 != null && aac001.intValue() != 0) {
/*  77 */         sql = "and s.aac001='" + aac001 + "' ";
/*     */       }
/*  79 */       query_person.setQuerySQL("select /*+rule*/s.opseno,s.aae002,a.aae284,s.aac001,(select t.operatorname from sysuser t where lower(username)=lower(s.aae011)) aae011,(select t.operatorname from sysuser t where lower(username)=lower(a.aae014)) aae014,to_char(a.aae217,'yyyy-mm-dd hh24:mi:ss') as aae217,to_char(a.aae218,'yyyy-mm-dd hh24:mi:ss') as aae218,a.aaz002,a.aaa121,f.title,s.functionid, to_char(s.aae036,'yyyy-mm-dd hh24:mi:ss') as aae036 ,c.hkc001,d.aac003,d.aae135 from operationaudit o,sbds_userlog s,Ae02 a,sysfunction f,hkc5 b,hkc1 c ,ac01 d,hkc4 e where  o.opseno(+)=s.opseno " + 
/*     */ 
/*     */ 
/*     */           
/*  83 */           sql + " and a.aaa121='H00001' and o.seno=a.aaz002(+) " + 
/*  84 */           " and s.aac001=to_char(b.aac001) and c.hkc001=b.hkc001 and a.aaz002=c.aaz002  and b.aac001=d.aac001" + 
/*  85 */           " and s.functionid=f.functionid(+) and s.eae024='0' and nvl(b.hkc053,'0')='1'  and  c.aae100='1' and c.hkc009 in(1,2)" + 
/*  86 */           " and c.hkc001=e.hkc001 and e.hkc050='2' and b.hkc075 is null order by s.opseno desc");
/*  87 */       Vector<?> vector_person = query_person.query();
/*  88 */       Iterator<?> iterator_person = vector_person.iterator();
/*  89 */       ArchiveQueryDTO dto = new ArchiveQueryDTO();
/*  90 */       while (iterator_person.hasNext()) {
/*     */         
/*  92 */         HashMap tmp = (HashMap)iterator_person.next();
/*  93 */         dto.getClass(); ArchiveQueryDTO.ArchiveQueryInsurePara p = new ArchiveQueryDTO.ArchiveQueryInsurePara(dto);
/*  94 */         CopyIgnoreProperty.copyHashMap(tmp, p);
/*  95 */         p.setAae217(DateUtil.parseDateTime((String)tmp.get("aae217")));
/*  96 */         p.setAae218(DateUtil.parseDateTime((String)tmp.get("aae218")));
/*  97 */         p.setAae036(DateUtil.parseDateTime((String)tmp.get("aae036")));
/*  98 */         p.setAaa121(p.getTitle());
/*  99 */         p.setAae014(p.getAae011());
/* 100 */         p.setAae217(p.getAae036());
/* 101 */         p.setAae218(p.getAae036());
/* 102 */         queryLst.add(p);
/*     */       } 
/* 104 */       archiveQueryDTO.setPersonInsureChangeLst(queryLst);
/*     */     } 
/*     */ 
/*     */     
/* 108 */     return archiveQueryDTO;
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
/* 137 */     HBSession sess = HBUtil.getHBSession();
/* 138 */     ArchiveQueryDTO dto = new ArchiveQueryDTO();
/* 139 */     if (changeFlag.booleanValue()) {
/* 140 */       Query query_aa50 = sess.createQuery("from Aa50 a where a.aaz002=:aaz002 and a.aaz309=:aaz309");
/* 141 */       query_aa50.setLong("aaz002", aaz002.longValue());
/* 142 */       query_aa50.setString("aaz309", "AC05");
/* 143 */       List<Aa50> aa50Lst = query_aa50.list();
/* 144 */       List<ArchiveQueryDTO.ArchiveQueryInsureChangePara> pLst = new ArrayList<ArchiveQueryDTO.ArchiveQueryInsureChangePara>();
/*     */       
/* 146 */       for (int i = 0; i < aa50Lst.size(); i++) {
/* 147 */         Aa50 aa50 = aa50Lst.get(i);
/* 148 */         Query query_ac05 = sess.createQuery("from Ac05 a where a.aaz308=:aaz308 and a.aae160=:aae160");
/* 149 */         query_ac05.setLong("aaz308", aa50.getAaz308().longValue());
/* 150 */         query_ac05.setString("aae160", "332");
/* 151 */         List<Ac05> ac05Lst = query_ac05.list();
/* 152 */         if (ac05Lst.size() > 0) {
/* 153 */           Ac05 ac05 = ac05Lst.get(0);
/* 154 */           Query query_ac24 = sess.createQuery("from Ac24 a where a.aaz308=:aaz308");
/* 155 */           query_ac24.setLong("aaz308", ac05.getAaz308().longValue());
/* 156 */           List<Ac24> ac24Lst = query_ac24.list();
/* 157 */           for (int j = 0; j < ac24Lst.size(); j++) {
/* 158 */             dto.getClass(); ArchiveQueryDTO.ArchiveQueryInsureChangePara p = new ArchiveQueryDTO.ArchiveQueryInsureChangePara(dto);
/* 159 */             Ac24 ac24 = ac24Lst.get(j);
/* 160 */             p.setAae123(ac24.getAae123());
/* 161 */             p.setAae124(ac24.getAae124());
/* 162 */             if (ac24.getAae122().equalsIgnoreCase("AAC013")) {
/* 163 */               p.setAae123(CodeManager.getValueByCode("AAC013", ac24.getAae123()));
/* 164 */               p.setAae124(CodeManager.getValueByCode("AAC013", ac24.getAae124()));
/*     */             } 
/* 166 */             if (ac24.getAae122().equalsIgnoreCase("AAZ289")) {
/* 167 */               p.setAae123(CodeManager.getValueByCode("AAZ289", ac24.getAae123()));
/* 168 */               p.setAae124(CodeManager.getValueByCode("AAZ289", ac24.getAae124()));
/*     */             } 
/* 170 */             if (ac24.getAae122().equalsIgnoreCase("AAB033")) {
/* 171 */               p.setAae123(CodeManager.getValueByCode("AAB033", ac24.getAae123()));
/* 172 */               p.setAae124(CodeManager.getValueByCode("AAB033", ac24.getAae124()));
/*     */             } 
/* 174 */             if (ac24.getAae122().equalsIgnoreCase("EAC066")) {
/* 175 */               p.setAae123(CodeManager.getValueByCode("EAC066", ac24.getAae123()));
/* 176 */               p.setAae124(CodeManager.getValueByCode("EAC066", ac24.getAae124()));
/*     */             } 
/* 178 */             p.setAae121(ac24.getAae121());
/* 179 */             pLst.add(p);
/*     */           } 
/*     */         } 
/*     */       } 
/* 183 */       dto.setAc24Lst(pLst);
/*     */     } 
/* 185 */     if (archiveFlag.booleanValue()) {
/* 186 */       Query query_aa50 = sess.createQuery("from Aa50 a where a.aaz002=:aaz002 and a.aaz309=:aaz309");
/* 187 */       query_aa50.setLong("aaz002", aaz002.longValue());
/* 188 */       query_aa50.setString("aaz309", "AC30");
/* 189 */       List<Aa50> aa50Lst = query_aa50.list();
/* 190 */       List<ArchiveQueryDTO.ArchiveQueryInsureChangePara> pLst = new ArrayList<ArchiveQueryDTO.ArchiveQueryInsureChangePara>();
/*     */       
/* 192 */       for (int i = 0; i < aa50Lst.size(); i++) {
/* 193 */         Aa50 aa50 = aa50Lst.get(i);
/* 194 */         Query query_ac30 = sess.createQuery("from Ac30 a where a.aaz308=:aaz308");
/* 195 */         query_ac30.setLong("aaz308", aa50.getAaz308().longValue());
/* 196 */         List<Ac30> ac30Lst = query_ac30.list();
/* 197 */         if (ac30Lst.size() > 0) {
/* 198 */           Ac30 ac30 = ac30Lst.get(0);
/* 199 */           Query query_ac31 = sess.createQuery("from Ac31 a where a.aaz308=:aaz308");
/* 200 */           query_ac31.setLong("aaz308", ac30.getAaz308().longValue());
/* 201 */           List<Ac31> ac31Lst = query_ac31.list();
/* 202 */           for (int j = 0; j < ac31Lst.size(); j++) {
/* 203 */             dto.getClass(); ArchiveQueryDTO.ArchiveQueryInsureChangePara p = new ArchiveQueryDTO.ArchiveQueryInsureChangePara(dto);
/* 204 */             Ac31 ac31 = ac31Lst.get(j);
/* 205 */             p.setAae123(ac31.getAae123());
/* 206 */             p.setAae124(ac31.getAae124());
/* 207 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAA029")) {
/* 208 */               p.setAae123(CodeManager.getValueByCode("AAA029", ac31.getAae123()));
/* 209 */               p.setAae124(CodeManager.getValueByCode("AAA029", ac31.getAae124()));
/*     */             } 
/* 211 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAA130")) {
/* 212 */               p.setAae123(CodeManager.getValueByCode("AAA130", ac31.getAae123()));
/* 213 */               p.setAae124(CodeManager.getValueByCode("AAA130", ac31.getAae124()));
/*     */             } 
/* 215 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAC004")) {
/* 216 */               p.setAae123(CodeManager.getValueByCode("AAC004", ac31.getAae123()));
/* 217 */               p.setAae124(CodeManager.getValueByCode("AAC004", ac31.getAae124()));
/*     */             } 
/* 219 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAC009")) {
/* 220 */               p.setAae123(CodeManager.getValueByCode("AAC009", ac31.getAae123()));
/* 221 */               p.setAae124(CodeManager.getValueByCode("AAC009", ac31.getAae124()));
/*     */             } 
/* 223 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAC012")) {
/* 224 */               p.setAae123(CodeManager.getValueByCode("AAC012", ac31.getAae123()));
/* 225 */               p.setAae124(CodeManager.getValueByCode("AAC012", ac31.getAae124()));
/*     */             } 
/* 227 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAC014")) {
/* 228 */               p.setAae123(CodeManager.getValueByCode("AAC014", ac31.getAae123()));
/* 229 */               p.setAae124(CodeManager.getValueByCode("AAC014", ac31.getAae124()));
/*     */             } 
/* 231 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAC015")) {
/* 232 */               p.setAae123(CodeManager.getValueByCode("AAC015", ac31.getAae123()));
/* 233 */               p.setAae124(CodeManager.getValueByCode("AAC015", ac31.getAae124()));
/*     */             } 
/* 235 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAC017")) {
/* 236 */               p.setAae123(CodeManager.getValueByCode("AAC017", ac31.getAae123()));
/* 237 */               p.setAae124(CodeManager.getValueByCode("AAC017", ac31.getAae124()));
/*     */             } 
/* 239 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAC020")) {
/* 240 */               p.setAae123(CodeManager.getValueByCode("AAC020", ac31.getAae123()));
/* 241 */               p.setAae124(CodeManager.getValueByCode("AAC020", ac31.getAae124()));
/*     */             } 
/* 243 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAC011")) {
/* 244 */               p.setAae123(CodeManager.getValueByCode("AAC011", ac31.getAae123()));
/* 245 */               p.setAae124(CodeManager.getValueByCode("AAC011", ac31.getAae124()));
/*     */             } 
/* 247 */             p.setAae121(ac31.getAae121());
/* 248 */             pLst.add(p);
/*     */           } 
/*     */         } 
/*     */       } 
/* 252 */       dto.setAc31Lst(pLst);
/*     */     } 
/* 254 */     if (propertyFlag.booleanValue()) {
/* 255 */       Query query_aa50_2 = sess.createQuery("from Aa50 a where a.aaz002=:aaz002 and a.aaz309=:aaz309");
/* 256 */       query_aa50_2.setLong("aaz002", aaz002.longValue());
/* 257 */       query_aa50_2.setString("aaz309", "AC30");
/* 258 */       List<Aa50> aa50_2Lst = query_aa50_2.list();
/* 259 */       List<ArchiveQueryDTO.ArchiveQueryInsureChangePara> p2Lst = new ArrayList<ArchiveQueryDTO.ArchiveQueryInsureChangePara>();
/*     */       
/* 261 */       for (int i = 0; i < aa50_2Lst.size(); i++) {
/* 262 */         Aa50 aa50 = aa50_2Lst.get(i);
/* 263 */         Query query_ac30 = sess.createQuery("from Ac30 a where a.aaz308=:aaz308");
/* 264 */         query_ac30.setLong("aaz308", aa50.getAaz308().longValue());
/* 265 */         List<Ac30> ac30Lst = query_ac30.list();
/* 266 */         if (ac30Lst.size() > 0) {
/* 267 */           Ac30 ac30 = ac30Lst.get(0);
/* 268 */           Query query_ac31 = sess.createQuery("from Ac31 a where a.aaz308=:aaz308");
/* 269 */           query_ac31.setLong("aaz308", ac30.getAaz308().longValue());
/* 270 */           List<Ac31> ac31Lst = query_ac31.list();
/* 271 */           for (int j = 0; j < ac31Lst.size(); j++) {
/* 272 */             dto.getClass(); ArchiveQueryDTO.ArchiveQueryInsureChangePara p = new ArchiveQueryDTO.ArchiveQueryInsureChangePara(dto);
/* 273 */             Ac31 ac31 = ac31Lst.get(j);
/* 274 */             p.setAae123(ac31.getAae123());
/* 275 */             p.setAae124(ac31.getAae124());
/* 276 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAC019")) {
/* 277 */               p.setAae123(CodeManager.getValueByCode("AAC019", ac31.getAae123()));
/* 278 */               p.setAae124(CodeManager.getValueByCode("AAC019", ac31.getAae124()));
/*     */             } 
/* 280 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("EAC076")) {
/* 281 */               p.setAae123(CodeManager.getValueByCode("EAC076", ac31.getAae123()));
/* 282 */               p.setAae124(CodeManager.getValueByCode("EAC076", ac31.getAae124()));
/*     */             } 
/* 284 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAC013")) {
/* 285 */               p.setAae123(CodeManager.getValueByCode("AAC013", ac31.getAae123()));
/* 286 */               p.setAae124(CodeManager.getValueByCode("AAC013", ac31.getAae124()));
/*     */             } 
/* 288 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAA152")) {
/* 289 */               p.setAae123(CodeManager.getValueByCode("AAA152", ac31.getAae123()));
/* 290 */               p.setAae124(CodeManager.getValueByCode("AAA152", ac31.getAae124()));
/*     */             } 
/* 292 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAA154")) {
/* 293 */               p.setAae123(CodeManager.getValueByCode("AAA154", ac31.getAae123()));
/* 294 */               p.setAae124(CodeManager.getValueByCode("AAA154", ac31.getAae124()));
/*     */             } 
/* 296 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("EAC075")) {
/* 297 */               p.setAae123(CodeManager.getValueByCode("EAC075", ac31.getAae123()));
/* 298 */               p.setAae124(CodeManager.getValueByCode("EAC075", ac31.getAae124()));
/*     */             } 
/* 300 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("EAC078")) {
/* 301 */               p.setAae123(CodeManager.getValueByCode("EAC078", ac31.getAae123()));
/* 302 */               p.setAae124(CodeManager.getValueByCode("EAC078", ac31.getAae124()));
/*     */             } 
/* 304 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("EAC077")) {
/* 305 */               p.setAae123(CodeManager.getValueByCode("EAC077", ac31.getAae123()));
/* 306 */               p.setAae124(CodeManager.getValueByCode("EAC077", ac31.getAae124()));
/*     */             } 
/* 308 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AKC021")) {
/* 309 */               p.setAae123(CodeManager.getValueByCode("AKC021", ac31.getAae123()));
/* 310 */               p.setAae124(CodeManager.getValueByCode("AKC021", ac31.getAae124()));
/*     */             } 
/* 312 */             if (ac31.getAae122().toUpperCase().equalsIgnoreCase("AAA179")) {
/* 313 */               p.setAae123(CodeManager.getValueByCode("AAA179", ac31.getAae123()));
/* 314 */               p.setAae124(CodeManager.getValueByCode("AAA179", ac31.getAae124()));
/*     */             } 
/* 316 */             p.setAae121(ac31.getAae121());
/* 317 */             p2Lst.add(p);
/*     */           } 
/*     */         } 
/*     */       } 
/* 321 */       dto.setAc31Lst(p2Lst);
/*     */     } 
/* 323 */     return dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilmgmt\publicprint\PublicPrintBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
