/*     */ package WEB.com.insigma.siis.local.business.landtransmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.entity.Ic12;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Aa05;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.injury.bs.BenefitPayQueryDTO;
/*     */ import com.insigma.siis.local.business.landtransmgmt.bs.AllAroundQueryDTO;
/*     */ import com.insigma.siis.local.business.landtransmgmt.bs.IncumbencyAccountInfoDTO;
/*     */ import com.insigma.siis.local.business.landtransmgmt.bs.PayDetailQueryDTO;
/*     */ import com.insigma.siis.local.business.landtransmgmt.bs.RetrieAccountInfoDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.HistoryPayInfoDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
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
/*     */ 
/*     */ 
/*     */ public class AllAroundQueryBS
/*     */   extends BSSupport
/*     */ {
/*     */   public AllAroundQueryDTO loadBasicMessage(Long aac001) throws AppException {
/*  53 */     HBSession session = HBUtil.getHBSession();
/*  54 */     String hql = "from Ac02 a where a.aac001=:aac001 and a.aae140 ='15'";
/*  55 */     Query query = session.createQuery(hql);
/*  56 */     query.setLong("aac001", aac001.longValue());
/*  57 */     List<Ac02> list_ac02 = query.list();
/*     */     
/*  59 */     if (list_ac02.isEmpty()) {
/*  60 */       throw new AppException("璇ヤ汉鍛樻病鏈夊弬淇濆湡鍦版祦杞櫓绉?");
/*     */     }
/*     */     
/*  63 */     Ac02 ac02 = list_ac02.get(0);
/*     */     
/*  65 */     AllAroundQueryDTO allAroundQueryDTO = new AllAroundQueryDTO();
/*  66 */     allAroundQueryDTO.setAac033(ac02.getAac033());
/*  67 */     allAroundQueryDTO.setEac070(ac02.getEac070());
/*  68 */     allAroundQueryDTO.setAac008(ac02.getAac008());
/*     */     
/*  70 */     hql = "from Ac01 a where a.aac001=:aac001";
/*  71 */     query = session.createQuery(hql);
/*  72 */     query.setLong("aac001", aac001.longValue());
/*  73 */     List<Ac01> list_ac01 = query.list();
/*     */     
/*  75 */     if (list_ac01.isEmpty()) {
/*  76 */       throw new AppException("娌℃湁璇ヤ汉鍛樼殑鍩烘湰淇℃伅!");
/*     */     }
/*     */     
/*  79 */     Ac01 ac01 = list_ac01.get(0);
/*     */     
/*  81 */     allAroundQueryDTO.setAae005(ac01.getAae005());
/*  82 */     allAroundQueryDTO.setAae006(ac01.getAae006());
/*  83 */     allAroundQueryDTO.setAae007(ac01.getAae007());
/*  84 */     allAroundQueryDTO.setAae013(ac01.getAae013());
/*     */     
/*  86 */     hql = "from Ac20 a where a.aac001=:aac001 and a.aae140 ='15'";
/*  87 */     query = session.createQuery(hql);
/*  88 */     query.setLong("aac001", aac001.longValue());
/*  89 */     List<Ac20> list_ac20 = query.list();
/*     */     
/*  91 */     if (list_ac20.isEmpty()) {
/*  92 */       throw new AppException("璇ヤ汉鍛樼殑鍦熷湴娴佽浆闄╃娌℃湁濮旀墭鍏崇郴!");
/*     */     }
/*     */     
/*  95 */     Ac20 ac20 = list_ac20.get(0);
/*     */     
/*  97 */     if (ac20.getAae036() != null) {
/*  98 */       allAroundQueryDTO.setAae036(DateUtil.formatDate(ac20.getAae036()));
/*     */     }
/*     */     
/* 101 */     allAroundQueryDTO.setAaz289(ac20.getAaz289().toString());
/*     */ 
/*     */     
/* 104 */     hql = "from Ab01 a where a.aaz001=:aaz001";
/* 105 */     query = session.createQuery(hql);
/* 106 */     query.setLong("aaz001", ac20.getAaz001().longValue());
/* 107 */     Ab01 ab01 = (Ab01)query.uniqueResult();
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
/* 120 */     hql = "from Aa05 a where a.aaz289=:aaz289 and a.aae100='1'";
/* 121 */     query = session.createQuery(hql);
/* 122 */     query.setLong("aaz289", ac20.getAaz289().longValue());
/* 123 */     List<Aa05> list_aa05 = query.list();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 130 */     hql = "from Ac43 a where a.aac001=:aac001 and a.aae140 ='15'";
/* 131 */     query = session.createQuery(hql);
/* 132 */     query.setLong("aac001", aac001.longValue());
/* 133 */     List<Ac43> list_ac43 = query.list();
/*     */     
/* 135 */     List<PayDetailQueryDTO> grid1 = new ArrayList<PayDetailQueryDTO>();
/*     */     
/* 137 */     for (Ac43 ac43 : list_ac43) {
/* 138 */       PayDetailQueryDTO payDetailQueryDTO = new PayDetailQueryDTO();
/* 139 */       BeanUtil.propertyCopy(ac43, payDetailQueryDTO);
/* 140 */       if (ac43.getAae079() != null) {
/* 141 */         payDetailQueryDTO.setAae079s(DateUtil.formatDate(ac43.getAae079()));
/*     */       }
/* 143 */       grid1.add(payDetailQueryDTO);
/*     */     } 
/*     */     
/* 146 */     allAroundQueryDTO.setGrid1(grid1);
/*     */     
/* 148 */     return allAroundQueryDTO;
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
/*     */   public AllAroundQueryDTO loadRetireMessage(Long aac001) throws AppException {
/* 164 */     HBSession sess = HBUtil.getHBSession();
/* 165 */     String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003=:eae003";
/* 166 */     Query query = sess.createQuery(hql);
/* 167 */     query.setLong("aac001", aac001.longValue());
/* 168 */     query.setString("eae003", "15");
/* 169 */     List<Ac60> list = query.list();
/*     */     
/* 171 */     AllAroundQueryDTO allAroundQueryDTO = new AllAroundQueryDTO();
/*     */     
/* 173 */     if (list.size() > 0) {
/*     */       
/* 175 */       Ac60 ac60 = list.get(0);
/* 176 */       BeanUtil.propertyCopy(ac60, allAroundQueryDTO);
/*     */       
/* 178 */       hql = "from Ic10 ic where ic.id.aac001=:aac001 and ic.id.aae140='15'";
/* 179 */       query = sess.createQuery(hql);
/* 180 */       query.setLong("aac001", aac001.longValue());
/* 181 */       Ic10 ic10 = (Ic10)query.uniqueResult();
/*     */       
/* 183 */       allAroundQueryDTO.setAic162(DateUtil.formatDate(ic10.getAic162()));
/* 184 */       allAroundQueryDTO.setAic165(ic10.getAic165());
/* 185 */       allAroundQueryDTO.setEic009(ic10.getEic009());
/* 186 */       allAroundQueryDTO.setAae013s(ic10.getAae013());
/*     */       
/* 188 */       hql = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='15')";
/*     */       
/* 190 */       query = sess.createQuery(hql);
/* 191 */       query.setLong("aac001", aac001.longValue());
/* 192 */       List<Ac61> list_ac61 = query.list();
/*     */       
/* 194 */       List<BenefitPayQueryDTO> grid2 = new ArrayList<BenefitPayQueryDTO>();
/* 195 */       BenefitItemDTO benefitItemDTO = null;
/*     */       
/* 197 */       for (Ac61 ac61 : list_ac61) {
/* 198 */         BenefitPayQueryDTO dto = new BenefitPayQueryDTO();
/* 199 */         BeanUtil.propertyCopy(ac61, dto);
/* 200 */         benefitItemDTO = BenefitPayBS.getFixBenefitItem(dto.getAaa036());
/* 201 */         dto.setAaa037(benefitItemDTO.getAaa037());
/* 202 */         grid2.add(dto);
/*     */       } 
/*     */       
/* 205 */       allAroundQueryDTO.setGrid2(grid2);
/*     */     } 
/*     */     
/* 208 */     return allAroundQueryDTO;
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
/*     */   public AllAroundQueryDTO loadBenefitPayMessage(Long aac001) throws AppException {
/* 222 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 224 */     String hql = "select a.aae002,t.eac064,t.aaa036,t.aae019 from Ac82 a,Ac83 t where a.aac001=:aac001 and a.eaz047=t.eaz047 and a.eae003 in ('12','13','15') order by a.aae002,t.eac064,t.aaa036";
/*     */ 
/*     */ 
/*     */     
/* 228 */     Query query = sess.createQuery(hql);
/* 229 */     query.setLong("aac001", aac001.longValue());
/* 230 */     Iterator<?> iterator = query.iterate();
/*     */     
/* 232 */     AllAroundQueryDTO allAroundQueryDTO = new AllAroundQueryDTO();
/* 233 */     List<BenefitPayQueryDTO> grid3 = new ArrayList<BenefitPayQueryDTO>();
/*     */     
/* 235 */     while (iterator.hasNext()) {
/*     */       
/* 237 */       BenefitPayQueryDTO benefitPayQueryDTO = new BenefitPayQueryDTO();
/* 238 */       Object[] tmp = (Object[])iterator.next();
/* 239 */       benefitPayQueryDTO.setAae002((Long)tmp[0]);
/* 240 */       benefitPayQueryDTO.setEac064((Long)tmp[1]);
/* 241 */       benefitPayQueryDTO.setAaa036((String)tmp[2]);
/* 242 */       benefitPayQueryDTO.setAae019((Double)tmp[3]);
/* 243 */       grid3.add(benefitPayQueryDTO);
/*     */     } 
/*     */ 
/*     */     
/* 247 */     BenefitItemDTO benefitItemDTO = null;
/* 248 */     for (BenefitPayQueryDTO dto : grid3) {
/* 249 */       benefitItemDTO = BenefitPayBS.getFixBenefitItem(dto.getAaa036());
/* 250 */       dto.setAaa037(benefitItemDTO.getAaa037());
/*     */     } 
/*     */     
/* 253 */     allAroundQueryDTO.setGrid3(grid3);
/*     */     
/* 255 */     return allAroundQueryDTO;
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
/*     */   public AllAroundQueryDTO loadRetrieAccountInfo(Long aac001) throws AppException {
/* 269 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/* 272 */     String hql = "from Ic12 t where t.aac001=:aac001 and t.aae140='15' order by t.aae001 desc";
/* 273 */     Query query = sess.createQuery(hql);
/* 274 */     query.setLong("aac001", aac001.longValue());
/* 275 */     List<Ic12> list = query.list();
/*     */     
/* 277 */     List<RetrieAccountInfoDTO> grid5 = new ArrayList<RetrieAccountInfoDTO>();
/*     */     
/* 279 */     for (Ic12 ic12 : list) {
/* 280 */       RetrieAccountInfoDTO dto = new RetrieAccountInfoDTO();
/* 281 */       BeanUtil.propertyCopy(ic12, dto);
/* 282 */       dto.setTotal(Double.valueOf(Arith.round(Arith.sub(Arith.add(dto.getAic200().doubleValue(), dto.getAic201().doubleValue()), Arith.add(dto.getAic340().doubleValue(), dto.getAic202().doubleValue())), 2)));
/* 283 */       grid5.add(dto);
/*     */     } 
/*     */     
/* 286 */     AllAroundQueryDTO allAroundQueryDTO = new AllAroundQueryDTO();
/* 287 */     allAroundQueryDTO.setGrid5(grid5);
/*     */ 
/*     */ 
/*     */     
/* 291 */     CommonQueryBS query_ic02 = new CommonQueryBS();
/* 292 */     query_ic02.setConnection(sess.connection());
/* 293 */     query_ic02.setQuerySQL("select a.aae001,a.aae253+a.aae256+a.aae254+a.aae257 as lastYearMoney,a.aae259+a.aae260 as lastYearAccrual,a.aae262+a.aae264+a.eac033+a.eac017+a.eac021+a.eac022 as lastYearPersonAccrual,a.aae263+a.aae265+a.eac034+a.eac018+a.eac023+a.eac024 as laterYearMoney,a.eac027+a.eac029+a.eac028+a.eac030 as laterYearPersonMoney,a.eac029+a.eac030 as thisYearMoney,a.eia001 as eia001,a.eac038 as eac038 from Ic02 a where a.aac001=" + 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 302 */         aac001 + " and a.aaa119='15' order by a.aae001 desc");
/*     */     
/* 304 */     Vector<?> vector_ic02 = query_ic02.query();
/* 305 */     Iterator<?> iterator_ic02 = vector_ic02.iterator();
/*     */     
/* 307 */     List<IncumbencyAccountInfoDTO> grid4 = new ArrayList<IncumbencyAccountInfoDTO>();
/* 308 */     while (iterator_ic02.hasNext()) {
/* 309 */       HashMap obj = (HashMap)iterator_ic02.next();
/* 310 */       IncumbencyAccountInfoDTO dto = new IncumbencyAccountInfoDTO();
/* 311 */       CopyIgnoreProperty.copyHashMap(obj, dto);
/* 312 */       grid4.add(dto);
/*     */     } 
/*     */     
/* 315 */     allAroundQueryDTO.setGrid4(grid4);
/*     */     
/* 317 */     return allAroundQueryDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<HistoryPayInfoDTO> retrieveHisPayInfo(Long aac001, Long eaz047) {
/* 327 */     Query query = HBUtil.getHBSession().createQuery("select a.aae002,t.eac064,t.aaa036,b.aaa037,t.aae019 from Ac82 a,Ac83 t,Aa17 b where a.aac001=:aac001 and a.eaz047=:eaz047 and a.eaz047=t.eaz047 and t.aaa036=b.aaa036 order by a.aae002,t.eac064,t.aaa036");
/*     */ 
/*     */     
/* 330 */     query.setLong("aac001", aac001.longValue());
/* 331 */     query.setLong("eaz047", eaz047.longValue());
/* 332 */     List<?> list = query.list();
/* 333 */     List<HistoryPayInfoDTO> hisPayInfoLst = new ArrayList<HistoryPayInfoDTO>();
/* 334 */     for (int i = 0; i < list.size(); i++) {
/* 335 */       HistoryPayInfoDTO historyPayInfoDTO = new HistoryPayInfoDTO();
/* 336 */       historyPayInfoDTO.setAae002(Long.valueOf(String.valueOf(((Object[])list.get(i))[0])));
/* 337 */       historyPayInfoDTO.setEac064(Long.valueOf(String.valueOf(((Object[])list.get(i))[1])));
/* 338 */       historyPayInfoDTO.setAaa036(String.valueOf(((Object[])list.get(i))[2]));
/* 339 */       historyPayInfoDTO.setAaa037(String.valueOf(((Object[])list.get(i))[3]));
/* 340 */       historyPayInfoDTO.setAae019(Double.valueOf(String.valueOf(((Object[])list.get(i))[4])));
/* 341 */       hisPayInfoLst.add(historyPayInfoDTO);
/*     */     } 
/*     */     
/* 344 */     return hisPayInfoLst;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\landtransmgmt\bs\AllAroundQueryBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
