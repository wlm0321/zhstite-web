/*     */ package WEB.com.insigma.siis.local.business.suburbiamgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.SaveOrgInsDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FixBenefitItemDTO;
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
/*     */ public class BenefitPauseBS
/*     */   extends BenefitChangeEventBS
/*     */ {
/*     */   public BenefitChangedDTO loadBasicMessage(Long aac001) throws AppException {
/*  47 */     HBSession sess = HBUtil.getHBSession();
/*  48 */     String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003=:eae003";
/*  49 */     Query query = sess.createQuery(hql);
/*  50 */     query.setLong("aac001", aac001.longValue());
/*  51 */     query.setString("eae003", "12");
/*  52 */     List<Ac60> list = query.list();
/*     */     
/*  54 */     if (list.isEmpty()) {
/*  55 */       throw new AppException("璇ヤ汉鍛樹笉鏄煄涔″眳姘戝吇鑰侀€€浼戜汉鍛?涓嶈兘鍔炵悊鏆傚仠!");
/*     */     }
/*     */     
/*  58 */     Ac60 ac60 = list.get(0);
/*     */ 
/*     */     
/*  61 */     if (!ac60.getAae116().equals("0")) {
/*  62 */       throw new AppException("寰呴亣鍙戞斁鐘舵€佷笉鏄甯稿彂鏀撅紒");
/*     */     }
/*     */     
/*  65 */     BenefitChangedDTO benefitChangedDTO = new BenefitChangedDTO();
/*     */     
/*  67 */     hql = "from Icn2 ic where ic.id.aac001=:aac001 and ic.id.aae140='12'";
/*  68 */     query = sess.createQuery(hql);
/*  69 */     query.setLong("aac001", aac001.longValue());
/*  70 */     Icn2 ic10 = (Icn2)query.uniqueResult();
/*     */     
/*  72 */     benefitChangedDTO.setAaz001(ac60.getAaz001());
/*  73 */     benefitChangedDTO.setAic162(DateUtil.formatDate(ic10.getAic162()));
/*  74 */     benefitChangedDTO.setEae007(ac60.getEae007());
/*  75 */     benefitChangedDTO.setAic165(ic10.getAic165());
/*  76 */     benefitChangedDTO.setEic009(ic10.getEic009());
/*  77 */     benefitChangedDTO.setAaz159(ac60.getAaz159());
/*     */     
/*  79 */     SysCal sysCal = new SysCal();
/*  80 */     int date = DateUtil.addMonths(sysCal.getPjym().intValue(), 1);
/*     */     
/*  82 */     benefitChangedDTO.setEac061(Long.valueOf(date));
/*     */     
/*  84 */     hql = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='12')";
/*     */     
/*  86 */     query = sess.createQuery(hql);
/*  87 */     query.setLong("aac001", aac001.longValue());
/*  88 */     List<Ac61> list_ac61 = query.list();
/*     */     
/*  90 */     for (Ac61 ac61 : list_ac61) {
/*  91 */       if (ac61.getAaa036().equals("120001")) {
/*  92 */         benefitChangedDTO.setElc001(ac61.getAae019()); continue;
/*  93 */       }  if (ac61.getAaa036().equals("120002")) {
/*  94 */         benefitChangedDTO.setElc002(ac61.getAae019());
/*     */       }
/*     */     } 
/*     */     
/*  98 */     return benefitChangedDTO;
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
/*     */   public BenefitPauseDTO loadMessage(Long aac001) throws AppException {
/* 113 */     HBSession sess = HBUtil.getHBSession();
/* 114 */     BenefitPauseDTO benefitPauseDTO = new BenefitPauseDTO();
/* 115 */     String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003=:eae003";
/* 116 */     Query query = sess.createQuery(hql);
/* 117 */     query.setLong("aac001", aac001.longValue());
/* 118 */     query.setString("eae003", "12");
/* 119 */     List<Ac60> list = query.list();
/*     */     
/* 121 */     if (list.isEmpty()) {
/* 122 */       throw new AppException("璇ヤ汉鍛樹笉鏄煄涔″眳姘戝吇鑰侀€€浼戜汉鍛?涓嶈兘鍔炵悊鏆傚仠!");
/*     */     }
/*     */     
/* 125 */     Ac60 ac60 = list.get(0);
/*     */ 
/*     */     
/* 128 */     if (!ac60.getAae116().equals("0")) {
/* 129 */       throw new AppException("寰呴亣鍙戞斁鐘舵€佷笉鏄甯稿彂鏀撅紒");
/*     */     }
/* 131 */     if (ac60.getAae116().equals("1")) {
/* 132 */       throw new AppException("璇ヤ汉鍛樺浜庢殏鍋滅姸鎬侊紒");
/*     */     }
/* 134 */     if (ac60.getAae116().equals("2")) {
/* 135 */       throw new AppException("璇ヤ汉鍛樺浜庣粓姝㈢姸鎬侊紒");
/*     */     }
/* 137 */     benefitPauseDTO.setAaz159(ac60.getAaz159());
/*     */ 
/*     */ 
/*     */     
/* 141 */     String hql_acd7 = "from Acd7 a where a.aac001=:aac001 and a.eae003=:eae003 and a.eac059='1001' order by a.aaz308 desc";
/* 142 */     Query query_acd7 = sess.createQuery(hql_acd7);
/* 143 */     query_acd7.setLong("aac001", aac001.longValue());
/* 144 */     query_acd7.setString("eae003", ac60.getId().getEae003());
/* 145 */     List<Acd7> Acd7List = query_acd7.list();
/*     */     
/* 147 */     if (Acd7List.size() > 0) {
/* 148 */       Long aaz002 = ((Acd7)Acd7List.get(0)).getAaz002();
/* 149 */       Ae02 ae02 = (Ae02)sess.load(Ae02.class, aaz002);
/* 150 */       if (ae02.getAae016().equals("0")) {
/* 151 */         throw new AppException("璇ヤ汉鍛橀€€浼戝緟閬囧凡缁忔殏鍋滐紝浣嗚繕鏈鏍革紝璇峰姞蹇鏍歌繘搴︼紒");
/*     */       }
/*     */     } 
/* 154 */     benefitPauseDTO.setEae003(ac60.getId().getEae003());
/* 155 */     benefitPauseDTO.setAaz001(ac60.getAaz001());
/* 156 */     benefitPauseDTO.setEac059("1001");
/*     */     
/* 158 */     OrgInfoPublicBS orgInfoPublicBS = new OrgInfoPublicBS();
/* 159 */     SaveOrgInsDTO orgInfoPublicDTO = orgInfoPublicBS.getInfoByAaz001(ac60.getAaz001());
/* 160 */     benefitPauseDTO.setAab001(orgInfoPublicDTO.getAab001());
/* 161 */     benefitPauseDTO.setAab004(orgInfoPublicDTO.getAab004());
/*     */     
/* 163 */     List<FixBenefitItemDTO> oldLst = BenefitPayBS.retrieveFixBenefitItems(aac001, ac60.getId().getEae003());
/* 164 */     for (int i = 0; i < oldLst.size(); i++) {
/* 165 */       String aaa036 = ((FixBenefitItemDTO)oldLst.get(i)).getAaa036();
/* 166 */       Query aa17Query = HBUtil.getHBSession().createQuery("select t.aaa037 from Aa17 t where t.aaa036=:aaa036");
/* 167 */       aa17Query.setString("aaa036", aaa036);
/* 168 */       String aaa037 = aa17Query.list().get(0);
/* 169 */       ((FixBenefitItemDTO)oldLst.get(i)).setAaa037(aaa037);
/*     */     } 
/* 171 */     benefitPauseDTO.setOldLst(oldLst);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 176 */     String hql2 = "from Ac01 a where a.aac001=:aac001";
/* 177 */     Query query2 = sess.createQuery(hql2);
/* 178 */     query2.setLong("aac001", aac001.longValue());
/* 179 */     Ac01 ac01 = (Ac01)query2.uniqueResult();
/* 180 */     CopyIgnoreProperty.copy(ac01, benefitPauseDTO);
/*     */ 
/*     */     
/* 183 */     String hql_1 = "from Ac20 a where a.aac001=:aac001 and a.aae140='12' ";
/* 184 */     Query query_1 = sess.createQuery(hql_1);
/* 185 */     query_1.setLong("aac001", aac001.longValue());
/* 186 */     Ac20 ac20 = (Ac20)query_1.uniqueResult();
/* 187 */     if (ac20 != null) {
/* 188 */       CopyIgnoreProperty.copy(ac20, benefitPauseDTO);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 197 */     return benefitPauseDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\suburbiamgmt\bs\BenefitPauseBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
