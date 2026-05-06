/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac10;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.PersonInfoDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac30;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac31;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa10;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyEventBean;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.CopyEventBeanInterfaceTwo;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.beans.BeanInfo;
/*     */ import java.beans.Introspector;
/*     */ import java.beans.PropertyDescriptor;
/*     */ import java.sql.CallableStatement;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PersonArchiveAlterEventBS
/*     */   implements IEvent
/*     */ {
/*     */   private PersonInfoDTO personInfoDTO;
/*     */   private List<Ac31> ac31Lst;
/*     */   private List<Ac30> ac30Lst;
/*     */   private Long aaz308;
/*     */   
/*     */   public Object save() throws AppException {
/*     */     String eac101;
/*  48 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  50 */     Query queryAc01 = sess
/*  51 */       .createQuery("from Ac01 a where a.aac001=:aac001");
/*  52 */     queryAc01.setLong("aac001", this.personInfoDTO.getAac001().longValue());
/*  53 */     List<Ac01> ac01List = queryAc01.list();
/*  54 */     if (ac01List.size() <= 0) {
/*  55 */       throw new AppException("浜哄憳淇℃伅涓嶅瓨鍦?);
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
/*  69 */     Ac01 ac01 = ac01List.get(0);
/*     */ 
/*     */     
/*  72 */     Query queryAc10 = sess
/*  73 */       .createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155=:aac155");
/*  74 */     queryAc10.setLong("aac001", this.personInfoDTO.getAac001().longValue());
/*  75 */     queryAc10.setString("aac155", "EAC101");
/*  76 */     List<Ac10> ac10List = queryAc10.list();
/*  77 */     if (ac10List.size() <= 0) {
/*  78 */       eac101 = "";
/*     */     } else {
/*  80 */       eac101 = ((Ac10)ac10List.get(0)).getAac156();
/*     */     } 
/*     */     
/*  83 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  84 */     eventDto.setAaz002(this.personInfoDTO.getAaz002());
/*  85 */     eventDto.setAaz309("AC30");
/*     */     try {
/*  87 */       this.aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  88 */     } catch (Exception e) {
/*  89 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!");
/*     */     } 
/*  91 */     this.personInfoDTO.setAaz308(this.aaz308);
/*     */     
/*  93 */     this.personInfoDTO.setAac006(DateUtil.strDateToNum(
/*  94 */           this.personInfoDTO.getAac006_str()));
/*  95 */     this.personInfoDTO.setAac007(DateUtil.strDateToNum(
/*  96 */           this.personInfoDTO.getAac007_str()));
/*     */     
/*     */     try {
/*  99 */       this.ac31Lst = 
/*     */         
/* 101 */         CopyEventBeanExtends.sidelongToLongitudinals(true, ac01, this.personInfoDTO, Ac31.class, (CopyEventBeanInterfaceTwo)new Object(this));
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
/*     */     }
/* 117 */     catch (Exception e) {
/* 118 */       throw new AppException("妯悜鍊兼斁鍏ヤ簨浠剁旱琛ㄥ嚭閿檣" + e.getMessage() + "}!");
/*     */     } 
/* 120 */     Ac31 ac31_new = new Ac31();
/* 121 */     if (this.personInfoDTO.getEac101() != null && !this.personInfoDTO.getEac101().equalsIgnoreCase(eac101)) {
/* 122 */       Long aaz205 = Long.valueOf(HBUtil.getSequence("SQ_AAZ205"));
/* 123 */       ac31_new.setAae121("浜哄憳鎵嬫満鍙风爜");
/* 124 */       ac31_new.setAae122("EAC101");
/* 125 */       ac31_new.setAae123(eac101);
/* 126 */       ac31_new.setAae124(this.personInfoDTO.getEac101());
/* 127 */       ac31_new.setAaz205(aaz205);
/* 128 */       ac31_new.setAaz308(this.aaz308);
/* 129 */       sess.save(ac31_new);
/*     */     } 
/* 131 */     Ac30 ac30 = new Ac30();
/* 132 */     ac30.setAaz308(this.aaz308);
/* 133 */     ac30.setAac001(this.personInfoDTO.getAac001());
/* 134 */     ac30.setAae035(DateUtil.sysDateToNum());
/* 135 */     sess.save(ac30);
/*     */     
/* 137 */     for (int i = 0; i < this.ac31Lst.size(); i++) {
/* 138 */       Ac31 ac31 = this.ac31Lst.get(i);
/* 139 */       sess.save(ac31);
/*     */     } 
/* 141 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 151 */     Query query_ac31 = HBUtil.getHBSession().createQuery(
/* 152 */         "from Ac31 a where a.aaz308=:aaz308");
/* 153 */     query_ac31.setLong("aaz308", aaz308.longValue());
/* 154 */     this.ac31Lst = query_ac31.list();
/* 155 */     Query query_ac30 = HBUtil.getHBSession().createQuery(
/* 156 */         "from Ac30 a where a.aaz308=:aaz308");
/* 157 */     query_ac30.setLong("aaz308", aaz308.longValue());
/* 158 */     this.ac30Lst = query_ac30.list();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 168 */     Ac01 ac01 = new Ac01();
/* 169 */     HBSession sess = HBUtil.getHBSession();
/* 170 */     Ac30 ac30 = this.ac30Lst.get(0);
/*     */     
/* 172 */     for (int i = 0; i < this.ac31Lst.size(); i++) {
/*     */       
/*     */       try {
/* 175 */         BeanInfo toBeanInfo = null;
/* 176 */         toBeanInfo = Introspector.getBeanInfo(ac01.getClass(), Object.class);
/* 177 */         PropertyDescriptor[] toProperties = toBeanInfo.getPropertyDescriptors(); byte b; int k;
/*     */         PropertyDescriptor[] arrayOfPropertyDescriptor1;
/* 179 */         for (k = (arrayOfPropertyDescriptor1 = toProperties).length, b = 0; b < k; ) { PropertyDescriptor toPropertie = arrayOfPropertyDescriptor1[b];
/* 180 */           String newProperty = toPropertie.getName();
/* 181 */           String oldProperty = ((Ac31)this.ac31Lst.get(i))
/* 182 */             .getAae122();
/*     */           
/* 184 */           if (oldProperty.equalsIgnoreCase(newProperty) && (
/* 185 */             (Ac31)this.ac31Lst.get(i)).getAae124() == null) {
/* 186 */             toPropertie.getWriteMethod().invoke(
/* 187 */                 ac01, 
/* 188 */                 new Object[] { "" });
/*     */           }
/*     */           b++; }
/*     */         
/* 192 */         CopyEventBean.eventCopyToBasicFinally(ac01, (
/* 193 */             (Ac31)this.ac31Lst.get(i)).getAae122(), (
/* 194 */             (Ac31)this.ac31Lst.get(i)).getAae124());
/* 195 */       } catch (Exception e) {
/* 196 */         throw new AppException("浜嬩欢琛ㄤ繚瀛樺埌浜哄憳琛ㄥ嚭閿?");
/*     */       } 
/*     */     } 
/*     */     
/* 200 */     Query ac01query = sess.createQuery("from Ac01 a where a.aac001=:aac001");
/* 201 */     ac01query.setLong("aac001", ac30.getAac001().longValue());
/* 202 */     List<Ac01> ac01Lst = ac01query.list();
/* 203 */     if (ac01Lst.size() <= 0) {
/* 204 */       throw new AppException("浜哄憳淇℃伅涓嶅瓨鍦?);
/*     */     }
/*     */     
/* 207 */     CopyEventBean.copy(ac01, ac01Lst.get(0));
/* 208 */     sess.update(ac01Lst.get(0));
/*     */     
/* 210 */     String eac101 = null;
/* 211 */     for (int j = 0; j < this.ac31Lst.size(); j++) {
/* 212 */       if (((Ac31)this.ac31Lst.get(j)).getAae122().equalsIgnoreCase("EAC101")) {
/* 213 */         Query queryAc10 = sess
/* 214 */           .createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155=:aac155");
/* 215 */         queryAc10.setLong("aac001", ((Ac30)this.ac30Lst.get(0)).getAac001().longValue());
/* 216 */         queryAc10.setString("aac155", "EAC101");
/* 217 */         List<Ac10> ac10List = queryAc10.list();
/* 218 */         Ac10 ac10 = new Ac10();
/* 219 */         if (ac10List.size() <= 0) {
/* 220 */           ac10.setAac001(((Ac30)this.ac30Lst.get(0)).getAac001());
/* 221 */           ac10.setAac155("EAC101");
/* 222 */           ac10.setAac156(((Ac31)this.ac31Lst.get(j)).getAae124());
/* 223 */           ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 224 */           sess.save(ac10);
/*     */         }
/* 226 */         else if (((Ac31)this.ac31Lst.get(j)).getAae124() == "") {
/* 227 */           ac10 = ac10List.get(0);
/* 228 */           sess.delete(ac10);
/*     */         } else {
/* 230 */           ac10 = ac10List.get(0);
/* 231 */           ac10.setAac156(((Ac31)this.ac31Lst.get(j)).getAae124());
/* 232 */           sess.update(ac10);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 237 */     sess.flush();
/* 238 */     Query query = sess.createQuery("from Aa10 a where a.aaa100='ZYK'");
/* 239 */     Aa10 aa10 = (Aa10)query.uniqueResult();
/* 240 */     if (aa10 != null && aa10.getAaa102().equalsIgnoreCase("1")) {
/*     */       try {
/* 242 */         Aa50 aa50 = (Aa50)sess.load(Aa50.class, ac30.getAaz308());
/* 243 */         CallableStatement proc = sess.connection().prepareCall("{ call Sbp_Ywzyk.Archivealter(?,?,?,?,?,?) }");
/* 244 */         proc.setLong(1, ((Ac01)ac01Lst.get(0)).getAac001().longValue());
/* 245 */         proc.setLong(2, aa50.getAaz002().longValue());
/* 246 */         proc.setString(3, aa50.getAae011());
/* 247 */         proc.setString(4, eac101);
/* 248 */         proc.registerOutParameter(5, 4);
/* 249 */         proc.registerOutParameter(6, 12);
/* 250 */         proc.execute();
/* 251 */         if (proc.getInt(5) < 0) {
/* 252 */           throw new AppException("璧勬簮搴撲慨鏀逛汉鍛樹俊鎭け璐?" + proc.getString(6));
/*     */         }
/* 254 */         if (proc != null) {
/* 255 */           proc.close();
/*     */         }
/* 257 */       } catch (Exception e) {
/* 258 */         if (e instanceof AppException) {
/* 259 */           throw (AppException)e;
/*     */         }
/* 261 */         throw new AppException("璧勬簮搴撲慨鏀逛汉鍛樹俊鎭け璐?, e);
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   public PersonInfoDTO getPersonInfoDTO() {
/* 267 */     return this.personInfoDTO;
/*     */   }
/*     */   
/*     */   public void setPersonInfoDTO(PersonInfoDTO personInfoDTO) {
/* 271 */     this.personInfoDTO = personInfoDTO;
/*     */   }
/*     */   
/*     */   public Long getAaz308() {
/* 275 */     return this.aaz308;
/*     */   }
/*     */   
/*     */   public void setAaz308(Long aaz308) {
/* 279 */     this.aaz308 = aaz308;
/*     */   }
/*     */   
/*     */   public List<Ac31> getAc31Lst() {
/* 283 */     return this.ac31Lst;
/*     */   }
/*     */   
/*     */   public void setAc31Lst(List<Ac31> ac31Lst) {
/* 287 */     this.ac31Lst = ac31Lst;
/*     */   }
/*     */   
/*     */   public List<Ac30> getAc30Lst() {
/* 291 */     return this.ac30Lst;
/*     */   }
/*     */   
/*     */   public void setAc30Lst(List<Ac30> ac30Lst) {
/* 295 */     this.ac30Lst = ac30Lst;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesmaintenance\bs\PersonArchiveAlterEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
