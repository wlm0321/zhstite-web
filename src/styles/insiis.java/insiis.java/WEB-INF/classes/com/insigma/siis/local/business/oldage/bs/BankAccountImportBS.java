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
/*     */ 
/*     */ 
/*     */ public class BankAccountImportBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   private List<BankAccountInfoDTO> items;
/*     */   
/*     */   public List<BankAccountInfoDTO> getItems() {
/*  25 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<BankAccountInfoDTO> items) {
/*  29 */     this.items = items;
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
/*     */   
/*     */   public List<BankAccountInfoDTO> checkAccountInfoIsRight(List<BankAccountInfoDTO> items, String param1, String eac158) throws AppException {
/*  43 */     String temp = null;
/*  44 */     if (param1.equals("RTTRMT_CALC_CORP")) {
/*  45 */       temp = "('10','13','16')";
/*  46 */     } else if (param1.equals("RTTRMT_CALC_GOV")) {
/*  47 */       temp = "('11')";
/*     */     } else {
/*  49 */       throw new AppException("妯″潡鍙傛暟閰嶇疆閿欒锛?);
/*     */     } 
/*     */     
/*  52 */     HBSession session = HBUtil.getHBSession();
/*  53 */     for (BankAccountInfoDTO dto : items) {
/*  54 */       if (dto.getAae010() == null || dto.getAae010().equals("")) {
/*  55 */         dto.setFlag("0");
/*  56 */         dto.setErrorMessage("鏃犻摱琛岃处鍙?); continue;
/*     */       } 
/*  58 */       if (eac158.equals("04")) {
/*  59 */         if (dto.getAae135() == null || dto.getAae135().equals("") || dto.getEac001() == null || dto.getEac001().equals("") || dto.getAac003() == null || dto.getAac003().equals("")) {
/*  60 */           dto.setFlag("0");
/*  61 */           dto.setErrorMessage("鎻愪緵鐨勪汉鍛樹俊鎭笉瀹屾暣"); continue;
/*     */         } 
/*  63 */         StringBuffer sb = new StringBuffer("from Ac01 a where a.eac001=:eac001 and a.aac003=:aac003 and a.aae135=:aae135");
/*  64 */         String hql = sb.toString();
/*  65 */         Query query = session.createQuery(hql);
/*  66 */         query.setString("eac001", dto.getEac001());
/*  67 */         query.setString("aac003", dto.getAac003());
/*  68 */         query.setString("aae135", dto.getAae135());
/*  69 */         List<Ac01> list_ac01 = query.list();
/*  70 */         if (list_ac01 == null || list_ac01.isEmpty()) {
/*  71 */           dto.setFlag("0");
/*  72 */           dto.setErrorMessage("鍩虹妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/*     */         } 
/*  74 */         StringBuffer sb1 = new StringBuffer("from Ic10 b where b.id.aac001=:aac001 and b.id.aae140 in " + temp + " ");
/*  75 */         String hql1 = sb1.toString();
/*  76 */         Query query1 = session.createQuery(hql1);
/*  77 */         query1.setLong("aac001", ((Ac01)list_ac01.get(0)).getAac001().longValue());
/*  78 */         List<Ic10> list_ic10 = query1.list();
/*  79 */         if (list_ic10 == null || list_ic10.isEmpty()) {
/*  80 */           dto.setFlag("0");
/*  81 */           dto.setErrorMessage("閫€浼戜汉鍛樺熀纭€妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/*  82 */         }  if (list_ic10.size() > 1) {
/*  83 */           dto.setFlag("0");
/*  84 */           dto.setErrorMessage("閫€浼戜汉鍛樺熀纭€妗ｆ瀛樺湪澶氭潯璁板綍"); continue;
/*     */         } 
/*  86 */         dto.setAac001(((Ac01)list_ac01.get(0)).getAac001());
/*  87 */         String hql_ac60 = "from Ac60 a where a.id.aac001=:aac001 and a.aae116='0' and a.id.eae003 in " + temp + " ";
/*  88 */         Query query_ac60 = session.createQuery(hql_ac60);
/*  89 */         query_ac60.setLong("aac001", dto.getAac001().longValue());
/*  90 */         List<Ac60> list_ac60 = query_ac60.list();
/*  91 */         if (list_ac60.isEmpty()) {
/*  92 */           dto.setFlag("0");
/*  93 */           dto.setErrorMessage("寰呴亣鍙戞斁妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/*  94 */         }  if (list_ac60.size() > 1) {
/*  95 */           dto.setFlag("0");
/*  96 */           dto.setErrorMessage("寰呴亣鍙戞斁妗ｆ淇℃伅瀛樺湪澶氭潯璁板綍"); continue;
/*  97 */         }  if (((Ac60)list_ac60.get(0)).getAae010() != null && !((Ac60)list_ac60.get(0)).getAae010().trim().equals("")) {
/*  98 */           dto.setFlag("0");
/*  99 */           dto.setErrorMessage("璇ヤ汉鍛橀摱琛屽笎鍙峰凡瀛樺湪"); continue;
/*     */         } 
/* 101 */         dto.setAic162(DateUtil.dateToCompactString(((Ic10)list_ic10.get(0)).getAic162()));
/* 102 */         dto.setFlag("1");
/*     */         
/*     */         continue;
/*     */       } 
/*     */       
/* 107 */       if (eac158.equals("03")) {
/* 108 */         if (dto.getAae135() == null || dto.getAae135().equals("") || dto.getAac003() == null || dto.getAac003().equals("")) {
/* 109 */           dto.setFlag("0");
/* 110 */           dto.setErrorMessage("鎻愪緵鐨勪汉鍛樹俊鎭笉瀹屾暣"); continue;
/*     */         } 
/* 112 */         StringBuffer sb = new StringBuffer("from Ac01 a where  a.aac003=:aac003 and a.aae135=:aae135");
/* 113 */         String hql = sb.toString();
/* 114 */         Query query = session.createQuery(hql);
/* 115 */         query.setString("aac003", dto.getAac003());
/* 116 */         query.setString("aae135", dto.getAae135());
/* 117 */         List<Ac01> list_ac01 = query.list();
/* 118 */         if (list_ac01 == null || list_ac01.isEmpty()) {
/* 119 */           dto.setFlag("0");
/* 120 */           dto.setErrorMessage("鍩虹妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/*     */         } 
/* 122 */         dto.setEac001(((Ac01)list_ac01.get(0)).getEac001());
/* 123 */         StringBuffer sb1 = new StringBuffer("from Ic10 b where b.id.aac001=:aac001 and b.id.aae140 in " + temp + " ");
/* 124 */         String hql1 = sb1.toString();
/* 125 */         Query query1 = session.createQuery(hql1);
/* 126 */         query1.setLong("aac001", ((Ac01)list_ac01.get(0)).getAac001().longValue());
/* 127 */         List<Ic10> list_ic10 = query1.list();
/* 128 */         if (list_ic10 == null || list_ic10.isEmpty()) {
/* 129 */           dto.setFlag("0");
/* 130 */           dto.setErrorMessage("閫€浼戜汉鍛樺熀纭€妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/* 131 */         }  if (list_ic10.size() > 1) {
/* 132 */           dto.setFlag("0");
/* 133 */           dto.setErrorMessage("閫€浼戜汉鍛樺熀纭€妗ｆ瀛樺湪澶氭潯璁板綍"); continue;
/*     */         } 
/* 135 */         dto.setAac001(((Ac01)list_ac01.get(0)).getAac001());
/* 136 */         String hql_ac60 = "from Ac60 a where a.id.aac001=:aac001 and a.aae116='0' and a.id.eae003 in " + temp + " ";
/* 137 */         Query query_ac60 = session.createQuery(hql_ac60);
/* 138 */         query_ac60.setLong("aac001", dto.getAac001().longValue());
/* 139 */         List<Ac60> list_ac60 = query_ac60.list();
/* 140 */         if (list_ac60.isEmpty()) {
/* 141 */           dto.setFlag("0");
/* 142 */           dto.setErrorMessage("寰呴亣鍙戞斁妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/* 143 */         }  if (list_ac60.size() > 1) {
/* 144 */           dto.setFlag("0");
/* 145 */           dto.setErrorMessage("寰呴亣鍙戞斁妗ｆ淇℃伅瀛樺湪澶氭潯璁板綍"); continue;
/* 146 */         }  if (((Ac60)list_ac60.get(0)).getAae010() != null && !((Ac60)list_ac60.get(0)).getAae010().trim().equals("")) {
/* 147 */           dto.setFlag("0");
/* 148 */           dto.setErrorMessage("璇ヤ汉鍛橀摱琛屽笎鍙峰凡瀛樺湪"); continue;
/*     */         } 
/* 150 */         dto.setAic162(DateUtil.dateToCompactString(((Ic10)list_ic10.get(0)).getAic162()));
/* 151 */         dto.setFlag("1");
/*     */         
/*     */         continue;
/*     */       } 
/*     */       
/* 156 */       if (eac158.equals("02")) {
/* 157 */         if (dto.getEac001() == null || dto.getEac001().equals("") || dto.getAae135() == null || dto.getAae135().equals("")) {
/* 158 */           dto.setFlag("0");
/* 159 */           dto.setErrorMessage("鎻愪緵鐨勪汉鍛樹俊鎭笉瀹屾暣"); continue;
/*     */         } 
/* 161 */         StringBuffer sb = new StringBuffer("from Ac01 a where a.eac001=:eac001 and a.aae135=:aae135");
/* 162 */         String hql = sb.toString();
/* 163 */         Query query = session.createQuery(hql);
/* 164 */         query.setString("eac001", dto.getEac001());
/* 165 */         query.setString("aae135", dto.getAae135());
/* 166 */         List<Ac01> list_ac01 = query.list();
/* 167 */         if (list_ac01 == null || list_ac01.isEmpty()) {
/* 168 */           dto.setFlag("0");
/* 169 */           dto.setErrorMessage("鍩虹妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/*     */         } 
/* 171 */         dto.setAac003(((Ac01)list_ac01.get(0)).getAac003());
/* 172 */         StringBuffer sb1 = new StringBuffer("from Ic10 b where b.id.aac001=:aac001 and b.id.aae140 in " + temp + " ");
/* 173 */         String hql1 = sb1.toString();
/* 174 */         Query query1 = session.createQuery(hql1);
/* 175 */         query1.setLong("aac001", ((Ac01)list_ac01.get(0)).getAac001().longValue());
/* 176 */         List<Ic10> list_ic10 = query1.list();
/* 177 */         if (list_ic10 == null || list_ic10.isEmpty()) {
/* 178 */           dto.setFlag("0");
/* 179 */           dto.setErrorMessage("閫€浼戜汉鍛樺熀纭€妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/* 180 */         }  if (list_ic10.size() > 1) {
/* 181 */           dto.setFlag("0");
/* 182 */           dto.setErrorMessage("閫€浼戜汉鍛樺熀纭€妗ｆ瀛樺湪澶氭潯璁板綍"); continue;
/*     */         } 
/* 184 */         dto.setAac001(((Ac01)list_ac01.get(0)).getAac001());
/* 185 */         String hql_ac60 = "from Ac60 a where a.id.aac001=:aac001 and a.aae116='0' and a.id.eae003 in " + temp + " ";
/* 186 */         Query query_ac60 = session.createQuery(hql_ac60);
/* 187 */         query_ac60.setLong("aac001", dto.getAac001().longValue());
/* 188 */         List<Ac60> list_ac60 = query_ac60.list();
/* 189 */         if (list_ac60.isEmpty()) {
/* 190 */           dto.setFlag("0");
/* 191 */           dto.setErrorMessage("寰呴亣鍙戞斁妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/* 192 */         }  if (list_ac60.size() > 1) {
/* 193 */           dto.setFlag("0");
/* 194 */           dto.setErrorMessage("寰呴亣鍙戞斁妗ｆ淇℃伅瀛樺湪澶氭潯璁板綍"); continue;
/* 195 */         }  if (((Ac60)list_ac60.get(0)).getAae010() != null && !((Ac60)list_ac60.get(0)).getAae010().trim().equals("")) {
/* 196 */           dto.setFlag("0");
/* 197 */           dto.setErrorMessage("璇ヤ汉鍛橀摱琛屽笎鍙峰凡瀛樺湪"); continue;
/*     */         } 
/* 199 */         dto.setAic162(DateUtil.dateToCompactString(((Ic10)list_ic10.get(0)).getAic162()));
/* 200 */         dto.setFlag("1");
/*     */         
/*     */         continue;
/*     */       } 
/*     */       
/* 205 */       if (eac158.equals("01")) {
/* 206 */         if (dto.getEac001() == null || dto.getEac001().equals("") || dto.getAac003() == null || dto.getAac003().equals("")) {
/* 207 */           dto.setFlag("0");
/* 208 */           dto.setErrorMessage("鎻愪緵鐨勪汉鍛樹俊鎭笉瀹屾暣"); continue;
/*     */         } 
/* 210 */         StringBuffer sb = new StringBuffer("from Ac01 a where a.eac001=:eac001 and a.aac003=:aac003 ");
/* 211 */         String hql = sb.toString();
/* 212 */         Query query = session.createQuery(hql);
/* 213 */         query.setString("eac001", dto.getEac001());
/* 214 */         query.setString("aac003", dto.getAac003());
/* 215 */         List<Ac01> list_ac01 = query.list();
/* 216 */         if (list_ac01 == null || list_ac01.isEmpty()) {
/* 217 */           dto.setFlag("0");
/* 218 */           dto.setErrorMessage("鍩虹妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/*     */         } 
/* 220 */         StringBuffer sb1 = new StringBuffer("from Ic10 b where b.id.aac001=:aac001 and b.id.aae140 in " + temp + " ");
/* 221 */         String hql1 = sb1.toString();
/* 222 */         Query query1 = session.createQuery(hql1);
/* 223 */         query1.setLong("aac001", ((Ac01)list_ac01.get(0)).getAac001().longValue());
/* 224 */         List<Ic10> list_ic10 = query1.list();
/* 225 */         if (list_ic10 == null || list_ic10.isEmpty()) {
/* 226 */           dto.setFlag("0");
/* 227 */           dto.setErrorMessage("閫€浼戜汉鍛樺熀纭€妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/* 228 */         }  if (list_ic10.size() > 1) {
/* 229 */           dto.setFlag("0");
/* 230 */           dto.setErrorMessage("閫€浼戜汉鍛樺熀纭€妗ｆ瀛樺湪澶氭潯璁板綍"); continue;
/*     */         } 
/* 232 */         dto.setAac001(((Ac01)list_ac01.get(0)).getAac001());
/* 233 */         String hql_ac60 = "from Ac60 a where a.id.aac001=:aac001 and a.aae116='0' and a.id.eae003 in " + temp + " ";
/* 234 */         Query query_ac60 = session.createQuery(hql_ac60);
/* 235 */         query_ac60.setLong("aac001", dto.getAac001().longValue());
/* 236 */         List<Ac60> list_ac60 = query_ac60.list();
/* 237 */         if (list_ac60.isEmpty()) {
/* 238 */           dto.setFlag("0");
/* 239 */           dto.setErrorMessage("寰呴亣鍙戞斁妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/* 240 */         }  if (list_ac60.size() > 1) {
/* 241 */           dto.setFlag("0");
/* 242 */           dto.setErrorMessage("寰呴亣鍙戞斁妗ｆ淇℃伅瀛樺湪澶氭潯璁板綍"); continue;
/* 243 */         }  if (((Ac60)list_ac60.get(0)).getAae010() != null && !((Ac60)list_ac60.get(0)).getAae010().trim().equals("")) {
/* 244 */           dto.setFlag("0");
/* 245 */           dto.setErrorMessage("璇ヤ汉鍛橀摱琛屽笎鍙峰凡瀛樺湪"); continue;
/*     */         } 
/* 247 */         dto.setAic162(DateUtil.dateToCompactString(((Ic10)list_ic10.get(0)).getAic162()));
/* 248 */         dto.setFlag("1");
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
/* 357 */     return items;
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
/*     */ 
/*     */   
/*     */   public BankAccountInfoDTO checkAccountInfo(BankAccountInfoDTO dto) throws AppException {
/* 372 */     HBSession session = HBUtil.getHBSession();
/* 373 */     String hql = "from Ac01 a where a.eac001=:eac001";
/* 374 */     Query query = session.createQuery(hql);
/* 375 */     query.setString("eac001", dto.getEac001());
/* 376 */     List<Ac01> list = query.list();
/*     */     
/* 378 */     if (list.isEmpty()) {
/* 379 */       throw new AppException("鍩虹妗ｆ鏈壘鍒扳€? + dto.getEac001() + "鈥?鈥? + 
/* 380 */           dto.getAac003() + "鈥濈殑淇℃伅锛?);
/*     */     }
/*     */     
/* 383 */     dto.setAac001(((Ac01)list.get(0)).getAac001());
/*     */     
/* 385 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 391 */     HBSession session = HBUtil.getHBSession();
/*     */     
/* 393 */     String hql = "from Ac60 a where a.id.aac001=:aac001 and a.aae116='0' and a.id.eae003 in ('10','13','16','11')";
/* 394 */     Query query = session.createQuery(hql);
/*     */     
/* 396 */     for (BankAccountInfoDTO dto : this.items) {
/* 397 */       query.setLong("aac001", dto.getAac001().longValue());
/* 398 */       List<Ac60> list = query.list();
/* 399 */       if (list.isEmpty())
/* 400 */         throw new AppException("寰呴亣鍙戞斁妗ｆ涓湭鎵惧埌鈥? + dto.getEac001() + "鈥?鈥? + 
/* 401 */             dto.getAac003() + "鈥濈殑淇℃伅锛?); 
/* 402 */       if (list.size() > 1) {
/* 403 */         throw new AppException("寰呴亣鍙戞斁妗ｆ涓瓨鍦ㄥ鏉♀€? + dto.getEac001() + "鈥?鈥? + 
/* 404 */             dto.getAac003() + "鈥濈殑淇℃伅锛?);
/*     */       }
/*     */       
/* 407 */       Ac60 ac60 = list.get(0);
/* 408 */       if (ac60.getAae010() == null || ac60.getAae010().trim().equals("") || ac60.getAae010().trim().equals("0")) {
/* 409 */         ac60.setAae008(dto.getAae008());
/* 410 */         ac60.setAae010(dto.getAae010());
/* 411 */         session.update(ac60);
/* 412 */         session.flush();
/*     */       } 
/*     */     } 
/* 415 */     return null;
/*     */   }
/*     */   
/*     */   public void load(Long aaz308) throws AppException {}
/*     */   
/*     */   public void audit() throws AppException {}
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\BankAccountImportBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
