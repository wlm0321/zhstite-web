/*     */ package WEB.com.insigma.siis.local.business.suburbiamgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.common.entity.Aa10;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.oldage.bs.BankAccountInfoDTO;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class NbPersonImportBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   private List<BankAccountInfoDTO> items;
/*     */   
/*     */   public List<BankAccountInfoDTO> getItems() {
/*  34 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<BankAccountInfoDTO> items) {
/*  38 */     this.items = items;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<BankAccountInfoDTO> checkAccountInfoIsRight(List<BankAccountInfoDTO> items, String eac158) {
/*  43 */     String temp = "('12')";
/*  44 */     HBSession session = HBUtil.getHBSession();
/*  45 */     for (BankAccountInfoDTO dto : items) {
/*  46 */       if (!eac158.equals("04")) {
/*     */         
/*  48 */         if (eac158.equals("03")) {
/*  49 */           if (dto.getAae135() == null || dto.getAae135().equals("") || dto.getAac003() == null || dto.getAac003().equals("")) {
/*  50 */             dto.setFlag("0");
/*  51 */             dto.setErrorMessage("鎻愪緵鐨勪汉鍛樹俊鎭笉瀹屾暣"); continue;
/*     */           } 
/*  53 */           StringBuffer sb = new StringBuffer("from Ac01 a where  a.aac003=:aac003 and a.aae135=:aae135");
/*  54 */           String hql = sb.toString();
/*  55 */           Query query = session.createQuery(hql);
/*  56 */           query.setString("aac003", dto.getAac003());
/*  57 */           query.setString("aae135", dto.getAae135());
/*  58 */           List<Ac01> list_ac01 = query.list();
/*  59 */           if (list_ac01 == null || list_ac01.isEmpty()) {
/*  60 */             dto.setFlag("0");
/*  61 */             dto.setErrorMessage("绀句繚绯荤粺鏃犺浜哄憳淇℃伅"); continue;
/*     */           } 
/*  63 */           dto.setEac001(((Ac01)list_ac01.get(0)).getEac001());
/*  64 */           String hql_ac60 = "from Ac60 a where a.id.aac001=:aac001";
/*  65 */           Query query_ac60 = session.createQuery(hql_ac60);
/*  66 */           query_ac60.setLong("aac001", ((Ac01)list_ac01.get(0)).getAac001().longValue());
/*  67 */           List<Ac60> list_ac60 = query_ac60.list();
/*  68 */           if (list_ac60.isEmpty()) {
/*  69 */             dto.setFlag("0");
/*  70 */             dto.setErrorMessage("浠讳綍閫€浼戝緟閬囬兘鏃犲彂鏀捐繃璁板綍锛?);
/*     */           } 
/*  72 */           dto.setEaz998(" ");
/*  73 */           for (int i = 0; i < list_ac60.size(); i++) {
/*  74 */             String eae003 = ((Ac60)list_ac60.get(i)).getId().getEae003();
/*  75 */             String aae116 = ((Ac60)list_ac60.get(i)).getAae116();
/*     */             
/*  77 */             StringBuffer sbaa10 = new StringBuffer("from Aa10 a where  a.aaa100='EAE003' AND a.aaa102=:eae003");
/*  78 */             String hqlaa10 = sbaa10.toString();
/*  79 */             Query queryaa10 = session.createQuery(hqlaa10);
/*  80 */             queryaa10.setString("eae003", eae003);
/*  81 */             List<Aa10> list_hqlaa10 = queryaa10.list();
/*  82 */             eae003 = ((Aa10)list_hqlaa10.get(0)).getAaa103();
/*     */             
/*  84 */             StringBuffer sbaa10s = new StringBuffer("from Aa10 a where  a.aaa100='AAE116' AND a.aaa102=:aae116");
/*  85 */             String hqlaa10s = sbaa10s.toString();
/*  86 */             Query queryaa10s = session.createQuery(hqlaa10s);
/*  87 */             queryaa10s.setString("aae116", aae116);
/*  88 */             List<Aa10> list_hqlaa10s = queryaa10s.list();
/*  89 */             aae116 = ((Aa10)list_hqlaa10s.get(0)).getAaa103();
/*  90 */             dto.setEaz998(String.valueOf(dto.getEaz998()) + "&&" + eae003 + "--" + aae116);
/*  91 */             dto.setFlag("1");
/*     */           } 
/*     */           continue;
/*     */         } 
/*  95 */         if (!eac158.equals("02"))
/*     */         {
/*  97 */           eac158.equals("01");
/*     */         }
/*     */       } 
/*     */     } 
/* 101 */     return items;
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
/* 116 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\suburbiamgmt\bs\NbPersonImportBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
