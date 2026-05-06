/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ace2;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ace3;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ace3Id;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.BatchAdjustQueryDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BatchAdjustSaveDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitBatchAdjustItemDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.PersonInfoDTO;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ 
/*     */ public class BatchAdjustAged2BS extends BSSupport implements IEvent {
/*  29 */   private List<BenefitBatchAdjustItemDTO> items = new ArrayList<BenefitBatchAdjustItemDTO>(); private BatchAdjustSaveDTO batchAdjustSaveDTO;
/*     */   
/*     */   public BatchAdjustSaveDTO getBatchAdjustSaveDTO() {
/*  32 */     return this.batchAdjustSaveDTO;
/*     */   }
/*     */   
/*     */   public void setBatchAdjustSaveDTO(BatchAdjustSaveDTO batchAdjustSaveDTO) {
/*  36 */     this.batchAdjustSaveDTO = batchAdjustSaveDTO;
/*     */   }
/*     */   
/*     */   public List<BenefitBatchAdjustItemDTO> getItems() {
/*  40 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<BenefitBatchAdjustItemDTO> items) {
/*  44 */     this.items = items;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static BatchAdjustQueryDTO getSignFromString(String str, int postion) throws AppException {
/*  50 */     BatchAdjustQueryDTO dto = new BatchAdjustQueryDTO();
/*     */     
/*  52 */     int pos1 = str.indexOf("ac61.a", postion);
/*  53 */     int pos2 = str.indexOf("tz", postion + 1);
/*     */     
/*  55 */     if (pos1 >= 0 && pos2 >= 0 && pos2 > pos1) {
/*  56 */       String sign = str.substring(pos1 + 6, pos2);
/*  57 */       dto.setStr(sign);
/*  58 */       dto.setPos(pos2);
/*     */     } 
/*  60 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<PersonInfoDTO> loadPersons(String eae003, String eae031) throws AppException {
/*  67 */     SysCal syscal = new SysCal();
/*     */     
/*  69 */     int temp_date = DateUtil.addMonths(syscal.getPjym().intValue(), 1);
/*     */     
/*  71 */     StringBuffer sb = new StringBuffer();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  80 */     sb.append("select ac01.aac001,ac60.aaz001,ac01.eac001,ac01.aac003,ac01.aac004,ac01.aae135,ac01.aac007,ac61.txgz aae019,nvl(ac61.eac046,0) eac046,nvl((select aac156 from ac10 where aac001=ac01.aac001 and aac155='ZFY100'),0) zfy100,ac60.eae007,nvl((ac61.eac046 * nvl((select aac156 from ac10 where aac001=ac01.aac001 and aac155='ZFY100'),0)),0)  eae034, ab01.aab001,ae10.aab004 from Ac01 ac01,Ac60 ac60,Ab01 ab01,Ae10 ae10,(select c.aac001,c.eae003,sum(a.aae019) txgz,sum(a.aae019) eac046");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  88 */     BatchAdjustQueryDTO dto = getSignFromString(eae031, 0);
/*  89 */     while (dto.getStr() != null) {
/*  90 */       sb.append(",sum(decode(a.aaa036,'" + dto.getStr() + "',a.aae019,0)) a" + dto.getStr() + "tz");
/*  91 */       int pos = dto.getPos();
/*  92 */       dto = getSignFromString(eae031, pos);
/*     */     } 
/*  94 */     sb.append(" from Ac61 a,aa17 b,ac60 c where a.aaa036 in ('111806','111807','103109', '103110','103111') and a.aaa036=b.aaa036 and a.aac001=c.aac001 and b.eae003=c.eae003 and c.eae003='" + eae003 + "' and " + temp_date + ">=a.aae041 and (" + temp_date + "<=a.aae042 or a.aae042 is null) group by c.aac001,c.eae003) ac61,");
/*  95 */     if (eae003.equals("11")) {
/*  96 */       sb.append("Ic10 ic10 where ");
/*  97 */       sb.append("ac01.aac001=ac60.aac001 and ac60.aac001=ic10.aac001 and ic10.aae140='");
/*  98 */       sb.append(eae003);
/*     */       
/* 100 */       sb.append("' ");
/* 101 */       sb.append(" and ac60.eae003='");
/* 102 */       sb.append(eae003);
/* 103 */       sb.append("' and ac60.aac001=ac61.aac001(+) and ac60.eae003=ac61.eae003(+) and ac60.aae116='0' and ac60.aaz001=ab01.aaz001 and ab01.aaz001=ae10.aaz001 ");
/* 104 */     } else if (eae003.equals("10")) {
/* 105 */       sb.append("Ic10 ic10,Ab03 ab03 where ");
/* 106 */       sb.append("ac01.aac001=ac60.aac001 and ac60.aac001=ic10.aac001 and ic10.aae140='");
/* 107 */       sb.append(eae003);
/*     */       
/* 109 */       sb.append("' ");
/* 110 */       sb.append(" and ac60.eae003='");
/* 111 */       sb.append(eae003);
/* 112 */       sb.append("' and ac60.aac001=ac61.aac001(+) and ac60.eae003=ac61.eae003(+) and ac60.aae116='0' and ac60.aaz001=ab01.aaz001 and ab01.aaz001=ae10.aaz001 and ab01.aaz001=ab03.aaz001 and ab03.aaz312='AAA111' ");
/*     */     } 
/* 114 */     if (eae031 != null && !eae031.trim().equals("")) {
/* 115 */       sb.append("and ");
/* 116 */       sb.append(eae031);
/*     */     } 
/* 118 */     sb.append(" order by ab01.aab001,ac01.eac001");
/* 119 */     System.out.println(sb);
/* 120 */     List<PersonInfoDTO> items = new ArrayList<PersonInfoDTO>();
/* 121 */     PersonInfoDTO personInfoDTO = null;
/*     */     
/* 123 */     CommonQueryBS query = new CommonQueryBS();
/*     */     
/* 125 */     HBSession sess = HBUtil.getHBSession();
/* 126 */     query.setConnection(sess.connection());
/* 127 */     query.setQuerySQL(sb.toString());
/* 128 */     Vector<?> vector = query.query();
/* 129 */     Iterator<?> iterator = vector.iterator();
/* 130 */     while (iterator.hasNext()) {
/* 131 */       HashMap tmp = (HashMap)iterator.next();
/* 132 */       personInfoDTO = new PersonInfoDTO();
/* 133 */       CopyIgnoreProperty.copyHashMap(tmp, personInfoDTO);
/* 134 */       items.add(personInfoDTO);
/*     */     } 
/*     */     
/* 137 */     return items;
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
/* 152 */     HBSession sess = HBUtil.getHBSession();
/* 153 */     Ace2 ace2 = new Ace2();
/* 154 */     BeanUtil.propertyCopy(this.batchAdjustSaveDTO, ace2);
/* 155 */     ace2.setEae030(Double.valueOf(0.0D));
/* 156 */     sess.save(ace2);
/*     */     
/* 158 */     for (BenefitBatchAdjustItemDTO dto : this.items) {
/* 159 */       Ace3Id id = new Ace3Id();
/* 160 */       BeanUtil.propertyCopy(dto, id);
/* 161 */       Ace3 ace3 = new Ace3();
/* 162 */       ace3.setId(id);
/* 163 */       ace3.setEae034(dto.getEae034());
/* 164 */       sess.save(ace3);
/*     */     } 
/*     */     
/* 167 */     sess.flush();
/*     */ 
/*     */     
/* 170 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     
/*     */     try {
/* 173 */       CallableStatement proc = conn.prepareCall("{ call SBP_BENEFITPAY.P_BenefitAdj(?) }");
/* 174 */       proc.setLong(1, this.batchAdjustSaveDTO.getAaz308().longValue());
/* 175 */       proc.execute();
/* 176 */     } catch (Exception e) {
/* 177 */       throw new AppException("寰呴亣鎵归噺璋冩暣澶辫触", e);
/*     */     } 
/*     */     
/* 180 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\BatchAdjustAged2BS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
