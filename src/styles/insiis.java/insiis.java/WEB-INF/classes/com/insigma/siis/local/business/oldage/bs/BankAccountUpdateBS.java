/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.oldage.bs.BankAccountInfoDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class BankAccountUpdateBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   private List<BankAccountInfoDTO> items;
/*     */   
/*     */   public List<BankAccountInfoDTO> getItems() {
/*  23 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<BankAccountInfoDTO> items) {
/*  27 */     this.items = items;
/*     */   }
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
/*  41 */     HBSession session = HBUtil.getHBSession();
/*     */     
/*  43 */     String hql = "from Ac60 a where a.id.aac001=:aac001 and a.aae116='0' and a.id.eae003 in ('10','13','16','11')";
/*  44 */     Query query = session.createQuery(hql);
/*     */     
/*  46 */     for (BankAccountInfoDTO dto : this.items) {
/*  47 */       query.setLong("aac001", dto.getAac001().longValue());
/*  48 */       List<Ac60> list = query.list();
/*  49 */       if (list.isEmpty())
/*  50 */         throw new AppException("寰呴亣鍙戞斁妗ｆ涓湭鎵惧埌鈥? + dto.getEac001() + "鈥?鈥? + 
/*  51 */             dto.getAac003() + "鈥濈殑淇℃伅锛?); 
/*  52 */       if (list.size() > 1) {
/*  53 */         throw new AppException("寰呴亣鍙戞斁妗ｆ涓瓨鍦ㄥ鏉♀€? + dto.getEac001() + "鈥?鈥? + 
/*  54 */             dto.getAac003() + "鈥濈殑淇℃伅锛?);
/*     */       }
/*     */       
/*  57 */       Ac60 ac60 = list.get(0);
/*     */       
/*  59 */       ac60.setAae008(dto.getAae008());
/*  60 */       ac60.setAae010(dto.getAae010());
/*  61 */       session.update(ac60);
/*  62 */       session.flush();
/*     */     } 
/*     */     
/*  65 */     return null;
/*     */   }
/*     */   
/*     */   public List<BankAccountInfoDTO> checkAccountInfoIsRight(List<BankAccountInfoDTO> items, String eac158, String param1) throws AppException {
/*  69 */     String temp = "('10','13','16')";
/*  70 */     if (param1.equals("RTTRMT_CALC_CORP")) {
/*  71 */       temp = "('10','13','16')";
/*  72 */     } else if (param1.equals("RTTRMT_CALC_GOV")) {
/*  73 */       temp = "('11')";
/*     */     } else {
/*  75 */       throw new AppException("妯″潡鍙傛暟閰嶇疆閿欒锛?);
/*     */     } 
/*     */     
/*  78 */     HBSession session = HBUtil.getHBSession();
/*  79 */     for (BankAccountInfoDTO dto : items) {
/*  80 */       if (dto.getAae010() == null || dto.getAae010().equals("")) {
/*  81 */         dto.setFlag("0");
/*  82 */         dto.setErrorMessage("鏃犻摱琛岃处鍙?); continue;
/*     */       } 
/*  84 */       if (eac158.equals("04")) {
/*  85 */         if (dto.getAae135() == null || dto.getAae135().equals("") || dto.getEac001() == null || dto.getEac001().equals("") || dto.getAac003() == null || dto.getAac003().equals("")) {
/*  86 */           dto.setFlag("0");
/*  87 */           dto.setErrorMessage("鎻愪緵鐨勪汉鍛樹俊鎭笉瀹屾暣"); continue;
/*     */         } 
/*  89 */         StringBuffer sb = new StringBuffer("from Ac01 a where a.eac001=:eac001 and a.aac003=:aac003 and a.aae135=:aae135");
/*  90 */         String hql = sb.toString();
/*  91 */         Query query = session.createQuery(hql);
/*  92 */         query.setString("eac001", dto.getEac001());
/*  93 */         query.setString("aac003", dto.getAac003());
/*  94 */         query.setString("aae135", dto.getAae135());
/*  95 */         List<Ac01> list_ac01 = query.list();
/*  96 */         if (list_ac01 == null || list_ac01.isEmpty()) {
/*  97 */           dto.setFlag("0");
/*  98 */           dto.setErrorMessage("鍩虹妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/*     */         } 
/* 100 */         StringBuffer sb1 = new StringBuffer("from Ic10 b where b.id.aac001=:aac001 and b.id.aae140 in " + temp + " ");
/* 101 */         String hql1 = sb1.toString();
/* 102 */         Query query1 = session.createQuery(hql1);
/* 103 */         query1.setLong("aac001", ((Ac01)list_ac01.get(0)).getAac001().longValue());
/* 104 */         List<Ic10> list_ic10 = query1.list();
/* 105 */         if (list_ic10 == null || list_ic10.isEmpty()) {
/* 106 */           dto.setFlag("0");
/* 107 */           dto.setErrorMessage("閫€浼戜汉鍛樺熀纭€妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/*     */         } 
/* 109 */         dto.setAac001(((Ac01)list_ac01.get(0)).getAac001());
/* 110 */         String hql_ac60 = "from Ac60 a where a.id.aac001=:aac001 and a.aae116='0' and a.id.eae003 in " + temp + " ";
/* 111 */         Query query_ac60 = session.createQuery(hql_ac60);
/* 112 */         query_ac60.setLong("aac001", dto.getAac001().longValue());
/* 113 */         List<Ac60> list_ac60 = query_ac60.list();
/* 114 */         if (list_ac60.isEmpty()) {
/* 115 */           dto.setFlag("0");
/* 116 */           dto.setErrorMessage("寰呴亣鍙戞斁妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/* 117 */         }  if (list_ac60.size() > 1) {
/* 118 */           dto.setFlag("0");
/* 119 */           dto.setErrorMessage("寰呴亣鍙戞斁妗ｆ淇℃伅瀛樺湪澶氭潯璁板綍");
/*     */           
/*     */           continue;
/*     */         } 
/*     */         
/* 124 */         dto.setAic162(DateUtil.dateToCompactString(((Ic10)list_ic10.get(0)).getAic162()));
/* 125 */         dto.setFlag("1");
/*     */         
/*     */         continue;
/*     */       } 
/*     */       
/* 130 */       if (eac158.equals("03")) {
/* 131 */         if (dto.getAae135() == null || dto.getAae135().equals("") || dto.getAac003() == null || dto.getAac003().equals("")) {
/* 132 */           dto.setFlag("0");
/* 133 */           dto.setErrorMessage("鎻愪緵鐨勪汉鍛樹俊鎭笉瀹屾暣"); continue;
/*     */         } 
/* 135 */         StringBuffer sb = new StringBuffer("from Ac01 a where  a.aac003=:aac003 and a.aae135=:aae135");
/* 136 */         String hql = sb.toString();
/* 137 */         Query query = session.createQuery(hql);
/* 138 */         query.setString("aac003", dto.getAac003());
/* 139 */         query.setString("aae135", dto.getAae135());
/* 140 */         List<Ac01> list_ac01 = query.list();
/* 141 */         if (list_ac01 == null || list_ac01.isEmpty()) {
/* 142 */           dto.setFlag("0");
/* 143 */           dto.setErrorMessage("鍩虹妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/*     */         } 
/* 145 */         dto.setEac001(((Ac01)list_ac01.get(0)).getEac001());
/* 146 */         StringBuffer sb1 = new StringBuffer("from Ic10 b where b.id.aac001=:aac001 and b.id.aae140 in " + temp + " ");
/* 147 */         String hql1 = sb1.toString();
/* 148 */         Query query1 = session.createQuery(hql1);
/* 149 */         query1.setLong("aac001", ((Ac01)list_ac01.get(0)).getAac001().longValue());
/* 150 */         List<Ic10> list_ic10 = query1.list();
/* 151 */         if (list_ic10 == null || list_ic10.isEmpty()) {
/* 152 */           dto.setFlag("0");
/* 153 */           dto.setErrorMessage("閫€浼戜汉鍛樺熀纭€妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/*     */         } 
/* 155 */         dto.setAac001(((Ac01)list_ac01.get(0)).getAac001());
/* 156 */         String hql_ac60 = "from Ac60 a where a.id.aac001=:aac001 and a.aae116='0' and a.id.eae003 in " + temp + " ";
/* 157 */         Query query_ac60 = session.createQuery(hql_ac60);
/* 158 */         query_ac60.setLong("aac001", dto.getAac001().longValue());
/* 159 */         List<Ac60> list_ac60 = query_ac60.list();
/* 160 */         if (list_ac60.isEmpty()) {
/* 161 */           dto.setFlag("0");
/* 162 */           dto.setErrorMessage("寰呴亣鍙戞斁妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/* 163 */         }  if (list_ac60.size() > 1) {
/* 164 */           dto.setFlag("0");
/* 165 */           dto.setErrorMessage("寰呴亣鍙戞斁妗ｆ淇℃伅瀛樺湪澶氭潯璁板綍");
/*     */           
/*     */           continue;
/*     */         } 
/*     */         
/* 170 */         dto.setAic162(DateUtil.dateToCompactString(((Ic10)list_ic10.get(0)).getAic162()));
/* 171 */         dto.setFlag("1");
/*     */         
/*     */         continue;
/*     */       } 
/*     */       
/* 176 */       if (eac158.equals("02")) {
/* 177 */         if (dto.getEac001() == null || dto.getEac001().equals("") || dto.getAae135() == null || dto.getAae135().equals("")) {
/* 178 */           dto.setFlag("0");
/* 179 */           dto.setErrorMessage("鎻愪緵鐨勪汉鍛樹俊鎭笉瀹屾暣"); continue;
/*     */         } 
/* 181 */         StringBuffer sb = new StringBuffer("from Ac01 a where a.eac001=:eac001 and a.aae135=:aae135");
/* 182 */         String hql = sb.toString();
/* 183 */         Query query = session.createQuery(hql);
/* 184 */         query.setString("eac001", dto.getEac001());
/* 185 */         query.setString("aae135", dto.getAae135());
/* 186 */         List<Ac01> list_ac01 = query.list();
/* 187 */         if (list_ac01 == null || list_ac01.isEmpty()) {
/* 188 */           dto.setFlag("0");
/* 189 */           dto.setErrorMessage("鍩虹妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/*     */         } 
/* 191 */         dto.setAac003(((Ac01)list_ac01.get(0)).getAac003());
/* 192 */         StringBuffer sb1 = new StringBuffer("from Ic10 b where b.id.aac001=:aac001 and b.id.aae140 in " + temp + " ");
/* 193 */         String hql1 = sb1.toString();
/* 194 */         Query query1 = session.createQuery(hql1);
/* 195 */         query1.setLong("aac001", ((Ac01)list_ac01.get(0)).getAac001().longValue());
/* 196 */         List<Ic10> list_ic10 = query1.list();
/* 197 */         if (list_ic10 == null || list_ic10.isEmpty()) {
/* 198 */           dto.setFlag("0");
/* 199 */           dto.setErrorMessage("閫€浼戜汉鍛樺熀纭€妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/*     */         } 
/* 201 */         dto.setAac001(((Ac01)list_ac01.get(0)).getAac001());
/* 202 */         String hql_ac60 = "from Ac60 a where a.id.aac001=:aac001 and a.aae116='0' and a.id.eae003 in " + temp + " ";
/* 203 */         Query query_ac60 = session.createQuery(hql_ac60);
/* 204 */         query_ac60.setLong("aac001", dto.getAac001().longValue());
/* 205 */         List<Ac60> list_ac60 = query_ac60.list();
/* 206 */         if (list_ac60.isEmpty()) {
/* 207 */           dto.setFlag("0");
/* 208 */           dto.setErrorMessage("寰呴亣鍙戞斁妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/* 209 */         }  if (list_ac60.size() > 1) {
/* 210 */           dto.setFlag("0");
/* 211 */           dto.setErrorMessage("寰呴亣鍙戞斁妗ｆ淇℃伅瀛樺湪澶氭潯璁板綍");
/*     */           
/*     */           continue;
/*     */         } 
/*     */         
/* 216 */         dto.setAic162(DateUtil.dateToCompactString(((Ic10)list_ic10.get(0)).getAic162()));
/* 217 */         dto.setFlag("1");
/*     */         
/*     */         continue;
/*     */       } 
/*     */       
/* 222 */       if (eac158.equals("01")) {
/* 223 */         if (dto.getEac001() == null || dto.getEac001().equals("") || dto.getAac003() == null || dto.getAac003().equals("")) {
/* 224 */           dto.setFlag("0");
/* 225 */           dto.setErrorMessage("鎻愪緵鐨勪汉鍛樹俊鎭笉瀹屾暣"); continue;
/*     */         } 
/* 227 */         StringBuffer sb = new StringBuffer("from Ac01 a where a.eac001=:eac001 and a.aac003=:aac003 ");
/* 228 */         String hql = sb.toString();
/* 229 */         Query query = session.createQuery(hql);
/* 230 */         query.setString("eac001", dto.getEac001());
/* 231 */         query.setString("aac003", dto.getAac003());
/* 232 */         List<Ac01> list_ac01 = query.list();
/* 233 */         if (list_ac01 == null || list_ac01.isEmpty()) {
/* 234 */           dto.setFlag("0");
/* 235 */           dto.setErrorMessage("鍩虹妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/*     */         } 
/* 237 */         StringBuffer sb1 = new StringBuffer("from Ic10 b where b.id.aac001=:aac001 and b.id.aae140 in " + temp + " ");
/* 238 */         String hql1 = sb1.toString();
/* 239 */         Query query1 = session.createQuery(hql1);
/* 240 */         query1.setLong("aac001", ((Ac01)list_ac01.get(0)).getAac001().longValue());
/* 241 */         List<Ic10> list_ic10 = query1.list();
/* 242 */         if (list_ic10 == null || list_ic10.isEmpty()) {
/* 243 */           dto.setFlag("0");
/* 244 */           dto.setErrorMessage("閫€浼戜汉鍛樺熀纭€妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/*     */         } 
/* 246 */         dto.setAac001(((Ac01)list_ac01.get(0)).getAac001());
/* 247 */         String hql_ac60 = "from Ac60 a where a.id.aac001=:aac001 and a.aae116='0' and a.id.eae003 in " + temp + " ";
/* 248 */         Query query_ac60 = session.createQuery(hql_ac60);
/* 249 */         query_ac60.setLong("aac001", dto.getAac001().longValue());
/* 250 */         List<Ac60> list_ac60 = query_ac60.list();
/* 251 */         if (list_ac60.isEmpty()) {
/* 252 */           dto.setFlag("0");
/* 253 */           dto.setErrorMessage("寰呴亣鍙戞斁妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/* 254 */         }  if (list_ac60.size() > 1) {
/* 255 */           dto.setFlag("0");
/* 256 */           dto.setErrorMessage("寰呴亣鍙戞斁妗ｆ淇℃伅瀛樺湪澶氭潯璁板綍");
/*     */           
/*     */           continue;
/*     */         } 
/*     */         
/* 261 */         dto.setAic162(DateUtil.dateToCompactString(((Ic10)list_ic10.get(0)).getAic162()));
/* 262 */         dto.setFlag("1");
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 270 */     return items;
/*     */   }
/*     */   
/*     */   public BankAccountInfoDTO checkAccountInfo(BankAccountInfoDTO dto) throws AppException {
/* 274 */     HBSession session = HBUtil.getHBSession();
/* 275 */     String hql = "from Ac01 a where a.eac001=:eac001";
/* 276 */     Query query = session.createQuery(hql);
/* 277 */     query.setString("eac001", dto.getEac001());
/* 278 */     List<Ac01> list = query.list();
/*     */     
/* 280 */     if (list.isEmpty()) {
/* 281 */       throw new AppException("鍩虹妗ｆ鏈壘鍒扳€? + dto.getEac001() + "鈥?鈥? + 
/* 282 */           dto.getAac003() + "鈥濈殑淇℃伅锛?);
/*     */     }
/*     */     
/* 285 */     dto.setAac001(((Ac01)list.get(0)).getAac001());
/*     */     
/* 287 */     return dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\BankAccountUpdateBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
