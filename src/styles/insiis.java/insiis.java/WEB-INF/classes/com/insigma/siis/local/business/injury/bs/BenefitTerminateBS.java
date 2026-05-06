/*     */ package WEB.com.insigma.siis.local.business.injury.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BankAccountInfoBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Aa17;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.injury.bs.BenefitPauseDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.BenefitPauseItemDTO;
/*     */ import com.insigma.siis.local.business.injury.entity.Lc01;
/*     */ import com.insigma.siis.local.business.injury.entity.Lc05;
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
/*     */ public class BenefitTerminateBS
/*     */   extends BenefitChangeEventBS
/*     */ {
/*     */   public BenefitPauseDTO loadBasicMessage(Long aac001) throws AppException {
/*  34 */     HBSession sess = HBUtil.getHBSession();
/*  35 */     String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003=:eae003";
/*  36 */     Query query = sess.createQuery(hql);
/*  37 */     query.setLong("aac001", aac001.longValue());
/*  38 */     query.setString("eae003", "30");
/*  39 */     Ac60 ac60 = (Ac60)query.uniqueResult();
/*     */     
/*  41 */     if (ac60 == null) {
/*  42 */       throw new AppException("璇ヤ汉鍛樹笉鏄畾鏈熶韩鍙椾汉鍛橈紒");
/*     */     }
/*     */ 
/*     */     
/*  46 */     if (!ac60.getAae116().equals("0") && !ac60.getAae116().equals("1")) {
/*  47 */       throw new AppException("寰呴亣鍙戞斁鐘舵€佸凡缁忔槸缁堟鍙戞斁锛?);
/*     */     }
/*     */     
/*  50 */     hql = "from Lc01 lc where lc.aac001=:aac001";
/*  51 */     query = sess.createQuery(hql);
/*  52 */     query.setLong("aac001", aac001.longValue());
/*  53 */     Lc01 lc01 = (Lc01)query.uniqueResult();
/*     */     
/*  55 */     SysCal sysCal = new SysCal();
/*  56 */     int date = DateUtil.addMonths(sysCal.getPjym().intValue(), 1);
/*     */     
/*  58 */     BenefitPauseDTO benefitPauseDTO = new BenefitPauseDTO();
/*  59 */     benefitPauseDTO.setAlc020(DateUtil.formatDate(lc01.getAlc020()));
/*  60 */     benefitPauseDTO.setAla040(lc01.getAla040());
/*  61 */     benefitPauseDTO.setAlc060(lc01.getAlc060());
/*  62 */     benefitPauseDTO.setEac061(Long.valueOf(date));
/*  63 */     benefitPauseDTO.setAaz001(ac60.getAaz001());
/*  64 */     benefitPauseDTO.setAaz159(ac60.getAaz159());
/*  65 */     benefitPauseDTO.setAaz127(lc01.getAaz127());
/*  66 */     hql = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='30')";
/*  67 */     query = sess.createQuery(hql);
/*  68 */     query.setLong("aac001", aac001.longValue());
/*  69 */     List<Ac61> list = query.list();
/*     */ 
/*     */     
/*  72 */     List<BenefitPauseItemDTO> items = new ArrayList<BenefitPauseItemDTO>();
/*     */     
/*  74 */     for (Ac61 ac : list) {
/*     */       
/*  76 */       hql = "from Aa17 a where a.aaa036=:aaa036";
/*  77 */       query = sess.createQuery(hql);
/*  78 */       query.setString("aaa036", ac.getAaa036());
/*  79 */       Aa17 aa17 = (Aa17)query.uniqueResult();
/*     */       
/*  81 */       BenefitPauseItemDTO benefitPauseItemDTO = new BenefitPauseItemDTO();
/*  82 */       benefitPauseItemDTO.setAaa036(ac.getAaa036());
/*  83 */       benefitPauseItemDTO.setAaa037(aa17.getAaa037());
/*  84 */       benefitPauseItemDTO.setAae019(ac.getAae019());
/*  85 */       items.add(benefitPauseItemDTO);
/*     */     } 
/*     */     
/*  88 */     benefitPauseDTO.setList(items);
/*     */     
/*  90 */     return benefitPauseDTO;
/*     */   }
/*     */   
/*     */   public Object save() throws AppException {
/*  94 */     super.save();
/*  95 */     BenefitChangeDTO benefitChangeDTO = getBenefitChangeDTO();
/*  96 */     HBSession sess = HBUtil.getHBSession();
/*  97 */     if (benefitChangeDTO.getEac060().equals("300302")) {
/*  98 */       Lc05 lc05 = new Lc05();
/*  99 */       BeanUtil.propertyCopy(benefitChangeDTO, lc05);
/* 100 */       sess.save(lc05);
/*     */     } 
/* 102 */     return null;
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
/*     */   public void audit() throws AppException {
/* 114 */     super.audit();
/*     */     
/* 116 */     if (!getBenefitChangeDTO().getEae003().equals("30"))
/*     */     {
/* 118 */       BankAccountInfoBS.setInsureStateIsTerminate(getBenefitChangeDTO().getAaz159(), getBenefitChangeDTO().getAaz308());
/*     */     }
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\injury\bs\BenefitTerminateBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
