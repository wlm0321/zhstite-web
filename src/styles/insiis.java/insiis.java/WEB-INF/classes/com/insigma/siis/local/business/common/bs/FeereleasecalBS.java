/*    */ package WEB.com.insigma.siis.local.business.common.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.bs.FeereleasecalBSDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.common.entity.Kcic;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs.MedDTO;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.Connection;
/*    */ import java.util.List;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ import org.hibernate.Query;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ public class FeereleasecalBS
/*    */   extends BSSupport
/*    */ {
/*    */   public List queryByYear(MedDTO dto) throws AppException {
/*    */     try {
/* 38 */       String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*    */       
/* 40 */       Connection conn = HBUtil.getHBSession().connection();
/* 41 */       CallableStatement proc = conn
/* 42 */         .prepareCall("{ call sim_medicare.p_feereleasecount(?,?,?,?,?) }");
/* 43 */       proc.setString(1, dto.getEke054());
/* 44 */       proc.setString(2, Long.toString(1L));
/*    */       
/* 46 */       proc.setString(3, aae011);
/* 47 */       proc.registerOutParameter(4, 4);
/* 48 */       proc.registerOutParameter(5, 12);
/* 49 */       proc.execute();
/* 50 */       Integer retcode = Integer.valueOf(proc.getInt(4));
/* 51 */       if (retcode.intValue() < 0) {
/* 52 */         throw new AppException(proc.getString(5));
/*    */       }
/*    */       
/* 55 */       HBSession sess = HBUtil.getHBSession();
/* 56 */       StringBuffer sql = new StringBuffer();
/* 57 */       sql.append("select a.eac001,a.aac003,b.aab004,k.akc021,k.eke083,k.eke084,k.aaz308,k.eaz002 from Ac01 a,Ae10 b,Kcic k where a.aac001 = k.aac001 and k.aaz001 = b.aaz001 and k.akc021 like '4%' and eaz002 is null ");
/*    */       
/* 59 */       if (!dto.getEke054().equals("")) {
/* 60 */         sql.append("  and k.eke054 = '" + dto.getEke054() + "'");
/*    */       }
/* 62 */       if (!dto.getEke084().equals("")) {
/* 63 */         sql.append("  and k.eke084 = '" + dto.getEke084() + "'");
/*    */       }
/* 65 */       Query query = sess.createQuery(sql.toString());
/* 66 */       List<?> queryList = query.list();
/* 67 */       if (queryList.size() < 0) {
/* 68 */         throw new AppException("娌℃湁璇ュ勾浠斤紒");
/*    */       }
/* 70 */       return queryList;
/*    */     }
/* 72 */     catch (Exception e) {
/* 73 */       if (e instanceof AppException) {
/* 74 */         throw (AppException)e;
/*    */       }
/* 76 */       throw new AppException("鑾峰彇浜哄憳鍖呭共璐逛俊鎭け璐?, e);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(FeereleasecalBSDTO bsdto) throws AppException {
/* 83 */     HBSession sess = HBUtil.getHBSession();
/* 84 */     JSONArray jList = JSONArray.fromObject(bsdto.getGrid1Data());
/* 85 */     for (int i = 0; i < jList.size(); i++) {
/* 86 */       JSONObject jo = jList.getJSONObject(i);
/*    */ 
/*    */       
/* 89 */       if (jo.get("check").equals("1") || (!jo.get("check").equals("") && jo.getBoolean("check"))) {
/* 90 */         Kcic kcic = new Kcic();
/* 91 */         kcic = (Kcic)sess.load(Kcic.class, Long.valueOf(jList.getJSONObject(i).getLong("aaz308")));
/* 92 */         kcic.setEke083(Double.valueOf(jo.getDouble("eke083")));
/* 93 */         kcic.setEaz002("0");
/* 94 */         kcic.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 95 */         kcic.setAae036(HBUtil.getSysdate());
/* 96 */         sess.update(kcic);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\common\bs\FeereleasecalBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
