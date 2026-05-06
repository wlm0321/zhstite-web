/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ace2;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ace3;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ace3Id;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.module.oldagemgmt.enterprisesteacheradjustwages.enterprisesteacheradjustwagesDto;
/*     */ import com.insigma.siis.local.module.oldagemgmt.enterprisesteacheradjustwages.enterprisesteacheradjustwagesDtoo;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ 
/*     */ public class enterprisesteacheradjustwagesBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<BenefitItemDTO> loadAllBenefitItem() throws AppException {
/*  31 */     HBSession sess = HBUtil.getHBSession();
/*  32 */     List<BenefitItemDTO> items = new ArrayList<BenefitItemDTO>();
/*  33 */     CommonQueryBS query = new CommonQueryBS();
/*  34 */     query.setConnection(sess.connection());
/*  35 */     query.setQuerySQL("select  distinct a.aaa036 aaa036 ,a.aaa037 aaa037 ,b.aaa103 eae003 from ACE2 t,AA17 a ,aa10 b where t.eae003 in ('10')  and b.aaa100='EAE003'  AND T.EAE003=B.AAA102 and t.aaa036=a.aaa036  and t.aae002>= 201401");
/*  36 */     Vector<?> vector = query.query();
/*  37 */     Iterator<?> iterator = vector.iterator();
/*     */ 
/*     */     
/*  40 */     while (iterator.hasNext()) {
/*  41 */       BenefitItemDTO aa17 = new BenefitItemDTO();
/*  42 */       HashMap tmp = (HashMap)iterator.next();
/*  43 */       CopyIgnoreProperty.copyHashMap(tmp, aa17);
/*  44 */       items.add(aa17);
/*     */     } 
/*     */     
/*  47 */     if (items == null || items.isEmpty()) {
/*  48 */       throw new AppException("璇ヤ笟鍔℃湡鍐呮湭鎵惧埌璋冭祫椤圭洰锛岃鍏堝仛濂借皟璧勶紝鍐嶇粨绠楋紒");
/*     */     }
/*  50 */     return items;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List getEnterprisesTeacher() throws AppException {
/*  57 */     HBSession sess = HBUtil.getHBSession();
/*  58 */     SQLQuery sQLQuery = sess.createSQLQuery(" Select b.aac001,a.eac001,a.aae135,a.aac003,a.aac004,c.eic029,c.eic032,c.aac014,c.eic026,c.eic009 From Ac01 a, Ic10 b, Ic17 c  Where b.Eic028 = '1'  And a.Aac001 = b.Aac001  And b.Aac001 = c.Aac001 ");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  63 */     List list = sQLQuery.list();
/*  64 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public void save(enterprisesteacheradjustwagesDtoo dtoo, Long aaz002) throws AppException {
/*  69 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  71 */     List<Object[]> list = getEnterprisesTeacher();
/*  72 */     if (list.size() <= 0) {
/*  73 */       throw new AppException("娌℃湁瑕佽皟璧勭殑浜哄憳");
/*     */     }
/*     */     
/*  76 */     if (dtoo.getAae002() == null || dtoo.getAae002().longValue() == 0L) {
/*  77 */       throw new AppException("寮€濮嬫椂闂磋幏鍙栧嚭閿?);
/*     */     }
/*  79 */     for (int k = 0; k < dtoo.getGrid2Data().size(); k++) {
/*  80 */       Long aaz308 = null;
/*     */       try {
/*  82 */         aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACE2");
/*  83 */       } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */       
/*  87 */       String aaa036 = ((enterprisesteacheradjustwagesDto)dtoo.getGrid2Data().get(k)).getAaa036().trim();
/*  88 */       if (aaa036 == null || "".equals(aaa036)) {
/*  89 */         throw new AppException("璋冭祫椤圭洰鏈夎");
/*     */       }
/*  91 */       double sumMoney = 0.0D;
/*  92 */       for (int i = 0; i < list.size(); i++) {
/*     */         
/*  94 */         double singleMoney = 0.0D;
/*  95 */         Object[] obj = list.get(i);
/*  96 */         Long aac001 = Long.valueOf(obj[0].toString().trim());
/*     */         
/*  98 */         for (int j = 0; j < dtoo.getGrid2Data().size(); j++) {
/*  99 */           Query queryAc61 = sess.createQuery("from Ac61 where aac001=:aac001 and aaa036=:aaa036 and aae041>=:aae041");
/* 100 */           queryAc61.setLong("aac001", aac001.longValue());
/* 101 */           queryAc61.setString("aaa036", ((enterprisesteacheradjustwagesDto)dtoo.getGrid2Data().get(j)).getAaa036().trim());
/* 102 */           queryAc61.setLong("aae041", dtoo.getAae002().longValue());
/* 103 */           List<Ac61> ac61List = queryAc61.list();
/* 104 */           if (ac61List.size() > 0) {
/* 105 */             for (int ii = 0; ii < ac61List.size(); ii++) {
/* 106 */               singleMoney += ((Ac61)ac61List.get(ii)).getAae019().doubleValue();
/*     */               
/* 108 */               if (aaa036.equals(((Ac61)ac61List.get(ii)).getAaa036().trim())) {
/* 109 */                 sumMoney += ((Ac61)ac61List.get(ii)).getAae019().doubleValue();
/*     */               }
/*     */             } 
/*     */           } else {
/* 113 */             throw new AppException("鑾峰彇浜哄憳鐨勫畾鏈熷緟閬囨槑缁嗗嚭閿?);
/*     */           } 
/*     */         } 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 120 */         if (k == 0) {
/* 121 */           Ace3Id ace3id = new Ace3Id();
/* 122 */           ace3id.setAac001(aac001);
/* 123 */           ace3id.setAaz308(aaz308);
/*     */           
/* 125 */           Ace3 ace3 = new Ace3();
/* 126 */           ace3.setId(ace3id);
/* 127 */           ace3.setEae034(Double.valueOf(singleMoney));
/* 128 */           sess.save(ace3);
/*     */         } 
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 135 */       Ace2 ace2 = new Ace2();
/* 136 */       ace2.setAaz308(aaz308);
/* 137 */       ace2.setEae022(Long.valueOf(0L));
/* 138 */       ace2.setAaz002(aaz002);
/*     */       
/* 140 */       SysCal syscal = new SysCal();
/* 141 */       ace2.setAae002(syscal.getOpym());
/* 142 */       ace2.setEae003("10");
/* 143 */       ace2.setAaa036(aaa036);
/* 144 */       ace2.setEae029("0");
/* 145 */       ace2.setEae030(Double.valueOf(sumMoney));
/* 146 */       ace2.setAae041(dtoo.getAae002());
/* 147 */       sess.save(ace2);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {}
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\enterprisesteacheradjustwagesBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
