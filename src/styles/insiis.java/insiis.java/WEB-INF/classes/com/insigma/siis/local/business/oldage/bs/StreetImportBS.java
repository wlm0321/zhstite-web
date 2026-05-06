/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Acac;
/*     */ import com.insigma.siis.local.business.oldage.bs.StreetImportDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.StreetImportSaveDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10;
/*     */ import com.insigma.siis.local.business.oldage.entity.Lca8;
/*     */ import com.insigma.siis.local.business.oldage.entity.Lca9;
/*     */ import com.insigma.siis.local.business.oldage.entity.Lca9Id;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class StreetImportBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   private List<StreetImportDTO> items;
/*     */   private StreetImportSaveDTO savedto;
/*     */   
/*     */   public StreetImportSaveDTO getSavedto() {
/*  35 */     return this.savedto;
/*     */   }
/*     */   
/*     */   public void setSavedto(StreetImportSaveDTO savedto) {
/*  39 */     this.savedto = savedto;
/*     */   }
/*     */   
/*     */   public List<StreetImportDTO> getItems() {
/*  43 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<StreetImportDTO> items) {
/*  47 */     this.items = items;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<StreetImportDTO> checkInfoIsRight(List<StreetImportDTO> items) throws AppException {
/*  52 */     HBSession session = HBUtil.getHBSession();
/*  53 */     for (StreetImportDTO dto : items) {
/*     */       
/*  55 */       if (dto.getAae135() != null && !dto.getAae135().equals("") && 
/*  56 */         dto.getAac003() != null && !dto.getAac003().equals("") && 
/*  57 */         dto.getEac001() != null && !dto.getEac001().equals("")) {
/*     */         
/*  59 */         if (dto.getEac001().length() != 10) {
/*  60 */           StringBuffer sb1 = new StringBuffer("from Acac a where a.eacc01=:eacc01 and a.id.aaaa01 = 0  ");
/*  61 */           String hql1 = sb1.toString();
/*  62 */           Query query11 = session.createQuery(hql1);
/*  63 */           query11.setString("eacc01", dto.getEac001());
/*  64 */           List<Acac> list_acac = query11.list();
/*  65 */           if (list_acac == null || list_acac.isEmpty()) {
/*  66 */             dto.setFlag("0");
/*  67 */             dto.setErrorMessage("鑰佹暟鎹簱鏃犺浜轰俊鎭?);
/*     */             continue;
/*     */           } 
/*  70 */           dto.setEac001(((Acac)list_acac.get(0)).getEac001());
/*     */         } 
/*     */ 
/*     */         
/*  74 */         String aae135 = dto.getAae135();
/*  75 */         if (dto.getAae135().length() != 18) {
/*  76 */           IdCardManageBS bs = new IdCardManageBS();
/*  77 */           aae135 = bs.checkIdCard(dto.getAae135());
/*     */         } 
/*     */         
/*  80 */         StringBuffer sb = new StringBuffer("from Ac01 a where a.eac001=:eac001 and a.aac003=:aac003 and a.aae135=:aae135");
/*  81 */         String hql = sb.toString();
/*  82 */         Query query = session.createQuery(hql);
/*  83 */         query.setString("eac001", dto.getEac001());
/*  84 */         query.setString("aac003", dto.getAac003());
/*  85 */         query.setString("aae135", aae135);
/*  86 */         List<Ac01> list_ac01 = query.list();
/*  87 */         if (list_ac01 == null || list_ac01.isEmpty()) {
/*  88 */           dto.setFlag("0");
/*  89 */           dto.setErrorMessage("鍩虹妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/*     */         } 
/*  91 */         Query query1 = session.createQuery("from Ic10 b where b.id.aac001=:aac001");
/*  92 */         query1.setLong("aac001", ((Ac01)list_ac01.get(0)).getAac001().longValue());
/*  93 */         List<Ic10> list_ic10 = query1.list();
/*  94 */         if (list_ic10 == null || list_ic10.isEmpty()) {
/*  95 */           dto.setFlag("0");
/*  96 */           dto.setErrorMessage("绂婚€€浼戜汉鍛樺熀纭€妗ｆ涓嶅瓨鍦?); continue;
/*  97 */         }  if (list_ic10.size() > 1) {
/*  98 */           dto.setFlag("0");
/*  99 */           dto.setErrorMessage("绂婚€€浼戜汉鍛樺熀纭€妗ｆ瀛樺湪澶氭潯璁板綍"); continue;
/*     */         } 
/* 101 */         dto.setAac001(((Ac01)list_ac01.get(0)).getAac001());
/* 102 */         String hql_ac60 = "from Ac60 a where a.id.aac001=:aac001 and a.id.eae003 in ('10','11','13','16')";
/* 103 */         Query query_ac60 = session.createQuery(hql_ac60);
/* 104 */         query_ac60.setLong("aac001", dto.getAac001().longValue());
/* 105 */         List<Ac60> list_ac60 = query_ac60.list();
/* 106 */         if (list_ac60.isEmpty()) {
/* 107 */           dto.setFlag("0");
/* 108 */           dto.setErrorMessage("寰呴亣鍙戞斁妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/* 109 */         }  if (list_ac60.size() > 1) {
/* 110 */           dto.setFlag("0");
/* 111 */           dto.setErrorMessage("寰呴亣鍙戞斁妗ｆ淇℃伅瀛樺湪澶氭潯璁板綍"); continue;
/* 112 */         }  if (((Ac60)list_ac60.get(0)).getEab009() != null && !((Ac60)list_ac60.get(0)).getEab009().equals("")) {
/* 113 */           dto.setFlag("0");
/* 114 */           dto.setErrorMessage("璇ヤ汉鍛樿閬撳凡瀛樺湪");
/* 115 */           dto.setEab009(((Ac60)list_ac60.get(0)).getEab009()); continue;
/*     */         } 
/* 117 */         dto.setFlag("1");
/* 118 */         dto.setAaz159(((Ac60)list_ac60.get(0)).getAaz159());
/* 119 */         dto.setAaz001(((Ac60)list_ac60.get(0)).getAaz001());
/* 120 */         dto.setAac001(((Ac01)list_ac01.get(0)).getAac001());
/*     */         
/*     */         continue;
/*     */       } 
/*     */       
/* 125 */       if (dto.getAae135() != null && !dto.getAae135().equals("") && 
/* 126 */         dto.getAac003() != null && !dto.getAac003().equals("")) {
/*     */         
/* 128 */         String aae135 = dto.getAae135();
/* 129 */         if (dto.getAae135().length() != 18) {
/* 130 */           IdCardManageBS bs = new IdCardManageBS();
/* 131 */           aae135 = bs.checkIdCard(dto.getAae135());
/*     */         } 
/*     */         
/* 134 */         StringBuffer sb = new StringBuffer("from Ac01 a where a.aac003=:aac003 and a.aae135=:aae135");
/* 135 */         String hql = sb.toString();
/* 136 */         Query query = session.createQuery(hql);
/* 137 */         query.setString("aac003", dto.getAac003());
/* 138 */         query.setString("aae135", aae135);
/* 139 */         List<Ac01> list_ac01 = query.list();
/* 140 */         if (list_ac01 == null || list_ac01.isEmpty()) {
/* 141 */           dto.setFlag("0");
/* 142 */           dto.setErrorMessage("鍩虹妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/*     */         } 
/* 144 */         StringBuffer sb1 = new StringBuffer(
/* 145 */             "from Ic10 b where b.id.aac001=:aac001");
/* 146 */         String hql1 = sb1.toString();
/* 147 */         Query query1 = session.createQuery(hql1);
/* 148 */         query1.setLong("aac001", ((Ac01)list_ac01.get(0)).getAac001().longValue());
/* 149 */         List<Ic10> list_ic10 = query1.list();
/* 150 */         if (list_ic10 == null || list_ic10.isEmpty()) {
/* 151 */           dto.setFlag("0");
/* 152 */           dto.setErrorMessage("绂婚€€浼戜汉鍛樺熀纭€妗ｆ涓嶅瓨鍦?); continue;
/* 153 */         }  if (list_ic10.size() > 1) {
/* 154 */           dto.setFlag("0");
/* 155 */           dto.setErrorMessage("绂婚€€浼戜汉鍛樺熀纭€妗ｆ瀛樺湪澶氭潯璁板綍"); continue;
/*     */         } 
/* 157 */         dto.setAac001(((Ac01)list_ac01.get(0)).getAac001());
/* 158 */         String hql_ac60 = "from Ac60 a where a.id.aac001=:aac001 and a.id.eae003 in ('10','11','13','16')";
/* 159 */         Query query_ac60 = session.createQuery(hql_ac60);
/* 160 */         query_ac60.setLong("aac001", dto.getAac001().longValue());
/* 161 */         List<Ac60> list_ac60 = query_ac60.list();
/* 162 */         if (list_ac60.isEmpty()) {
/* 163 */           dto.setFlag("0");
/* 164 */           dto.setErrorMessage("寰呴亣鍙戞斁妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/* 165 */         }  if (list_ac60.size() > 1) {
/* 166 */           dto.setFlag("0");
/* 167 */           dto.setErrorMessage("寰呴亣鍙戞斁妗ｆ淇℃伅瀛樺湪澶氭潯璁板綍"); continue;
/* 168 */         }  if (((Ac60)list_ac60.get(0)).getEab009() != null && !((Ac60)list_ac60.get(0)).getEab009().equals("")) {
/* 169 */           dto.setFlag("0");
/* 170 */           dto.setEab009(((Ac60)list_ac60.get(0)).getEab009());
/* 171 */           dto.setErrorMessage("璇ヤ汉鍛樿閬撳凡瀛樺湪"); continue;
/*     */         } 
/* 173 */         dto.setFlag("1");
/* 174 */         dto.setAaz159(((Ac60)list_ac60.get(0)).getAaz159());
/* 175 */         dto.setAaz001(((Ac60)list_ac60.get(0)).getAaz001());
/* 176 */         dto.setAac001(((Ac01)list_ac01.get(0)).getAac001());
/*     */         
/*     */         continue;
/*     */       } 
/*     */       
/* 181 */       dto.setFlag("0");
/* 182 */       dto.setErrorMessage("鎻愪緵鐨勪汉鍛樹俊鎭笉瀹屾暣");
/*     */     } 
/*     */ 
/*     */     
/* 186 */     return items;
/*     */   }
/*     */   
/*     */   public Object save() throws AppException {
/* 190 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 192 */     Lca8 lca8 = new Lca8();
/* 193 */     CopyIgnoreProperty.copy(this.savedto, lca8);
/* 194 */     sess.save(lca8);
/*     */     
/* 196 */     for (int i = 0; i < this.items.size(); i++) {
/* 197 */       Lca9 lca9 = new Lca9();
/* 198 */       Lca9Id id = new Lca9Id();
/* 199 */       id.setAac001(((StreetImportDTO)this.items.get(i)).getAac001());
/* 200 */       id.setAaz308(this.savedto.getAaz308());
/* 201 */       lca9.setAaz159(((StreetImportDTO)this.items.get(i)).getAaz159());
/* 202 */       lca9.setAaz001(((StreetImportDTO)this.items.get(i)).getAaz001());
/* 203 */       lca9.setId(id);
/* 204 */       sess.save(lca9);
/*     */     } 
/* 206 */     sess.flush();
/* 207 */     return null;
/*     */   }
/*     */   
/*     */   public void audit() throws AppException {
/* 211 */     HBSession sess = HBUtil.getHBSession();
/* 212 */     for (StreetImportDTO dto : this.items) {
/* 213 */       Query ac60Query = HBUtil.getHBSession().createQuery(" from Ac60 t where t.id.aac001=:aac001");
/* 214 */       ac60Query.setLong("aac001", dto.getAac001().longValue());
/* 215 */       Ac60 oldAc60 = ac60Query.list().get(0);
/* 216 */       oldAc60.setEab009(this.savedto.getEab009());
/* 217 */       oldAc60.setEab030(this.savedto.getEab030());
/* 218 */       sess.update(oldAc60);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 223 */     HBSession sess = HBUtil.getHBSession();
/* 224 */     Lca8 lca8 = (Lca8)sess.load(Lca8.class, aaz308);
/* 225 */     this.savedto = new StreetImportSaveDTO();
/* 226 */     BeanUtil.propertyCopy(lca8, this.savedto);
/*     */ 
/*     */     
/* 229 */     this.items = new ArrayList<StreetImportDTO>();
/* 230 */     String hql = "from Lca9 ac where ac.id.aaz308=:aaz308";
/* 231 */     Query query = sess.createQuery(hql);
/* 232 */     query.setLong("aaz308", aaz308.longValue());
/* 233 */     List<Lca9> list = query.list();
/* 234 */     for (Lca9 a : list) {
/* 235 */       StreetImportDTO dto = new StreetImportDTO();
/* 236 */       BeanUtil.propertyCopy(a, dto);
/* 237 */       dto.setAac001(a.getId().getAac001());
/* 238 */       dto.setAaz308(aaz308);
/* 239 */       this.items.add(dto);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\StreetImportBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
