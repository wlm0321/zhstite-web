/*     */ package WEB.com.insigma.siis.local.business.suburbiamgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.SaveOrgInsDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FixBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd7;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae02;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitPauseDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitChangedDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icn2;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BenefitRecoverBS
/*     */   extends BenefitChangeEventBS
/*     */ {
/*     */   public BenefitChangedDTO loadBasicMessage(Long aac001, Long eac061) throws AppException {
/*  50 */     HBSession sess = HBUtil.getHBSession();
/*  51 */     String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003=:eae003";
/*  52 */     Query query = sess.createQuery(hql);
/*  53 */     query.setLong("aac001", aac001.longValue());
/*  54 */     query.setString("eae003", "12");
/*  55 */     List<Ac60> list = query.list();
/*     */     
/*  57 */     if (list.isEmpty()) {
/*  58 */       throw new AppException("璇ヤ汉鍛樹笉鏄煄涔″眳姘戝吇鑰侀€€浼戜汉鍛?涓嶈兘鍔炵悊鎭㈠!");
/*     */     }
/*     */     
/*  61 */     Ac60 ac60 = list.get(0);
/*     */ 
/*     */     
/*  64 */     if (!ac60.getAae116().equals("1")) {
/*  65 */       throw new AppException("寰呴亣鍙戞斁鐘舵€佷笉鏄殏鍋滃彂鏀撅紒");
/*     */     }
/*     */     
/*  68 */     BenefitChangedDTO benefitChangedDTO = new BenefitChangedDTO();
/*     */     
/*  70 */     hql = "from Icn2 ic where ic.id.aac001=:aac001 and ic.id.aae140='12'";
/*  71 */     query = sess.createQuery(hql);
/*  72 */     query.setLong("aac001", aac001.longValue());
/*  73 */     Icn2 ic10 = (Icn2)query.uniqueResult();
/*     */     
/*  75 */     SysCal sysCal = new SysCal();
/*  76 */     int date = DateUtil.addMonths(sysCal.getPjym().intValue(), 1);
/*     */ 
/*     */     
/*  79 */     Long pauseDate = null;
/*     */     
/*  81 */     hql = "from Acd7 a where a.aac001=:aac001 and a.eae003='12' order by a.aaz002 desc";
/*  82 */     query = sess.createQuery(hql);
/*  83 */     query.setLong("aac001", aac001.longValue());
/*  84 */     List<Acd7> l = query.list();
/*  85 */     if (l.isEmpty()) {
/*  86 */       pauseDate = Long.valueOf(date);
/*     */     } else {
/*  88 */       pauseDate = ((Acd7)l.get(0)).getEac061();
/*     */     } 
/*     */     
/*  91 */     benefitChangedDTO.setAaz001(ac60.getAaz001());
/*  92 */     benefitChangedDTO.setAic162(DateUtil.formatDate(ic10.getAic162()));
/*  93 */     benefitChangedDTO.setEae007(ac60.getEae007());
/*  94 */     benefitChangedDTO.setAic165(ic10.getAic165());
/*  95 */     benefitChangedDTO.setEic009(ic10.getEic009());
/*  96 */     benefitChangedDTO.setAaz159(ac60.getAaz159());
/*     */     
/*  98 */     if (eac061 == null) {
/*  99 */       benefitChangedDTO.setEac061(pauseDate);
/*     */     } else {
/* 101 */       benefitChangedDTO.setEac061(eac061);
/*     */     } 
/*     */     
/* 104 */     hql = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='12')";
/*     */     
/* 106 */     query = sess.createQuery(hql);
/* 107 */     query.setLong("aac001", aac001.longValue());
/* 108 */     List<Ac61> list_ac61 = query.list();
/*     */ 
/*     */     
/* 111 */     List<OnceBenefitItemDTO> items = new ArrayList<OnceBenefitItemDTO>();
/*     */     
/* 113 */     for (Ac61 ac61 : list_ac61) {
/* 114 */       if (ac61.getAaa036().equals("120001")) {
/* 115 */         benefitChangedDTO.setElc001(ac61.getAae019());
/* 116 */       } else if (ac61.getAaa036().equals("120002")) {
/* 117 */         benefitChangedDTO.setElc002(ac61.getAae019());
/*     */       } 
/*     */       
/* 120 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 121 */       onceBenefitItemDTO.setAaa036(ac61.getAaa036());
/* 122 */       onceBenefitItemDTO.setAaa037(BenefitPayBS.getFixBenefitItem(ac61.getAaa036()).getAaa037());
/* 123 */       onceBenefitItemDTO.setAae019(ac61.getAae019());
/* 124 */       onceBenefitItemDTO.setAae042(null);
/* 125 */       if (eac061 == null) {
/* 126 */         onceBenefitItemDTO.setAae041(pauseDate);
/*     */       } else {
/* 128 */         onceBenefitItemDTO.setAae041(eac061);
/*     */       } 
/* 130 */       items.add(onceBenefitItemDTO);
/*     */     } 
/*     */ 
/*     */     
/* 134 */     BenefitPayBS.calcOnceBenefit(aac001, items);
/*     */ 
/*     */     
/* 137 */     benefitChangedDTO.setEac062(((OnceBenefitItemDTO)items.get(0)).getEac062());
/*     */     
/* 139 */     benefitChangedDTO.setEac063(Double.valueOf(Arith.round(Arith.mul(benefitChangedDTO.getEic009().doubleValue(), benefitChangedDTO.getEac062().longValue()), 2)));
/*     */     
/* 141 */     return benefitChangedDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public BenefitPauseDTO loadMessage(Long aac001) throws AppException {
/* 147 */     HBSession sess = HBUtil.getHBSession();
/* 148 */     String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003=:eae003";
/* 149 */     Query query = sess.createQuery(hql);
/* 150 */     query.setLong("aac001", aac001.longValue());
/* 151 */     query.setString("eae003", "12");
/* 152 */     List<Ac60> list = query.list();
/*     */     
/* 154 */     if (list.isEmpty()) {
/* 155 */       throw new AppException("璇ヤ汉鍛樹笉鏄煄涔″眳姘戝吇鑰侀€€浼戜汉鍛?涓嶈兘鍔炵悊鎭㈠!");
/*     */     }
/*     */     
/* 158 */     Ac60 ac60 = list.get(0);
/*     */ 
/*     */     
/* 161 */     if (!ac60.getAae116().equals("1")) {
/* 162 */       throw new AppException("寰呴亣鍙戞斁鐘舵€佷笉鏄殏鍋滃彂鏀撅紒");
/*     */     }
/*     */     
/* 165 */     BenefitPauseDTO benefitPauseDTO = new BenefitPauseDTO();
/* 166 */     hql = "from Ic10 ic where ic.id.aac001=:aac001 and ic.id.aae140='12'";
/* 167 */     query = sess.createQuery(hql);
/* 168 */     query.setLong("aac001", aac001.longValue());
/*     */ 
/*     */ 
/*     */     
/* 172 */     hql = "from Acd7 a where a.aac001=:aac001 and a.eae003='12' order by a.aaz002 desc";
/* 173 */     query = sess.createQuery(hql);
/* 174 */     query.setLong("aac001", aac001.longValue());
/* 175 */     List<Acd7> l = query.list();
/* 176 */     if (l.size() > 0) {
/* 177 */       Long aaz002 = ((Acd7)l.get(0)).getAaz002();
/* 178 */       Ae02 ae02 = (Ae02)sess.load(Ae02.class, aaz002);
/* 179 */       if (ae02.getAae016().equals("0")) {
/* 180 */         throw new AppException("璇ヤ汉鍛橀€€浼戝緟閬囧凡缁忔仮澶嶏紝浣嗚繕鏈鏍革紝璇峰姞蹇鏍歌繘搴︼紒");
/*     */       }
/*     */     } 
/* 183 */     benefitPauseDTO.setEae003(ac60.getId().getEae003());
/* 184 */     benefitPauseDTO.setAaz001(ac60.getAaz001());
/* 185 */     benefitPauseDTO.setEac059("1001");
/*     */     
/* 187 */     OrgInfoPublicBS orgInfoPublicBS = new OrgInfoPublicBS();
/* 188 */     SaveOrgInsDTO orgInfoPublicDTO = orgInfoPublicBS.getInfoByAaz001(ac60.getAaz001());
/* 189 */     benefitPauseDTO.setAab001(orgInfoPublicDTO.getAab001());
/* 190 */     benefitPauseDTO.setAab004(orgInfoPublicDTO.getAab004());
/*     */     
/* 192 */     List<FixBenefitItemDTO> oldLst = BenefitPayBS.retrieveFixBenefitItems(aac001, ac60.getId().getEae003());
/* 193 */     for (int i = 0; i < oldLst.size(); i++) {
/* 194 */       String aaa036 = ((FixBenefitItemDTO)oldLst.get(i)).getAaa036();
/* 195 */       Query aa17Query = HBUtil.getHBSession().createQuery("select t.aaa037 from Aa17 t where t.aaa036=:aaa036");
/* 196 */       aa17Query.setString("aaa036", aaa036);
/* 197 */       String aaa037 = aa17Query.list().get(0);
/* 198 */       ((FixBenefitItemDTO)oldLst.get(i)).setAaa037(aaa037);
/*     */     } 
/* 200 */     benefitPauseDTO.setOldLst(oldLst);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 206 */     String hql2 = "from Ac01 a where a.aac001=:aac001";
/* 207 */     Query query2 = sess.createQuery(hql2);
/* 208 */     query2.setLong("aac001", aac001.longValue());
/* 209 */     Ac01 ac01 = (Ac01)query2.uniqueResult();
/* 210 */     CopyIgnoreProperty.copy(ac01, benefitPauseDTO);
/*     */ 
/*     */     
/* 213 */     String hql_1 = "from Ac20 a where a.aac001=:aac001 and a.aae140='12' ";
/* 214 */     Query query1 = sess.createQuery(hql_1);
/* 215 */     query1.setLong("aac001", aac001.longValue());
/* 216 */     Ac20 ac20 = (Ac20)query1.uniqueResult();
/* 217 */     if (ac20 != null) {
/* 218 */       CopyIgnoreProperty.copy(ac20, benefitPauseDTO);
/*     */     }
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
/* 233 */     return benefitPauseDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\suburbiamgmt\bs\BenefitRecoverBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
