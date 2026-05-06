/*     */ package WEB.com.insigma.siis.local.business.civilmgmt.bankaccountimport;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.civilmgmt.bankaccountimport.BankAccountInfoDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/*  27 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<BankAccountInfoDTO> items) {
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
/*     */   
/*     */   public List<BankAccountInfoDTO> checkAccountInfoIsRight(List<BankAccountInfoDTO> items, String param1, String eac158, String aae008) throws AppException {
/*  45 */     String temp = null;
/*  46 */     temp = "('80')";
/*     */     
/*  48 */     HBSession session = HBUtil.getHBSession();
/*  49 */     for (BankAccountInfoDTO dto : items) {
/*  50 */       if (dto.getAae010() == null || dto.getAae010().equals("")) {
/*  51 */         dto.setFlag("0");
/*  52 */         dto.setErrorMessage("鏃犻摱琛岃处鍙?); continue;
/*     */       } 
/*  54 */       if (dto.getAae135() == null || dto.getAae135().equals("") || dto.getAac003() == null || dto.getAac003().equals("")) {
/*  55 */         dto.setFlag("0");
/*  56 */         dto.setErrorMessage("鎻愪緵鐨勪汉鍛樹俊鎭笉瀹屾暣"); continue;
/*     */       } 
/*  58 */       StringBuffer sb = new StringBuffer("from Ac01 a where  a.aac003=:aac003 and a.aae135=:aae135");
/*  59 */       String hql = sb.toString();
/*  60 */       Query query = session.createQuery(hql);
/*  61 */       query.setString("aac003", dto.getAac003());
/*  62 */       query.setString("aae135", dto.getAae135());
/*  63 */       List<Ac01> list_ac01 = query.list();
/*  64 */       if (list_ac01 == null || list_ac01.isEmpty()) {
/*  65 */         dto.setFlag("0");
/*  66 */         dto.setErrorMessage("鍩虹妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/*     */       } 
/*  68 */       dto.setAac001(((Ac01)list_ac01.get(0)).getAac001());
/*  69 */       String hql_ac60 = "from Ac60 a where a.id.aac001=:aac001 and a.aae116='0' and a.id.eae003 in " + temp + " and aae008='" + aae008 + "'";
/*  70 */       Query query_ac60 = session.createQuery(hql_ac60);
/*  71 */       query_ac60.setLong("aac001", dto.getAac001().longValue());
/*  72 */       List<Ac60> list_ac60 = query_ac60.list();
/*  73 */       if (list_ac60.isEmpty()) {
/*  74 */         dto.setFlag("0");
/*  75 */         dto.setErrorMessage("寰呴亣鍙戞斁妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/*  76 */       }  if (list_ac60.size() > 1) {
/*  77 */         dto.setFlag("0");
/*  78 */         dto.setErrorMessage("寰呴亣鍙戞斁妗ｆ淇℃伅瀛樺湪澶氭潯璁板綍"); continue;
/*  79 */       }  if (((Ac60)list_ac60.get(0)).getAae010() != null && !((Ac60)list_ac60.get(0)).getAae010().trim().equals("")) {
/*  80 */         dto.setFlag("0");
/*  81 */         dto.setErrorMessage("璇ヤ汉鍛橀摱琛屽笎鍙峰凡瀛樺湪"); continue;
/*     */       } 
/*  83 */       dto.setFlag("1");
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  89 */     return items;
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
/* 104 */     HBSession session = HBUtil.getHBSession();
/* 105 */     String hql = "from Ac01 a where a.aac001=:aac001";
/* 106 */     Query query = session.createQuery(hql);
/* 107 */     query.setLong("aac001", dto.getAac001().longValue());
/* 108 */     List<Ac01> list = query.list();
/*     */     
/* 110 */     if (list.isEmpty()) {
/* 111 */       throw new AppException("鍩虹妗ｆ鏈壘鍒扳€? + dto.getEac001() + "鈥?鈥? + 
/* 112 */           dto.getAac003() + "鈥濈殑淇℃伅锛?);
/*     */     }
/*     */     
/* 115 */     dto.setAac001(((Ac01)list.get(0)).getAac001());
/*     */     
/* 117 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 123 */     HBSession session = HBUtil.getHBSession();
/*     */     
/* 125 */     String hql = "from Ac60 a where a.id.aac001=:aac001 and a.aae116='0' and a.id.eae003 in ('80') and aae008=:aae008";
/* 126 */     Query query = session.createQuery(hql);
/*     */     
/* 128 */     for (BankAccountInfoDTO dto : this.items) {
/* 129 */       query.setLong("aac001", dto.getAac001().longValue());
/* 130 */       query.setString("aae008", dto.getAae008());
/* 131 */       List<Ac60> list = query.list();
/* 132 */       if (list.isEmpty())
/* 133 */         throw new AppException("寰呴亣鍙戞斁妗ｆ涓湭鎵惧埌鈥? + dto.getEac001() + "鈥?鈥? + 
/* 134 */             dto.getAac003() + "鈥濈殑淇℃伅锛?); 
/* 135 */       if (list.size() > 1) {
/* 136 */         throw new AppException("寰呴亣鍙戞斁妗ｆ涓瓨鍦ㄥ鏉♀€? + dto.getEac001() + "鈥?鈥? + 
/* 137 */             dto.getAac003() + "鈥濈殑淇℃伅锛?);
/*     */       }
/*     */       
/* 140 */       Ac60 ac60 = list.get(0);
/* 141 */       if (ac60.getAae010() == null || ac60.getAae010().trim().equals("") || ac60.getAae010().trim().equals("0")) {
/* 142 */         ac60.setAae008(dto.getAae008());
/* 143 */         ac60.setAae010(dto.getAae010());
/* 144 */         session.update(ac60);
/* 145 */         session.flush();
/*     */       } 
/*     */     } 
/* 148 */     return null;
/*     */   }
/*     */   
/*     */   public void load(Long aaz308) throws AppException {}
/*     */   
/*     */   public void audit() throws AppException {}
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilmgmt\bankaccountimport\BankAccountImportBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
