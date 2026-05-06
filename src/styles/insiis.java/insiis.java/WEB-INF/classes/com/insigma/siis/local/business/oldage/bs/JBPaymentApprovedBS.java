/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Ac43InfoDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Ac65DTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ac65;
/*     */ import com.insigma.siis.local.module.landlessmgmt.landlessfundcalc.LandLessFundSeeDTO;
/*     */ import com.insigma.siis.local.module.oldagemgmt.jbpaymentapproved.JBPaymentApprovedDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.LinkedList;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class JBPaymentApprovedBS
/*     */   extends BSSupport {
/*     */   public Object save(JBPaymentApprovedDTO dto) throws AppException {
/*  28 */     HBSession sess = HBUtil.getHBSession();
/*  29 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*     */ 
/*     */     
/*  32 */     eventDto.setAaz002(dto.getAaz002());
/*  33 */     eventDto.setAaz309("AC65");
/*  34 */     for (int i = 0; i < dto.getGridDataList().size(); i++) {
/*     */ 
/*     */       
/*  37 */       Long aaz308 = null;
/*     */       try {
/*  39 */         aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  40 */       } catch (Exception e) {
/*  41 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */       } 
/*     */       
/*  44 */       Ac65 ac65 = new Ac65();
/*  45 */       ac65.setAac001(((Ac65DTO)dto.getGridDataList().get(i)).getAac001());
/*  46 */       ac65.setAaz157(((Ac65DTO)dto.getGridDataList().get(i)).getAaz157());
/*  47 */       ac65.setAaz159(((Ac65DTO)dto.getGridDataList().get(i)).getAaz159());
/*  48 */       ac65.setAaz289(((Ac65DTO)dto.getGridDataList().get(i)).getAaz289());
/*  49 */       ac65.setAaz001(((Ac65DTO)dto.getGridDataList().get(i)).getAaz001());
/*  50 */       ac65.setAac006(((Ac65DTO)dto.getGridDataList().get(i)).getAac006());
/*  51 */       ac65.setAae001(dto.getAae001());
/*  52 */       ac65.setAae140(((Ac65DTO)dto.getGridDataList().get(i)).getAae140());
/*  53 */       ac65.setAac004(((Ac65DTO)dto.getGridDataList().get(i)).getAac004());
/*  54 */       ac65.setEac001(((Ac65DTO)dto.getGridDataList().get(i)).getEac001());
/*  55 */       ac65.setAab033(((Ac65DTO)dto.getGridDataList().get(i)).getAab033());
/*  56 */       ac65.setEac066(((Ac65DTO)dto.getGridDataList().get(i)).getEac066());
/*  57 */       ac65.setAac013(((Ac65DTO)dto.getGridDataList().get(i)).getAac013());
/*  58 */       ac65.setEzd001(((Ac65DTO)dto.getGridDataList().get(i)).getEzd001());
/*  59 */       ac65.setAaz308(aaz308);
/*  60 */       ac65.setAaz002(dto.getAaz002());
/*  61 */       ac65.setEzd017("1");
/*  62 */       sess.save(ac65);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  68 */     sess.flush();
/*     */ 
/*     */     
/*  71 */     return null;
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
/*     */   public List<Ac43InfoDTO> checkAc43Aae140(Long aac001, String aae140) throws AppException {
/*  83 */     HBSession session = HBUtil.getHBSession();
/*  84 */     SysCal syscal = new SysCal();
/*  85 */     Query query = session.createQuery("from Ac43 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aae017='0' and a.aae003 like '" + syscal.getOpym().toString().substring(0, 4) + "%' ");
/*  86 */     query.setLong("aac001", aac001.longValue());
/*  87 */     query.setString("aae140", aae140);
/*  88 */     List<Ac43InfoDTO> ac43Lst = query.list();
/*  89 */     if (ac43Lst == null || ac43Lst.isEmpty()) {
/*  90 */       return null;
/*     */     }
/*  92 */     return ac43Lst;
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
/*     */   public List<JBPaymentApprovedDTO> getPersonInfo(Long aac001, Long aaz001, String aae140, Long aae030) throws AppException {
/* 111 */     SysCal syscal = new SysCal();
/* 112 */     StringBuffer sb = new StringBuffer();
/* 113 */     sb.append("select ac01.aac009,ac01.eab030,ac01.aac001,ac01.eac001,ac01.aae135,ac01.aac003,ac01.aac004,ac01.aac006,ac20.aaz001,ac20.aaz157,ac20.aic020,ac20.aaz289,ac02.aaz159 ,ac20.aae140,ac20.aab033,ac20.eac066,ac20.aac013,ac20.ezd001 from Ac01 ac01,Ac02 ac02,Ac20 ac20 where ac02.aaz159=ac20.aaz159 and (ac20.aae140='12");
/*     */ 
/*     */     
/* 116 */     sb.append("') and ac02.aac001=ac01.aac001 and ac20.aaz289>0");
/* 117 */     if (aac001 != null && aac001.longValue() != 0L) {
/* 118 */       sb.append(" and ac01.aac001=" + aac001);
/* 119 */       sb.append(" and ac01.aac001 not in (select ac43.aac001 from Ac43 ac43 where ac43.aac001=");
/* 120 */       sb.append(aac001);
/* 121 */       sb.append(" and ac43.aae017 = '0' and ac43.eac002 = '0' and (ac43.aae140='" + aae140 + "' and ac43.aae003 like '" + syscal.getOpym().toString().substring(0, 4) + "%'))");
/*     */     } 
/* 123 */     if (aaz001 != null && aaz001.longValue() != 0L) {
/* 124 */       sb.append(" and ac20.aaz001=" + aaz001 + " and ac20.aac031='1' and ac02.aac008='1'");
/* 125 */       sb.append(" and ac01.aac001 not in (select ac43.aac001 from Ac43 ac43 where ac43.aaz001=");
/* 126 */       sb.append(aaz001);
/* 127 */       sb.append(" and ac43.aae017 = '0' and ac43.eac002 = '0' and (ac43.aae140='" + aae140 + "' and ac43.aae003 like '" + syscal.getOpym().toString().substring(0, 4) + "%')) ");
/*     */     } 
/* 129 */     if (aae030 != null && aae030.longValue() != 0L) {
/* 130 */       sb.append(" and to_char(ac20.aae036,'yyyymm')='" + aae030 + "'");
/*     */     }
/* 132 */     sb.append(" order by ac01.aac001,ac20.aaz289");
/* 133 */     HBSession session = HBUtil.getHBSession();
/* 134 */     CommonQueryBS query = new CommonQueryBS();
/* 135 */     query.setConnection(session.connection());
/* 136 */     query.setQuerySQL(sb.toString());
/* 137 */     List<JBPaymentApprovedDTO> list = null;
/* 138 */     Vector<?> vector = query.query();
/* 139 */     Iterator<?> iterator = vector.iterator();
/* 140 */     if (iterator.hasNext()) {
/* 141 */       list = new LinkedList<JBPaymentApprovedDTO>();
/* 142 */       while (iterator.hasNext()) {
/* 143 */         JBPaymentApprovedDTO dto = new JBPaymentApprovedDTO();
/* 144 */         HashMap tmp = (HashMap)iterator.next();
/* 145 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 146 */         dto.getAac001();
/* 147 */         list.add(dto);
/*     */       } 
/*     */     } 
/* 150 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public LandLessFundSeeDTO load(Long aaz308) throws AppException {
/* 160 */     HBSession sess = HBUtil.getHBSession();
/* 161 */     StringBuffer sb = new StringBuffer();
/* 162 */     sb.append("select a.aae135,a.aac003,c.aac001,b.aic020,c.aaz289,sum(c.aae058) aae058, sum(c.aae021+c.aae023+c.aae025+c.aae027+c.aae029) aae021,sum(c.eac003) eac003    from ac43 c,ac01 a,ac20 b  where c.aac001 = (select aac001 from  ac64  where  aaz308 = " + 
/*     */         
/* 164 */         aaz308 + ")" + 
/* 165 */         " and b.aac001=c.aac001 and b.aae140='13' and c.aac001=a.aac001 and c.aae140 = '13' and c.eac002 = '0' and c.aae017 = '0'" + 
/* 166 */         " and c.aae078 <> '0'  group by a.aae135,a.aac003,c.aac001,b.aic020,c.aaz289,aae058,aae021,eac003");
/* 167 */     CommonQueryBS query = new CommonQueryBS();
/* 168 */     query.setConnection(sess.connection());
/* 169 */     query.setQuerySQL(sb.toString());
/* 170 */     Vector<?> vector = query.query();
/* 171 */     Iterator<?> iterator = vector.iterator();
/* 172 */     List<LandLessFundSeeDTO> list = new ArrayList<LandLessFundSeeDTO>();
/* 173 */     if (iterator.hasNext()) {
/* 174 */       while (iterator.hasNext()) {
/* 175 */         HashMap tmp = (HashMap)iterator.next();
/* 176 */         LandLessFundSeeDTO dto = new LandLessFundSeeDTO();
/* 177 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 178 */         dto.setGrzhje(Double.valueOf(tmp.get("aae021").toString()));
/* 179 */         list.add(dto);
/*     */       } 
/*     */     } else {
/* 182 */       return null;
/*     */     } 
/* 184 */     LandLessFundSeeDTO dto1 = new LandLessFundSeeDTO();
/* 185 */     Double aae058 = Double.valueOf(0.0D);
/* 186 */     Double grzhje = Double.valueOf(0.0D);
/* 187 */     Long eac003 = Long.valueOf(0L);
/* 188 */     for (int i = 0; i < list.size(); i++) {
/* 189 */       aae058 = Double.valueOf(aae058.doubleValue() + ((LandLessFundSeeDTO)list.get(i)).getAae058().doubleValue());
/* 190 */       grzhje = Double.valueOf(grzhje.doubleValue() + ((LandLessFundSeeDTO)list.get(i)).getGrzhje().doubleValue());
/* 191 */       eac003 = Long.valueOf(eac003.longValue() + ((LandLessFundSeeDTO)list.get(i)).getEac003().longValue());
/*     */     } 
/* 193 */     dto1.setAac001(((LandLessFundSeeDTO)list.get(0)).getAac001());
/* 194 */     dto1.setAac003(((LandLessFundSeeDTO)list.get(0)).getAac003());
/* 195 */     dto1.setAae135(((LandLessFundSeeDTO)list.get(0)).getAae135());
/* 196 */     dto1.setGrzhje(grzhje);
/* 197 */     dto1.setAic020(((LandLessFundSeeDTO)list.get(0)).getAic020());
/* 198 */     dto1.setAae058(aae058);
/* 199 */     dto1.setEac003(eac003);
/* 200 */     dto1.setAaz289(Long.valueOf(((LandLessFundSeeDTO)list.get(0)).getAaz289().longValue()));
/* 201 */     dto1.setZdzh(Double.valueOf(dto1.getAae058().doubleValue() * 0.3D));
/* 202 */     return dto1;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\JBPaymentApprovedBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
