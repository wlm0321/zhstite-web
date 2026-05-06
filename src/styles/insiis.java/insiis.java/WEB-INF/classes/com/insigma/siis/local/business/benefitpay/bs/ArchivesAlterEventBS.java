/*     */ package WEB.com.insigma.siis.local.business.benefitpay.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterDetailDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd3;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd4;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd4Id;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CompareUtil;
/*     */ import java.beans.Introspector;
/*     */ import java.beans.PropertyDescriptor;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.List;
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
/*     */ public class ArchivesAlterEventBS
/*     */   implements IEvent
/*     */ {
/*     */   ArchivesAlterDTO archivesAlterDTO;
/*     */   List<ArchivesAlterDetailDTO> items;
/*     */   
/*     */   public static List<ArchivesAlterDetailDTO> propertyCompare(Object oldObj, Object newObj, String tableName) throws AppException {
/*  40 */     if (oldObj.getClass() != newObj.getClass()) {
/*  41 */       throw new AppException("姣旇緝瀵硅薄鐨勭被鍨嬩笉涓€鑷?);
/*     */     }
/*  43 */     List<ArchivesAlterDetailDTO> list = new ArrayList<ArchivesAlterDetailDTO>();
/*  44 */     tableName = tableName.toUpperCase();
/*     */     
/*     */     try {
/*  47 */       PropertyDescriptor[] props = Introspector.getBeanInfo(oldObj.getClass(), Object.class).getPropertyDescriptors();
/*  48 */       for (int i = 0; i < props.length; i++) {
/*  49 */         Object oldValue = props[i].getReadMethod().invoke(oldObj, new Object[0]);
/*  50 */         Object newValue = props[i].getReadMethod().invoke(newObj, new Object[0]);
/*  51 */         if (CompareUtil.isBasicClass(props[i].getPropertyType())) {
/*  52 */           boolean flag = true;
/*  53 */           if (props[i].getPropertyType() == String.class) {
/*  54 */             flag = CompareUtil.compareString((String)oldValue, (String)newValue);
/*  55 */           } else if (props[i].getPropertyType() == Long.class) {
/*  56 */             flag = CompareUtil.compareLong((Long)oldValue, (Long)newValue);
/*  57 */           } else if (props[i].getPropertyType() == Integer.class) {
/*  58 */             flag = CompareUtil.compareInteger((Integer)oldValue, (Integer)newValue);
/*  59 */           } else if (props[i].getPropertyType() == Short.class) {
/*  60 */             flag = CompareUtil.compareShort((Short)oldValue, (Short)newValue);
/*  61 */           } else if (props[i].getPropertyType() == Float.class) {
/*  62 */             flag = CompareUtil.compareFloat((Float)oldValue, (Float)newValue);
/*  63 */           } else if (props[i].getPropertyType() == Double.class) {
/*  64 */             flag = CompareUtil.compareDouble((Double)oldValue, (Double)newValue);
/*  65 */           } else if (props[i].getPropertyType() == Date.class) {
/*  66 */             flag = CompareUtil.compareDate((Date)oldValue, (Date)newValue);
/*     */           } 
/*  68 */           if (!flag) {
/*  69 */             String colName = props[i].getName().toUpperCase();
/*  70 */             String comment = HBUtil.getValueFromTab("comments", "user_col_comments", "table_name ='" + tableName + "' and column_name ='" + colName + "'");
/*  71 */             ArchivesAlterDetailDTO dto = new ArchivesAlterDetailDTO();
/*  72 */             dto.setEae001(tableName);
/*  73 */             dto.setEae015(colName);
/*  74 */             dto.setEae016(comment);
/*  75 */             if (props[i].getPropertyType() == Date.class) {
/*  76 */               dto.setEae017((oldValue == null) ? null : DateUtil.formatDate((Date)oldValue));
/*  77 */               dto.setEae018((newValue == null) ? null : DateUtil.formatDate((Date)newValue));
/*     */             } else {
/*  79 */               dto.setEae017((oldValue == null) ? null : oldValue.toString());
/*  80 */               dto.setEae018((newValue == null) ? null : newValue.toString());
/*     */             } 
/*  82 */             list.add(dto);
/*     */           } 
/*     */         } else {
/*  85 */           List<ArchivesAlterDetailDTO> l = propertyCompare(oldValue, newValue, tableName);
/*  86 */           list.addAll(l);
/*     */         } 
/*     */       } 
/*  89 */     } catch (Exception e) {
/*  90 */       if (e instanceof AppException) {
/*  91 */         throw (AppException)e;
/*     */       }
/*  93 */       throw new AppException("灞炴€ф瘮杈冨け璐?, e);
/*     */     } 
/*     */     
/*  96 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 105 */     HBSession sess = HBUtil.getHBSession();
/* 106 */     Acd3 acd3 = new Acd3();
/* 107 */     BeanUtil.propertyCopy(this.archivesAlterDTO, acd3);
/* 108 */     sess.save(acd3);
/* 109 */     for (int i = 0; i < this.items.size(); i++) {
/* 110 */       ArchivesAlterDetailDTO dto = this.items.get(i);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 116 */       Acd4 acd4 = new Acd4();
/* 117 */       BeanUtil.propertyCopy(dto, acd4);
/* 118 */       Acd4Id id = new Acd4Id();
/* 119 */       BeanUtil.propertyCopy(dto, id);
/* 120 */       acd4.setId(id);
/* 121 */       sess.save(acd4);
/*     */     } 
/*     */     
/* 124 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 134 */     HBSession sess = HBUtil.getHBSession();
/* 135 */     Acd3 acd3 = (Acd3)sess.load(Acd3.class, aaz308);
/* 136 */     this.archivesAlterDTO = new ArchivesAlterDTO();
/* 137 */     BeanUtil.propertyCopy(acd3, this.archivesAlterDTO);
/*     */     
/* 139 */     this.items = new ArrayList<ArchivesAlterDetailDTO>();
/* 140 */     List<Acd4> acd4List = sess.createQuery("from Acd4 a where a.id.aaz308=:aaz308")
/* 141 */       .setLong("aaz308", aaz308.longValue()).list();
/* 142 */     for (int i = 0; i < acd4List.size(); i++) {
/* 143 */       Acd4 acd4 = acd4List.get(i);
/* 144 */       ArchivesAlterDetailDTO dto = new ArchivesAlterDetailDTO();
/* 145 */       BeanUtil.propertyCopy(acd4, dto);
/* 146 */       BeanUtil.propertyCopy(acd4.getId(), dto);
/* 147 */       this.items.add(dto);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setNewValue(Object newObj, String tableName) throws AppException {
/* 158 */     tableName = tableName.toUpperCase();
/*     */     try {
/* 160 */       PropertyDescriptor[] props = Introspector.getBeanInfo(newObj.getClass(), Object.class).getPropertyDescriptors();
/* 161 */       for (int i = 0; i < props.length; i++) {
/* 162 */         if (CompareUtil.isBasicClass(props[i].getPropertyType())) {
/* 163 */           String colName = props[i].getName().toUpperCase();
/* 164 */           for (int j = 0; j < this.items.size(); j++) {
/* 165 */             ArchivesAlterDetailDTO dto = this.items.get(j);
/* 166 */             if (dto.getEae001().equalsIgnoreCase(tableName) && dto.getEae015().equalsIgnoreCase(colName)) {
/* 167 */               String newValue = dto.getEae018();
/* 168 */               if (props[i].getPropertyType() == String.class) {
/* 169 */                 props[i].getWriteMethod().invoke(newObj, new Object[] { newValue });
/* 170 */               } else if (props[i].getPropertyType() == Long.class) {
/* 171 */                 props[i].getWriteMethod().invoke(newObj, new Object[] { (newValue == null) ? null : new Long(newValue) });
/* 172 */               } else if (props[i].getPropertyType() == Integer.class) {
/* 173 */                 props[i].getWriteMethod().invoke(newObj, new Object[] { (newValue == null) ? null : new Integer(newValue) });
/* 174 */               } else if (props[i].getPropertyType() == Short.class) {
/* 175 */                 props[i].getWriteMethod().invoke(newObj, new Object[] { (newValue == null) ? null : new Short(newValue) });
/* 176 */               } else if (props[i].getPropertyType() == Float.class) {
/* 177 */                 props[i].getWriteMethod().invoke(newObj, new Object[] { (newValue == null) ? null : new Float(newValue) });
/* 178 */               } else if (props[i].getPropertyType() == Double.class) {
/* 179 */                 props[i].getWriteMethod().invoke(newObj, new Object[] { (newValue == null) ? null : new Double(newValue) });
/* 180 */               } else if (props[i].getPropertyType() == Date.class) {
/* 181 */                 props[i].getWriteMethod().invoke(newObj, new Object[] { (newValue == null) ? null : DateUtil.parseDate(newValue) });
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } else {
/* 186 */           Object o = props[i].getReadMethod().invoke(newObj, new Object[0]);
/* 187 */           setNewValue(o, tableName);
/*     */         } 
/*     */       } 
/* 190 */     } catch (Exception e) {
/* 191 */       if (e instanceof AppException) {
/* 192 */         throw (AppException)e;
/*     */       }
/* 194 */       throw new AppException("璧嬪€煎け璐?, e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ArchivesAlterDTO getArchivesAlterDTO() {
/* 210 */     return this.archivesAlterDTO;
/*     */   }
/*     */   
/*     */   public void setArchivesAlterDTO(ArchivesAlterDTO archivesAlterDTO) {
/* 214 */     this.archivesAlterDTO = archivesAlterDTO;
/*     */   }
/*     */   
/*     */   public List<ArchivesAlterDetailDTO> getItems() {
/* 218 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<ArchivesAlterDetailDTO> items) {
/* 222 */     this.items = items;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\benefitpay\bs\ArchivesAlterEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
