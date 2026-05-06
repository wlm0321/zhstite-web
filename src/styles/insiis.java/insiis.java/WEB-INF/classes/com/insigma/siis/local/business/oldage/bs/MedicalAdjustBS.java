/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.oldage.bs.MedicalAdjustDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.PersonInfoDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ica3;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ica3Id;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class MedicalAdjustBS
/*     */   extends BSSupport implements IEvent {
/*     */   private List<MedicalAdjustDTO> items;
/*     */   
/*     */   public List<MedicalAdjustDTO> getItems() {
/*  30 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<MedicalAdjustDTO> items) {
/*  34 */     this.items = items;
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
/*     */   public List<PersonInfoDTO> checkAccountInfoIsRight(List<PersonInfoDTO> items) throws AppException {
/*  47 */     HBSession session = HBUtil.getHBSession();
/*     */     
/*  49 */     for (PersonInfoDTO dto : items) {
/*     */       
/*  51 */       String hql = "from Ac01 a where a.aac003=:aac003 and a.aae135=:aae135";
/*  52 */       Query query = session.createQuery(hql);
/*  53 */       query.setString("aac003", dto.getAac003());
/*  54 */       query.setString("aae135", dto.getAae135());
/*     */       
/*  56 */       List<Ac01> list_ac01 = query.list();
/*     */       
/*  58 */       if (list_ac01 == null || list_ac01.isEmpty()) {
/*  59 */         dto.setFlag("0");
/*  60 */         dto.setErrorMessage("鍩虹妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/*  61 */       }  if (list_ac01.size() > 1) {
/*  62 */         dto.setFlag("0");
/*  63 */         dto.setErrorMessage("鍩虹妗ｆ瀛樺湪澶氭潯淇℃伅"); continue;
/*     */       } 
/*  65 */       Ac01 ac01 = list_ac01.get(0);
/*  66 */       dto.setAac001(ac01.getAac001());
/*  67 */       dto.setEac001(ac01.getEac001());
/*  68 */       dto.setAac004(ac01.getAac004());
/*  69 */       dto.setAac007(ac01.getAac007());
/*     */       
/*  71 */       String hql_ac60 = "from Ac60 a where a.id.aac001=:aac001 and a.id.eae003='20' and a.aae116 in ('0','1')";
/*  72 */       Query query_ac60 = session.createQuery(hql_ac60);
/*  73 */       query_ac60.setLong("aac001", dto.getAac001().longValue());
/*     */       
/*  75 */       List<Ac60> list_ac60 = query_ac60.list();
/*  76 */       if (list_ac60.isEmpty()) {
/*  77 */         dto.setFlag("0");
/*  78 */         dto.setErrorMessage("寰呴亣鍙戞斁妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/*  79 */       }  if (list_ac60.size() > 1) {
/*  80 */         dto.setFlag("0");
/*  81 */         dto.setErrorMessage("寰呴亣鍙戞斁妗ｆ淇℃伅瀛樺湪澶氭潯璁板綍");
/*     */         continue;
/*     */       } 
/*  84 */       Ac60 ac60 = list_ac60.get(0);
/*  85 */       dto.setEae007(ac60.getEae007());
/*  86 */       dto.setAaz159(ac60.getAaz159());
/*  87 */       dto.setAaz001(ac60.getAaz001());
/*     */       
/*  89 */       String hql_ic10 = "from Ic10 a where a.id.aac001=:aac001 and a.id.aae140='20'";
/*  90 */       Query query_ic10 = session.createQuery(hql_ic10);
/*  91 */       query_ic10.setLong("aac001", dto.getAac001().longValue());
/*     */       
/*  93 */       List<Ic10> list_ic10 = query_ic10.list();
/*  94 */       if (list_ic10.isEmpty()) {
/*  95 */         dto.setFlag("0");
/*  96 */         dto.setErrorMessage("绂婚€€浼戜汉鍛樻。妗堜笉瀛樺湪"); continue;
/*  97 */       }  if (list_ac60.size() > 1) {
/*  98 */         dto.setFlag("0");
/*  99 */         dto.setErrorMessage("绂婚€€浼戜汉鍛樻。妗堝瓨鍦ㄥ鏉¤褰?); continue;
/*     */       } 
/* 101 */       dto.setFlag("1");
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 106 */     return items;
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
/*     */   public List<PersonInfoDTO> searchPersonInfo(String aac001, String aaz001) throws AppException {
/* 118 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 120 */     StringBuffer sb = new StringBuffer();
/* 121 */     sb.append("select ac01.eac001,ac01.aac003,ac01.aac004,ac01.aae135,ac01.aac007,ac01.aac001,ab01.aaz001,ac60.aaz159,ac60.eae007,nvl(ic10.ekc008,0) aae019");
/* 122 */     sb.append(" from Ac01 ac01,Ac60 ac60,Ab01 ab01,Ic10 ic10");
/* 123 */     sb.append(" where ac01.aac001=ac60.aac001 and ac60.aac001=ic10.aac001");
/* 124 */     if (aac001 != null && !aac001.trim().equals("")) {
/* 125 */       sb.append(" and ac60.aac001=");
/* 126 */       sb.append(aac001);
/*     */     } 
/* 128 */     sb.append(" and ic10.aae140='20' and ac60.eae003='20'");
/* 129 */     sb.append(" and (ac60.aae116='0' or ac60.aae116='1') and ac60.aaz001=ab01.aaz001");
/* 130 */     if (aaz001 != null && !aaz001.trim().equals("")) {
/* 131 */       sb.append(" and ac60.aaz001=");
/* 132 */       sb.append(aaz001);
/*     */     } 
/* 134 */     sb.append(" order by ac01.aac003");
/*     */ 
/*     */ 
/*     */     
/* 138 */     List<PersonInfoDTO> items = new ArrayList<PersonInfoDTO>();
/* 139 */     PersonInfoDTO dto = null;
/*     */     
/* 141 */     CommonQueryBS query = new CommonQueryBS();
/* 142 */     query.setConnection(sess.connection());
/* 143 */     query.setQuerySQL(sb.toString());
/* 144 */     Vector<?> vector = query.query();
/* 145 */     Iterator<?> iterator = vector.iterator();
/* 146 */     while (iterator.hasNext()) {
/* 147 */       HashMap tmp = (HashMap)iterator.next();
/* 148 */       dto = new PersonInfoDTO();
/* 149 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 150 */       items.add(dto);
/*     */     } 
/* 152 */     return items;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 158 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 160 */     for (MedicalAdjustDTO dto : this.items) {
/* 161 */       Ica3Id id = new Ica3Id();
/* 162 */       BeanUtil.propertyCopy(dto, id);
/* 163 */       Ica3 ica3 = new Ica3();
/* 164 */       BeanUtil.propertyCopy(dto, ica3);
/* 165 */       ica3.setId(id);
/* 166 */       sess.save(ica3);
/*     */     } 
/* 168 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 175 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 177 */     this.items = new ArrayList<MedicalAdjustDTO>();
/*     */     
/* 179 */     String hql = "from Ica3 ic where ic.id.aaz308=:aaz308";
/* 180 */     Query query = sess.createQuery(hql);
/* 181 */     query.setLong("aaz308", aaz308.longValue());
/* 182 */     List<Ica3> list = query.list();
/* 183 */     for (Ica3 a : list) {
/* 184 */       MedicalAdjustDTO dto = new MedicalAdjustDTO();
/* 185 */       BeanUtil.propertyCopy(a, dto);
/* 186 */       dto.setAac001(a.getId().getAac001());
/* 187 */       dto.setAaz308(a.getId().getAaz308());
/* 188 */       this.items.add(dto);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 194 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 196 */     for (MedicalAdjustDTO dto : this.items) {
/* 197 */       String hql = "from Ic10 ic where ic.id.aac001=:aac001 and ic.id.aae140='20'";
/* 198 */       Query query = sess.createQuery(hql);
/* 199 */       query.setLong("aac001", dto.getAac001().longValue());
/* 200 */       Ic10 ic10 = (Ic10)query.uniqueResult();
/* 201 */       ic10.setEkc008(dto.getEkc008());
/* 202 */       sess.update(ic10);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\MedicalAdjustBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
