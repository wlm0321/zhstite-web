/*     */ package WEB.com.insigma.siis.local.business.suburbiamgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesCommonBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterDetailDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd3;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd4;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd4Id;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeArchivesAlterDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.RetireesinChangeDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icn2;
/*     */ import com.insigma.siis.local.util.CompareUtil;
/*     */ import java.beans.Introspector;
/*     */ import java.beans.PropertyDescriptor;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ public class RetireesinChangeBS
/*     */   extends ArchivesAlterEventBS
/*     */ {
/*     */   OldAgeArchivesAlterDTO oldAgeArchivesAlterDTO;
/*     */   ArchivesAlterDTO archivesAlterDTO;
/*     */   List<ArchivesAlterDetailDTO> items;
/*     */   
/*     */   public ArchivesAlterDTO getArchivesAlterDTO() {
/*  36 */     return this.archivesAlterDTO;
/*     */   }
/*     */   
/*     */   public void setArchivesAlterDTO(ArchivesAlterDTO archivesAlterDTO) {
/*  40 */     this.archivesAlterDTO = archivesAlterDTO;
/*     */   }
/*     */   
/*     */   public OldAgeArchivesAlterDTO getOldAgeArchivesAlterDTO() {
/*  44 */     return this.oldAgeArchivesAlterDTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setOldAgeArchivesAlterDTO(OldAgeArchivesAlterDTO oldAgeArchivesAlterDTO) {
/*  49 */     this.oldAgeArchivesAlterDTO = oldAgeArchivesAlterDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List<ArchivesAlterDetailDTO> getItems() {
/*  55 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<ArchivesAlterDetailDTO> items) {
/*  59 */     this.items = items;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/*  68 */     HBSession sess = HBUtil.getHBSession();
/*  69 */     Acd3 acd3 = new Acd3();
/*  70 */     BeanUtil.propertyCopy(this.archivesAlterDTO, acd3);
/*  71 */     sess.save(acd3);
/*  72 */     for (int i = 0; i < this.items.size(); i++) {
/*  73 */       ArchivesAlterDetailDTO dto = this.items.get(i);
/*  74 */       Acd4 acd4 = new Acd4();
/*  75 */       BeanUtil.propertyCopy(dto, acd4);
/*  76 */       Acd4Id id = new Acd4Id();
/*  77 */       BeanUtil.propertyCopy(dto, id);
/*  78 */       acd4.setId(id);
/*  79 */       sess.save(acd4);
/*     */     } 
/*  81 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<ArchivesAlterDetailDTO> compare(RetireesinChangeDTO retireesinChangeDTO) throws AppException {
/*  90 */     Query icn2Query = HBUtil.getHBSession().createQuery(" from Icn2 t where t.id.aac001=:aac001 and t.id.aae140 in('12')");
/*  91 */     icn2Query.setLong("aac001", retireesinChangeDTO.getAac001().longValue());
/*     */     
/*  93 */     Icn2 oldIcn2 = icn2Query.list().get(0);
/*  94 */     Query ac60Query = HBUtil.getHBSession().createQuery(" from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in('12')");
/*  95 */     ac60Query.setLong("aac001", retireesinChangeDTO.getAac001().longValue());
/*  96 */     Ac60 oldAc60 = ac60Query.list().get(0);
/*  97 */     Ac60 newAc60 = new Ac60();
/*  98 */     Icn2 newIcn2 = new Icn2();
/*  99 */     BeanUtil.propertyCopy(oldIcn2, newIcn2);
/* 100 */     BeanUtil.propertyCopy(oldAc60, newAc60);
/* 101 */     BeanUtil.propertyCopy(retireesinChangeDTO, newIcn2);
/* 102 */     BeanUtil.propertyCopy(retireesinChangeDTO, newAc60);
/*     */     
/* 104 */     List<ArchivesAlterDetailDTO> ic10Items = propertyCompare(oldIcn2, newIcn2, "Icn2");
/* 105 */     List<ArchivesAlterDetailDTO> ac60Items = propertyCompare(oldAc60, newAc60, "Ac60");
/* 106 */     ac60Items.addAll(ic10Items);
/* 107 */     for (int i = 0; i < ac60Items.size(); i++) {
/* 108 */       ((ArchivesAlterDetailDTO)ac60Items.get(i)).setAaz308(retireesinChangeDTO.getAaz308());
/*     */     }
/* 110 */     if (ac60Items.isEmpty()) {
/* 111 */       throw new AppException("璇ヤ汉鐨勬。妗堜俊鎭病鏈夋洿鏀?);
/*     */     }
/* 113 */     return ac60Items;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 122 */     HBSession sess = HBUtil.getHBSession();
/* 123 */     Acd3 acd3 = (Acd3)sess.load(Acd3.class, aaz308);
/* 124 */     this.archivesAlterDTO = new ArchivesAlterDTO();
/* 125 */     BeanUtil.propertyCopy(acd3, this.archivesAlterDTO);
/*     */     
/* 127 */     this.items = new ArrayList<ArchivesAlterDetailDTO>();
/* 128 */     List<Acd4> acd4List = sess.createQuery("from Acd4 a where a.id.aaz308=:aaz308")
/* 129 */       .setLong("aaz308", aaz308.longValue()).list();
/* 130 */     for (int i = 0; i < acd4List.size(); i++) {
/* 131 */       Acd4 acd4 = acd4List.get(i);
/* 132 */       ArchivesAlterDetailDTO dto = new ArchivesAlterDetailDTO();
/* 133 */       BeanUtil.propertyCopy(acd4, dto);
/* 134 */       BeanUtil.propertyCopy(acd4.getId(), dto);
/* 135 */       this.items.add(dto);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 144 */     Query icn2Query = HBUtil.getHBSession().createQuery(" from Icn2 t where t.id.aac001=:aac001 and t.id.aae140 in('12')");
/* 145 */     ArchivesAlterDTO archivesAlterDTO = getArchivesAlterDTO();
/* 146 */     icn2Query.setLong("aac001", archivesAlterDTO.getAac001().longValue());
/* 147 */     Icn2 oldIcn2 = icn2Query.list().get(0);
/* 148 */     HBSession sess = HBUtil.getHBSession();
/* 149 */     setNewValue(oldIcn2, "ICN2");
/* 150 */     sess.update(oldIcn2);
/* 151 */     Query ac60Query = HBUtil.getHBSession().createQuery(" from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in('12')");
/* 152 */     ac60Query.setLong("aac001", archivesAlterDTO.getAac001().longValue());
/* 153 */     Ac60 oldAc60 = ac60Query.list().get(0);
/*     */     
/* 155 */     setNewValue(oldAc60, "AC60");
/* 156 */     sess.update(oldAc60);
/*     */     
/* 158 */     for (ArchivesAlterDetailDTO dto : getItems()) {
/* 159 */       if (dto.getEae001().equals("AC60") && dto.getEae015().equals("AAZ001")) {
/* 160 */         ArchivesCommonBS.setRetirePersonOrgId(getArchivesAlterDTO().getAac001(), new Long(dto.getEae018()));
/*     */         break;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setNewValue(Object newObj, String tableName) throws AppException {
/* 174 */     tableName = tableName.toUpperCase();
/*     */     try {
/* 176 */       PropertyDescriptor[] props = Introspector.getBeanInfo(newObj.getClass(), Object.class).getPropertyDescriptors();
/* 177 */       for (int i = 0; i < props.length; i++) {
/* 178 */         if (CompareUtil.isBasicClass(props[i].getPropertyType())) {
/* 179 */           String colName = props[i].getName().toUpperCase();
/* 180 */           for (int j = 0; j < this.items.size(); j++) {
/* 181 */             ArchivesAlterDetailDTO dto = this.items.get(j);
/* 182 */             if (dto.getEae001().equalsIgnoreCase(tableName) && dto.getEae015().equalsIgnoreCase(colName)) {
/* 183 */               String newValue = dto.getEae018();
/* 184 */               if (props[i].getPropertyType() == String.class) {
/* 185 */                 props[i].getWriteMethod().invoke(newObj, new Object[] { newValue });
/* 186 */               } else if (props[i].getPropertyType() == Long.class) {
/* 187 */                 props[i].getWriteMethod().invoke(newObj, new Object[] { (newValue == null) ? null : new Long(newValue) });
/* 188 */               } else if (props[i].getPropertyType() == Integer.class) {
/* 189 */                 props[i].getWriteMethod().invoke(newObj, new Object[] { (newValue == null) ? null : new Integer(newValue) });
/* 190 */               } else if (props[i].getPropertyType() == Short.class) {
/* 191 */                 props[i].getWriteMethod().invoke(newObj, new Object[] { (newValue == null) ? null : new Short(newValue) });
/* 192 */               } else if (props[i].getPropertyType() == Float.class) {
/* 193 */                 props[i].getWriteMethod().invoke(newObj, new Object[] { (newValue == null) ? null : new Float(newValue) });
/* 194 */               } else if (props[i].getPropertyType() == Double.class) {
/* 195 */                 props[i].getWriteMethod().invoke(newObj, new Object[] { (newValue == null) ? null : new Double(newValue) });
/* 196 */               } else if (props[i].getPropertyType() == Date.class) {
/* 197 */                 props[i].getWriteMethod().invoke(newObj, new Object[] { (newValue == null) ? null : DateUtil.parseDate(newValue) });
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } else {
/* 202 */           Object o = props[i].getReadMethod().invoke(newObj, new Object[0]);
/* 203 */           setNewValue(o, tableName);
/*     */         } 
/*     */       } 
/* 206 */     } catch (Exception e) {
/* 207 */       if (e instanceof AppException) {
/* 208 */         throw (AppException)e;
/*     */       }
/* 210 */       throw new AppException("璧嬪€煎け璐?, e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\suburbiamgmt\bs\RetireesinChangeBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
