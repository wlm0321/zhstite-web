/*     */ package WEB.com.insigma.siis.local.business.ruralmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.oldage.bs.BankAccountInfoDTO;
/*     */ import com.insigma.siis.local.business.ruralmgmt.entity.Icn4;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class RuralBankAccountBS
/*     */ {
/*     */   private List<BankAccountInfoDTO> items;
/*     */   
/*     */   public List<BankAccountInfoDTO> getItems() {
/*  24 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<BankAccountInfoDTO> items) {
/*  28 */     this.items = items;
/*     */   }
/*     */ 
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
/*  43 */     HBSession session = HBUtil.getHBSession();
/*     */     
/*  45 */     String hql = "from Ac60 a where a.id.aac001=:aac001 and a.aae116='0' and a.id.eae003 ='14'";
/*  46 */     Query query = session.createQuery(hql);
/*     */     
/*  48 */     for (BankAccountInfoDTO dto : this.items) {
/*  49 */       query.setLong("aac001", dto.getAac001().longValue());
/*  50 */       List<Ac60> list = query.list();
/*  51 */       if (list.isEmpty())
/*  52 */         throw new AppException("寰呴亣鍙戞斁妗ｆ涓湭鎵惧埌鈥? + dto.getEac001() + "鈥?鈥? + 
/*  53 */             dto.getAac003() + "鈥濈殑淇℃伅锛?); 
/*  54 */       if (list.size() > 1) {
/*  55 */         throw new AppException("寰呴亣鍙戞斁妗ｆ涓瓨鍦ㄥ鏉♀€? + dto.getEac001() + "鈥?鈥? + 
/*  56 */             dto.getAac003() + "鈥濈殑淇℃伅锛?);
/*     */       }
/*  58 */       Ac60 ac60 = list.get(0);
/*  59 */       ac60.setAae008(dto.getAae008());
/*  60 */       ac60.setAae010(dto.getAae010());
/*  61 */       session.update(ac60);
/*  62 */       session.flush();
/*     */     } 
/*     */     
/*  65 */     return null;
/*     */   }
/*     */   public BankAccountInfoDTO checkAccountInfo(BankAccountInfoDTO dto) throws AppException {
/*  68 */     HBSession session = HBUtil.getHBSession();
/*  69 */     String hql = "from Ac01 a where a.eac001=:eac001";
/*  70 */     Query query = session.createQuery(hql);
/*  71 */     query.setString("eac001", dto.getEac001());
/*  72 */     List<Ac01> list = query.list();
/*     */     
/*  74 */     if (list.isEmpty()) {
/*  75 */       throw new AppException("鍩虹妗ｆ鏈壘鍒扳€? + dto.getEac001() + "鈥?鈥? + 
/*  76 */           dto.getAac003() + "鈥濈殑淇℃伅锛?);
/*     */     }
/*     */     
/*  79 */     dto.setAac001(((Ac01)list.get(0)).getAac001());
/*     */     
/*  81 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List<BankAccountInfoDTO> checkAccountInfoIsRight1(List<BankAccountInfoDTO> items) {
/*  87 */     HBSession session = HBUtil.getHBSession();
/*  88 */     for (BankAccountInfoDTO dto : items) {
/*  89 */       if (dto.getAae010() == null || dto.getAae010().equals("")) {
/*  90 */         dto.setFlag("0");
/*  91 */         dto.setErrorMessage("鏃犻摱琛岃处鍙?); continue;
/*     */       } 
/*  93 */       if (dto.getAae135() == null || dto.getAae135().equals("") || dto.getAac003() == null || dto.getAac003().equals("")) {
/*  94 */         dto.setFlag("0");
/*  95 */         dto.setErrorMessage("鎻愪緵鐨勪汉鍛樹俊鎭笉瀹屾暣"); continue;
/*     */       } 
/*  97 */       StringBuffer sb = new StringBuffer("from Ac01 a where  a.aac003=:aac003 and a.aae135=:aae135");
/*  98 */       String hql = sb.toString();
/*  99 */       Query query = session.createQuery(hql);
/* 100 */       query.setString("aac003", dto.getAac003());
/* 101 */       query.setString("aae135", dto.getAae135());
/* 102 */       List<Ac01> list_ac01 = query.list();
/* 103 */       if (list_ac01 == null || list_ac01.isEmpty()) {
/* 104 */         dto.setFlag("0");
/* 105 */         dto.setErrorMessage("鍩虹妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/*     */       } 
/* 107 */       dto.setEac001(((Ac01)list_ac01.get(0)).getEac001());
/* 108 */       StringBuffer sb1 = new StringBuffer("from Icn4 b where b.id.aac001=:aac001 and b.id.aae140 = '14'");
/* 109 */       String hql1 = sb1.toString();
/* 110 */       Query query1 = session.createQuery(hql1);
/* 111 */       query1.setLong("aac001", ((Ac01)list_ac01.get(0)).getAac001().longValue());
/* 112 */       List<Icn4> list_Icn20 = query1.list();
/* 113 */       if (list_Icn20 == null || list_Icn20.isEmpty()) {
/* 114 */         dto.setFlag("0");
/* 115 */         dto.setErrorMessage("閫€浼戜汉鍛樺熀纭€妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/* 116 */       }  if (list_Icn20.size() > 1) {
/* 117 */         dto.setFlag("0");
/* 118 */         dto.setErrorMessage("閫€浼戜汉鍛樺熀纭€妗ｆ瀛樺湪澶氭潯璁板綍"); continue;
/*     */       } 
/* 120 */       dto.setAac001(((Ac01)list_ac01.get(0)).getAac001());
/* 121 */       String hql_ac60 = "from Ac60 a where a.id.aac001=:aac001 and a.aae116='0' and a.id.eae003='14' ";
/* 122 */       Query query_ac60 = session.createQuery(hql_ac60);
/* 123 */       query_ac60.setLong("aac001", dto.getAac001().longValue());
/* 124 */       List<Ac60> list_ac60 = query_ac60.list();
/* 125 */       if (list_ac60.isEmpty()) {
/* 126 */         dto.setFlag("0");
/* 127 */         dto.setErrorMessage("寰呴亣鍙戞斁妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/* 128 */       }  if (list_ac60.size() > 1) {
/* 129 */         dto.setFlag("0");
/* 130 */         dto.setErrorMessage("寰呴亣鍙戞斁妗ｆ淇℃伅瀛樺湪澶氭潯璁板綍");
/*     */         
/*     */         continue;
/*     */       } 
/* 134 */       if (((Ac60)list_ac60.get(0)).getAae010() != null) {
/* 135 */         dto.setFlag("0");
/* 136 */         dto.setErrorMessage("閾惰璐﹀彿宸茬粡瀛樺湪");
/*     */         
/*     */         continue;
/*     */       } 
/*     */       
/* 141 */       dto.setAic162(DateUtil.dateToCompactString(((Icn4)list_Icn20.get(0)).getAic162()));
/* 142 */       dto.setFlag("1");
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 150 */     return items;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ruralmgmt\bs\RuralBankAccountBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
