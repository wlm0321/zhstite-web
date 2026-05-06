/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPublicBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.dependant.entity.Ac80;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kc54;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitOtherOncePayDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitOtherOncePayItemDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitOtherOncePaySaveDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic06;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BenefitOtherOncepayBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   private BenefitOtherOncePaySaveDTO saveDTO;
/*     */   private BenefitOtherOncePayItemDTO item;
/*     */   
/*     */   public BenefitOtherOncePaySaveDTO getSaveDTO() {
/*  36 */     return this.saveDTO;
/*     */   }
/*     */   
/*     */   public void setSaveDTO(BenefitOtherOncePaySaveDTO saveDTO) {
/*  40 */     this.saveDTO = saveDTO;
/*     */   }
/*     */   
/*     */   public BenefitOtherOncePayItemDTO getItem() {
/*  44 */     return this.item;
/*     */   }
/*     */   
/*     */   public void setItem(BenefitOtherOncePayItemDTO item) {
/*  48 */     this.item = item;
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
/*     */   public OnceBenefitDTO getReciAcc(String aae136) {
/*  60 */     OnceBenefitDTO dto = new OnceBenefitDTO();
/*  61 */     HBSession sess = HBUtil.getHBSession();
/*  62 */     List<Kc54> list_kc54 = sess.createQuery("select a from Kc54 a,Ac01 b where a.aac001=b.aac001 and a.eaz050='1' and a.aae100='1' and b.aae135=:aae136 order by a.eke100 desc")
/*  63 */       .setString("aae136", aae136).list();
/*  64 */     if (list_kc54.size() > 0) {
/*     */       
/*  66 */       dto.setAae008(((Kc54)list_kc54.get(0)).getAae008());
/*  67 */       dto.setAae009(((Kc54)list_kc54.get(0)).getAae009());
/*  68 */       dto.setAae010(((Kc54)list_kc54.get(0)).getAae010());
/*     */     } 
/*  70 */     return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public BenefitOtherOncePayDTO loadBasicMessage(Long aac001) throws AppException {
/*  75 */     BenefitOtherOncePayDTO dto = new BenefitOtherOncePayDTO();
/*  76 */     HBSession session = HBUtil.getHBSession();
/*     */     
/*  78 */     String hql1 = "from Ac60 a where a.id.aac001=:aac001 and a.id.eae003 in ('10','13','16','90','91','92','93') order by a.id.eae003";
/*  79 */     Query query1 = session.createQuery(hql1);
/*  80 */     query1.setLong("aac001", aac001.longValue());
/*     */     
/*  82 */     List<Ac60> list_ac60 = query1.list();
/*     */     
/*  84 */     if (list_ac60.isEmpty()) {
/*  85 */       throw new AppException("璇ヤ汉鍛樺湪瀹氭湡寰呴亣鍙戞斁妗ｆ鏈壘鍒帮紒");
/*     */     }
/*     */     
/*  88 */     Ac60 ac60 = list_ac60.get(0);
/*     */     
/*  90 */     dto.setEae003(((Ac60)list_ac60.get(0)).getId().getEae003());
/*     */     
/*  92 */     if (dto.getEae003().equals("10") || dto.getEae003().equals("13") || dto.getEae003().equals("16")) {
/*     */       
/*  94 */       String hql = "from Ic10 a where a.id.aac001=:aac001 and a.id.aae140=:aae140";
/*  95 */       Query query = session.createQuery(hql);
/*  96 */       query.setLong("aac001", aac001.longValue());
/*  97 */       query.setString("aae140", dto.getEae003());
/*  98 */       Ic10 ic10 = (Ic10)query.uniqueResult();
/*     */       
/* 100 */       if (ic10 == null) {
/* 101 */         throw new AppException("璇ヤ汉鍛樺湪绂婚€€浼戜汉鍛樺熀纭€妗ｆ鏈壘鍒帮紒");
/*     */       }
/*     */       
/* 104 */       dto.setAaz001(ac60.getAaz001());
/* 105 */       dto.setAaz159(ac60.getAaz159());
/*     */       
/* 107 */       Ab01 ab01 = (Ab01)session.load(Ab01.class, dto.getAaz001());
/* 108 */       dto.setAab001(ab01.getAab001());
/*     */       
/* 110 */       if (!BenefitPublicBS.isUserArea(ac60.getAaz001())) {
/* 111 */         throw new AppException("鎮ㄦ病鏈夎鍗曚綅鐨勬搷浣滄潈闄愶紒");
/*     */       }
/* 113 */     } else if (dto.getEae003().equals("90") || dto.getEae003().equals("91") || dto.getEae003().equals("92") || dto.getEae003().equals("93")) {
/* 114 */       String hql = "from Ac80 a where a.aac001=:aac001 ";
/* 115 */       Query query = session.createQuery(hql);
/* 116 */       query.setLong("aac001", aac001.longValue());
/* 117 */       Ac80 ac80 = (Ac80)query.uniqueResult();
/*     */       
/* 119 */       if (ac80 == null) {
/* 120 */         throw new AppException("璇ヤ汉鍛樺湪鏁戝姪浜哄憳鍩虹妗ｆ鏈壘鍒帮紒");
/*     */       }
/*     */       
/* 123 */       dto.setAaz001(ac60.getAaz001());
/* 124 */       dto.setAaz159(ac60.getAaz159());
/*     */       
/* 126 */       Ab01 ab01 = (Ab01)session.load(Ab01.class, dto.getAaz001());
/* 127 */       dto.setAab001(ab01.getAab001());
/*     */       
/* 129 */       if (!BenefitPublicBS.isUserArea(ac60.getAaz001())) {
/* 130 */         throw new AppException("鎮ㄦ病鏈夎鍗曚綅鐨勬搷浣滄潈闄愶紒");
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 139 */     return dto;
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
/* 154 */     HBSession sess = HBUtil.getHBSession();
/* 155 */     Ic06 ic06 = new Ic06();
/* 156 */     CopyIgnoreProperty.copy(this.saveDTO, ic06);
/* 157 */     sess.save(ic06);
/*     */     
/* 159 */     Ac72 ac72 = new Ac72();
/* 160 */     BeanUtil.propertyCopy(this.item, ac72);
/* 161 */     sess.save(ac72);
/*     */     
/* 163 */     sess.flush();
/* 164 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\BenefitOtherOncepayBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
