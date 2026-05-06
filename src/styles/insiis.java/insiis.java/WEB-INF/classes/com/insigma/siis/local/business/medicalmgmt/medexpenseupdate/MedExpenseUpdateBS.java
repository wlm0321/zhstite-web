/*    */ package WEB.com.insigma.siis.local.business.medicalmgmt.medexpenseupdate;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medexpenseupdate.MedExpenseUpdateDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kc25;
/*    */ import com.insigma.siis.local.util.DateUtil;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class MedExpenseUpdateBS
/*    */   extends BSSupport
/*    */ {
/*    */   public MedExpenseUpdateDTO getExpInfo(MedExpenseUpdateDTO merDTO) throws AppException {
/* 28 */     HBSession session = HBUtil.getHBSession();
/* 29 */     String sql = "from Kc25 a,Kc29 b ,Kb01 c ,Ac01 d where a.aaz217=b.aaz217 and d.aac001=a.aac001 and a.aka030='2' and c.aaz107=b.aaz107 and a.aka077 ='0'";
/* 30 */     if (merDTO.getAaz216() != null) {
/* 31 */       sql = String.valueOf(sql) + " and a.aaz216=" + merDTO.getAaz216();
/*    */     }
/* 33 */     if (merDTO.getAac001() != null) {
/* 34 */       sql = String.valueOf(sql) + " and a.aac001=" + merDTO.getAac001();
/*    */     }
/* 36 */     if (!merDTO.getAae030().equals("")) {
/* 37 */       sql = String.valueOf(sql) + " and a.ake010>=" + 
/* 38 */         DateUtil.strDateToNum(merDTO.getAae030());
/*    */     }
/* 40 */     if (!merDTO.getAae031().equals("")) {
/* 41 */       sql = String.valueOf(sql) + " and a.ake010<=" + 
/* 42 */         DateUtil.strDateToNum(merDTO.getAae031());
/*    */     }
/* 44 */     if (merDTO.getAka078() != null && !merDTO.getAka078().equals("")) {
/* 45 */       sql = String.valueOf(sql) + " and b.aka078=" + merDTO.getAka078();
/*    */     }
/* 47 */     List<?> list = session.createQuery(sql).list();
/* 48 */     merDTO.setList(list);
/* 49 */     return merDTO;
/*    */   }
/*    */ 
/*    */   
/*    */   public void save(MedExpenseUpdateDTO merDTO) throws AppException {
/* 54 */     String aaz216 = merDTO.getAaz216_1().trim();
/* 55 */     String aae283 = merDTO.getAae283().trim();
/* 56 */     String aae013 = merDTO.getAae013().replaceAll("\\s*", "");
/* 57 */     if (aaz216 == null || "".equals(aaz216)) {
/* 58 */       throw new AppException("缁撶畻娴佹按鍙蜂笉鑳戒负绌?);
/*    */     }
/* 60 */     if (aae013 == null || "".equals(aae013)) {
/* 61 */       throw new AppException("澶囨敞淇敼鐨勪俊鎭笉鑳戒负绌?);
/*    */     }
/* 63 */     HBSession sess = HBUtil.getHBSession();
/* 64 */     List<Kc25> list = sess.createQuery(
/* 65 */         "from Kc25 where aka077 ='0' and aka030 ='2' and  aaz216=" + 
/* 66 */         aaz216 + " and aae283 = " + aae283).list();
/* 67 */     if (list.isEmpty()) {
/* 68 */       throw new AppException("鑾峰彇鏁版嵁寮傚父锛?);
/*    */     }
/* 70 */     Kc25 kc25 = list.get(0);
/* 71 */     kc25.setAae013(aae013);
/* 72 */     sess.update(kc25);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medexpenseupdate\MedExpenseUpdateBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
