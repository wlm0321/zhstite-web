/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.batchreimburse;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.BatchReimburseBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.BatchReimburseDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kl19;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kl22;
/*    */ import com.insigma.siis.local.util.DateUtil;
/*    */ import java.sql.SQLException;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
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
/*    */ public class BatchReimburseVS
/*    */   extends VSSupport
/*    */ {
/*    */   public void doInsert(BatchReimburseDTO brdto) throws AppException, SQLException {
/* 28 */     BatchReimburseBS brbs = new BatchReimburseBS();
/* 29 */     if (brdto.getHandleStep().equals("2")) {
/* 30 */       JSONArray jListKl19 = JSONArray.fromObject(brdto.getKl19Data());
/* 31 */       for (int i = 0; i < jListKl19.size(); i++) {
/* 32 */         JSONObject jObj = jListKl19.getJSONObject(i);
/* 33 */         Kl19 kl19 = new Kl19();
/* 34 */         kl19.setZyjsh(Long.valueOf(jObj.getLong("zyjsh")));
/* 35 */         kl19.setJsxh(Long.valueOf(jObj.getLong("jsxh")));
/* 36 */         kl19.setYybm(Long.valueOf(jObj.getLong("yybm")));
/* 37 */         kl19.setGrbh(Long.valueOf(jObj.getLong("grbh")));
/* 38 */         kl19.setXm(jObj.getString("xm"));
/* 39 */         kl19.setXb(jObj.getString("xb"));
/* 40 */         kl19.setXz(jObj.getString("xz"));
/* 41 */         kl19.setDylb(jObj.getString("dylb"));
/* 42 */         kl19.setRyrq(Long.valueOf(jObj.getLong("ryrq")));
/* 43 */         kl19.setCyrq(Long.valueOf(jObj.getLong("cyrq")));
/* 44 */         kl19.setZzjsrq(DateUtil.stringToDate(jObj.getString("zzjsrq"), "yyyy-MM-dd HH:mm:ss"));
/* 45 */         kl19.setYbnd(Long.valueOf(jObj.getLong("ybnd")));
/* 46 */         kl19.setZyts(Long.valueOf(jObj.getLong("zyts")));
/* 47 */         kl19.setCyzdjbmc(jObj.getString("cyzdjbmc"));
/* 48 */         kl19.setKsmc(jObj.getString("ksmc"));
/* 49 */         kl19.setCwh(jObj.getString("cwh"));
/* 50 */         kl19.setZfy(Double.valueOf(jObj.getDouble("zfy")));
/* 51 */         kl19.setZlfy(Double.valueOf(jObj.getDouble("zlfy")));
/* 52 */         kl19.setZffy(Double.valueOf(jObj.getDouble("zffy")));
/* 53 */         kl19.setZwzf(Double.valueOf(jObj.getDouble("zwzf")));
/* 54 */         kl19.setQfbz(Double.valueOf(jObj.getDouble("qfbz")));
/* 55 */         kl19.setYbfy(Double.valueOf(jObj.getDouble("ybfy")));
/* 56 */         kl19.setHjzf(Double.valueOf(jObj.getDouble("hjzf")));
/* 57 */         kl19.setTcje(Double.valueOf(jObj.getDouble("tcje")));
/* 58 */         kl19.setDeje(Double.valueOf(jObj.getDouble("deje")));
/* 59 */         kl19.setBzje(Double.valueOf(jObj.getDouble("bzje")));
/* 60 */         kl19.setLmje(Double.valueOf(jObj.getDouble("lmje")));
/* 61 */         kl19.setZxje(Double.valueOf(jObj.getDouble("zxje")));
/* 62 */         kl19.setHjbxje(Double.valueOf(jObj.getDouble("hjbxje")));
/* 63 */         kl19.setGrxjzf(Double.valueOf(jObj.getDouble("grxjzf")));
/* 64 */         kl19.setZyjsxbh(Long.valueOf(jObj.getLong("zyjsxbh")));
/* 65 */         brbs.doInsertKl19(kl19);
/*    */       } 
/* 67 */       JSONArray jListKl22 = JSONArray.fromObject(brdto.getKl22Data());
/* 68 */       for (int j = 0; j < jListKl22.size(); j++) {
/* 69 */         JSONObject jObj = jListKl22.getJSONObject(j);
/* 70 */         Kl22 kl22 = new Kl22();
/* 71 */         kl22.setZyjsh(Long.valueOf(jObj.getLong("zyjsh")));
/* 72 */         kl22.setJsxh(Long.valueOf(jObj.getLong("jsxh")));
/* 73 */         kl22.setYbmlid(jObj.getString("ybmlid"));
/* 74 */         kl22.setYbmlmc(jObj.getString("ybmlmc"));
/* 75 */         kl22.setMllb(jObj.getString("mllb"));
/* 76 */         kl22.setFpgl(jObj.getString("fpgl"));
/* 77 */         kl22.setZffl(jObj.getString("zffl"));
/* 78 */         kl22.setJx(jObj.getString("jx"));
/* 79 */         kl22.setGg(jObj.getString("gg"));
/* 80 */         kl22.setDw(jObj.getString("dw"));
/* 81 */         kl22.setDj(Double.valueOf(jObj.getDouble("dj")));
/* 82 */         kl22.setTs(Double.valueOf(jObj.getDouble("ts")));
/* 83 */         kl22.setSl(Double.valueOf(jObj.getDouble("sl")));
/* 84 */         kl22.setJe(Double.valueOf(jObj.getDouble("je")));
/* 85 */         kl22.setZfbl(Double.valueOf(jObj.getDouble("zfbl")));
/* 86 */         kl22.setZfje(Double.valueOf(jObj.getDouble("zfje")));
/* 87 */         kl22.setRq(Long.valueOf(jObj.getLong("rq")));
/* 88 */         kl22.setBz(jObj.getString("bz"));
/* 89 */         kl22.setYzxh(Long.valueOf(jObj.getLong("yzxh")));
/* 90 */         brbs.doInsertKl22(kl22);
/*    */       } 
/*    */     } 
/*    */     
/* 94 */     if (brdto.getHandleStep().equals("3")) {
/* 95 */       brbs.doCalcAndSave();
/*    */     }
/*    */     
/* 98 */     if (brdto.getHandleStep().equals("0"))
/* 99 */       brbs.doDeleteall(); 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\batchreimburse\BatchReimburseVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
