/*     */ package WEB.com.insigma.siis.local.business.ruralmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.injury.bs.BenefitPayQueryDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.CompanyInfoDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.InjuryRegEventBS;
/*     */ import com.insigma.siis.local.business.ruralmgmt.bs.AllAroundQueryDTO;
/*     */ import com.insigma.siis.local.business.ruralmgmt.bs.PayDetailDTO;
/*     */ import com.insigma.siis.local.business.ruralmgmt.entity.Acn1;
/*     */ import com.insigma.siis.local.business.ruralmgmt.entity.Icn4;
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
/*  45 */     HBSession session = HBUtil.getHBSession();
/*  46 */     String hql = "from Ac02 a where a.aac001=:aac001 and a.aae140 ='14'";
/*  47 */     Query query = session.createQuery(hql);
/*  48 */     query.setLong("aac001", aac001.longValue());
/*  49 */     List<Ac02> list_ac02 = query.list();
/*     */     
/*  51 */     if (list_ac02.isEmpty()) {
/*  52 */       throw new AppException("璇ヤ汉鍛樻病鏈夊弬淇濆啘淇濋櫓绉?");
/*     */     }
/*     */     
/*  55 */     AllAroundQueryDTO allAroundQueryDTO = new AllAroundQueryDTO();
/*     */     
/*  57 */     Ac02 ac02 = list_ac02.get(0);
/*     */     
/*  59 */     allAroundQueryDTO.setEac070(ac02.getEac070());
/*  60 */     allAroundQueryDTO.setAac008(ac02.getAac008());
/*     */     
/*  62 */     hql = "from Ac01 a where a.aac001=:aac001";
/*  63 */     query = session.createQuery(hql);
/*  64 */     query.setLong("aac001", aac001.longValue());
/*  65 */     List<Ac01> list_ac01 = query.list();
/*     */     
/*  67 */     if (list_ac01.isEmpty()) {
/*  68 */       throw new AppException("娌℃湁璇ヤ汉鍛樼殑鍩烘湰淇℃伅!");
/*     */     }
/*     */     
/*  71 */     Ac01 ac01 = list_ac01.get(0);
/*     */     
/*  73 */     allAroundQueryDTO.setAae005(ac01.getAae005());
/*  74 */     allAroundQueryDTO.setAae006(ac01.getAae006());
/*  75 */     allAroundQueryDTO.setAae007(ac01.getAae007());
/*  76 */     allAroundQueryDTO.setAae013(ac01.getAae013());
/*     */     
/*  78 */     hql = "from Acn1 a where a.aac001=:aac001";
/*  79 */     query = session.createQuery(hql);
/*  80 */     query.setLong("aac001", aac001.longValue());
/*  81 */     List<Acn1> list_acn1 = query.list();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  87 */     List<PayDetailDTO> list_detail = new ArrayList<PayDetailDTO>();
/*     */     
/*  89 */     for (Acn1 acn1 : list_acn1) {
/*  90 */       PayDetailDTO dto = new PayDetailDTO();
/*  91 */       dto.setAae022(acn1.getAae022());
/*  92 */       dto.setAae024(acn1.getAae024());
/*  93 */       dto.setAae058(acn1.getAae058());
/*  94 */       dto.setEae045(acn1.getEae045());
/*  95 */       dto.setEae046(DateUtil.formatDate(acn1.getEae046()));
/*  96 */       dto.setEnc110(acn1.getEnc110());
/*  97 */       list_detail.add(dto);
/*     */     } 
/*     */     
/* 100 */     allAroundQueryDTO.setGrid3(list_detail);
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
/* 111 */     return allAroundQueryDTO;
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
/* 127 */     HBSession sess = HBUtil.getHBSession();
/* 128 */     String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003=:eae003";
/* 129 */     Query query = sess.createQuery(hql);
/* 130 */     query.setLong("aac001", aac001.longValue());
/* 131 */     query.setString("eae003", "14");
/* 132 */     List<Ac60> list = query.list();
/*     */     
/* 134 */     AllAroundQueryDTO allAroundQueryDTO = new AllAroundQueryDTO();
/*     */     
/* 136 */     if (list.size() > 0) {
/*     */       
/* 138 */       Ac60 ac60 = list.get(0);
/* 139 */       BeanUtil.propertyCopy(ac60, allAroundQueryDTO);
/*     */       
/* 141 */       hql = "from Icn4 ic where ic.id.aac001=:aac001 and ic.id.aae140='14'";
/* 142 */       query = sess.createQuery(hql);
/* 143 */       query.setLong("aac001", aac001.longValue());
/* 144 */       Icn4 icn4 = (Icn4)query.uniqueResult();
/*     */       
/* 146 */       allAroundQueryDTO.setAic162(DateUtil.formatDate(icn4.getAic162()));
/* 147 */       allAroundQueryDTO.setEic009(icn4.getEic009());
/* 148 */       allAroundQueryDTO.setAae013s(icn4.getAae013());
/*     */       
/* 150 */       hql = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='14')";
/*     */       
/* 152 */       query = sess.createQuery(hql);
/* 153 */       query.setLong("aac001", aac001.longValue());
/* 154 */       List<Ac61> list_ac61 = query.list();
/*     */       
/* 156 */       List<BenefitPayQueryDTO> grid1 = new ArrayList<BenefitPayQueryDTO>();
/* 157 */       BenefitItemDTO benefitItemDTO = null;
/*     */       
/* 159 */       for (Ac61 ac61 : list_ac61) {
/* 160 */         BenefitPayQueryDTO dto = new BenefitPayQueryDTO();
/* 161 */         BeanUtil.propertyCopy(ac61, dto);
/* 162 */         benefitItemDTO = BenefitPayBS.getFixBenefitItem(dto.getAaa036());
/* 163 */         dto.setAaa037(benefitItemDTO.getAaa037());
/* 164 */         grid1.add(dto);
/*     */       } 
/*     */       
/* 167 */       allAroundQueryDTO.setGrid1(grid1);
/*     */ 
/*     */ 
/*     */       
/* 171 */       CompanyInfoDTO companyInfoDTO = new CompanyInfoDTO();
/* 172 */       companyInfoDTO.setAaz001(((Ac60)list.get(0)).getAaz001());
/* 173 */       InjuryRegEventBS injuryRegEventBS = new InjuryRegEventBS();
/* 174 */       companyInfoDTO = injuryRegEventBS.findCompanyCode(companyInfoDTO);
/* 175 */       allAroundQueryDTO.setAab001(companyInfoDTO.getAab001());
/* 176 */       allAroundQueryDTO.setAab004(companyInfoDTO.getAab004());
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 183 */     return allAroundQueryDTO;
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
/*     */   public AllAroundQueryDTO loadBenefitPayMessage(Long aac001) throws AppException {
/* 198 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 200 */     String hql = "select a.aae002,t.eac064,t.aaa036,t.aae019 from Ac82 a,Ac83 t where a.aac001=:aac001 and a.eaz047=t.eaz047 and a.eae003 in ('14') order by a.aae002,t.eac064,t.aaa036";
/*     */ 
/*     */ 
/*     */     
/* 204 */     Query query = sess.createQuery(hql);
/* 205 */     query.setLong("aac001", aac001.longValue());
/* 206 */     Iterator<?> iterator = query.iterate();
/*     */     
/* 208 */     AllAroundQueryDTO allAroundQueryDTO = new AllAroundQueryDTO();
/* 209 */     List<BenefitPayQueryDTO> grid2 = new ArrayList<BenefitPayQueryDTO>();
/*     */     
/* 211 */     while (iterator.hasNext()) {
/*     */       
/* 213 */       BenefitPayQueryDTO benefitPayQueryDTO = new BenefitPayQueryDTO();
/* 214 */       Object[] tmp = (Object[])iterator.next();
/* 215 */       benefitPayQueryDTO.setAae002((Long)tmp[0]);
/* 216 */       benefitPayQueryDTO.setEac064((Long)tmp[1]);
/* 217 */       benefitPayQueryDTO.setAaa036((String)tmp[2]);
/* 218 */       benefitPayQueryDTO.setAae019((Double)tmp[3]);
/* 219 */       grid2.add(benefitPayQueryDTO);
/*     */     } 
/*     */ 
/*     */     
/* 223 */     BenefitItemDTO benefitItemDTO = null;
/* 224 */     for (BenefitPayQueryDTO dto : grid2) {
/* 225 */       benefitItemDTO = BenefitPayBS.getFixBenefitItem(dto.getAaa036());
/* 226 */       dto.setAaa037(benefitItemDTO.getAaa037());
/*     */     } 
/*     */     
/* 229 */     allAroundQueryDTO.setGrid2(grid2);
/*     */     
/* 231 */     return allAroundQueryDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ruralmgmt\bs\AllAroundQueryBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
