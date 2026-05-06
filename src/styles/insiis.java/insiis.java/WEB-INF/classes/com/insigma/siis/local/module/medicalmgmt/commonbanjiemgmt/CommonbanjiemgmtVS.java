/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.commonbanjiemgmt;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.ygzwutil.bs.YgBS;
/*    */ import com.insigma.siis.local.business.ygzwutil.bs.YgDTO;
/*    */ import com.insigma.siis.local.module.medicalmgmt.commonbanjiemgmt.CommonbanjiemgmtForm;
/*    */ import org.hibernate.SQLQuery;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class CommonbanjiemgmtVS
/*    */   extends VSSupport
/*    */ {
/*    */   public void Save(CommonbanjiemgmtForm form) throws Exception {
/* 20 */     if (!"F0801".equals(form.getAaa121()) && 
/* 21 */       "".equals(form.getAac001().toString())) {
/* 22 */       throw new AppException("闈炵即璐规牳瀹氫笟鍔¤鍏堥€夋嫨浜哄憳!");
/*    */     }
/*    */ 
/*    */     
/* 26 */     HBSession session = HBUtil.getHBSession();
/* 27 */     String ayg002 = "";
/* 28 */     String strx = "select ayg002,ayg004,functionid from yg02 where functionid='" + form.getAaa121() + "'";
/* 29 */     SQLQuery sQLQuery1 = session.createSQLQuery(strx);
/* 30 */     if (sQLQuery1.list().size() > 0) {
/*    */       
/* 32 */       Object[] yg02obj = sQLQuery1.list().get(0);
/* 33 */       ayg002 = yg02obj[0].toString();
/*    */     } 
/* 35 */     String functionid = "";
/* 36 */     String strx1 = "select ayg002,ayg004,functionid from yg02 where ayg004='03' and  ayg002='" + ayg002 + "'";
/* 37 */     SQLQuery sQLQuery2 = session.createSQLQuery(strx1);
/* 38 */     if (sQLQuery2.list().size() > 0) {
/*    */       
/* 40 */       Object[] yg02obj = sQLQuery2.list().get(0);
/* 41 */       functionid = yg02obj[2].toString();
/*    */     } 
/*    */ 
/*    */ 
/*    */     
/* 46 */     String sql = "select aac001,ayg006 from Yg03 a where 1=1 and ayg004='03'  and ayg002='" + ayg002 + "'";
/* 47 */     if (!"".equals(form.getAaa121())) {
/* 48 */       sql = String.valueOf(sql) + " and functionid='" + functionid + "' and not exists (select 1 from Yg03 where  aac001=a.aac001  and to_number(unid)>to_number(a.unid) ) ";
/*    */     }
/* 50 */     if (!"".equals(form.getAac001())) {
/* 51 */       sql = String.valueOf(sql) + " and aac001='" + form.getAac001() + "' and not exists (select 1 from Yg03 where  aac001=a.aac001  and to_number(unid)>to_number(a.unid) ) ";
/*    */     }
/* 53 */     SQLQuery sQLQuery3 = session.createSQLQuery(sql);
/* 54 */     if (sQLQuery3.list().size() == 0) {
/* 55 */       throw new AppException("鏈壘鍒伴渶瑕佸姙缁撶殑涓氬姟鏁版嵁!");
/*    */     }
/* 57 */     for (int i = 0; i < sQLQuery3.list().size(); i++) {
/* 58 */       Object[] obj = sQLQuery3.list().get(i);
/*    */       
/* 60 */       YgDTO dto = new YgDTO();
/* 61 */       dto.setAaa121(form.getAaa121());
/* 62 */       dto.setAac001(obj[0].toString());
/* 63 */       dto.setFunctionid(form.getAaa121());
/* 64 */       dto.setSyncStatus("I");
/* 65 */       dto.setSystemid("005");
/* 66 */       dto.setFromdata("0");
/* 67 */       dto.setEae024("0");
/* 68 */       YgBS bs = new YgBS();
/* 69 */       bs.banjie(dto);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\commonbanjiemgmt\CommonbanjiemgmtVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
