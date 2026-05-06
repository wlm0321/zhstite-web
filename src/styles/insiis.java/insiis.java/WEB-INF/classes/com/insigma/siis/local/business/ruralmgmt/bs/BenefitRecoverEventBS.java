/*     */ package WEB.com.insigma.siis.local.business.ruralmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.SaveOrgInsDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FixBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd7;
/*     */ import com.insigma.siis.local.business.common.entity.Ae02;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitRecoverDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeArchivesAlterEventBS;
/*     */ import com.insigma.siis.local.business.ruralmgmt.entity.Icn4;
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
/*     */ public class BenefitRecoverEventBS
/*     */   extends BenefitChangeEventBS
/*     */ {
/*     */   BenefitRecoverDTO benefitRecoverDTO;
/*     */   
/*     */   public BenefitRecoverDTO canChange(Long aac001) throws AppException {
/*  45 */     HBSession sess = HBUtil.getHBSession();
/*  46 */     this.benefitRecoverDTO = new BenefitRecoverDTO();
/*  47 */     String hql = null;
/*     */     
/*  49 */     hql = "from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in ('14')";
/*     */ 
/*     */     
/*  52 */     Query query = sess.createQuery(hql);
/*  53 */     query.setLong("aac001", aac001.longValue());
/*  54 */     List<Ac60> Ac60List = query.list();
/*     */     
/*  56 */     if (Ac60List.isEmpty()) {
/*  57 */       throw new AppException("璇ヤ汉鍛樹笉浜彈璇ュ吇鑰侀€€浼戝緟閬囷紒");
/*     */     }
/*  59 */     if (((Ac60)Ac60List.get(0)).getAae116().equals("0")) {
/*  60 */       throw new AppException("璇ヤ汉鍛樺浜庢甯哥姸鎬侊紒");
/*     */     }
/*  62 */     if (((Ac60)Ac60List.get(0)).getAae116().equals("2")) {
/*  63 */       throw new AppException("璇ヤ汉鍛樺浜庣粓姝㈢姸鎬侊紒");
/*     */     }
/*  65 */     this.benefitRecoverDTO.setAaz159(((Ac60)Ac60List.get(0)).getAaz159());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  71 */     String hql_acd7 = "from Acd7 a where a.aac001=:aac001 and a.eae003=:eae003 and a.eac059='9002' order by a.aaz308 desc";
/*  72 */     Query query_acd7 = sess.createQuery(hql_acd7);
/*  73 */     query_acd7.setLong("aac001", aac001.longValue());
/*  74 */     query_acd7.setString("eae003", ((Ac60)Ac60List.get(0)).getId().getEae003());
/*  75 */     List<Acd7> Acd7List = query_acd7.list();
/*     */     
/*  77 */     if (Acd7List.size() > 0) {
/*  78 */       Long aaz002 = ((Acd7)Acd7List.get(0)).getAaz002();
/*  79 */       Ae02 ae02 = (Ae02)sess.load(Ae02.class, aaz002);
/*  80 */       if (ae02.getAae016().equals("0")) {
/*  81 */         throw new AppException("璇ヤ汉鍛橀€€浼戝緟閬囧凡缁忔仮澶嶏紝浣嗚繕鏈鏍革紝璇峰姞蹇鏍歌繘搴︼紒");
/*     */       }
/*     */     } 
/*     */     
/*  85 */     Query acd7Query = HBUtil.getHBSession().createQuery("select t.eac061 from Acd7 t where t.aac001=:aac001 and t.eac059='9001' order by t.eac061 desc");
/*  86 */     acd7Query.setLong("aac001", aac001.longValue());
/*  87 */     List<Long> eac061List = acd7Query.list();
/*  88 */     if (!eac061List.isEmpty()) {
/*  89 */       this.benefitRecoverDTO.setEac061(eac061List.get(0));
/*     */     }
/*     */     
/*  92 */     this.benefitRecoverDTO.setEae003(((Ac60)Ac60List.get(0)).getId().getEae003());
/*  93 */     this.benefitRecoverDTO.setAaz001(((Ac60)Ac60List.get(0)).getAaz001());
/*  94 */     this.benefitRecoverDTO.setEac059("9002");
/*     */ 
/*     */ 
/*     */     
/*  98 */     OldAgeArchivesAlterEventBS orgInfoPublicBS = new OldAgeArchivesAlterEventBS();
/*  99 */     SaveOrgInsDTO orgInfoPublicDTO = orgInfoPublicBS.getInfoByAaz001(((Ac60)Ac60List.get(0)).getAaz001());
/* 100 */     this.benefitRecoverDTO.setAab001(orgInfoPublicDTO.getAab001());
/* 101 */     this.benefitRecoverDTO.setAab004(orgInfoPublicDTO.getAab004());
/*     */ 
/*     */ 
/*     */     
/* 105 */     List<FixBenefitItemDTO> oldLst = BenefitPayBS.retrieveFixBenefitItemsWithout(aac001, ((Ac60)Ac60List.get(0)).getId().getEae003());
/* 106 */     for (int i = 0; i < oldLst.size(); i++) {
/* 107 */       String aaa036 = ((FixBenefitItemDTO)oldLst.get(i)).getAaa036();
/* 108 */       Query aa17Query = HBUtil.getHBSession().createQuery("select t.aaa037 from Aa17 t where t.aaa036=:aaa036");
/* 109 */       aa17Query.setString("aaa036", aaa036);
/* 110 */       String aaa037 = aa17Query.list().get(0);
/* 111 */       ((FixBenefitItemDTO)oldLst.get(i)).setAaa037(aaa037);
/*     */     } 
/*     */     
/* 114 */     this.benefitRecoverDTO.setOldLst(oldLst);
/* 115 */     return this.benefitRecoverDTO;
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
/*     */   public BenefitRecoverDTO calcOnceBenefit(Long aac001, String eae003, Long eac061) throws AppException {
/* 127 */     this.benefitRecoverDTO = new BenefitRecoverDTO();
/* 128 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/* 131 */     List<FixBenefitItemDTO> oldLst = BenefitPayBS.retrieveFixBenefitItemsWithout(aac001, eae003);
/*     */ 
/*     */     
/* 134 */     String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003=:eae003";
/* 135 */     Query query = sess.createQuery(hql);
/* 136 */     query.setLong("aac001", aac001.longValue());
/* 137 */     query.setString("eae003", "14");
/* 138 */     List<Ac60> list = query.list();
/*     */     
/* 140 */     if (list.isEmpty()) {
/* 141 */       throw new AppException("璇ヤ汉鍛樹笉鏄啘淇濋€€浼戜汉鍛?涓嶈兘鍔炵悊鎭㈠!");
/*     */     }
/*     */     
/* 144 */     Ac60 ac60 = list.get(0);
/*     */ 
/*     */     
/* 147 */     if (!ac60.getAae116().equals("1")) {
/* 148 */       throw new AppException("寰呴亣鍙戞斁鐘舵€佷笉鏄殏鍋滃彂鏀撅紒");
/*     */     }
/*     */     
/* 151 */     hql = "from Icn4 ic where ic.id.aac001=:aac001 and ic.id.aae140='14'";
/* 152 */     query = sess.createQuery(hql);
/* 153 */     query.setLong("aac001", aac001.longValue());
/* 154 */     Icn4 icn4 = (Icn4)query.uniqueResult();
/*     */ 
/*     */ 
/*     */     
/* 158 */     this.benefitRecoverDTO.setAaz001(ac60.getAaz001());
/* 159 */     this.benefitRecoverDTO.setEic009(icn4.getEic009());
/* 160 */     this.benefitRecoverDTO.setAaz159(ac60.getAaz159());
/*     */ 
/*     */ 
/*     */     
/* 164 */     SysCal sysCal = new SysCal();
/* 165 */     int date = DateUtil.addMonths(sysCal.getPjym().intValue(), 1);
/*     */ 
/*     */     
/* 168 */     Long pauseDate = null;
/*     */     
/* 170 */     String hql1 = "from Acd7 a where a.aac001=:aac001 and a.eae003='14' order by a.aaz002 desc";
/* 171 */     Query query1 = sess.createQuery(hql1);
/* 172 */     query1.setLong("aac001", aac001.longValue());
/* 173 */     List<Acd7> l = query1.list();
/* 174 */     if (l.isEmpty()) {
/* 175 */       pauseDate = Long.valueOf(date);
/*     */     } else {
/* 177 */       pauseDate = ((Acd7)l.get(0)).getEac061();
/*     */     } 
/*     */ 
/*     */     
/* 181 */     if (eac061 == null) {
/* 182 */       this.benefitRecoverDTO.setEac061(pauseDate);
/*     */     } else {
/* 184 */       this.benefitRecoverDTO.setEac061(eac061);
/*     */     } 
/*     */ 
/*     */     
/* 188 */     List<FixBenefitItemDTO> oldLst1 = BenefitPayBS.retrieveFixBenefitItemsWithout(aac001, eae003);
/* 189 */     List<OnceBenefitItemDTO> items1 = new ArrayList<OnceBenefitItemDTO>();
/* 190 */     for (int i = 0; i < oldLst.size(); i++) {
/* 191 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 192 */       BeanUtil.propertyCopy(oldLst1.get(i), onceBenefitItemDTO);
/* 193 */       onceBenefitItemDTO.setAae041(eac061);
/* 194 */       onceBenefitItemDTO.setAae042(null);
/* 195 */       onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(Integer.valueOf(String.valueOf(eac061)).intValue(), date)));
/* 196 */       onceBenefitItemDTO.setEac063(Double.valueOf(Arith.round(Arith.mul(onceBenefitItemDTO.getAae019().doubleValue(), onceBenefitItemDTO.getEac062().longValue()), 2)));
/* 197 */       items1.add(onceBenefitItemDTO);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 203 */     this.benefitRecoverDTO.setItems(items1);
/* 204 */     return this.benefitRecoverDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ruralmgmt\bs\BenefitRecoverEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
