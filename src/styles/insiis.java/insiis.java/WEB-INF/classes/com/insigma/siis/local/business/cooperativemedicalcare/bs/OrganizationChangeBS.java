/*     */ package WEB.com.insigma.siis.local.business.cooperativemedicalcare.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ea31;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.OrganizationChangeDTO;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.PersonHZYLDTO;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acn2;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acn3;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acnf;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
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
/*     */ public class OrganizationChangeBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<PersonHZYLDTO> getAcn2sByAaz001(Long aaz001) throws AppException {
/*  40 */     List<PersonHZYLDTO> list = new ArrayList<PersonHZYLDTO>();
/*  41 */     HBSession sess = HBUtil.getHBSession();
/*  42 */     Query queryAc20 = sess.createQuery("from Ac20 where aae140='25' and aaz001=:aaz001");
/*  43 */     queryAc20.setLong("aaz001", aaz001.longValue());
/*  44 */     List<Ac20> ac20List = queryAc20.list();
/*  45 */     if (ac20List.size() > 0) {
/*  46 */       for (int i = 0; i < ac20List.size(); i++) {
/*  47 */         Query queryAcn2 = sess.createQuery("from Acn2 where aac001=:aac001");
/*  48 */         queryAcn2.setLong("aac001", ((Ac20)ac20List.get(i)).getAac001().longValue());
/*  49 */         List<Acn2> acn2List = queryAcn2.list();
/*  50 */         if (acn2List.size() > 0) {
/*  51 */           PersonHZYLDTO dto = new PersonHZYLDTO();
/*  52 */           CopyIgnoreProperty.copy(acn2List.get(0), dto);
/*     */           
/*  54 */           Query queryAc01 = sess.createQuery("from Ac01 where aac001=:aac001");
/*  55 */           queryAc01.setLong("aac001", ((Acn2)acn2List.get(0)).getAac001().longValue());
/*  56 */           List<Ac01> ac01List = queryAc01.list();
/*  57 */           if (ac01List.size() > 0) {
/*  58 */             CopyIgnoreProperty.copy(ac01List.get(0), dto);
/*     */           }
/*  60 */           list.add(dto);
/*     */         } else {
/*  62 */           throw new AppException("浜哄憳淇濋櫓鏄庣粏涓庡悎浣滃尰鐤椾汉鍛樺睘鎬ф病鏈夊搴?);
/*     */         } 
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*  68 */     return list;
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
/*     */   public List<PersonHZYLDTO> getAcn2s(Long aac001, Long aaz001) throws AppException {
/*  80 */     HBSession sess = HBUtil.getHBSession();
/*  81 */     StringBuffer sql = new StringBuffer(" Select a.aac001,b.aac003,b.aac004,b.aae135,a.eac130,a.eac131,a.eac132  From Acn2 a,ac01 b,ac20 c  Where (a.eac136 Is Null Or a.eac136='')  And a.aac001=b.aac001  And a.aac001=c.aac001  And c.aae140='25'  ");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  88 */     if (aaz001 != null && aaz001.longValue() != 0L) {
/*  89 */       sql.append(" and c.aaz001=");
/*  90 */       sql.append(aaz001);
/*     */     } 
/*  92 */     if (aac001 != null && aac001.longValue() != 0L) {
/*  93 */       sql.append(" and a.aac001=");
/*  94 */       sql.append(aac001);
/*     */     } 
/*     */     
/*  97 */     SQLQuery sQLQuery = sess.createSQLQuery(sql.toString());
/*  98 */     Iterator<Object[]> ite = sQLQuery.list().iterator();
/*  99 */     List<PersonHZYLDTO> list = new ArrayList<PersonHZYLDTO>();
/* 100 */     while (ite.hasNext()) {
/* 101 */       PersonHZYLDTO dto = new PersonHZYLDTO();
/* 102 */       Object[] obj = ite.next();
/* 103 */       if (obj[0] != null)
/* 104 */         dto.setAac001(Long.valueOf(obj[0].toString())); 
/* 105 */       if (obj[1] != null)
/* 106 */         dto.setAac003(obj[1].toString()); 
/* 107 */       if (obj[2] != null)
/* 108 */         dto.setAac004(obj[2].toString()); 
/* 109 */       if (obj[3] != null)
/* 110 */         dto.setAae135(obj[3].toString()); 
/* 111 */       if (obj[4] != null)
/* 112 */         dto.setEac130(obj[4].toString()); 
/* 113 */       if (obj[5] != null)
/* 114 */         dto.setEac131(obj[5].toString()); 
/* 115 */       if (obj[6] != null) {
/* 116 */         dto.setEac132(obj[6].toString());
/*     */       }
/* 118 */       list.add(dto);
/*     */     } 
/* 120 */     return list;
/*     */   }
/*     */   
/*     */   public void save(OrganizationChangeDTO dto, Long aaz002) throws AppException {
/* 124 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 126 */     String eac130 = dto.getEac130();
/* 127 */     String eac131 = dto.getEac131();
/* 128 */     Query queryAb01 = sess.createQuery("from Ab01 where aab001=:aab001");
/* 129 */     queryAb01.setString("aab001", eac131.trim());
/* 130 */     List<Ab01> ab01List = queryAb01.list();
/* 131 */     if (ab01List.size() > 0) {
/* 132 */       Long aaz001 = ((Ab01)ab01List.get(0)).getAaz001();
/*     */ 
/*     */       
/* 135 */       for (int i = 0; i < dto.getPersonList().size(); i++) {
/*     */         
/* 137 */         Long aaz308 = null;
/*     */         try {
/* 139 */           aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "acnf");
/* 140 */         } catch (Exception e) {
/* 141 */           throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */         } 
/* 143 */         Acnf acnf = new Acnf();
/* 144 */         acnf.setAac001(((PersonHZYLDTO)dto.getPersonList().get(i)).getAac001());
/* 145 */         acnf.setAaz001(aaz001);
/* 146 */         acnf.setAaz308(aaz308);
/* 147 */         acnf.setEac130(eac130);
/* 148 */         acnf.setEac131(eac131);
/* 149 */         sess.save(acnf);
/* 150 */         sess.flush();
/*     */       } 
/*     */     } else {
/* 153 */       throw new AppException("娌℃湁鏀瑰崟浣?);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 162 */     HBSession sess = HBUtil.getHBSession();
/* 163 */     Query query_aa50 = sess.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 164 */     query_aa50.setLong("aaz002", aaz002.longValue());
/* 165 */     List<Aa50> list_aa50 = query_aa50.list();
/* 166 */     for (int i = 0; i < list_aa50.size(); i++) {
/*     */       
/* 168 */       Aa50 aa50 = list_aa50.get(i);
/* 169 */       if ("acnf".equalsIgnoreCase(aa50.getAaz309())) {
/*     */         
/* 171 */         Query query_acne = sess.createQuery("from Acnf a where a.aaz308=:aaz308");
/* 172 */         query_acne.setLong("aaz308", aa50.getAaz308().longValue());
/* 173 */         if (query_acne.list().size() < 0)
/* 174 */           throw new AppException("鑾峰彇浜哄憳淇℃伅澶辫触"); 
/* 175 */         Acnf acnf = (Acnf)query_acne.uniqueResult();
/* 176 */         Long aaz001 = Long.valueOf(0L);
/* 177 */         Long aac001 = Long.valueOf(0L);
/* 178 */         Long aaz308 = Long.valueOf(0L);
/* 179 */         aac001 = acnf.getAac001();
/* 180 */         aaz001 = acnf.getAaz001();
/* 181 */         aaz308 = acnf.getAaz308();
/* 182 */         Query queryAc20 = sess.createQuery("from Ac20 where aae140='25' and aac001=:aac001");
/* 183 */         queryAc20.setLong("aac001", acnf.getAac001().longValue());
/* 184 */         List<Ac20> ac20List = queryAc20.list();
/* 185 */         if (ac20List.size() > 0) {
/* 186 */           Ac20 ac20 = ac20List.get(0);
/* 187 */           if (ac20.getAaz001() == aaz001) {
/* 188 */             throw new AppException("瑕佷慨鏀圭殑鍗曚綅缂栧彿鍜屽師鏉ョ殑鍗曚綅缂栧彿鐩稿悓");
/*     */           }
/* 190 */           SysCal syscal = new SysCal();
/*     */           
/* 192 */           Ea31 ea31 = new Ea31();
/* 193 */           CopyIgnoreProperty.copy(ac20, ea31);
/* 194 */           ea31.setEac123(Long.valueOf(HBUtil.getSequence("SQ_EAC123")));
/* 195 */           ea31.setAae031(syscal.getOpym());
/* 196 */           sess.save(ea31);
/*     */           
/* 198 */           Query queryAb02 = sess.createQuery("from Ab02 where aae140='25' and aaz001=:aaz001");
/* 199 */           queryAb02.setLong("aaz001", aaz001.longValue());
/* 200 */           List<Ab02> ab02List = queryAb02.list();
/* 201 */           if (ab02List.size() > 0) {
/* 202 */             if (ac20.getAaz289() != ((Ab02)ab02List.get(0)).getAaz289()) {
/* 203 */               ac20.setAaz289(((Ab02)ab02List.get(0)).getAaz289());
/*     */             }
/*     */             
/* 206 */             Query query = sess.createQuery("from Acn2 where aac001=:aac001");
/* 207 */             query.setLong("aac001", ((Ac20)ac20List.get(0)).getAac001().longValue());
/* 208 */             List<Acn2> list = query.list();
/* 209 */             if (list.size() > 0) {
/* 210 */               Acn2 acn2 = list.get(0);
/* 211 */               if ((acn2.getEac133() != null && "01".equals(acn2.getEac133().trim())) || (acn2.getEac134() != null && "02".equals(acn2.getEac134().trim())) || (acn2.getEac166() != null && "02".equals(acn2.getEac166().trim()))) {
/* 212 */                 ac20.setAaz289(Long.valueOf(2504L));
/*     */               }
/*     */             } 
/*     */ 
/*     */             
/* 217 */             ac20.setAaz308(aaz308);
/* 218 */             ac20.setAaz001(aaz001);
/* 219 */             ac20.setAae030(syscal.getOpym());
/* 220 */             ac20.setAac031("1");
/* 221 */             ac20.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 222 */             ac20.setAae036(HBUtil.getSysdate());
/* 223 */             ac20.setAae002(syscal.getOpym());
/* 224 */             sess.update(ac20);
/* 225 */             List<Ac20> ac20_li = sess.createQuery("from Ac20 where aae140='27' and aaz289 in('2702','2703') and aac001=" + ((Ac20)ac20List.get(0)).getAac001()).list();
/* 226 */             if (ac20_li.size() > 0) {
/* 227 */               ((Ac20)ac20_li.get(0)).setAaz001(aaz001);
/* 228 */               ((Ac20)ac20_li.get(0)).setAae036(HBUtil.getSysdate());
/* 229 */               sess.update(ac20_li.get(0));
/*     */             } 
/*     */           } else {
/* 232 */             throw new AppException("璇ュ崟浣嶆病鏈夊弬淇濇槑缁?);
/*     */           } 
/*     */ 
/*     */           
/* 236 */           Query queryAcn2 = sess.createQuery("from Acn2 where aac001=:aac001");
/* 237 */           queryAcn2.setLong("aac001", ((Ac20)ac20List.get(0)).getAac001().longValue());
/* 238 */           List<Acn2> acn2List = queryAcn2.list();
/* 239 */           if (acn2List.size() > 0) {
/* 240 */             Acn2 acn2 = acn2List.get(0);
/* 241 */             Acn3 acn3 = new Acn3();
/* 242 */             CopyIgnoreProperty.copy(acn2, acn3);
/* 243 */             acn3.setAaz308(aaz308);
/* 244 */             sess.save(acn3);
/*     */             
/* 246 */             acn2.setEac130(acnf.getEac130());
/* 247 */             acn2.setEac131(acnf.getEac131());
/* 248 */             sess.update(acn2);
/*     */           } 
/*     */         } 
/*     */         
/* 252 */         sess.flush();
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\cooperativemedicalcare\bs\OrganizationChangeBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
