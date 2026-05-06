/*     */ package WEB.com.insigma.siis.local.business.suburbiamgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.oldage.bs.BankAccountInfoDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icn2;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BankAccountUpdateBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   private List<BankAccountInfoDTO> items;
/*     */   
/*     */   public List<BankAccountInfoDTO> getItems() {
/*  27 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<BankAccountInfoDTO> items) {
/*  31 */     this.items = items;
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
/*  45 */     HBSession session = HBUtil.getHBSession();
/*     */     
/*  47 */     String hql = "from Ac60 a where a.id.aac001=:aac001 and a.aae116='0' and a.id.eae003 in ('12')";
/*  48 */     Query query = session.createQuery(hql);
/*     */     
/*  50 */     for (BankAccountInfoDTO dto : this.items) {
/*  51 */       query.setLong("aac001", dto.getAac001().longValue());
/*  52 */       List<Ac60> list = query.list();
/*  53 */       if (list.isEmpty())
/*  54 */         throw new AppException("寰呴亣鍙戞斁妗ｆ涓湭鎵惧埌鈥? + dto.getEac001() + "鈥?鈥? + 
/*  55 */             dto.getAac003() + "鈥濈殑淇℃伅锛?); 
/*  56 */       if (list.size() > 1) {
/*  57 */         throw new AppException("寰呴亣鍙戞斁妗ｆ涓瓨鍦ㄥ鏉♀€? + dto.getEac001() + "鈥?鈥? + 
/*  58 */             dto.getAac003() + "鈥濈殑淇℃伅锛?);
/*     */       }
/*     */       
/*  61 */       Ac60 ac60 = list.get(0);
/*     */       
/*  63 */       ac60.setAae008(dto.getAae008());
/*  64 */       ac60.setAae010(dto.getAae010());
/*  65 */       session.update(ac60);
/*  66 */       session.flush();
/*     */     } 
/*     */     
/*  69 */     return null;
/*     */   }
/*     */   
/*     */   public List<BankAccountInfoDTO> checkAccountInfoIsRight(List<BankAccountInfoDTO> items, String eac158) {
/*  73 */     String temp = "('12')";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  82 */     HBSession session = HBUtil.getHBSession();
/*  83 */     for (BankAccountInfoDTO dto : items) {
/*  84 */       if (dto.getAae010() == null || dto.getAae010().equals("")) {
/*  85 */         dto.setFlag("0");
/*  86 */         dto.setErrorMessage("鏃犻摱琛岃处鍙?); continue;
/*     */       } 
/*  88 */       if (eac158.equals("04")) {
/*  89 */         if (dto.getAae135() == null || dto.getAae135().equals("") || dto.getEac001() == null || dto.getEac001().equals("") || dto.getAac003() == null || dto.getAac003().equals("")) {
/*  90 */           dto.setFlag("0");
/*  91 */           dto.setErrorMessage("鎻愪緵鐨勪汉鍛樹俊鎭笉瀹屾暣"); continue;
/*     */         } 
/*  93 */         StringBuffer sb = new StringBuffer("from Ac01 a where a.eac001=:eac001 and a.aac003=:aac003 and a.aae135=:aae135");
/*  94 */         String hql = sb.toString();
/*  95 */         Query query = session.createQuery(hql);
/*  96 */         query.setString("eac001", dto.getEac001());
/*  97 */         query.setString("aac003", dto.getAac003());
/*  98 */         query.setString("aae135", dto.getAae135());
/*  99 */         List<Ac01> list_ac01 = query.list();
/* 100 */         if (list_ac01 == null || list_ac01.isEmpty()) {
/* 101 */           dto.setFlag("0");
/* 102 */           dto.setErrorMessage("鍩虹妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/*     */         } 
/* 104 */         StringBuffer sb1 = new StringBuffer("from Icn2 b where b.id.aac001=:aac001 and b.id.aae140 in " + temp + " ");
/* 105 */         String hql1 = sb1.toString();
/* 106 */         Query query1 = session.createQuery(hql1);
/* 107 */         query1.setLong("aac001", ((Ac01)list_ac01.get(0)).getAac001().longValue());
/* 108 */         List<Icn2> list_icn2 = query1.list();
/* 109 */         if (list_icn2 == null || list_icn2.isEmpty()) {
/* 110 */           dto.setFlag("0");
/* 111 */           dto.setErrorMessage("閫€浼戜汉鍛樺熀纭€妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/* 112 */         }  if (list_icn2.size() > 1) {
/* 113 */           dto.setFlag("0");
/* 114 */           dto.setErrorMessage("閫€浼戜汉鍛樺熀纭€妗ｆ瀛樺湪澶氭潯璁板綍"); continue;
/*     */         } 
/* 116 */         dto.setAac001(((Ac01)list_ac01.get(0)).getAac001());
/* 117 */         String hql_ac60 = "from Ac60 a where a.id.aac001=:aac001 and a.aae116='0' and a.id.eae003 in " + temp + " ";
/* 118 */         Query query_ac60 = session.createQuery(hql_ac60);
/* 119 */         query_ac60.setLong("aac001", dto.getAac001().longValue());
/* 120 */         List<Ac60> list_ac60 = query_ac60.list();
/* 121 */         if (list_ac60.isEmpty()) {
/* 122 */           dto.setFlag("0");
/* 123 */           dto.setErrorMessage("寰呴亣鍙戞斁妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/* 124 */         }  if (list_ac60.size() > 1) {
/* 125 */           dto.setFlag("0");
/* 126 */           dto.setErrorMessage("寰呴亣鍙戞斁妗ｆ淇℃伅瀛樺湪澶氭潯璁板綍");
/*     */           
/*     */           continue;
/*     */         } 
/*     */         
/* 131 */         dto.setAic162(DateUtil.dateToCompactString(((Icn2)list_icn2.get(0)).getAic162()));
/* 132 */         dto.setFlag("1");
/*     */         
/*     */         continue;
/*     */       } 
/*     */       
/* 137 */       if (eac158.equals("03")) {
/* 138 */         if (dto.getAae135() == null || dto.getAae135().equals("") || dto.getAac003() == null || dto.getAac003().equals("")) {
/* 139 */           dto.setFlag("0");
/* 140 */           dto.setErrorMessage("鎻愪緵鐨勪汉鍛樹俊鎭笉瀹屾暣"); continue;
/*     */         } 
/* 142 */         StringBuffer sb = new StringBuffer("from Ac01 a where  a.aac003=:aac003 and a.aae135=:aae135");
/* 143 */         String hql = sb.toString();
/* 144 */         Query query = session.createQuery(hql);
/* 145 */         query.setString("aac003", dto.getAac003());
/* 146 */         query.setString("aae135", dto.getAae135());
/* 147 */         List<Ac01> list_ac01 = query.list();
/* 148 */         if (list_ac01 == null || list_ac01.isEmpty()) {
/* 149 */           dto.setFlag("0");
/* 150 */           dto.setErrorMessage("鍩虹妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/*     */         } 
/* 152 */         dto.setEac001(((Ac01)list_ac01.get(0)).getEac001());
/* 153 */         StringBuffer sb1 = new StringBuffer("from Icn2 b where b.id.aac001=:aac001 and b.id.aae140 in " + temp + " ");
/* 154 */         String hql1 = sb1.toString();
/* 155 */         Query query1 = session.createQuery(hql1);
/* 156 */         query1.setLong("aac001", ((Ac01)list_ac01.get(0)).getAac001().longValue());
/* 157 */         List<Icn2> list_icn2 = query1.list();
/* 158 */         if (list_icn2 == null || list_icn2.isEmpty()) {
/* 159 */           dto.setFlag("0");
/* 160 */           dto.setErrorMessage("閫€浼戜汉鍛樺熀纭€妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/* 161 */         }  if (list_icn2.size() > 1) {
/* 162 */           dto.setFlag("0");
/* 163 */           dto.setErrorMessage("閫€浼戜汉鍛樺熀纭€妗ｆ瀛樺湪澶氭潯璁板綍"); continue;
/*     */         } 
/* 165 */         dto.setAac001(((Ac01)list_ac01.get(0)).getAac001());
/* 166 */         String hql_ac60 = "from Ac60 a where a.id.aac001=:aac001 and a.aae116='0' and a.id.eae003 in " + temp + " ";
/* 167 */         Query query_ac60 = session.createQuery(hql_ac60);
/* 168 */         query_ac60.setLong("aac001", dto.getAac001().longValue());
/* 169 */         List<Ac60> list_ac60 = query_ac60.list();
/* 170 */         if (list_ac60.isEmpty()) {
/* 171 */           dto.setFlag("0");
/* 172 */           dto.setErrorMessage("寰呴亣鍙戞斁妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/* 173 */         }  if (list_ac60.size() > 1) {
/* 174 */           dto.setFlag("0");
/* 175 */           dto.setErrorMessage("寰呴亣鍙戞斁妗ｆ淇℃伅瀛樺湪澶氭潯璁板綍");
/*     */           
/*     */           continue;
/*     */         } 
/*     */         
/* 180 */         dto.setAic162(DateUtil.dateToCompactString(((Icn2)list_icn2.get(0)).getAic162()));
/* 181 */         dto.setEnc010(((Icn2)list_icn2.get(0)).getEnc010());
/* 182 */         dto.setFlag("1");
/*     */         
/*     */         continue;
/*     */       } 
/*     */       
/* 187 */       if (eac158.equals("02")) {
/* 188 */         if (dto.getEac001() == null || dto.getEac001().equals("") || dto.getAae135() == null || dto.getAae135().equals("")) {
/* 189 */           dto.setFlag("0");
/* 190 */           dto.setErrorMessage("鎻愪緵鐨勪汉鍛樹俊鎭笉瀹屾暣"); continue;
/*     */         } 
/* 192 */         StringBuffer sb = new StringBuffer("from Ac01 a where a.eac001=:eac001 and a.aae135=:aae135");
/* 193 */         String hql = sb.toString();
/* 194 */         Query query = session.createQuery(hql);
/* 195 */         query.setString("eac001", dto.getEac001());
/* 196 */         query.setString("aae135", dto.getAae135());
/* 197 */         List<Ac01> list_ac01 = query.list();
/* 198 */         if (list_ac01 == null || list_ac01.isEmpty()) {
/* 199 */           dto.setFlag("0");
/* 200 */           dto.setErrorMessage("鍩虹妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/*     */         } 
/* 202 */         dto.setAac003(((Ac01)list_ac01.get(0)).getAac003());
/* 203 */         StringBuffer sb1 = new StringBuffer("from Icn2 b where b.id.aac001=:aac001 and b.id.aae140 in " + temp + " ");
/* 204 */         String hql1 = sb1.toString();
/* 205 */         Query query1 = session.createQuery(hql1);
/* 206 */         query1.setLong("aac001", ((Ac01)list_ac01.get(0)).getAac001().longValue());
/* 207 */         List<Icn2> list_icn2 = query1.list();
/* 208 */         if (list_icn2 == null || list_icn2.isEmpty()) {
/* 209 */           dto.setFlag("0");
/* 210 */           dto.setErrorMessage("閫€浼戜汉鍛樺熀纭€妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/* 211 */         }  if (list_icn2.size() > 1) {
/* 212 */           dto.setFlag("0");
/* 213 */           dto.setErrorMessage("閫€浼戜汉鍛樺熀纭€妗ｆ瀛樺湪澶氭潯璁板綍"); continue;
/*     */         } 
/* 215 */         dto.setAac001(((Ac01)list_ac01.get(0)).getAac001());
/* 216 */         String hql_ac60 = "from Ac60 a where a.id.aac001=:aac001 and a.aae116='0' and a.id.eae003 in " + temp + " ";
/* 217 */         Query query_ac60 = session.createQuery(hql_ac60);
/* 218 */         query_ac60.setLong("aac001", dto.getAac001().longValue());
/* 219 */         List<Ac60> list_ac60 = query_ac60.list();
/* 220 */         if (list_ac60.isEmpty()) {
/* 221 */           dto.setFlag("0");
/* 222 */           dto.setErrorMessage("寰呴亣鍙戞斁妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/* 223 */         }  if (list_ac60.size() > 1) {
/* 224 */           dto.setFlag("0");
/* 225 */           dto.setErrorMessage("寰呴亣鍙戞斁妗ｆ淇℃伅瀛樺湪澶氭潯璁板綍");
/*     */           
/*     */           continue;
/*     */         } 
/*     */         
/* 230 */         dto.setAic162(DateUtil.dateToCompactString(((Icn2)list_icn2.get(0)).getAic162()));
/* 231 */         dto.setFlag("1");
/*     */         
/*     */         continue;
/*     */       } 
/*     */       
/* 236 */       if (eac158.equals("01")) {
/* 237 */         if (dto.getEac001() == null || dto.getEac001().equals("") || dto.getAac003() == null || dto.getAac003().equals("")) {
/* 238 */           dto.setFlag("0");
/* 239 */           dto.setErrorMessage("鎻愪緵鐨勪汉鍛樹俊鎭笉瀹屾暣"); continue;
/*     */         } 
/* 241 */         StringBuffer sb = new StringBuffer("from Ac01 a where a.eac001=:eac001 and a.aac003=:aac003 ");
/* 242 */         String hql = sb.toString();
/* 243 */         Query query = session.createQuery(hql);
/* 244 */         query.setString("eac001", dto.getEac001());
/* 245 */         query.setString("aac003", dto.getAac003());
/* 246 */         List<Ac01> list_ac01 = query.list();
/* 247 */         if (list_ac01 == null || list_ac01.isEmpty()) {
/* 248 */           dto.setFlag("0");
/* 249 */           dto.setErrorMessage("鍩虹妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/*     */         } 
/* 251 */         StringBuffer sb1 = new StringBuffer("from Icn2 b where b.id.aac001=:aac001 and b.id.aae140 in " + temp + " ");
/* 252 */         String hql1 = sb1.toString();
/* 253 */         Query query1 = session.createQuery(hql1);
/* 254 */         query1.setLong("aac001", ((Ac01)list_ac01.get(0)).getAac001().longValue());
/* 255 */         List<Icn2> list_icn2 = query1.list();
/* 256 */         if (list_icn2 == null || list_icn2.isEmpty()) {
/* 257 */           dto.setFlag("0");
/* 258 */           dto.setErrorMessage("閫€浼戜汉鍛樺熀纭€妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/* 259 */         }  if (list_icn2.size() > 1) {
/* 260 */           dto.setFlag("0");
/* 261 */           dto.setErrorMessage("閫€浼戜汉鍛樺熀纭€妗ｆ瀛樺湪澶氭潯璁板綍"); continue;
/*     */         } 
/* 263 */         dto.setAac001(((Ac01)list_ac01.get(0)).getAac001());
/* 264 */         String hql_ac60 = "from Ac60 a where a.id.aac001=:aac001 and a.aae116='0' and a.id.eae003 in " + temp + " ";
/* 265 */         Query query_ac60 = session.createQuery(hql_ac60);
/* 266 */         query_ac60.setLong("aac001", dto.getAac001().longValue());
/* 267 */         List<Ac60> list_ac60 = query_ac60.list();
/* 268 */         if (list_ac60.isEmpty()) {
/* 269 */           dto.setFlag("0");
/* 270 */           dto.setErrorMessage("寰呴亣鍙戞斁妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/* 271 */         }  if (list_ac60.size() > 1) {
/* 272 */           dto.setFlag("0");
/* 273 */           dto.setErrorMessage("寰呴亣鍙戞斁妗ｆ淇℃伅瀛樺湪澶氭潯璁板綍");
/*     */           
/*     */           continue;
/*     */         } 
/*     */         
/* 278 */         dto.setAic162(DateUtil.dateToCompactString(((Icn2)list_icn2.get(0)).getAic162()));
/* 279 */         dto.setFlag("1");
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 287 */     return items;
/*     */   }
/*     */   
/*     */   public BankAccountInfoDTO checkAccountInfo(BankAccountInfoDTO dto) throws AppException {
/* 291 */     HBSession session = HBUtil.getHBSession();
/* 292 */     String hql = "from Ac01 a where a.eac001=:eac001";
/* 293 */     Query query = session.createQuery(hql);
/* 294 */     query.setString("eac001", dto.getEac001());
/* 295 */     List<Ac01> list = query.list();
/*     */     
/* 297 */     if (list.isEmpty()) {
/* 298 */       throw new AppException("鍩虹妗ｆ鏈壘鍒扳€? + dto.getEac001() + "鈥?鈥? + 
/* 299 */           dto.getAac003() + "鈥濈殑淇℃伅锛?);
/*     */     }
/*     */     
/* 302 */     dto.setAac001(((Ac01)list.get(0)).getAac001());
/*     */     
/* 304 */     return dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\suburbiamgmt\bs\BankAccountUpdateBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
