/*     */ package WEB.com.insigma.siis.local.business.landlessmgmt.bs;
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
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Aa05;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.injury.bs.BenefitPayQueryDTO;
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.AllAroundQueryDTO;
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.IncumbencyAccountInfoDTO;
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.PayDetailQueryDTO;
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.RetrieAccountInfoDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.HistoryPayInfoDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10;
/*     */ import com.insigma.siis.local.common.IEvent;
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
/*     */ public class AllAroundQueryBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   public AllAroundQueryDTO loadBasicMessage(Long aac001) throws AppException {
/*  50 */     HBSession session = HBUtil.getHBSession();
/*  51 */     String hql = "from Ac02 a where a.aac001=:aac001 and a.aae140 ='13'";
/*  52 */     Query query = session.createQuery(hql);
/*  53 */     query.setLong("aac001", aac001.longValue());
/*  54 */     List<Ac02> list_ac02 = query.list();
/*     */     
/*  56 */     if (list_ac02.isEmpty()) {
/*  57 */       throw new AppException("璇ヤ汉鍛樻病鏈夊弬淇濆湡淇濋櫓绉?");
/*     */     }
/*     */     
/*  60 */     Ac02 ac02 = list_ac02.get(0);
/*     */     
/*  62 */     AllAroundQueryDTO allAroundQueryDTO = new AllAroundQueryDTO();
/*     */     
/*  64 */     allAroundQueryDTO.setEac070(ac02.getEac070());
/*  65 */     allAroundQueryDTO.setAac008(ac02.getAac008());
/*     */     
/*  67 */     hql = "from Ac01 a where a.aac001=:aac001";
/*  68 */     query = session.createQuery(hql);
/*  69 */     query.setLong("aac001", aac001.longValue());
/*  70 */     List<Ac01> list_ac01 = query.list();
/*     */     
/*  72 */     if (list_ac01.isEmpty()) {
/*  73 */       throw new AppException("娌℃湁璇ヤ汉鍛樼殑鍩烘湰淇℃伅!");
/*     */     }
/*     */     
/*  76 */     Ac01 ac01 = list_ac01.get(0);
/*     */     
/*  78 */     allAroundQueryDTO.setAae005(ac01.getAae005());
/*  79 */     allAroundQueryDTO.setAae006(ac01.getAae006());
/*  80 */     allAroundQueryDTO.setAae007(ac01.getAae007());
/*  81 */     allAroundQueryDTO.setAae013(ac01.getAae013());
/*     */     
/*  83 */     hql = "from Ac20 a where a.aac001=:aac001 and a.aae140 ='13'";
/*  84 */     query = session.createQuery(hql);
/*  85 */     query.setLong("aac001", aac001.longValue());
/*  86 */     List<Ac20> list_ac20 = query.list();
/*     */     
/*  88 */     if (list_ac20.isEmpty()) {
/*  89 */       throw new AppException("璇ヤ汉鍛樼殑鍦熶繚闄╃娌℃湁濮旀墭鍏崇郴!");
/*     */     }
/*     */     
/*  92 */     Ac20 ac20 = list_ac20.get(0);
/*     */     
/*  94 */     if (ac20.getAae036() != null) {
/*  95 */       allAroundQueryDTO.setAae036(DateUtil.formatDate(ac20.getAae036()));
/*     */     }
/*     */     
/*  98 */     allAroundQueryDTO.setAaz289(ac20.getAaz289().toString());
/*     */ 
/*     */     
/* 101 */     hql = "from Ab01 a where a.aaz001=:aaz001";
/* 102 */     query = session.createQuery(hql);
/* 103 */     query.setLong("aaz001", ac20.getAaz001().longValue());
/* 104 */     Ab01 ab01 = (Ab01)query.uniqueResult();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 109 */     hql = "from Ae10 a where a.aaz001=:aaz001";
/* 110 */     query = session.createQuery(hql);
/* 111 */     query.setLong("aaz001", ac20.getAaz001().longValue());
/* 112 */     Ae10 ae10 = (Ae10)query.uniqueResult();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 117 */     hql = "from Aa05 a where a.aaz289=:aaz289 and a.aae100='1'";
/* 118 */     query = session.createQuery(hql);
/* 119 */     query.setLong("aaz289", ac20.getAaz289().longValue());
/* 120 */     List<Aa05> list_aa05 = query.list();
/*     */     
/* 122 */     if (list_aa05.size() > 0) {
/* 123 */       Aa05 aa05 = list_aa05.get(0);
/*     */     }
/*     */ 
/*     */     
/* 127 */     hql = "from Ac43 a where a.aac001=:aac001 and a.aae140 ='13'";
/* 128 */     query = session.createQuery(hql);
/* 129 */     query.setLong("aac001", aac001.longValue());
/* 130 */     List<Ac43> list_ac43 = query.list();
/*     */     
/* 132 */     List<PayDetailQueryDTO> grid1 = new ArrayList<PayDetailQueryDTO>();
/*     */     
/* 134 */     for (Ac43 ac43 : list_ac43) {
/* 135 */       PayDetailQueryDTO payDetailQueryDTO = new PayDetailQueryDTO();
/* 136 */       BeanUtil.propertyCopy(ac43, payDetailQueryDTO);
/* 137 */       if (ac43.getAae079() != null) {
/* 138 */         payDetailQueryDTO.setAae079s(DateUtil.formatDate(ac43.getAae079()));
/*     */       }
/* 140 */       grid1.add(payDetailQueryDTO);
/*     */     } 
/*     */     
/* 143 */     allAroundQueryDTO.setGrid1(grid1);
/*     */     
/* 145 */     return allAroundQueryDTO;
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
/* 161 */     HBSession sess = HBUtil.getHBSession();
/* 162 */     String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003=:eae003";
/* 163 */     Query query = sess.createQuery(hql);
/* 164 */     query.setLong("aac001", aac001.longValue());
/* 165 */     query.setString("eae003", "13");
/* 166 */     List<Ac60> list = query.list();
/*     */     
/* 168 */     AllAroundQueryDTO allAroundQueryDTO = new AllAroundQueryDTO();
/*     */     
/* 170 */     if (list.size() > 0) {
/*     */       
/* 172 */       Ac60 ac60 = list.get(0);
/* 173 */       BeanUtil.propertyCopy(ac60, allAroundQueryDTO);
/*     */       
/* 175 */       hql = "from Ic10 ic where ic.id.aac001=:aac001 and ic.id.aae140='13'";
/* 176 */       query = sess.createQuery(hql);
/* 177 */       query.setLong("aac001", aac001.longValue());
/* 178 */       Ic10 ic10 = (Ic10)query.uniqueResult();
/*     */       
/* 180 */       allAroundQueryDTO.setAic162(DateUtil.formatDate(ic10.getAic162()));
/* 181 */       allAroundQueryDTO.setAic165(ic10.getAic165());
/* 182 */       allAroundQueryDTO.setEic009(ic10.getEic009());
/* 183 */       allAroundQueryDTO.setAae013s(ic10.getAae013());
/*     */       
/* 185 */       hql = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='13')";
/*     */       
/* 187 */       query = sess.createQuery(hql);
/* 188 */       query.setLong("aac001", aac001.longValue());
/* 189 */       List<Ac61> list_ac61 = query.list();
/*     */       
/* 191 */       List<BenefitPayQueryDTO> grid2 = new ArrayList<BenefitPayQueryDTO>();
/* 192 */       BenefitItemDTO benefitItemDTO = null;
/*     */       
/* 194 */       for (Ac61 ac61 : list_ac61) {
/* 195 */         BenefitPayQueryDTO dto = new BenefitPayQueryDTO();
/* 196 */         BeanUtil.propertyCopy(ac61, dto);
/* 197 */         benefitItemDTO = BenefitPayBS.getFixBenefitItem(dto.getAaa036());
/* 198 */         dto.setAaa037(benefitItemDTO.getAaa037());
/* 199 */         grid2.add(dto);
/*     */       } 
/*     */       
/* 202 */       allAroundQueryDTO.setGrid2(grid2);
/*     */     } 
/*     */     
/* 205 */     return allAroundQueryDTO;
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
/* 219 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 221 */     String hql = "select a.aae002,t.eac064,t.aaa036,t.aae019 from Ac82 a,Ac83 t where a.aac001=:aac001 and a.eaz047=t.eaz047 and a.eae003='13'order by a.aae002,t.eac064,t.aaa036";
/*     */ 
/*     */ 
/*     */     
/* 225 */     Query query = sess.createQuery(hql);
/* 226 */     query.setLong("aac001", aac001.longValue());
/* 227 */     Iterator<?> iterator = query.iterate();
/*     */     
/* 229 */     AllAroundQueryDTO allAroundQueryDTO = new AllAroundQueryDTO();
/* 230 */     List<BenefitPayQueryDTO> grid3 = new ArrayList<BenefitPayQueryDTO>();
/*     */     
/* 232 */     while (iterator.hasNext()) {
/*     */       
/* 234 */       BenefitPayQueryDTO benefitPayQueryDTO = new BenefitPayQueryDTO();
/* 235 */       Object[] tmp = (Object[])iterator.next();
/* 236 */       benefitPayQueryDTO.setAae002((Long)tmp[0]);
/* 237 */       benefitPayQueryDTO.setEac064((Long)tmp[1]);
/* 238 */       benefitPayQueryDTO.setAaa036((String)tmp[2]);
/* 239 */       benefitPayQueryDTO.setAae019((Double)tmp[3]);
/* 240 */       grid3.add(benefitPayQueryDTO);
/*     */     } 
/*     */ 
/*     */     
/* 244 */     BenefitItemDTO benefitItemDTO = null;
/* 245 */     for (BenefitPayQueryDTO dto : grid3) {
/* 246 */       benefitItemDTO = BenefitPayBS.getFixBenefitItem(dto.getAaa036());
/* 247 */       dto.setAaa037(benefitItemDTO.getAaa037());
/*     */     } 
/*     */     
/* 250 */     allAroundQueryDTO.setGrid3(grid3);
/*     */     
/* 252 */     return allAroundQueryDTO;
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
/* 266 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/* 269 */     String hql = "from Ic12 t where t.aac001=:aac001 and t.aae140='13' order by t.aae001 desc";
/* 270 */     Query query = sess.createQuery(hql);
/* 271 */     query.setLong("aac001", aac001.longValue());
/* 272 */     List<Ic12> list = query.list();
/*     */     
/* 274 */     List<RetrieAccountInfoDTO> grid5 = new ArrayList<RetrieAccountInfoDTO>();
/*     */     
/* 276 */     for (Ic12 ic12 : list) {
/* 277 */       RetrieAccountInfoDTO dto = new RetrieAccountInfoDTO();
/* 278 */       BeanUtil.propertyCopy(ic12, dto);
/* 279 */       dto.setTotal(Double.valueOf(Arith.round(Arith.sub(Arith.add(dto.getAic200().doubleValue(), dto.getAic201().doubleValue()), Arith.add(dto.getAic340().doubleValue(), dto.getAic202().doubleValue())), 2)));
/* 280 */       grid5.add(dto);
/*     */     } 
/*     */     
/* 283 */     AllAroundQueryDTO allAroundQueryDTO = new AllAroundQueryDTO();
/* 284 */     allAroundQueryDTO.setGrid5(grid5);
/*     */ 
/*     */ 
/*     */     
/* 288 */     CommonQueryBS query_ic02 = new CommonQueryBS();
/* 289 */     query_ic02.setConnection(sess.connection());
/* 290 */     query_ic02.setQuerySQL("select a.aae001,a.aae253+a.aae256+a.aae254+a.aae257 as lastYearMoney,a.aae259+a.aae260 as lastYearAccrual,a.aae262+a.aae264+a.eac033+a.eac017+a.eac021+a.eac022 as lastYearPersonAccrual,a.aae263+a.aae265+a.eac034+a.eac018+a.eac023+a.eac024 as laterYearMoney,a.eac027+a.eac029+a.eac028+a.eac030 as laterYearPersonMoney,a.eac029+a.eac030 as thisYearMoney,a.eia001 as eia001,a.eac038 as eac038 from Ic02 a where a.aac001=" + 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 299 */         aac001 + " and a.aaa119='13' order by a.aae001 desc");
/*     */     
/* 301 */     Vector<?> vector_ic02 = query_ic02.query();
/* 302 */     Iterator<?> iterator_ic02 = vector_ic02.iterator();
/*     */     
/* 304 */     List<IncumbencyAccountInfoDTO> grid4 = new ArrayList<IncumbencyAccountInfoDTO>();
/* 305 */     while (iterator_ic02.hasNext()) {
/* 306 */       HashMap obj = (HashMap)iterator_ic02.next();
/* 307 */       IncumbencyAccountInfoDTO dto = new IncumbencyAccountInfoDTO();
/* 308 */       CopyIgnoreProperty.copyHashMap(obj, dto);
/* 309 */       grid4.add(dto);
/*     */     } 
/*     */     
/* 312 */     allAroundQueryDTO.setGrid4(grid4);
/*     */     
/* 314 */     return allAroundQueryDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<HistoryPayInfoDTO> retrieveHisPayInfo(Long aac001, Long eaz047) {
/* 324 */     Query query = HBUtil.getHBSession().createQuery("select a.aae002,t.eac064,t.aaa036,b.aaa037,t.aae019 from Ac82 a,Ac83 t,Aa17 b where a.aac001=:aac001 and a.eaz047=:eaz047 and a.eaz047=t.eaz047 and t.aaa036=b.aaa036 order by a.aae002,t.eac064,t.aaa036");
/*     */ 
/*     */     
/* 327 */     query.setLong("aac001", aac001.longValue());
/* 328 */     query.setLong("eaz047", eaz047.longValue());
/* 329 */     List<?> list = query.list();
/* 330 */     List<HistoryPayInfoDTO> hisPayInfoLst = new ArrayList<HistoryPayInfoDTO>();
/* 331 */     for (int i = 0; i < list.size(); i++) {
/* 332 */       HistoryPayInfoDTO historyPayInfoDTO = new HistoryPayInfoDTO();
/* 333 */       historyPayInfoDTO.setAae002(Long.valueOf(String.valueOf(((Object[])list.get(i))[0])));
/* 334 */       historyPayInfoDTO.setEac064(Long.valueOf(String.valueOf(((Object[])list.get(i))[1])));
/* 335 */       historyPayInfoDTO.setAaa036(String.valueOf(((Object[])list.get(i))[2]));
/* 336 */       historyPayInfoDTO.setAaa037(String.valueOf(((Object[])list.get(i))[3]));
/* 337 */       historyPayInfoDTO.setAae019(Double.valueOf(String.valueOf(((Object[])list.get(i))[4])));
/* 338 */       hisPayInfoLst.add(historyPayInfoDTO);
/*     */     } 
/*     */     
/* 341 */     return hisPayInfoLst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {}
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 356 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\landlessmgmt\bs\AllAroundQueryBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
