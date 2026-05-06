/*     */ package WEB.com.insigma.siis.local.business.dependant.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73Id;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.dependant.bs.BenefitOncePayDTO;
/*     */ import com.insigma.siis.local.business.dependant.entity.Ic07;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ public class BenefitOncePayBS
/*     */   extends BenefitChangeEventBS
/*     */ {
/*     */   private BenefitOncePayDTO benefitOncePayDTO;
/*     */   
/*     */   public BenefitOncePayDTO getBenefitOncePayDTO() {
/*  27 */     return this.benefitOncePayDTO;
/*     */   }
/*     */   public void setBenefitOncePayDTO(BenefitOncePayDTO benefitOncePayDTO) {
/*  30 */     this.benefitOncePayDTO = benefitOncePayDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BenefitOncePayDTO checkStatus(Long aac001) throws AppException {
/*  40 */     HBSession sess = HBUtil.getHBSession();
/*  41 */     CommonQueryBS query = new CommonQueryBS();
/*  42 */     query.setConnection(sess.connection());
/*     */ 
/*     */     
/*  45 */     query.setQuerySQL("select * from ac60 a,ac62 b where a.aac001=b.aac001 and b.aac001=" + aac001);
/*     */     
/*  47 */     Vector<?> vector = query.query();
/*  48 */     Iterator<?> iterator = vector.iterator();
/*  49 */     BenefitOncePayDTO dto = new BenefitOncePayDTO();
/*  50 */     while (iterator.hasNext()) {
/*  51 */       HashMap tmp = (HashMap)iterator.next();
/*  52 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/*     */     } 
/*  54 */     if (dto.getEae003() == null) {
/*  55 */       throw new AppException("鏁版嵁搴撴棤璇ヤ汉鍛樺緟閬囩被鍒紒");
/*     */     }
/*  57 */     if (!dto.getEae003().equals("90") && !dto.getEae003().equals("91") && !dto.getEae003().equals("92") && !dto.getEae003().equals("93")) {
/*  58 */       throw new AppException("璇ヤ汉鍛樹笉灞炰簬绀句細鏁戝姪浜哄憳锛?);
/*     */     }
/*  60 */     if (dto.getAae116().equals(Character.valueOf('2'))) {
/*  61 */       throw new AppException("璇ヤ汉鍛樼殑寰呴亣鐘舵€佸凡缁忕粓姝紒");
/*     */     }
/*     */ 
/*     */     
/*  65 */     if (!dto.getEac049().equals("01") && !dto.getEac049().equals("02") && !dto.getEac049().equals("03") && !dto.getEac049().equals("15") && !dto.getEac049().equals("16") && !dto.getEac049().equals("20"))
/*     */     {
/*  67 */       throw new AppException("璇ョぞ浼氭晳鍔╀汉鍛樿韩浠戒笉绗﹀悎锛?);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  73 */     if (dto.getEac049().equals("01") || dto.getEac049().equals("02") || dto.getEac049().equals("03") || dto.getEac049().equals("20")) {
/*  74 */       dto.setAic249(Double.valueOf(2000.0D));
/*  75 */       dto.setAic250(Double.valueOf(0.0D));
/*     */     } 
/*  77 */     if (dto.getEac049().equals("15") || dto.getEac049().equals("16")) {
/*     */       
/*  79 */       dto.setAic249(Double.valueOf(2000.0D));
/*  80 */       dto.setAic250(Double.valueOf(5000.0D));
/*     */     } 
/*  82 */     return dto;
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
/*     */   public BenefitOncePayDTO calculateAnnuities(Long aac001, String aae042) throws AppException {
/*  94 */     HBSession sess = HBUtil.getHBSession();
/*  95 */     String hql = "select nvl(sum(b.aae019),0) from Ac82 a,Ac83 b where a.aac001=:aac001 and a.eaz047=b.eaz047 and b.eac064>:eac064 and b.aaa036 in (select t.aaa036 from Aa17 t where t.eae003 in ('90','91','92','93'))";
/*     */ 
/*     */     
/*  98 */     Query query = sess.createQuery(hql);
/*  99 */     query.setLong("aac001", aac001.longValue());
/* 100 */     query.setString("eac064", aae042);
/* 101 */     Iterator<?> iterator = query.iterate();
/* 102 */     Double eic015 = null;
/* 103 */     while (iterator.hasNext()) {
/* 104 */       eic015 = (Double)iterator.next();
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 109 */     BenefitOncePayDTO dto = new BenefitOncePayDTO();
/* 110 */     dto.setEic015(eic015);
/* 111 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 117 */     super.save();
/*     */ 
/*     */     
/* 120 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 122 */     Ic07 ic07 = new Ic07();
/* 123 */     BeanUtil.propertyCopy(this.benefitOncePayDTO, ic07);
/* 124 */     sess.save(ic07);
/* 125 */     sess.flush();
/*     */ 
/*     */ 
/*     */     
/* 129 */     Ac72 ac72 = new Ac72();
/* 130 */     BeanUtil.propertyCopy(this.benefitOncePayDTO, ac72);
/* 131 */     sess.save(ac72);
/*     */     
/* 133 */     Ac73Id id = null;
/* 134 */     Ac73 ac73 = null;
/*     */ 
/*     */     
/* 137 */     if (this.benefitOncePayDTO.getAic249().doubleValue() != 0.0D) {
/* 138 */       id = new Ac73Id();
/* 139 */       id.setAaz308(this.benefitOncePayDTO.getAaz308());
/* 140 */       id.setAaa036("900001");
/* 141 */       ac73 = new Ac73();
/* 142 */       ac73.setId(id);
/* 143 */       ac73.setAae019(this.benefitOncePayDTO.getAic249());
/* 144 */       sess.save(ac73);
/*     */     } 
/* 146 */     if (this.benefitOncePayDTO.getAic250().doubleValue() != 0.0D) {
/* 147 */       id = new Ac73Id();
/* 148 */       id.setAaz308(this.benefitOncePayDTO.getAaz308());
/* 149 */       id.setAaa036("900002");
/* 150 */       ac73 = new Ac73();
/* 151 */       ac73.setId(id);
/* 152 */       ac73.setAae019(this.benefitOncePayDTO.getAic250());
/* 153 */       sess.save(ac73);
/*     */     } 
/* 155 */     if (this.benefitOncePayDTO.getEic015().doubleValue() != 0.0D) {
/* 156 */       id = new Ac73Id();
/* 157 */       id.setAaz308(this.benefitOncePayDTO.getAaz308());
/* 158 */       id.setAaa036("900003");
/* 159 */       ac73 = new Ac73();
/* 160 */       ac73.setId(id);
/* 161 */       ac73.setAae019(this.benefitOncePayDTO.getEic015());
/* 162 */       sess.save(ac73);
/*     */     } 
/* 164 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BenefitOncePayDTO takeBindingBankCard(Long aac001) throws AppException {
/* 175 */     BenefitOncePayDTO dto = new BenefitOncePayDTO();
/* 176 */     String sql_kc54 = "select aae008 ,aae010,eaz049,aae009  from kc54 where aac001='" + aac001 + "'" + 
/* 177 */       " and (aae145='11' or aae145 ='51')and eaz050='1' and aae100='1'";
/* 178 */     HBSession sess = HBUtil.getHBSession();
/* 179 */     SQLQuery sQLQuery = sess.createSQLQuery(sql_kc54);
/* 180 */     Iterator<Object[]> ite = sQLQuery.list().iterator();
/* 181 */     if (ite.hasNext()) {
/* 182 */       Object[] obj = ite.next();
/* 183 */       if (obj[0] != null && !obj[0].equals("")) {
/* 184 */         dto.setAae008(obj[0].toString());
/* 185 */         dto.setAae010(obj[1].toString());
/* 186 */         if (obj[2] != null) {
/* 187 */           dto.setEaz049(obj[2].toString());
/*     */         }
/* 189 */         dto.setAae009(obj[3].toString());
/*     */       } 
/*     */     } 
/* 192 */     return dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\dependant\bs\BenefitOncePayBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
