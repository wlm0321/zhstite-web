/*     */ package WEB.com.insigma.siis.local.module.medicalmgmt.expenseverifycrosspro;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kf20;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.ExpenseVerifyCrossProBS;
/*     */ import com.insigma.siis.local.module.medicalmgmt.expenseverifycrosspro.ExpenseVerifyCrossProDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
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
/*     */ public class ExpenseVerifyCrossProVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<?> query(ExpenseVerifyCrossProDTO evdto) throws AppException {
/*  32 */     ExpenseVerifyCrossProBS evbs = new ExpenseVerifyCrossProBS();
/*  33 */     return evbs.query(evdto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<?> querySum(ExpenseVerifyCrossProDTO evdto) throws AppException {
/*  40 */     ExpenseVerifyCrossProBS evbs = new ExpenseVerifyCrossProBS();
/*  41 */     return evbs.querySum(evdto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(ExpenseVerifyCrossProDTO evdto) throws Exception {
/*  50 */     System.out.printf("寮€濮嬫椂闂达細" + HBUtil.getSysdate(), new Object[0]);
/*  51 */     ExpenseVerifyCrossProBS evbs = new ExpenseVerifyCrossProBS();
/*  52 */     String flag = evdto.getFlag();
/*  53 */     String operatename = SysUtil.getCacheCurrentUser().getUser().getOperatorname();
/*  54 */     if (!operatename.equals(evdto.getAae011())) {
/*  55 */       throw new AppException("鎿嶄綔鍛樺嚭鐜板紓甯?);
/*     */     }
/*  57 */     String aae013 = "<" + operatename + "-" + DateUtil.sysDateToNum().toString() + "-" + evdto.getAkb022();
/*  58 */     evdto.setAae013(aae013);
/*     */     
/*  60 */     if (flag.equals("2") || flag.equals("-2")) {
/*  61 */       batchVerify(evdto);
/*     */     }
/*     */     else {
/*     */       
/*  65 */       JSONArray jList = JSONArray.fromObject(evdto.getGrid1Data());
/*  66 */       for (int i = 0; i < jList.size(); i++) {
/*  67 */         JSONObject jObj = jList.getJSONObject(i);
/*  68 */         if (!jObj.get("check").equals("") && jObj.getBoolean("check")) {
/*  69 */           Long aaz216 = Long.valueOf(jObj.getLong("aaz216"));
/*  70 */           Long aae283 = Long.valueOf(jObj.getLong("aae283"));
/*  71 */           evdto.setAaz216(aaz216);
/*  72 */           evdto.setAae283(aae283);
/*  73 */           evbs.doSave(evdto);
/*     */         } 
/*     */       } 
/*     */     } 
/*  77 */     System.out.printf("缁撴潫鏃堕棿锛? + HBUtil.getSysdate(), new Object[0]);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void batchVerify(ExpenseVerifyCrossProDTO evdto) throws Exception {
/*  88 */     ExpenseVerifyCrossProBS evbs = new ExpenseVerifyCrossProBS();
/*  89 */     HBSession sess = HBUtil.getHBSession();
/*  90 */     String sql = "";
/*  91 */     List<Kf20> List = sess.createQuery("from Kf20 where aka018 in('1','2') and EKE108='" + evdto.getEae020() + "' and aaz107=" + evdto.getAaz107()).list();
/*  92 */     if (!List.isEmpty()) {
/*  93 */       if (List.size() > 1) {
/*  94 */         throw new AppException("缁撶畻璁板綍寮傚父");
/*     */       }
/*  96 */       Kf20 kf20 = List.get(0);
/*  97 */       sess.delete(kf20);
/*  98 */       sql = " Delete From Kf22 Where Aaz272 = " + kf20.getAaz272();
/*  99 */       HBUtil.executeUpdate(sql.toString());
/* 100 */       sql = " Delete From Kf21 Where Aaz272 = " + kf20.getAaz272();
/* 101 */       HBUtil.executeUpdate(sql.toString());
/* 102 */       sql = " Delete From Kf23 Where Aaz272 = " + kf20.getAaz272();
/* 103 */       HBUtil.executeUpdate(sql.toString());
/*     */     } 
/* 105 */     evbs.batchVerify(evdto);
/*     */   }
/*     */   public void saveEke111Time(ExpenseVerifyCrossProDTO evdto) throws AppException {
/* 108 */     ExpenseVerifyCrossProBS evbs = new ExpenseVerifyCrossProBS();
/* 109 */     evbs.saveEke111Time(evdto);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\expenseverifycrosspro\ExpenseVerifyCrossProVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
