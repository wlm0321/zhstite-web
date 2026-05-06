/*     */ package WEB.com.insigma.siis.local.business.unemployment.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60Id;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.unemployment.bs.BenefitProlong1DTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.BenefitProlongDTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.BenefitProlongSaveDTO;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jc10;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jca3;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jca9;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jca9Id;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.io.Serializable;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class BenefitProlongBS
/*     */   extends BSSupport
/*     */   implements IEvent {
/*     */   BenefitProlongSaveDTO dto;
/*     */   private List<BenefitProlongSaveDTO> items;
/*     */   
/*     */   public List<BenefitProlongSaveDTO> getItems() {
/*  37 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<BenefitProlongSaveDTO> items) {
/*  41 */     this.items = items;
/*     */   }
/*     */   
/*     */   public BenefitProlongSaveDTO getDto() {
/*  45 */     return this.dto;
/*     */   }
/*     */   
/*     */   public void setDto(BenefitProlongSaveDTO dto) {
/*  49 */     this.dto = dto;
/*     */   }
/*     */   
/*     */   public BenefitProlongDTO canChange(Long aac001) throws AppException {
/*  53 */     BenefitProlongDTO dto = new BenefitProlongDTO();
/*  54 */     SysCal syscal = new SysCal();
/*  55 */     Query queryAc60 = HBUtil.getHBSession().createQuery("from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in ('50')");
/*  56 */     queryAc60.setLong("aac001", aac001.longValue());
/*  57 */     List<Ac60> Ac60Lst = queryAc60.list();
/*  58 */     if (Ac60Lst.isEmpty()) {
/*  59 */       throw new AppException("璇ヤ汉鍛樹笉浜彈澶变笟寰呴亣!");
/*     */     }
/*  61 */     if (!((Ac60)Ac60Lst.get(0)).getAae116().equals("0")) {
/*  62 */       throw new AppException("璇ヤ汉鍛樹笉澶勪簬姝ｅ父鍙戞斁鐘舵€?");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  72 */     if (((Ac60)Ac60Lst.get(0)).getEae008().longValue() <= (new Long(DateUtil.getYM((new SysCal()).getSysdate()).intValue())).longValue() && (
/*  73 */       (Ac60)Ac60Lst.get(0)).getEae007().longValue() >= (new Long(DateUtil.getYM((new SysCal()).getSysdate()).intValue())).longValue()) {
/*  74 */       throw new AppException("璇ヤ汉鍛樹笉浜彈澶变笟寰呴亣椤哄欢!");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  80 */     Long eae007 = ((Ac60)Ac60Lst.get(0)).getEae007();
/*  81 */     Long eae008 = ((Ac60)Ac60Lst.get(0)).getEae008();
/*  82 */     long eae009 = 1L;
/*  83 */     Query queryJc10 = HBUtil.getHBSession().createQuery("from Jc10  t where t.aac001=:aac001");
/*  84 */     queryJc10.setLong("aac001", aac001.longValue());
/*  85 */     List<Jc10> Jc10Lst = queryJc10.list();
/*  86 */     dto.setAjc076(((Jc10)Jc10Lst.get(0)).getAjc076());
/*  87 */     dto.setAjc097(((Jc10)Jc10Lst.get(0)).getAjc097());
/*  88 */     dto.setAjc151(((Jc10)Jc10Lst.get(0)).getAjc151());
/*  89 */     dto.setEae007(eae007);
/*  90 */     dto.setEae008(eae008);
/*  91 */     dto.setEae009(Long.valueOf(eae009));
/*  92 */     dto.setAac001(((Ac60)Ac60Lst.get(0)).getId().getAac001());
/*  93 */     dto.setAaz001(((Ac60)Ac60Lst.get(0)).getAaz001());
/*  94 */     dto.setAaz159(((Ac60)Ac60Lst.get(0)).getAaz159());
/*     */ 
/*     */     
/*  97 */     Query queryAc01 = HBUtil.getHBSession().createQuery("from Ac01  t where t.aac001=:aac001");
/*  98 */     queryAc01.setLong("aac001", aac001.longValue());
/*  99 */     List<Ac01> Ac01Lst = queryAc01.list();
/*     */ 
/*     */ 
/*     */     
/* 103 */     int opym = DateUtil.getYM((new SysCal()).getSysdate()).intValue();
/* 104 */     Long eae008_1 = null;
/* 105 */     if (eae008.longValue() > opym) {
/* 106 */       eae008_1 = Long.valueOf(String.valueOf(opym));
/* 107 */     } else if (eae008.longValue() < opym) {
/* 108 */       eae008_1 = eae008;
/* 109 */     } else if (eae008.longValue() == opym) {
/* 110 */       eae008_1 = eae008;
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 115 */     HBSession sess = HBUtil.getHBSession();
/* 116 */     CommonQueryBS query = new CommonQueryBS();
/* 117 */     query.setConnection(sess.connection());
/*     */     
/* 119 */     query.setQuerySQL("select * from jcb1 a  where  a.aac001=" + ((Ac60)Ac60Lst.get(0)).getId().getAac001() + " and a.aae002>=" + eae007 + "and a.aae002 <=" + eae008_1 + " order by a.aae002");
/*     */     
/* 121 */     Vector<?> vector = query.query();
/* 122 */     Iterator<?> iterator = vector.iterator();
/* 123 */     List<BenefitProlong1DTO> list = new ArrayList<BenefitProlong1DTO>();
/* 124 */     while (iterator.hasNext()) {
/* 125 */       BenefitProlong1DTO dto1 = new BenefitProlong1DTO();
/* 126 */       HashMap tmp = (HashMap)iterator.next();
/* 127 */       CopyIgnoreProperty.copyHashMap(tmp, dto1);
/* 128 */       list.add(dto1);
/*     */     } 
/*     */ 
/*     */     
/* 132 */     CommonQueryBS query4 = new CommonQueryBS();
/* 133 */     query4.setConnection(sess.connection());
/* 134 */     query4.setQuerySQL("select * from jca4 a  where  a.aac001=" + ((Ac60)Ac60Lst.get(0)).getId().getAac001() + " and a.aae002>=" + eae007 + "and a.aae002 <=" + eae008_1 + " order by a.aae002");
/* 135 */     Vector<?> vector4 = query4.query();
/* 136 */     Iterator<?> iterator4 = vector4.iterator();
/* 137 */     List<BenefitProlong1DTO> list4 = new ArrayList<BenefitProlong1DTO>();
/* 138 */     while (iterator4.hasNext()) {
/* 139 */       BenefitProlong1DTO dto4 = new BenefitProlong1DTO();
/* 140 */       HashMap tmp = (HashMap)iterator4.next();
/* 141 */       CopyIgnoreProperty.copyHashMap(tmp, dto4);
/* 142 */       list4.add(dto4);
/*     */     } 
/*     */     
/* 145 */     List<BenefitProlong1DTO> list2 = new ArrayList<BenefitProlong1DTO>();
/*     */     
/* 147 */     for (int i = 0; i < list.size(); i++) {
/*     */       
/* 149 */       boolean flag = false;
/* 150 */       int aa = ((BenefitProlong1DTO)list.get(i)).getAae002().intValue();
/* 151 */       for (int j = 0; j < list4.size(); j++) {
/* 152 */         if (((BenefitProlong1DTO)list4.get(j)).getAae002().intValue() == aa) {
/* 153 */           flag = true;
/*     */           break;
/*     */         } 
/*     */       } 
/* 157 */       if (flag) {
/* 158 */         BenefitProlong1DTO dto2 = new BenefitProlong1DTO();
/* 159 */         dto2.setAae002(Long.valueOf(String.valueOf(aa)));
/* 160 */         dto2.setEae007(eae007);
/* 161 */         dto2.setEae008(eae008);
/* 162 */         dto2.setEjc001(((Jc10)Jc10Lst.get(0)).getEjc001());
/* 163 */         dto2.setAac003(((Ac01)Ac01Lst.get(0)).getAac003());
/* 164 */         dto2.setAae135(((Ac01)Ac01Lst.get(0)).getAae135());
/*     */ 
/*     */         
/* 167 */         CommonQueryBS query1 = new CommonQueryBS();
/* 168 */         query1.setConnection(sess.connection());
/* 169 */         query1.setQuerySQL("select * from  jca3 a ,jca9 b  where  a.aaz308=b.aaz308 and a.aac001=" + ((Ac60)Ac60Lst.get(0)).getId().getAac001());
/* 170 */         Vector<?> vector1 = query1.query();
/* 171 */         Iterator<?> iterator1 = vector1.iterator();
/* 172 */         List<BenefitProlongSaveDTO> list3 = new ArrayList<BenefitProlongSaveDTO>();
/*     */         
/* 174 */         while (iterator1.hasNext()) {
/* 175 */           BenefitProlongSaveDTO dto3 = new BenefitProlongSaveDTO();
/* 176 */           HashMap tmp1 = (HashMap)iterator1.next();
/* 177 */           CopyIgnoreProperty.copyHashMap(tmp1, dto3);
/* 178 */           list3.add(dto3);
/*     */         } 
/* 180 */         for (int k = 0; k < list3.size(); k++) {
/* 181 */           if (((BenefitProlongSaveDTO)list3.get(k)).getEac064().longValue() == aa) {
/* 182 */             dto2.setFlag("宸查『寤?);
/*     */           } else {
/* 184 */             dto2.setFlag("鏈姤閬?);
/*     */           } 
/*     */         } 
/* 187 */         list2.add(dto2);
/*     */       } else {
/* 189 */         BenefitProlong1DTO dto2 = new BenefitProlong1DTO();
/* 190 */         dto2.setAae002(Long.valueOf(String.valueOf(aa)));
/* 191 */         dto2.setEae007(eae007);
/* 192 */         dto2.setEae008(eae008);
/* 193 */         dto2.setEjc001(((Jc10)Jc10Lst.get(0)).getEjc001());
/* 194 */         dto2.setAac003(((Ac01)Ac01Lst.get(0)).getAac003());
/* 195 */         dto2.setAae135(((Ac01)Ac01Lst.get(0)).getAae135());
/* 196 */         dto2.setFlag("宸查鍙?);
/* 197 */         list2.add(dto2);
/* 198 */         flag = false;
/*     */       } 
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 274 */     dto.setOldLst(list2);
/* 275 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 281 */     HBSession sess = HBUtil.getHBSession();
/* 282 */     Ac60Id id = new Ac60Id();
/* 283 */     id.setAac001(this.dto.getAac001());
/* 284 */     id.setEae003("50");
/* 285 */     Ac60 ac60 = (Ac60)sess.load(Ac60.class, (Serializable)id);
/* 286 */     Long eae008 = ac60.getEae008();
/* 287 */     ac60.setEae008(Long.valueOf(DateUtil.addMonths(eae008.intValue(), Integer.valueOf(this.dto.getEae009()).intValue())));
/*     */     
/* 289 */     sess.update(ac60);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 295 */     HBSession sess = HBUtil.getHBSession();
/* 296 */     String hql = "from Jca3 a where a.aaz308=:aaz308";
/* 297 */     Query query = sess.createQuery(hql);
/* 298 */     query.setLong("aaz308", aaz308.longValue());
/* 299 */     Jca3 jca3 = (Jca3)query.uniqueResult();
/* 300 */     this.dto = new BenefitProlongSaveDTO();
/* 301 */     CopyIgnoreProperty.copy(jca3, this.dto);
/*     */   }
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 306 */     HBSession sess = HBUtil.getHBSession();
/* 307 */     Jca3 jca3 = new Jca3();
/* 308 */     CopyIgnoreProperty.copy(this.dto, jca3);
/* 309 */     sess.save(jca3);
/* 310 */     for (int i = 0; i < this.items.size(); i++) {
/* 311 */       Jca9 jca9 = new Jca9();
/* 312 */       Jca9Id id = new Jca9Id();
/* 313 */       id.setAaz308(this.dto.getAaz308());
/* 314 */       id.setEac064(((BenefitProlongSaveDTO)this.items.get(i)).getEac064());
/* 315 */       jca9.setAae100("0");
/* 316 */       jca9.setId(id);
/* 317 */       sess.save(jca9);
/*     */     } 
/* 319 */     sess.flush();
/* 320 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\busines\\unemployment\bs\BenefitProlongBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
