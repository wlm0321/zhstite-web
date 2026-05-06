/*     */ package WEB.com.insigma.siis.local.business.ruralmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.common.entity.Aa02;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.common.search.PersonDetailsDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.CompanyInfoDTO;
/*     */ import com.insigma.siis.local.business.ruralmgmt.bs.RuralAccountDTO;
/*     */ import com.insigma.siis.local.business.ruralmgmt.bs.RuralAccountDetailDTO;
/*     */ import com.insigma.siis.local.business.ruralmgmt.entity.Acn1;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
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
/*     */ public class RuralPublicBS
/*     */   extends BSSupport
/*     */ {
/*     */   public static RuralAccountDTO calculateNbAccountPri(Long aac001, Long eac038, String eac040) throws AppException {
/*  36 */     HBSession sess = HBUtil.getHBSession();
/*  37 */     RuralAccountDTO ruralAccountDTO = new RuralAccountDTO();
/*  38 */     List<RuralAccountDetailDTO> list = new ArrayList<RuralAccountDetailDTO>();
/*     */     
/*  40 */     Long begin_date = null;
/*  41 */     Long end_date = null;
/*     */     
/*  43 */     String hql = "from Acn1 a where a.aac001=:aac001 order by a.eae046";
/*  44 */     Query query = sess.createQuery(hql);
/*  45 */     query.setLong("aac001", aac001.longValue());
/*  46 */     List<Acn1> list_acn1 = query.list();
/*     */     
/*  48 */     if (list_acn1.isEmpty()) {
/*  49 */       throw new AppException("鍙栧啘鏉戝吇鑰佺即璐规槑缁嗗け璐ワ紒");
/*     */     }
/*     */     
/*  52 */     double total = 0.0D;
/*  53 */     double aic165 = 0.0D;
/*     */     
/*  55 */     for (Acn1 acn1 : list_acn1) {
/*     */       
/*  57 */       RuralAccountDetailDTO ruralAccountDetailDTO = new RuralAccountDetailDTO();
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  62 */       Double aae058 = acn1.getAae058();
/*  63 */       begin_date = Long.valueOf(DateUtil.addMonths(DateUtil.getYM(acn1.getEae046()).intValue(), 1));
/*  64 */       end_date = eac038;
/*     */       
/*  66 */       hql = "from Aa02 a where a.eaa022=:eaa022 and a.eaa021 > :eaa021_b and a.eaa021 <= :eaa021_e order by a.eaa021 asc";
/*  67 */       query = sess.createQuery(hql);
/*  68 */       query.setLong("eaa021_b", begin_date.longValue());
/*  69 */       query.setLong("eaa021_e", end_date.longValue());
/*  70 */       query.setString("eaa022", eac040);
/*  71 */       List<Aa02> list_aa02 = query.list();
/*     */       
/*  73 */       int loop_num = list_aa02.size() + 1;
/*     */ 
/*     */ 
/*     */       
/*  77 */       for (int i = 0; i < loop_num; i++) {
/*  78 */         hql = "from Aa02 a where a.eaa022=:eaa022 and a.eaa021 <= :eaa021 order by a.eaa021 desc";
/*  79 */         query = sess.createQuery(hql);
/*  80 */         query.setLong("eaa021", begin_date.longValue());
/*  81 */         query.setString("eaa022", eac040);
/*  82 */         List<Aa02> list_aa02_b = query.list();
/*  83 */         Aa02 aa02 = null;
/*     */         
/*  85 */         if (list_aa02_b.isEmpty())
/*     */         {
/*     */           
/*  88 */           throw new AppException("鍙栫粨鎭埄鐜囧け璐ワ紒");
/*     */         }
/*  90 */         aa02 = list_aa02_b.get(0);
/*     */ 
/*     */         
/*  93 */         hql = "from Aa02 a where a.eaa022=:eaa022 and a.eaa021 > :eaa021 order by a.eaa021 asc";
/*  94 */         query = sess.createQuery(hql);
/*  95 */         query.setLong("eaa021", begin_date.longValue());
/*  96 */         query.setString("eaa022", eac040);
/*  97 */         List<Aa02> list_aa02_e = query.list();
/*  98 */         if (list_aa02_e.isEmpty()) {
/*  99 */           end_date = eac038;
/*     */         } else {
/* 101 */           end_date = new Long(DateUtil.addMonths(((Aa02)list_aa02_e.get(0)).getEaa021().intValue(), -1));
/* 102 */           if (end_date.longValue() > eac038.longValue()) {
/* 103 */             end_date = eac038;
/*     */           }
/*     */         } 
/*     */         
/* 107 */         int month = DateUtil.monthsBetween(begin_date.intValue(), end_date.intValue()) + 1;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 114 */         aae058 = Double.valueOf(Arith.round(Arith.mul(aae058.doubleValue(), Math.pow(Arith.add(aa02.getEaa023().doubleValue(), 1.0D), Arith.round(Arith.div(month, 12.0D), 4))), 4));
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 119 */         if (end_date.longValue() < eac038.longValue()) {
/* 120 */           begin_date = ((Aa02)list_aa02_e.get(0)).getEaa021();
/*     */         }
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 130 */       aic165 = Arith.add(aic165, aae058.doubleValue());
/* 131 */       total = Arith.add(total, Arith.round(Arith.mul(aae058.doubleValue(), 0.008631526D), 2));
/*     */       
/* 133 */       ruralAccountDetailDTO.setAae058(acn1.getAae058());
/* 134 */       ruralAccountDetailDTO.setEae046(DateUtil.formatDate(acn1.getEae046()));
/* 135 */       ruralAccountDetailDTO.setEac046(Double.valueOf(Arith.round(Arith.mul(aae058.doubleValue(), 0.008631526D), 2)));
/* 136 */       list.add(ruralAccountDetailDTO);
/*     */     } 
/*     */ 
/*     */     
/* 140 */     ruralAccountDTO.setEic009(Double.valueOf(total));
/* 141 */     ruralAccountDTO.setAic165(Double.valueOf(Arith.round(aic165, 2)));
/* 142 */     ruralAccountDTO.setItem(list);
/*     */     
/* 144 */     return ruralAccountDTO;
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
/*     */   public static PersonDetailsDTO personInfoSearch(String eac001) throws AppException {
/* 157 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 159 */     String hql = "from Ac01 a where a.eac001=:eac001";
/* 160 */     Query query = sess.createQuery(hql);
/* 161 */     query.setString("eac001", eac001);
/* 162 */     Ac01 ac01 = (Ac01)query.uniqueResult();
/*     */     
/* 164 */     if (ac01 == null) {
/* 165 */       throw new AppException("绀句繚缂栫爜涓嶅瓨鍦紒");
/*     */     }
/*     */     
/* 168 */     hql = "from Ac20 a where a.aac001=:aac001 and a.aae140='14'";
/* 169 */     query = sess.createQuery(hql);
/* 170 */     query.setLong("aac001", ac01.getAac001().longValue());
/* 171 */     List<Ac20> list = query.list();
/*     */     
/* 173 */     if (list.isEmpty()) {
/* 174 */       throw new AppException("璇ヤ汉鍛樻病鍙傚姞鍐滄潙鍏昏€佷繚闄╋紒");
/*     */     }
/*     */     
/* 177 */     hql = "from Ae10 a where a.aaz001=:aaz001";
/* 178 */     query = sess.createQuery(hql);
/* 179 */     query.setLong("aaz001", ((Ac20)list.get(0)).getAaz001().longValue());
/* 180 */     Ae10 ae10 = (Ae10)query.uniqueResult();
/*     */     
/* 182 */     PersonDetailsDTO dto = new PersonDetailsDTO();
/* 183 */     dto.setAac001(ac01.getAac001());
/* 184 */     dto.setAac003(ac01.getAac003());
/* 185 */     dto.setAac004(ac01.getAac004());
/* 186 */     dto.setAac006(ac01.getAac006());
/*     */     
/* 188 */     dto.setAaa029(ac01.getAae135());
/* 189 */     dto.setAae006(ac01.getAae006());
/* 190 */     dto.setEac101(ac01.getAae013());
/*     */     
/* 192 */     String aac006 = ac01.getAac006().toString();
/* 193 */     String aac006s = String.valueOf(aac006.substring(0, 4)) + "-" + aac006.substring(4, 6) + "-" + aac006.substring(6, 8);
/*     */     
/* 195 */     dto.setAac006s(aac006s);
/* 196 */     dto.setAae135(ae10.getAab004());
/*     */     
/* 198 */     return dto;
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
/*     */   public static List<PersonDetailsDTO> personInfoSearchByName(String aac003) throws AppException {
/* 211 */     if ((aac003.trim().getBytes()).length < 4) {
/* 212 */       throw new AppException("濮撳悕鎼滅储鑷冲皯闇€瑕佷袱涓眽瀛楋紒");
/*     */     }
/*     */     
/* 215 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 217 */     String hql = "select a.aac001,a.eac001,a.aac003,a.aac004,a.aac006,c.aae044,d.aaz313 from Ac01 a,Ac20 b,Ae10 c,Ab03 d where a.aac001=b.aac001 and b.aae140='14' and b.aaz001=c.aaz001 and b.aaz001=d.aaz001 and a.aac003 like '" + 
/*     */       
/* 219 */       aac003 + "%' and rownum <50 ";
/*     */     
/* 221 */     Query query = sess.createQuery(hql);
/*     */     
/* 223 */     List<PersonDetailsDTO> items = new ArrayList<PersonDetailsDTO>();
/*     */     
/* 225 */     Iterator<?> iterator = query.iterate();
/* 226 */     while (iterator.hasNext()) {
/* 227 */       Object[] tmp = (Object[])iterator.next();
/* 228 */       PersonDetailsDTO dto = new PersonDetailsDTO();
/* 229 */       dto.setAac001((Long)tmp[0]);
/* 230 */       dto.setEac001((String)tmp[1]);
/* 231 */       dto.setAac003((String)tmp[2]);
/* 232 */       dto.setAac004((String)tmp[3]);
/* 233 */       dto.setAac006((Long)tmp[4]);
/* 234 */       dto.setAae135((String)tmp[5]);
/* 235 */       dto.setAae005((String)tmp[6]);
/* 236 */       dto.setAac006s(String.valueOf(dto.getAac006().toString().substring(0, 4)) + "-" + dto.getAac006().toString().substring(4, 6) + "-" + dto.getAac006().toString().substring(6, 8));
/* 237 */       items.add(dto);
/*     */     } 
/* 239 */     return items;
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
/*     */   public static CompanyInfoDTO corpInfoSearch(String eab001) throws AppException {
/* 251 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 253 */     String hql = "from Ab01 a where a.eab001=:eab001";
/* 254 */     Query query = sess.createQuery(hql);
/* 255 */     query.setString("eab001", eab001);
/* 256 */     Ab01 ab01 = (Ab01)query.uniqueResult();
/*     */     
/* 258 */     if (ab01 == null) {
/* 259 */       throw new AppException("鍗曚綅缂栫爜涓嶅瓨鍦紒");
/*     */     }
/*     */     
/* 262 */     hql = "from Ae10 a where a.aaz001=:aaz001";
/* 263 */     query = sess.createQuery(hql);
/* 264 */     query.setLong("aaz001", ab01.getAaz001().longValue());
/* 265 */     Ae10 ae10 = (Ae10)query.uniqueResult();
/*     */     
/* 267 */     CompanyInfoDTO dto = new CompanyInfoDTO();
/* 268 */     dto.setAab004(ae10.getAab004());
/* 269 */     dto.setAaz001(ae10.getAaz001());
/*     */     
/* 271 */     return dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ruralmgmt\bs\RuralPublicBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
