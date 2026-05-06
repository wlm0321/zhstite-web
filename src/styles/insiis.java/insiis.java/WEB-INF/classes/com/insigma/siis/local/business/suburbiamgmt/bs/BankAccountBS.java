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
/*     */ public class BankAccountBS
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
/*  42 */     HBSession session = HBUtil.getHBSession();
/*     */     
/*  44 */     String hql = "from Ac60 a where a.id.aac001=:aac001 and a.aae116='0' and a.id.eae003 in ('12')";
/*  45 */     Query query = session.createQuery(hql);
/*     */     
/*  47 */     for (BankAccountInfoDTO dto : this.items) {
/*  48 */       query.setLong("aac001", dto.getAac001().longValue());
/*  49 */       List<Ac60> list = query.list();
/*  50 */       if (list.isEmpty())
/*  51 */         throw new AppException("寰呴亣鍙戞斁妗ｆ涓湭鎵惧埌鈥? + dto.getEac001() + "鈥?鈥? + 
/*  52 */             dto.getAac003() + "鈥濈殑淇℃伅锛?); 
/*  53 */       if (list.size() > 1) {
/*  54 */         throw new AppException("寰呴亣鍙戞斁妗ｆ涓瓨鍦ㄥ鏉♀€? + dto.getEac001() + "鈥?鈥? + 
/*  55 */             dto.getAac003() + "鈥濈殑淇℃伅锛?);
/*     */       }
/*  57 */       Ac60 ac60 = list.get(0);
/*  58 */       ac60.setAae008(dto.getAae008());
/*  59 */       ac60.setAae010(dto.getAae010());
/*  60 */       session.update(ac60);
/*  61 */       session.flush();
/*     */     } 
/*     */     
/*  64 */     return null;
/*     */   }
/*     */   public BankAccountInfoDTO checkAccountInfo(BankAccountInfoDTO dto) throws AppException {
/*  67 */     HBSession session = HBUtil.getHBSession();
/*  68 */     String hql = "from Ac01 a where a.eac001=:eac001";
/*  69 */     Query query = session.createQuery(hql);
/*  70 */     query.setString("eac001", dto.getEac001());
/*  71 */     List<Ac01> list = query.list();
/*     */     
/*  73 */     if (list.isEmpty()) {
/*  74 */       throw new AppException("鍩虹妗ｆ鏈壘鍒扳€? + dto.getEac001() + "鈥?鈥? + 
/*  75 */           dto.getAac003() + "鈥濈殑淇℃伅锛?);
/*     */     }
/*     */     
/*  78 */     dto.setAac001(((Ac01)list.get(0)).getAac001());
/*     */     
/*  80 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List<BankAccountInfoDTO> checkAccountInfoIsRight1(List<BankAccountInfoDTO> items) {
/*  86 */     HBSession session = HBUtil.getHBSession();
/*  87 */     for (BankAccountInfoDTO dto : items) {
/*  88 */       if (dto.getAae010() == null || dto.getAae010().equals("")) {
/*  89 */         dto.setFlag("0");
/*  90 */         dto.setErrorMessage("鏃犻摱琛岃处鍙?); continue;
/*     */       } 
/*  92 */       if (dto.getAae135() == null || dto.getAae135().equals("") || dto.getAac003() == null || dto.getAac003().equals("")) {
/*  93 */         dto.setFlag("0");
/*  94 */         dto.setErrorMessage("鎻愪緵鐨勪汉鍛樹俊鎭笉瀹屾暣"); continue;
/*     */       } 
/*  96 */       StringBuffer sb = new StringBuffer("from Ac01 a where  a.aac003=:aac003 and a.aae135=:aae135");
/*  97 */       String hql = sb.toString();
/*  98 */       Query query = session.createQuery(hql);
/*  99 */       query.setString("aac003", dto.getAac003());
/* 100 */       query.setString("aae135", dto.getAae135());
/* 101 */       List<Ac01> list_ac01 = query.list();
/* 102 */       if (list_ac01 == null || list_ac01.isEmpty()) {
/* 103 */         dto.setFlag("0");
/* 104 */         dto.setErrorMessage("鍩虹妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/*     */       } 
/* 106 */       dto.setEac001(((Ac01)list_ac01.get(0)).getEac001());
/* 107 */       StringBuffer sb1 = new StringBuffer("from Icn2 b where b.id.aac001=:aac001 and b.id.aae140 in 12 ");
/* 108 */       String hql1 = sb1.toString();
/* 109 */       Query query1 = session.createQuery(hql1);
/* 110 */       query1.setLong("aac001", ((Ac01)list_ac01.get(0)).getAac001().longValue());
/* 111 */       List<Icn2> list_Icn20 = query1.list();
/* 112 */       if (list_Icn20 == null || list_Icn20.isEmpty()) {
/* 113 */         dto.setFlag("0");
/* 114 */         dto.setErrorMessage("閫€浼戜汉鍛樺熀纭€妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/* 115 */       }  if (list_Icn20.size() > 1) {
/* 116 */         dto.setFlag("0");
/* 117 */         dto.setErrorMessage("閫€浼戜汉鍛樺熀纭€妗ｆ瀛樺湪澶氭潯璁板綍"); continue;
/*     */       } 
/* 119 */       dto.setAac001(((Ac01)list_ac01.get(0)).getAac001());
/* 120 */       String hql_ac60 = "from Ac60 a where a.id.aac001=:aac001 and a.aae116='0' and a.id.eae003 in 12 ";
/* 121 */       Query query_ac60 = session.createQuery(hql_ac60);
/* 122 */       query_ac60.setLong("aac001", dto.getAac001().longValue());
/* 123 */       List<Ac60> list_ac60 = query_ac60.list();
/* 124 */       if (list_ac60.isEmpty()) {
/* 125 */         dto.setFlag("0");
/* 126 */         dto.setErrorMessage("寰呴亣鍙戞斁妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/* 127 */       }  if (list_ac60.size() > 1) {
/* 128 */         dto.setFlag("0");
/* 129 */         dto.setErrorMessage("寰呴亣鍙戞斁妗ｆ淇℃伅瀛樺湪澶氭潯璁板綍");
/*     */         
/*     */         continue;
/*     */       } 
/* 133 */       if (((Ac60)list_ac60.get(0)).getAae010() != null) {
/* 134 */         dto.setFlag("0");
/* 135 */         dto.setErrorMessage("閾惰璐﹀彿宸茬粡瀛樺湪");
/*     */         
/*     */         continue;
/*     */       } 
/*     */       
/* 140 */       dto.setAic162(DateUtil.dateToCompactString(((Icn2)list_Icn20.get(0)).getAic162()));
/* 141 */       dto.setFlag("1");
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 149 */     return items;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\suburbiamgmt\bs\BankAccountBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
