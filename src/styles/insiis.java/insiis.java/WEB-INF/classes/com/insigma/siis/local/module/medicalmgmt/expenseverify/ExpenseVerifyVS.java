/*     */ package WEB.com.insigma.siis.local.module.medicalmgmt.expenseverify;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kf20;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.ExpenseVerifyBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.ExpenseVerifyDTO;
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
/*     */ public class ExpenseVerifyVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<?> query(ExpenseVerifyDTO evdto) throws AppException {
/*  31 */     ExpenseVerifyBS evbs = new ExpenseVerifyBS();
/*  32 */     return evbs.query(evdto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<?> querySum(ExpenseVerifyDTO evdto) throws AppException {
/*  39 */     ExpenseVerifyBS evbs = new ExpenseVerifyBS();
/*  40 */     return evbs.querySum(evdto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(ExpenseVerifyDTO evdto) throws Exception {
/*  49 */     System.out.printf("寮€濮嬫椂闂达細" + HBUtil.getSysdate(), new Object[0]);
/*  50 */     ExpenseVerifyBS evbs = new ExpenseVerifyBS();
/*  51 */     String flag = evdto.getFlag();
/*  52 */     String operatename = SysUtil.getCacheCurrentUser().getUser().getOperatorname();
/*  53 */     if (!operatename.equals(evdto.getAae011())) {
/*  54 */       throw new AppException("鎿嶄綔鍛樺嚭鐜板紓甯?);
/*     */     }
/*  56 */     String aae013 = "<" + operatename + "-" + DateUtil.sysDateToNum().toString() + "-" + evdto.getAkb022();
/*  57 */     evdto.setAae013(aae013);
/*     */     
/*  59 */     if (flag.equals("2") || flag.equals("-2")) {
/*  60 */       batchVerify(evdto);
/*     */     }
/*     */     else {
/*     */       
/*  64 */       JSONArray jList = JSONArray.fromObject(evdto.getGrid1Data());
/*  65 */       for (int i = 0; i < jList.size(); i++) {
/*  66 */         JSONObject jObj = jList.getJSONObject(i);
/*  67 */         if (!jObj.get("check").equals("") && jObj.getBoolean("check")) {
/*  68 */           Long aaz216 = Long.valueOf(jObj.getLong("aaz216"));
/*  69 */           Long aae283 = Long.valueOf(jObj.getLong("aae283"));
/*  70 */           evdto.setAaz216(aaz216);
/*  71 */           evdto.setAae283(aae283);
/*  72 */           evbs.doSave(evdto);
/*     */         } 
/*     */       } 
/*     */     } 
/*  76 */     System.out.printf("缁撴潫鏃堕棿锛? + HBUtil.getSysdate(), new Object[0]);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void batchVerify(ExpenseVerifyDTO evdto) throws Exception {
/*  87 */     ExpenseVerifyBS evbs = new ExpenseVerifyBS();
/*  88 */     HBSession sess = HBUtil.getHBSession();
/*  89 */     String sql = "";
/*  90 */     List<Kf20> List = sess.createQuery("from Kf20 where aka018 in('1','2') and EKE108='" + evdto.getEae020() + "' and aaz107=" + evdto.getAaz107()).list();
/*  91 */     if (!List.isEmpty()) {
/*  92 */       if (List.size() > 1) {
/*  93 */         throw new AppException("缁撶畻璁板綍寮傚父");
/*     */       }
/*  95 */       Kf20 kf20 = List.get(0);
/*  96 */       sess.delete(kf20);
/*  97 */       sql = " Delete From Kf22 Where Aaz272 = " + kf20.getAaz272();
/*  98 */       HBUtil.executeUpdate(sql.toString());
/*  99 */       sql = " Delete From Kf21 Where Aaz272 = " + kf20.getAaz272();
/* 100 */       HBUtil.executeUpdate(sql.toString());
/* 101 */       sql = " Delete From Kf23 Where Aaz272 = " + kf20.getAaz272();
/* 102 */       HBUtil.executeUpdate(sql.toString());
/*     */     } 
/* 104 */     evbs.batchVerify(evdto);
/*     */   }
/*     */   public void saveEke111Time(ExpenseVerifyDTO evdto) throws AppException {
/* 107 */     ExpenseVerifyBS evbs = new ExpenseVerifyBS();
/* 108 */     evbs.saveEke111Time(evdto);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\expenseverify\ExpenseVerifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
