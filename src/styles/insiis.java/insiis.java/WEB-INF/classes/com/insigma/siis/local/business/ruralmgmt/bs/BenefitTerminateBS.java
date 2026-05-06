/*     */ package WEB.com.insigma.siis.local.business.ruralmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BankAccountInfoBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60Id;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd7;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10;
/*     */ import com.insigma.siis.local.business.ruralmgmt.bs.BenefitChangedDTO;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.io.Serializable;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class BenefitTerminateBS
/*     */   extends BSSupport implements IEvent {
/*     */   private BenefitChangeDTO benefitChangeDTO;
/*     */   
/*     */   public BenefitChangeDTO getBenefitChangeDTO() {
/*  26 */     return this.benefitChangeDTO;
/*     */   }
/*     */   
/*     */   public void setBenefitChangeDTO(BenefitChangeDTO benefitChangeDTO) {
/*  30 */     this.benefitChangeDTO = benefitChangeDTO;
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
/*     */   public BenefitChangedDTO loadBasicMessage(Long aac001) throws AppException {
/*  45 */     HBSession sess = HBUtil.getHBSession();
/*  46 */     String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003=:eae003";
/*  47 */     Query query = sess.createQuery(hql);
/*  48 */     query.setLong("aac001", aac001.longValue());
/*  49 */     query.setString("eae003", "14");
/*  50 */     Ac60 ac60 = (Ac60)query.uniqueResult();
/*     */     
/*  52 */     if (ac60 == null) {
/*  53 */       throw new AppException("璇ヤ汉鍛樹笉鏄啘淇濋€€浼戜汉鍛橈紒");
/*     */     }
/*     */ 
/*     */     
/*  57 */     if (!ac60.getAae116().equals("0") && !ac60.getAae116().equals("1")) {
/*  58 */       throw new AppException("寰呴亣鍙戞斁鐘舵€佸凡缁忔槸缁堟鍙戞斁锛?);
/*     */     }
/*     */     
/*  61 */     hql = "from Ic10 ic where ic.id.aac001=:aac001 and ic.id.aae140='14'";
/*  62 */     query = sess.createQuery(hql);
/*  63 */     query.setLong("aac001", aac001.longValue());
/*  64 */     Ic10 ic10 = (Ic10)query.uniqueResult();
/*     */     
/*  66 */     BenefitChangedDTO benefitChangedDTO = new BenefitChangedDTO();
/*     */     
/*  68 */     benefitChangedDTO.setAaz001(ac60.getAaz001());
/*  69 */     benefitChangedDTO.setAic162(DateUtil.formatDate(ic10.getAic162()));
/*  70 */     benefitChangedDTO.setEae007(ac60.getEae007());
/*  71 */     benefitChangedDTO.setAic165(ic10.getAic165());
/*  72 */     benefitChangedDTO.setEic009(ic10.getEic009());
/*  73 */     benefitChangedDTO.setAaz159(ac60.getAaz159());
/*     */     
/*  75 */     SysCal sysCal = new SysCal();
/*  76 */     int date = DateUtil.addMonths(sysCal.getPjym().intValue(), 1);
/*     */     
/*  78 */     benefitChangedDTO.setEac061(Long.valueOf(date));
/*     */     
/*  80 */     return benefitChangedDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/*  91 */     HBSession sess = HBUtil.getHBSession();
/*  92 */     Acd7 acd7 = new Acd7();
/*  93 */     BeanUtil.propertyCopy(this.benefitChangeDTO, acd7);
/*  94 */     sess.save(acd7);
/*     */     
/*  96 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 106 */     HBSession sess = HBUtil.getHBSession();
/* 107 */     Acd7 acd7 = (Acd7)sess.load(Acd7.class, aaz308);
/* 108 */     this.benefitChangeDTO = new BenefitChangeDTO();
/* 109 */     BeanUtil.propertyCopy(acd7, this.benefitChangeDTO);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 120 */     HBSession sess = HBUtil.getHBSession();
/* 121 */     Ac60Id id = new Ac60Id();
/* 122 */     id.setAac001(this.benefitChangeDTO.getAac001());
/* 123 */     id.setEae003(this.benefitChangeDTO.getEae003());
/* 124 */     Ac60 ac60 = (Ac60)sess.load(Ac60.class, (Serializable)id);
/* 125 */     ac60.setAae116("2");
/* 126 */     sess.update(ac60);
/*     */ 
/*     */     
/* 129 */     BankAccountInfoBS.setInsureStateIsTerminate(this.benefitChangeDTO.getAaz159(), this.benefitChangeDTO.getAaz308());
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ruralmgmt\bs\BenefitTerminateBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
