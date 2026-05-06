/*     */ package WEB.com.insigma.siis.local.business.ruralmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.ruralmgmt.bs.RuralRegDTO;
/*     */ import com.insigma.siis.local.business.ruralmgmt.entity.Acn1;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class RuralRegBS
/*     */   extends BSSupport
/*     */   implements IEvent {
/*     */   private List<RuralRegDTO> items;
/*     */   
/*     */   public List<RuralRegDTO> getItems() {
/*  27 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<RuralRegDTO> items) {
/*  31 */     this.items = items;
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
/*     */   public RuralRegDTO eac001Verify(String eac001) throws AppException {
/*  44 */     HBSession sess = HBUtil.getHBSession();
/*  45 */     String hql = "from Ac01 a where a.eac001=:eac001";
/*  46 */     Query query = sess.createQuery(hql);
/*  47 */     query.setString("eac001", eac001);
/*  48 */     List<Ac01> list = query.list();
/*     */     
/*  50 */     if (list.isEmpty()) {
/*  51 */       throw new AppException("杈撳叆鐨勭ぞ淇濈紪鐮佸彲浠ヤ娇鐢紒");
/*     */     }
/*     */     
/*  54 */     Ac01 ac01 = list.get(0);
/*     */     
/*  56 */     RuralRegDTO dto = new RuralRegDTO();
/*  57 */     BeanUtil.propertyCopy(ac01, dto);
/*     */     
/*  59 */     String aac006s = ac01.getAac006().toString();
/*  60 */     dto.setAac006s(String.valueOf(aac006s.substring(0, 4)) + "-" + aac006s.toString().substring(4, 6) + "-" + aac006s.toString().substring(6, 8));
/*     */     
/*  62 */     hql = "from Ac20 a where a.aac001=:aac001 and a.aae140='14' order by a.aaz157 desc";
/*  63 */     query = sess.createQuery(hql);
/*  64 */     query.setLong("aac001", ac01.getAac001().longValue());
/*  65 */     List<Ac20> list_Ac20 = query.list();
/*  66 */     Ac20 ac20 = list_Ac20.get(0);
/*     */     
/*  68 */     hql = "from Ab01 a where a.aaz001=:aaz001";
/*  69 */     query = sess.createQuery(hql);
/*  70 */     query.setLong("aaz001", ac20.getAaz001().longValue());
/*  71 */     Ab01 ab01 = (Ab01)query.uniqueResult();
/*     */     
/*  73 */     hql = "from Ae10 a where a.aaz001=:aaz001";
/*  74 */     query = sess.createQuery(hql);
/*  75 */     query.setLong("aaz001", ab01.getAaz001().longValue());
/*  76 */     Ae10 ae10 = (Ae10)query.uniqueResult();
/*     */     
/*  78 */     dto.setAaz001(ac20.getAaz001());
/*  79 */     dto.setEab001(ab01.getAab001());
/*  80 */     dto.setAae044(ae10.getAab004());
/*     */     
/*  82 */     hql = "from Acn1 a where a.aac001=:aac001";
/*  83 */     query = sess.createQuery(hql);
/*  84 */     query.setLong("aac001", dto.getAac001().longValue());
/*     */     
/*  86 */     List<Acn1> list_Acn1 = query.list();
/*  87 */     if (!list_Acn1.isEmpty()) {
/*  88 */       if (list_Acn1.size() > 1) {
/*  89 */         dto.setFlag("1");
/*  90 */         double aae022 = 0.0D;
/*  91 */         double aae024 = 0.0D;
/*  92 */         double aae058 = 0.0D;
/*  93 */         double eae045 = 0.0D;
/*  94 */         dto.setEae046(((Acn1)list_Acn1.get(0)).getEae046());
/*  95 */         dto.setEae046s(DateUtil.formatDate(((Acn1)list_Acn1.get(0)).getEae046()));
/*  96 */         for (Acn1 acn1 : list_Acn1) {
/*  97 */           aae022 += acn1.getAae022().doubleValue();
/*  98 */           aae024 += acn1.getAae024().doubleValue();
/*  99 */           aae058 += acn1.getAae058().doubleValue();
/* 100 */           eae045 += acn1.getEae045().doubleValue();
/*     */         } 
/* 102 */         dto.setAae022(Double.valueOf(aae022));
/* 103 */         dto.setAae024(Double.valueOf(aae024));
/* 104 */         dto.setAae058(Double.valueOf(aae058));
/* 105 */         dto.setEae045(Double.valueOf(eae045));
/*     */       } else {
/* 107 */         dto.setFlag("0");
/* 108 */         Acn1 acn1 = (Acn1)query.uniqueResult();
/* 109 */         dto.setEae046(acn1.getEae046());
/* 110 */         dto.setEae046s(DateUtil.formatDate(acn1.getEae046()));
/* 111 */         dto.setAae022(acn1.getAae022());
/* 112 */         dto.setAae024(acn1.getAae024());
/* 113 */         dto.setAae058(acn1.getAae058());
/* 114 */         dto.setEae045(acn1.getEae045());
/*     */       } 
/*     */     }
/*     */     
/* 118 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 126 */     SysCal syscal = new SysCal();
/* 127 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 129 */     for (RuralRegDTO dto : this.items) {
/* 130 */       if (dto.getFlag().equals("0")) {
/*     */ 
/*     */         
/* 133 */         Long aac001 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAC001")));
/*     */         
/* 135 */         Long aaz159 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ159")));
/*     */         
/* 137 */         Ac01 ac01 = new Ac01();
/* 138 */         BeanUtil.propertyCopy(dto, ac01);
/* 139 */         ac01.setAac001(aac001);
/* 140 */         ac01.setAac005("1");
/* 141 */         ac01.setAaa029("1");
/* 142 */         ac01.setAac009("2");
/* 143 */         ac01.setAac012("2");
/* 144 */         sess.save(ac01);
/*     */         
/* 146 */         Ac02 ac02 = new Ac02();
/* 147 */         BeanUtil.propertyCopy(dto, ac02);
/* 148 */         ac02.setAaz159(aaz159);
/* 149 */         ac02.setAac001(aac001);
/* 150 */         ac02.setAae140("14");
/* 151 */         ac02.setAac033(Long.valueOf(Long.parseLong(DateUtil.formatDate(HBUtil.getSysdate()).replaceAll("-", ""))));
/*     */         
/* 153 */         ac02.setEac070("0");
/* 154 */         ac02.setAac008("1");
/* 155 */         sess.save(ac02);
/*     */         
/* 157 */         Ac20 ac20 = new Ac20();
/* 158 */         BeanUtil.propertyCopy(dto, ac20);
/* 159 */         ac20.setAaz157(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ157"))));
/* 160 */         ac20.setAac001(aac001);
/* 161 */         ac20.setAaz159(aaz159);
/* 162 */         ac20.setAae140("14");
/* 163 */         ac20.setAaz289(new Long(0L));
/* 164 */         ac20.setAab033("3");
/* 165 */         ac20.setAae030(Long.valueOf(Long.parseLong(DateUtil.formatDate(HBUtil.getSysdate()).replaceAll("-", ""))));
/*     */         
/* 167 */         ac20.setAac031("1");
/* 168 */         sess.save(ac20);
/*     */         
/* 170 */         Acn1 acn1 = new Acn1();
/* 171 */         BeanUtil.propertyCopy(dto, acn1);
/* 172 */         acn1.setAaz223(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ223"))));
/* 173 */         acn1.setEaz058(new Long(0L));
/* 174 */         acn1.setAac001(aac001);
/* 175 */         acn1.setAae002(syscal.getPyym());
/* 176 */         acn1.setAaz159(aaz159);
/* 177 */         acn1.setAae140("14");
/* 178 */         sess.save(acn1);
/*     */       }
/*     */       else {
/*     */         
/* 182 */         String hql = "from Ac01 a where a.aac001=:aac001";
/* 183 */         Query query = sess.createQuery(hql);
/* 184 */         query.setLong("aac001", dto.getAac001().longValue());
/* 185 */         Ac01 ac01 = (Ac01)query.uniqueResult();
/* 186 */         BeanUtil.propertyCopy(dto, ac01);
/* 187 */         ac01.setAac005("1");
/* 188 */         sess.update(ac01);
/*     */         
/* 190 */         hql = "from Ac20 a where a.aac001=:aac001 and a.aae140='14' order by a.aaz157 desc";
/* 191 */         query = sess.createQuery(hql);
/* 192 */         query.setLong("aac001", dto.getAac001().longValue());
/* 193 */         List<Ac20> list_Ac20 = query.list();
/* 194 */         Ac20 ac20 = list_Ac20.get(0);
/* 195 */         ac20.setAaz001(dto.getAaz001());
/* 196 */         sess.update(ac20);
/*     */         
/* 198 */         Acn1 acn1 = new Acn1();
/* 199 */         BeanUtil.propertyCopy(dto, acn1);
/* 200 */         acn1.setAaz223(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ223"))));
/* 201 */         acn1.setEaz058(new Long(0L));
/* 202 */         acn1.setAac001(dto.getAac001());
/* 203 */         acn1.setAae002(syscal.getPyym());
/* 204 */         acn1.setAaz159(ac20.getAaz159());
/* 205 */         acn1.setAae140("14");
/* 206 */         sess.save(acn1);
/*     */       } 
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
/* 238 */       sess.flush();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 244 */     return null;
/*     */   }
/*     */   
/*     */   public void audit() throws AppException {}
/*     */   
/*     */   public void load(Long aaz308) throws AppException {}
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ruralmgmt\bs\RuralRegBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
